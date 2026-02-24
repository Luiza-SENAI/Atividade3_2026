package service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.atividade2.Entity.Chip;

import repository.ChipRepository;

@Service
public class ChipService {
	
	private final ChipRepository chipRepository;
	
	public ChipService (ChipRepository chipRepository) {
		this.chipRepository = chipRepository;
	}
	public Chip saveChip (Chip chip) {
		return chipRepository.save(chip);
	}
	public Chip getChipById(Long codigo) {
		return chipRepository.findById(codigo).orElse(null);
	}
	public List<Chip> getAllChip(){
		return chipRepository.findAll();
	}
	
	public Chip alterChip (Long codigo, Chip alterChip) {
		Optional<Chip>existeChip = chipRepository.findById(codigo);
		if (existeChip.isPresent()) {
			alterChip.setCodigo(codigo);
			return chipRepository.save(alterChip);
		}else {
			return null;
		}
	}
	public boolean deleteChip (Long codigo) {
		Optional<Chip>existeChip = chipRepository.findById(codigo);
		if (existeChip.isPresent()) {
			chipRepository.deleteById(codigo);
			return true;
		}else {
			return false;
		}
	}

}
