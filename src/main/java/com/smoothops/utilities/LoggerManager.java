 package com.smoothops.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerManager {

	//This methid returns a logger instance/object for the provided class
	public static Logger getLogger(Class<?> clazz) {
		return LogManager.getLogger(clazz);
	}

}
    