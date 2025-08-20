import java.util.*;

public class WaterResource {

    // Compute Y(x) based on the sum of sinusoids
    public static double computeY(double x, int[] A, int[] B) {
        double y = 0.0;
        for (int i = 0; i < A.length; i++) {
            y += Math.sin(A[i] * x + B[i]);
        }
        return y;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int n = sc.nextInt();
        int[] A = new int[n];
        int[] B = new int[n];
        for (int i = 0; i < n; i++) A[i] = sc.nextInt();
        for (int i = 0; i < n; i++) B[i] = sc.nextInt();

        // Sampling details
        int resolution = 10000;
        double[] xVals = new double[resolution];
        double[] yVals = new double[resolution];
        double step = (2 * Math.PI) / resolution;

        // Compute Y(x) values over [0, 2π]
        for (int i = 0; i < resolution; i++) {
            xVals[i] = i * step;
            yVals[i] = computeY(xVals[i], A, B);
        }

        // Find local maxima (peaks)
        List<Double> peakPositions = new ArrayList<>();
        for (int i = 1; i < resolution - 1; i++) {
            if (yVals[i] > yVals[i - 1] && yVals[i] > yVals[i + 1]) {
                peakPositions.add(xVals[i]);
            }
        }

        // Identify the widest valley (largest distance between peaks)
        int widestValleyIndex = 1;
        double maxGap = 0.0;

        for (int i = 0; i < peakPositions.size() - 1; i++) {
            double gap = peakPositions.get(i + 1) - peakPositions.get(i);
            if (gap > maxGap) {
                maxGap = gap;
                widestValleyIndex = i + 1; // 1-based index
            }
        }

        // Output the valley index
        System.out.println(widestValleyIndex);
    }
}
