import { ChevronLeft, ChevronRight } from "lucide-react";

const PAGE_BLOCK_SIZE = 5;

export default function Pagination({ page, totalPages: totalPagesProp, pages, loading = false, label = "Pagination", onChange }) {
  const totalPages = totalPagesProp ?? pages ?? 0;
  if (totalPages <= 1) return null;

  const currentPage = Math.min(Math.max(page, 0), totalPages - 1);
  const firstPage = Math.floor(currentPage / PAGE_BLOCK_SIZE) * PAGE_BLOCK_SIZE;
  const visiblePageCount = Math.min(PAGE_BLOCK_SIZE, totalPages - firstPage);

  return (
    <nav className="unit-pagination" aria-label={label}>
      <button type="button" onClick={() => onChange(currentPage - 1)} disabled={currentPage === 0 || loading} aria-label="Page précédente">
        <ChevronLeft size={17} />Précédent
      </button>
      <div>
        {Array.from({ length: visiblePageCount }, (_, index) => firstPage + index).map((pageIndex) => (
          <button type="button" key={pageIndex} className={pageIndex === currentPage ? "active" : undefined} onClick={() => onChange(pageIndex)} disabled={loading} aria-label={`Page ${pageIndex + 1}`} aria-current={pageIndex === currentPage ? "page" : undefined}>
            {pageIndex + 1}
          </button>
        ))}
      </div>
      <button type="button" onClick={() => onChange(currentPage + 1)} disabled={currentPage >= totalPages - 1 || loading} aria-label="Page suivante">
        Suivant<ChevronRight size={17} />
      </button>
    </nav>
  );
}
