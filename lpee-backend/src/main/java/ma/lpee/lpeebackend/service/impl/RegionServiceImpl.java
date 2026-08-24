package ma.lpee.lpeebackend.service.impl;

import lombok.RequiredArgsConstructor;
import ma.lpee.lpeebackend.dto.request.RegionRequestDTO;
import ma.lpee.lpeebackend.dto.response.RegionResponseDTO;
import ma.lpee.lpeebackend.entity.Region;
import ma.lpee.lpeebackend.exception.DuplicateResourceException;
import ma.lpee.lpeebackend.exception.ResourceNotFoundException;
import ma.lpee.lpeebackend.mapper.RegionMapper;
import ma.lpee.lpeebackend.repository.RegionRepository;
import ma.lpee.lpeebackend.service.RegionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RegionServiceImpl implements RegionService {

    private final RegionRepository regionRepository;
    private final RegionMapper regionMapper;

    @Override
    public RegionResponseDTO create(RegionRequestDTO dto) {

        if (regionRepository.existsByCodeRegion(dto.getCodeRegion())) {
            throw new DuplicateResourceException(
                    "Une région avec le code '" + dto.getCodeRegion() + "' existe déjà"
            );
        }

        Region entity = regionMapper.toEntity(dto);

        Region savedEntity = regionRepository.save(entity);

        return regionMapper.toResponseDTO(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public RegionResponseDTO findById(Long id) {

        Region entity = regionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Région introuvable avec l'id : " + id
                ));

        return regionMapper.toResponseDTO(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RegionResponseDTO> findAll() {

        return regionRepository.findAll()
                .stream()
                .map(regionMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RegionResponseDTO> findPage(Pageable pageable, String codeRegion) {

        Page<Region> page = codeRegion == null || codeRegion.isBlank()
                ? regionRepository.findAll(pageable)
                : regionRepository.findByCodeRegionContainingIgnoreCase(codeRegion.trim(), pageable);

        return page.map(regionMapper::toResponseDTO);
    }

    @Override
    public RegionResponseDTO update(Long id, RegionRequestDTO dto) {

        Region entity = regionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Région introuvable avec l'id : " + id
                ));

        if (!entity.getCodeRegion().equals(dto.getCodeRegion())
                && regionRepository.existsByCodeRegion(dto.getCodeRegion())) {
            throw new DuplicateResourceException(
                    "Une région avec le code '" + dto.getCodeRegion() + "' existe déjà"
            );
        }

        regionMapper.updateEntityFromDto(dto, entity);

        Region updatedEntity = regionRepository.save(entity);

        return regionMapper.toResponseDTO(updatedEntity);
    }

    @Override
    public void delete(Long id) {

        Region entity = regionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Région introuvable avec l'id : " + id
                ));

        regionRepository.delete(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public RegionResponseDTO findByCodeRegion(String codeRegion) {

        Region entity = regionRepository.findByCodeRegion(codeRegion)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Région introuvable avec le code : " + codeRegion
                ));

        return regionMapper.toResponseDTO(entity);
    }
}
