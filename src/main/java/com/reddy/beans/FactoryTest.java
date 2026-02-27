package com.reddy.beans;

import java.io.IOException;

public class FactoryTest {
	public static void main(String[] args) throws IOException {

		JobManager jobManager = new JobManager();
		jobManager.launch("sorting");
		
		JobFactoryToReadJSON factoryToReadJSON = new JobFactoryToReadJSON();
		factoryToReadJSON.newJob("sorting");

	}

}
