// Runnable = the task
// thread = the worker
// executor = the manager

// this file is focused on the TASK

import java.io.*;
import java.util.zip.*;

public class GZipRunnable implements Runnable {

	private final File input; // declare the input. final, only assigned once.

	public GZipRunnable(File input) { // Constructor
		this.input = input; 
	}

	// THE TASK
	@Override
	public void run() {
		// error handling for already compressed file
		if (!input.getName().endsWith(".gz")) {
			// decalre & init an output using the file name plus gz
			File output = new File(input.getParent(), input.getName() + ".gz");

			if (!output.exists()) { // dont overwrite -- only do it if the file doesnt already exist
				try ( // with resources
					InputStream in = new BufferedInputStream(new FileInputStream(input));
					OutputStream out = new BufferedOutputStream(
						new GZIPOutputStream(
							new FileOutputStream(output)));
					// the streams
				) {
					int b; // create a variable 
					while ((b = in.read()) != -1) out.write(b);
					// read ever byte from the input, write it too the output, until there isnt anymore
					out.flush();
				} catch (IOException ex) {
					System.err.println(ex);
				}
			}
		}
	}
}