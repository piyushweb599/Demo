package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Batch;
import com.example.demo.interfaces.BatchService;
import com.example.demo.repository.BatchRepository;

@Service
public class BatchServiceImpl implements BatchService {

	@Autowired
	BatchRepository br;

	
	@Override
	public void saveBatch(Batch batch) {
		br.save(batch);
	}

	
	@Override
	public Batch getBatch(int id) {

		return br.findById(id).get();
	}

	@Override
	public List<Batch> getAllBatch() {
		// TODO Auto-generated method stub
		return br.findAll();
	}

	@Override
	public void deleteBatch(int id) {
	     br.deleteById(id);
		
	}

	@Override
	public Batch updateBatch(int id,String name) {
		Batch ba = br.findById(id).get();
		  ba.setName(name);
		  return ba;
		
	}

}
