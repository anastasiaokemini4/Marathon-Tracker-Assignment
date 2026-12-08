package marathonData;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class txt {

        public static void main(String[] args) {

            String[] runnerNames = new String[5];
            double[][] dailyMiles = new double[5][7];

            double[] weeklyTotals = new double[5];
            double[] dailyAverages = new double[5];

            try {
                readData("src/marathonData/marathonData.txt", runnerNames, dailyMiles);

                calculateMiles(dailyMiles, weeklyTotals, dailyAverages);

                displayResults(runnerNames, dailyMiles,
                        weeklyTotals, dailyAverages);

            } catch (FileNotFoundException e) {
                System.out.println("Input file not found.");
            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
        }

        // Method 1: Read data from input file
        public static void readData(String fileName, String[] names,
                                    double[][] miles) throws IOException {

            Scanner input = new Scanner(new File(fileName));

            int runner = 0;

            while (input.hasNextLine() && runner < names.length) {

                String line = input.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                Scanner lineInput = new Scanner(line);

                names[runner] = lineInput.next();

                for (int day = 0; day < 7; day++) {
                    miles[runner][day] = lineInput.nextDouble();
                }

                lineInput.close();
                runner++;
            }

            input.close();

            if (runner != names.length) {
                throw new IOException("The file must contain five runners.");
            }
        }

        // Method 2: Calculate weekly total and daily average
        public static void calculateMiles(double[][] miles,
                                          double[] totals,
                                          double[] averages) {

            for (int runner = 0; runner < miles.length; runner++) {

                totals[runner] = 0;

                for (int day = 0; day < 7; day++) {
                    totals[runner] += miles[runner][day];
                }

                averages[runner] = totals[runner] / 7;
            }
        }

        // Method 3: Display results
        public static void displayResults(String[] names,
                                          double[][] miles,
                                          double[] totals,
                                          double[] averages) {

            System.out.println("MARATHON RUNNERS WEEKLY REPORT");
            System.out.println("--------------------------------");

            for (int runner = 0; runner < names.length; runner++) {

                System.out.println("\nRunner: " + names[runner]);

                for (int day = 0; day < 7; day++) {
                    System.out.printf(Locale.US,
                            "Day %d: %.2f miles%n",
                            day + 1, miles[runner][day]);
                }

                System.out.printf(Locale.US,
                        "Total Weekly Miles: %.2f%n", totals[runner]);

                System.out.printf(Locale.US,
                        "Average Daily Miles: %.2f%n", averages[runner]);

                System.out.println("--------------------------------");
            }
        }
    }

