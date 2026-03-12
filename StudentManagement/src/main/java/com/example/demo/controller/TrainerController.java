package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Trainer;
import com.example.demo.interfaces.TrainerService;

@RestController
public class TrainerController {

	@Autowired
	TrainerService ts;

	@PostMapping("Trainer")
	ResponseEntity saveTrainer(@RequestBody   Trainer trainer) {
		ts.addTrainer(trainer);
		return new ResponseEntity(HttpStatus.CREATED);
	}

	@GetMapping("Trainer/{id}")
	ResponseEntity getTrainer(@PathVariable  int id) {
		ts.getTrainer(id);
		return new ResponseEntity(HttpStatus.OK);
	}
	
	@GetMapping("Trainers")
	ResponseEntity getAllTrainer() {
		ts.getAllTrainer();
		return new ResponseEntity(HttpStatus.OK);
	}
	
	@DeleteMapping("Trianer/{id}")
	ResponseEntity deleteTrainer( @PathVariable int id) {
		ts.deleteTrainer(id);
		return new ResponseEntity(HttpStatus.OK);
	}

	ResponseEntity updataTrainer(int id, String name) {
		ts.updateTrainer(id, name);
		return new ResponseEntity(HttpStatus.OK);
	}
}
