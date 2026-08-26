import { useEffect, useMemo, useRef, useState } from "react";
import { Link, NavLink, useLocation, useNavigate } from "react-router-dom";
import {
  BarChart3, Beaker, BookOpen, Boxes, Building2, ChevronDown, ChevronRight,
  FileText, LayoutDashboard, LogOut, Menu, Settings, UserRound, Wrench, X,
} from "lucide-react";
import api from "../services/api";
import { clearSession } from "../services/auth";
import Unite from "./Unite";
import Produit from "./Produit";
import Equipement from "./Equipement";
import Norme from "./Norme";
import Essai from "./Essai";
import Utilisateur from "./Utilisateur";
import Historique from "./Historique";
import Profil from "./Profil";
import Vue360 from "./Vue360";
import "./Dashboard.css";

const menuGroups = [
  { label: "Référentiel", icon: BookOpen, items: [["Unité", "unites"], ["Produit", "produits"], ["Équipement", "equipements"], ["Norme", "normes"], ["Essai", "essais"]] },
  { label: "Administration", icon: Settings, items: [["Utilisateur", "utilisateurs"], ["Historique", "historique"]] },
  { label: "Document", icon: FileText, items: [["Essai", "documents/essais"], ["Norme", "documents/normes"]] },
  { label: "Vue 360", icon: BarChart3, items: [["Accéder à la vue 360", "vue-360"]] },
];
const adminOnlyPaths = ["unites", "utilisateurs", "historique"];

const emptyData = { unites: [], equipements: [], essais: [], realisations: [] };

function groupBy(items, getLabel) {
  return items.reduce((groups, item) => {
    const label = getLabel(item);
    groups[label] = (groups[label] || 0) + 1;
    return groups;
  }, {});
}

function BarListChart({ data, ariaLabel, emptyMessage, truncateLabels = false }) {
  const entries = Object.entries(data);
  const max = Math.max(...entries.map(([, value]) => value), 1);

  if (!entries.length) return <p className="chart-empty">{emptyMessage}</p>;

  return <div className="bar-chart" aria-label={ariaLabel}>
    {entries.map(([label, value]) => <div className="bar-row" key={label}>
      <span title={label} aria-label={truncateLabels ? label : undefined}>{truncateLabels && label.length > 20 ? `${label.slice(0, 20).trimEnd()}...` : label}</span>
      <div className="bar-track" title={truncateLabels ? label : undefined}><div className="bar-fill" style={{ width: `${(value / max) * 100}%` }} /></div>
      <strong>{value}</strong>
    </div>)}
  </div>;
}

const productChartColors = ["#0877b6", "#f2b632", "#20a47b", "#7658c9", "#e46f61", "#36a4c7", "#d78b2d", "#4f78c4"];

function ProductDonutChart({ data, expandLegend = false, itemLabel = "produits", ariaLabel = "Répartition des produits par unité", emptyMessage = "Aucun produit associé à une unité." }) {
  const entries = Object.entries(data).filter(([, value]) => value > 0);
  const total = entries.reduce((sum, [, value]) => sum + value, 0);
  if (!total) return <p className="chart-empty">{emptyMessage}</p>;

  let offset = 0;
  return <div className={`product-donut-chart${expandLegend ? " product-donut-chart-expanded" : ""}`}>
    <svg viewBox="0 0 42 42" role="img" aria-label={ariaLabel}>
      <circle className="donut-base" cx="21" cy="21" r="15.9155" />
      {entries.map(([label, value], index) => {
        const percentage = (value / total) * 100;
        const segmentOffset = offset;
        offset += percentage;
        return <circle key={label} className="product-donut-segment" cx="21" cy="21" r="15.9155" pathLength="100" stroke={productChartColors[index % productChartColors.length]} strokeDasharray={`${percentage} ${100 - percentage}`} strokeDashoffset={-segmentOffset} />;
      })}
      <text className="product-donut-total" x="21" y="20">{total}</text>
      <text className="product-donut-label" x="21" y="25">{itemLabel}</text>
    </svg>
    <div className="product-donut-legend">
      {entries.map(([label, value], index) => <div key={label}>
        <i style={{ background: productChartColors[index % productChartColors.length] }} />
        <span title={label}>{label}</span>
        <strong>{value} · {Math.round((value / total) * 100)}%</strong>
      </div>)}
    </div>
  </div>;
}

