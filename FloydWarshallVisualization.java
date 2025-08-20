import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

public class FloydWarshallVisualization extends Frame {
    private static final int infinite = 99999;
    private List<int[][]> steps;
    private int n;
    private int step = 0;

    public FloydWarshallVisualization(int[][] graph) {
        this.n = graph.length;
        this.steps = new ArrayList<>();
        runAlgorithm(graph);
        
        setTitle("Floyd-Warshall  Visualization");
        setSize(700, 700);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        new Thread(this::animateSteps).start();
    }

    private void runAlgorithm(int[][] graph) {
        int[][] distance = new int[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(graph[i], 0, distance[i], 0, n);
        }
        
        steps.add(copyMatrix(distance));
        
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (distance[i][k] != infinite && distance[k][j] != infinite && distance[i][k] + distance[k][j] < distance[i][j]) {
                        distance[i][j] = distance[i][k] + distance[k][j];
                    }
                }
            }
            steps.add(copyMatrix(distance));
        }
    }

    private int[][] copyMatrix(int[][] matrix) {
        int[][] newMatrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(matrix[i], 0, newMatrix[i], 0, n);
        }
        return newMatrix;
    }
    
    private void animateSteps() {
        for (int i = 0; i < steps.size(); i++) {
            step = i;
            repaint();
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void paint(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Floyd-Warshall Algorithm - Step: " + step, 50, 50);
        
        int[][] currentMatrix = steps.get(step);
        int xStart = 100, yStart = 100, cellSize = 60;

        g.setFont(new Font("Arial", Font.PLAIN, 18));

        // Draw column indices
        for (int j = 0; j < n; j++) {
            g.drawString(String.valueOf(j), xStart + j * cellSize + 25, yStart - 10);
        }

        // Draw row indices and matrix
        for (int i = 0; i < n; i++) {
            g.drawString(String.valueOf(i), xStart - 25, yStart + i * cellSize + 35);
            for (int j = 0; j < n; j++) {
                g.drawRect(xStart + j * cellSize, yStart + i * cellSize, cellSize, cellSize);
                String value = (currentMatrix[i][j] == infinite) ? "infinite" : String.valueOf(currentMatrix[i][j]);
                g.drawString(value, xStart + j * cellSize + 15, yStart + i * cellSize + 35);
            }
        }
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 3, infinite, 7},
            {8, 0, 2, infinite},
            {5, infinite, 0, 1},
            {2, infinite, infinite, 0}
        };
        
        new FloydWarshallVisualization(graph);
    }
}