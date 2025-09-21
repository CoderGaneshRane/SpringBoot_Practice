package com.example.demo;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.repository.DemoRepository;
import com.example.demo.utility.DemoUtility;

@SpringBootTest
class DemoApplicationTests {

	@Autowired
	private DemoRepository demoRepository;
	
	@Test
	public void testRepository() {
		List<DemoUtility> list = demoRepository.findAll();
		System.out.println(list);
	}
}