function Dashboard({ onLogout }) {
  const location = useLocation();
  const navigate = useNavigate();
  const profileAreaRef = useRef(null);
  const [isSidebarOpen, setSidebarOpen] = useState(false);
  const [isProfileOpen, setProfileOpen] = useState(false);
  const [openMenus, setOpenMenus] = useState(() => new Set(menuGroups.map((group) => group.label)));
  const [data, setData] = useState(emptyData);
  const [isLoading, setLoading] = useState(true);
  const [loadError, setLoadError] = useState("");
  const [currentUser, setCurrentUser] = useState(null);
  const [unitStats, setUnitStats] = useState(null);
  const [isAdmin, setAdmin] = useState(false);
  const [session] = useState(() => JSON.parse(localStorage.getItem("lpee_session") || "null"));

  useEffect(() => {
    let active = true;
    api.get("/api/dashboard/mon-unite")
      .then(async ({ data: dashboardContext }) => {
        if (!active) return;
        const admin = dashboardContext.role === "ADMIN";
        setAdmin(admin);
        setCurrentUser({ nomUser: dashboardContext.nomUser, email: dashboardContext.email });
        if (!admin) {
          setUnitStats(dashboardContext);
          return;
        }
        const requests = [
          ["unites", "/api/unites"], ["equipements", "/api/equipements"],
          ["essais", "/api/essais"], ["realisations", "/api/realisations-essais"],
        ];
        const responses = await Promise.all(requests.map(([key, endpoint]) => api.get(endpoint).then(({ data: response }) => [key, response])));
        if (active) setData(Object.fromEntries(responses));
      })
      .catch((error) => {
        if (error.response?.status === 401) {
          clearSession();
          onLogout();
          navigate("/login", { replace: true });
          return;
        }
        if (active) setLoadError("Les statistiques ne sont pas disponibles pour le moment.");
      })
      .finally(() => active && setLoading(false));

    return () => { active = false; };
  }, [navigate, onLogout]);

  useEffect(() => {
    if (!isProfileOpen) return undefined;

    const closeProfileOnOutsideClick = (event) => {
      if (!profileAreaRef.current?.contains(event.target)) setProfileOpen(false);
    };

    document.addEventListener("pointerdown", closeProfileOnOutsideClick);
    return () => document.removeEventListener("pointerdown", closeProfileOnOutsideClick);
  }, [isProfileOpen]);

  const stats = useMemo(() => {
    const normalize = (value) => (value || "").normalize("NFD").replace(/[\u0300-\u036f]/g, "").toLowerCase().trim();
    return {
      essais: data.essais.length,
      equipements: data.equipements.length,
      regionales: data.unites.filter((unite) => normalize(unite.typeUnite) === "regionale").length,
      specialisees: data.unites.filter((unite) => normalize(unite.typeUnite) === "specialisee").length,
    };
  }, [data]);
  const essaisParUnite = useMemo(() => groupBy(data.realisations, (realisation) => {
    const unite = data.unites.find((item) => item.idUnite === realisation.idUnite);
    return unite?.codeUnite || `Unité #${realisation.idUnite}`;
  }), [data.realisations, data.unites]);
  const produitsParUnite = useMemo(() => {
    const essaisById = new Map(data.essais.map((essai) => [essai.idEssai, essai]));
    const unitesById = new Map(data.unites.map((unite) => [unite.idUnite, unite]));
    const productsByUnit = new Map();

    data.realisations.forEach((realisation) => {
      const idProduit = essaisById.get(realisation.idEssai)?.idProduit;
      if (!idProduit) return;
      const unite = unitesById.get(realisation.idUnite);
      const label = unite?.codeUnite || `Unité #${realisation.idUnite}`;
      if (!productsByUnit.has(label)) productsByUnit.set(label, new Set());
      productsByUnit.get(label).add(idProduit);
    });

    return Object.fromEntries([...productsByUnit].map(([label, products]) => [label, products.size]));
  }, [data.essais, data.realisations, data.unites]);
  const activePath = location.pathname.replace("/dashboard/", "") || "accueil";

  useEffect(() => {
    if (!isLoading && !isAdmin && adminOnlyPaths.includes(activePath)) {
      navigate("/dashboard", { replace: true });
    }
  }, [activePath, isAdmin, isLoading, navigate]);

  const toggleMenu = (label) => setOpenMenus((current) => {
    const next = new Set(current);
    next.has(label) ? next.delete(label) : next.add(label);
    return next;
  });
  const closeSidebar = () => setSidebarOpen(false);
  const logout = () => { clearSession(); onLogout(); navigate("/login", { replace: true }); };

  return <div className="dashboard-shell">
    <header className="topbar">
      <button className="mobile-menu" onClick={() => setSidebarOpen(true)} aria-label="Ouvrir le menu"><Menu /></button>
      <Link className="topbar-brand" to="/dashboard" aria-label="Accueil LPEE"><span className="logo-display"><img src="/images/logo_LPEE.png" alt="LPEE" /></span></Link>
      <div className="topbar-title"><span>Référentiel LPEE</span><small>Gestion des essais de laboratoire</small></div>
      {!isAdmin && !isLoading && unitStats && <div className="topbar-unit" aria-label={`Votre unité : ${unitStats.nomUnite}, code ${unitStats.codeUnite}`}><Building2 size={19} /><span><small>Votre unité</small><strong title={unitStats.nomUnite}>{unitStats.nomUnite}</strong></span><b>{unitStats.codeUnite}</b></div>}
      <div className="topbar-actions">
        <div className="profile-area" ref={profileAreaRef}>
          <button className="profile-trigger" onClick={() => setProfileOpen((open) => !open)} aria-expanded={isProfileOpen} aria-label="Ouvrir le profil utilisateur">
            <span className="profile-avatar"><UserRound size={22} /></span>
            <span className="profile-details"><strong>{currentUser?.nomUser || currentUser?.email || "Chargement…"}</strong><small>{session?.role || ""}</small></span>
            <ChevronDown size={17} />
          </button>
          {isProfileOpen && <div className="profile-menu"><strong>{currentUser?.nomUser || currentUser?.email}</strong><span>{currentUser?.email}</span><small>{session?.role}</small><Link to="/dashboard/profil" onClick={() => setProfileOpen(false)}>Voir le profil</Link></div>}
        </div>
        <button className="topbar-logout" onClick={logout} aria-label="Déconnexion"><LogOut size={18} /><span>Déconnexion</span></button>
      </div>
    </header>

    <aside className={`sidebar ${isSidebarOpen ? "sidebar-open" : ""}`}>
      <div className="sidebar-mobile-head"><img src="/images/Lpee-logo.png" alt="LPEE" /><button onClick={closeSidebar} aria-label="Fermer le menu"><X /></button></div>
      <NavLink className="dashboard-link" to="/dashboard" end onClick={closeSidebar}><LayoutDashboard size={20} />Tableau de bord</NavLink>
      <nav aria-label="Navigation principale">
        {menuGroups.filter((group) => isAdmin || group.label !== "Administration").map(({ label, icon: Icon, items }) => {
          const expanded = openMenus.has(label);
          const visibleItems = isAdmin ? items : items.filter(([, path]) => path !== "unites");
          return <div className="nav-group" key={label}>
            <button className="nav-group-toggle" onClick={() => toggleMenu(label)} aria-expanded={expanded}><span><Icon size={19} />{label}</span>{expanded ? <ChevronDown size={18} /> : <ChevronRight size={18} />}</button>
            {expanded && <div className="submenu">{visibleItems.map(([item, path]) => <NavLink key={`${label}-${path}`} to={`/dashboard/${path}`} className={({ isActive }) => isActive || activePath === path ? "active" : ""} onClick={closeSidebar}>{item}</NavLink>)}</div>}
          </div>;
        })}
      </nav>
      <button className="logout-button" onClick={logout}><LogOut size={19} />Déconnexion</button>
    </aside>
    {isSidebarOpen && <button className="sidebar-backdrop" aria-label="Fermer le menu" onClick={closeSidebar} />}

    <main className="dashboard-content">
      {activePath === "unites" ? (!isLoading && isAdmin ? <Unite /> : null) : activePath === "produits" ? <Produit /> : activePath === "equipements" ? <Equipement /> : activePath === "normes" ? <Norme /> : activePath === "essais" ? <Essai isAdmin={isAdmin} assignedUnit={unitStats} roleResolved={Boolean(currentUser)} /> : activePath === "utilisateurs" ? (!isLoading && isAdmin ? <Utilisateur /> : null) : activePath === "historique" ? (!isLoading && isAdmin ? <Historique /> : null) : activePath === "profil" ? <Profil /> : activePath === "vue-360" ? <Vue360 isAdmin={isAdmin} roleResolved={Boolean(currentUser)} /> : <>
      <section className="dashboard-heading"><div><p className="dashboard-eyebrow">Vue d’ensemble</p><h1>Tableau de bord</h1><p>Suivez l’état de votre référentiel des essais de laboratoire.</p></div><span className="live-status"><i />Données en temps réel</span></section>
      {loadError && <p className="dashboard-error" role="alert">{loadError}</p>}
      <section className="kpi-grid" aria-label="Indicateurs clés">
        <article className="kpi-card"><span className="kpi-icon blue"><Beaker /></span><div><p>{isAdmin ? "Essai" : "Essais"}</p><strong>{isLoading ? "—" : isAdmin ? stats.essais : unitStats?.nombreEssais}</strong></div></article>
        <article className="kpi-card"><span className="kpi-icon yellow">{isAdmin ? <Wrench /> : <Boxes />}</span><div><p>{isAdmin ? "Équipement" : "Produits"}</p><strong>{isLoading ? "—" : isAdmin ? stats.equipements : unitStats?.nombreProduits}</strong></div></article>
        <article className="kpi-card"><span className="kpi-icon green">{isAdmin ? <Building2 /> : <Wrench />}</span><div><p>{isAdmin ? "Unité régionale" : "Équipements"}</p><strong>{isLoading ? "—" : isAdmin ? stats.regionales : unitStats?.nombreEquipements}</strong></div></article>
        <article className="kpi-card"><span className="kpi-icon purple">{isAdmin ? <Building2 /> : <BookOpen />}</span><div><p>{isAdmin ? "Unité spécialisée" : "Familles de produits"}</p><strong>{isLoading ? "—" : isAdmin ? stats.specialisees : unitStats?.nombreFamilles}</strong></div></article>
      </section>
      <section className="charts-grid">
        <article className="chart-card"><div className="chart-heading"><div><h2>{isAdmin ? "Répartition des essais par unité" : "Répartition des essais par produit"}</h2><p>{isAdmin ? "Essais regroupés par unité." : `Essais du référentiel associés à ${unitStats?.nomUnite || "votre unité"}.`}</p></div>{isAdmin ? <Building2 size={21} /> : <Boxes size={21} />}</div>{isLoading ? <p className="chart-empty">Chargement des données…</p> : <BarListChart data={isAdmin ? essaisParUnite : unitStats?.essaisParProduit || {}} truncateLabels={!isAdmin} ariaLabel={isAdmin ? "Nombre d’essais par unité" : "Nombre d’essais par produit dans l’unité"} emptyMessage="Aucun essai disponible." />}</article>
        <article className="chart-card"><div className="chart-heading"><div><h2>{isAdmin ? "Répartition des produits par unité" : "Utilisation des équipements"}</h2><p>{isAdmin ? "Produits distincts associés aux essais de chaque unité." : "Équipements associés aux essais de l’unité."}</p></div>{isAdmin ? <Boxes size={21} /> : <Wrench size={21} />}</div>{isLoading ? <p className="chart-empty">Chargement des données…</p> : <ProductDonutChart data={isAdmin ? produitsParUnite : unitStats?.utilisationsParEquipement || {}} expandLegend itemLabel={isAdmin ? "produits" : "utilisations"} ariaLabel={isAdmin ? "Répartition des produits par unité" : "Utilisation des équipements de l’unité"} emptyMessage={isAdmin ? "Aucun produit associé à une unité." : "Aucun équipement associé aux essais de l’unité."} />}</article>
      </section>
      </>}
    </main>
  </div>;
}

export default Dashboard;
