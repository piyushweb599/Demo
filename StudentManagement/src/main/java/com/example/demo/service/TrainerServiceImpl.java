package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Trainer;
import com.example.demo.interfaces.TrainerService;
import com.example.demo.repository.TrainerRepository;

@Service
public class TrainerServiceImpl implements TrainerService {

	@Autowired
	TrainerRepository tr;

	@Override
	public void addTrainer(Trainer trainer) {
		tr.save(trainer);
	}

	@Override
	public Trainer getTrainer(int id) {
		// TODO Auto-generated method stub
		return tr.findById(id).get();
	}

	@Override
	public List<Trainer> getAllTrainer() {
		// TODO Auto-generated method stub
		return tr.findAll();
	}

	@Override
	public void deleteTrainer(int id) {
		tr.deleteById(id);

	}

	@Override
	public Trainer updateTrainer(int id, String name) {
		Trainer trainer = tr.findById(id).get();
		trainer.setName(name);
		return trainer;
	}

}
