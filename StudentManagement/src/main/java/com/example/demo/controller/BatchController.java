package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Batch;
import com.example.demo.interfaces.BatchService;

@RestController
@RequestMapping()
public class BatchController {

	@Autowired
	BatchService bs;

	@PostMapping("batch")
	ResponseEntity addBatch(@RequestBody Batch batch) {
		bs.saveBatch(batch);
		return new ResponseEntity(HttpStatus.CREATED);
	}

	@GetMapping("batch/{id}")
	ResponseEntity getBatch(@PathVariable int id) {
		bs.getBatch(id);
		return new ResponseEntity(HttpStatus.OK);
	}

	@GetMapping("batches")
	ResponseEntity getBatches() {
		bs.getAllBatch();
		return new ResponseEntity(HttpStatus.OK);
	}

	@DeleteMapping("batch/{id}")
	ResponseEntity deleteBatch(@PathVariable int id) {
		bs.deleteBatch(id);
		return new ResponseEntity(HttpStatus.OK);
	}

	@PatchMapping("batch/{id}")
	ResponseEntity updateBatch(@PathVariable int id, String name) {
		bs.updateBatch(id, name);
		return new ResponseEntity(HttpStatus.OK);
	}

}
