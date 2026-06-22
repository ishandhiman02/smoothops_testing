package com.smoothops.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.smoothops.base.BaseClass;

public class DummyClassSmps2 extends BaseClass {

	@Test
	public void dummyTest1() {
		String title = driver.getTitle();
		Assert.assertEquals(title, "SmoothOps", "Test Failed - Title is not matching");
	}
}
 