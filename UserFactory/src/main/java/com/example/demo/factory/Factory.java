package com.example.demo.factory;

import com.example.demo.service.DocumentService;
import com.example.demo.service.ExcelDocumentServiceImpl;
import com.example.demo.service.PDFDocumentServiceImpl;

public class Factory {

	public static Object createObject(String type) {
		if (type.equals("pdf")) {
			Object o = new PDFDocumentServiceImpl();
			return o;
		}

		if (type.equals("excel")) {
			Object o = new ExcelDocumentServiceImpl();
			return o;
		}

		return null;
	}

}
