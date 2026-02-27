package com.reddy.beans;

import java.io.IOException;
import java.io.InputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JobFactoryToReadJSON {

	public static Job newJob(String algorithm) throws IOException {

		String jobConfigFile = algorithm + "-job-config.json";

		InputStream inputStream = JobFactoryToReadJSON.class.getClassLoader().getResourceAsStream(jobConfigFile);

		if (inputStream == null) {
			throw new IllegalArgumentException("Config file not found: " + jobConfigFile);
		}

		ObjectMapper mapper = new ObjectMapper();

		JobConfig jobConfig = mapper.readValue(inputStream, JobConfig.class);
		System.out.println(jobConfig);

		return new Job(jobConfig, algorithm);
	}
}