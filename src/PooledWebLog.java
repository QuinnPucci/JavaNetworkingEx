import java.net.*;
import java.uitl.*;
import java.util.concurrent.*;

public class PooledWeblog {
	private final static int NUM_THREADS = 4; 
	// the number of workers 

	public static void main(String[] args) throws IOException {
		// hire a manager and assign him 4 workers
		ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
		// a queue is used to maintain the original order of the log file. 
		// the threads execution order may vary, this maintains the order I want
		Queue<LogEntry> results = new LinkedList<LogEntry>();

		try (Buffered in = new BufferedReader(
			new InputStreamReader(new FileInputStream(args[0]), "UTF-8"));){
			// chained stream (as opposed to seperate variables) for this one and specified utf8

			for (String entry = in.readLine(); entry != null; entry = in.readLine()) {
				// loop the file one line at a time
				LookupTask task = new LookupTask(entry);
				// create a task object that passes the currenty line (entry variable) 
				Future<String> future = executor.submit(task);
				// create a receipt called future, for the eventual result, and also pass the task to the manager
				LogEntry result new LogEntry(entry, future);
				// create a log entry object containing the results, and teh original
				results.add(result);
				// then add it to the end of the queue
			}


		}

		// this is where we process the queue, using enhanced for

		for (LogEntry result : results){
			try {
				System.out.println(result.future.get());
				// result: current log entry, .future, accesses the store future string, .get retrieves the string reutnred by the workers call(), it waits if not finished yet
			} catch (InterruptedException | ExecutionException ex) {
				System.out.println(result.original);
			}
		}
		executor.shutdown // no more tasks coming (submitted work still gets finished);
	}

	private static class LogEntry {
		String original;
		Future<String> future;

		LogEntry(String original, Future<String> future) {
			this.original = original;
			this.future = future;
		}
	}
}