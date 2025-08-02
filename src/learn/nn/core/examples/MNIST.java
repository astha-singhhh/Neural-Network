package learn.nn.core.examples;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import learn.nn.core.Example;

public class MNIST {

    public static Example[] readCSV(String filename) throws IOException {
        ArrayList<Example> exampleList = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));

        // Read and discard the first line if it's a header or not needed
        reader.readLine();

        String line;
        while ((line = reader.readLine()) != null) {
            // Assuming each line has the same number of values
            double[] values = parseLineToDoubles(line);
            
            if (values.length > 10) { // The first value is the label, followed by pixel values
                double[] inputs = new double[values.length - 1]; // Exclude the label
                double[] outputs = new double[10]; // For 10 digits
                outputs[(int)values[0]] = 1.0; // One-hot encoding for the label

                System.arraycopy(values, 1, inputs, 0, inputs.length);

                exampleList.add(new Example(inputs, outputs));
            }
        }
        reader.close();

        // Convert the ArrayList to an array
        return exampleList.toArray(new Example[0]);
    }

    private static double[] parseLineToDoubles(String line) {
        String[] tokens = line.split(",");
        double[] values = new double[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            try {
                values[i] = Double.parseDouble(tokens[i].trim());
            } catch (NumberFormatException e) {
                System.err.println("Error parsing value: " + tokens[i]);
                values[i] = 0; // default value in case of error
            }
        }
        return values;
    }
}
