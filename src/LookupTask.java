import java.net.*;
import java.uitl.*;
import java.util.concurrent.Callable; 
// callable because threads are returning something? 
// the job for the workers

public class LookupTask implements Callable<String> {
	private String line; 

	public LookupTask(String line){
		this.line = line;
	}

	@Override
	public String call() {
		try {
			// the same logic for processing the ip address as weblog.
			int index = line.indexOf(' ');
			String address = line.substring(0, index);
			String theRest = line.substring(index);
			String hostname = InetAddress.getByName(address).getHostName();
			return hostname + " " + theRest; 
		} catch  (Exception ex) {
			return line;
		}
	}
}