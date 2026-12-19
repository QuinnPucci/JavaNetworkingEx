// Runnable = the task
// thread = the worker
// executor = the manager

// this file is focused on the workers and the manager.

import java.io.*;
import java.util.concurrent.*;

public class GZipAllFiles {

	public final static int THREAD_COUNT = 4; // how many worker we will have

	public static void main(String[] args) {

		// setting up the thread pool 
		ExecutorService pool = Executors.newFixedThreadPool(THREAD_COUNT);

		for (String filename : args) { // loop through every argument
			File f = new File(filename); // create a file object for each
			if (f.exists()) { // check if a file by that name exists
				if (f.isDirectory()) { // check if its a dir
					File[] files = f.listFiles(); // if it is, make an array of whats inside it
					for (int i = 0; i < files.length; i++) { // then loop it
						if (!files[i].isDirectory()) { // skip sub dirs
							Runnable task = new GZipRunnable(files[i]); // create a compression task (the other program) for that file
							pool.submit(task); // submit it to the manager
						}
					}
				}  else { // this is the case if its an individual file instead of a directory
					Runnable task = new GZipRunnable(f);
					pool.submit(task);
				}
			}
		}
		pool.shutdown();
	}
}