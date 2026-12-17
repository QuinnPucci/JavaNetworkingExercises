import java.io.*;

public class SimpleLogStats {
	public static void main(String[] args) {
		
		// Read the file from args
		String fileName = args[0];

		// try with resources to open the file
		try (BufferedReader r = new BufferedReader(new FileReader(fileName))) {
			String line;
			// Processing one line at a time using while loop and readline

			int lineCount = 0; // first setup a counter for line count
			int sucReqCount = 0; // set up counter for 200s
			String success = "200"; // define what string is a sucessful request
			int totalBytes = 0;

			while ((line = r.readLine()) != null) {
				// split each line by white space, and store each of the 3 strings in an array
				String[] splitLine = line.split("\\s+");
				// loop through the split array and print each thing seperately
				for (String s : splitLine) {
					if (splitLine[1].equals(success)){
						sucReqCount++;
					}
				}

				// target array position 3 (index 2), and convert it to int
				int bytes = Integer.parseInt(splitLine[2]);
				totalBytes += bytes;

				lineCount++; // up the counter each line
			}
			System.out.println("Total Lines: " + lineCount);
			System.out.println("Successful Requests: " + sucReqCount);
			System.out.println("Total Bytes: " + totalBytes);

		} catch (IOException e) {
			System.err.println("Error reading file");
		}

	}
}