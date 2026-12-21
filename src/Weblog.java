import java.io.*;
import java.net.*;

public class Weblog {

    public static void main(String[] args) {
        // try with resources input stream
        try (FileInputStream fin = new FileInputStream(args[0]);
             Reader in = new InputStreamReader(fin);
             BufferedReader bin = new BufferedReader(in)) {
        	//for this one we did each stream with its own variables

            for (String entry = bin.readLine();
                 // loop the file line by line until theres none left
                 entry != null; entry = bin.readLine()) {

                // seperate ip
                int index = entry.indexOf(' ');
                // first space is end of ip address
                String ip = entry.substring(0, index);
                // the ip is the string from 0 to the first space
                String theRest = entry.substring(index);
                // remainder

                // ask DNS for the hostname
                try {
                    InetAddress address = InetAddress.getByName(ip);
                    System.out.println(address.getHostName() + theRest);
                } catch (UnknownHostException ex) {
                    System.err.println(entry);
                }
            }
        } catch (IOException ex) {
            System.err.println("Exception: " + ex);
        }
    }
}