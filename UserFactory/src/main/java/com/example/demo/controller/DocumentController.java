package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

import com.example.demo.factory.Factory;
import com.example.demo.service.DocumentService;

@RestController
public class DocumentController {

	@GetMapping("print/{type}")
	public String printInvoice(@PathVariable String type) {
		DocumentService ds = (DocumentService) Factory.createObject(type);

		ds.readData();
		ds.processData();
		return ds.printData();

	}

}
