package com.reddy.beans;

import java.io.IOException;

public class JobManager {
	public void launch(String algorithm) throws IOException {
		Job job = JobFactory.newJob(algorithm);
		int jobStatus = job.execute();

		System.out.println("job status: " + jobStatus);
	}

}
