package learn.nn.core.examples; // Update the package if needed

import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import learn.nn.core.Example; // Update this import to your new package structure
import learn.nn.core.MultiLayerFeedForwardNeuralNetwork;
import learn.nn.core.NeuralNetwork;
import learn.nn.core.NeuralNetworkListener;

public class MNISTneuralNetwork extends MultiLayerFeedForwardNeuralNetwork {
	protected static final int NUM_INPUTS = 28 * 28;
    protected static final int NUM_HIDDENS = 300;
    protected static final int NUM_OUTPUTS = 10;

    public MNISTneuralNetwork() {
        super(NUM_INPUTS, NUM_HIDDENS, NUM_OUTPUTS);
    }

	public static void main(String[] argv) throws IOException {
        int epochs = 100;
        double alpha = 0.10;
        MNISTneuralNetwork network = new MNISTneuralNetwork();
        System.out.println("MNIST: reading training data...");
        Example[] trainingSetArray = MNIST.readCSV("src/learn/nn/core/examples/mnist_train.csv");
        // Convert the array to a List using Arrays.asList for compatibility
        List<Example> trainingSet = Arrays.asList(trainingSetArray);
        
        System.out.println("MNIST: reading testing data...");
        Example[] testingSetArray = MNIST.readCSV("src/learn/nn/core/examples/mnist_test.csv");
        // Convert the array to a List using Arrays.asList for compatibility
        List<Example> testingSet = Arrays.asList(testingSetArray);
        
        System.out.println("MNIST: training on " + trainingSet.size() + " examples for " + epochs + " epochs, alpha=" + alpha);
        System.out.println("MNIST: testing on " + testingSet.size() + " examples");
        System.out.println("EPOCH\tACCURACY\tTIMEms");
        network.addListener(new NeuralNetworkListener() {
            public void trainingEpochStarted(NeuralNetwork network, int epoch) {
                if (epoch == 0) {
                    System.out.format("0\t--\t%d\t\n", new Date().getTime());
                }
            }
            public boolean trainingEpochCompleted(NeuralNetwork network, int epoch) {
                //network.dump();
                double accuracy = network.test(trainingSet);
                System.out.format("%d\t%.3f\t%d\n", epoch, accuracy, new Date().getTime());
                return true;
            }
        });
        network.train(trainingSet, epochs, alpha);
    }
	
}
