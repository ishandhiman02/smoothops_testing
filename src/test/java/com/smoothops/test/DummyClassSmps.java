package com.smoothops.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.smoothops.base.BaseClass;

public class DummyClassSmps extends BaseClass {

	@Test
	public void dummyTest() {
		String title = driver.getTitle();
		Assert.assertEquals(title, "SmoothOps", "Test Failed - Title is not matching");
	}
	
}
 