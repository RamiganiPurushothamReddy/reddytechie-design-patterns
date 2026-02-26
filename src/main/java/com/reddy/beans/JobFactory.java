package com.reddy.beans;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class JobFactory {

	public static Job newJob(String algorithm) throws IOException {

		String jobConfigFile = algorithm + "-job-config.properties";

		InputStream inputStream = JobFactory.class.getClassLoader().getResourceAsStream(jobConfigFile);

		if (inputStream == null) {
			throw new IllegalArgumentException("Config file not found: " + jobConfigFile);
		}

		Properties properties = new Properties();
		properties.load(inputStream);

		JobConfig jobConfig = new JobConfig();

		jobConfig.setBatchSize(Integer.parseInt(properties.getProperty("batchSize")));

		jobConfig.setExtensionType(properties.getProperty("extensionType"));

		jobConfig.setThreads(Integer.parseInt(properties.getProperty("threads")));

		return new Job(jobConfig, algorithm);
	}
}