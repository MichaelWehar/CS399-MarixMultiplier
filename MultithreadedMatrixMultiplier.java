import java.util.ArrayList;
import java.util.List;

public class MultithreadedMatrixMultiplier extends MatrixMultiplier {

    private int numOfThreads;

    public MultithreadedMatrixMultiplier(int numOfThreads) {
        this.numOfThreads = numOfThreads;
    }
	
    // ADD HELPER METHODS HERE
	
    @Override
    public int[][] multiply(int[][] A, int[][] B) {
        // FILL IN THIS METHOD
        return null;
    }

    // ADD HELPER METHODS HERE
	
    @Override
    public String getName() {
        return super.getName() + "(" + numOfThreads + ")";
    }

}
