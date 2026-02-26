package com.reddy.beans;

public class Job {
	private JobConfig jobConfig;
	private String algorithm;

	public Job(JobConfig jobConfig, String algorithm) {
		super();
		this.jobConfig = jobConfig;
		this.algorithm = algorithm;
	}

	public int execute() {
		return 0;
	}

	public JobConfig getJobConfig() {
		return jobConfig;
	}

	public void setJobConfig(JobConfig jobConfig) {
		this.jobConfig = jobConfig;
	}

	public String getAlgorithm() {
		return algorithm;
	}

	public void setAlgorithm(String algorithm) {
		this.algorithm = algorithm;
	}

	@Override
	public String toString() {
		return "Job [jobConfig=" + jobConfig + ", algorithm=" + algorithm + "]";
	}

}
