/*
 * How to Compile and Run (Windows Standalone):
 * 
 * Method 1: Running interactively with spark-shell
 * 1. Create a sample input file:
 *    mkdir spark_input
 *    echo Hello Apache Spark Hello Scala > spark_input\sample.txt
 * 
 * 2. Start spark-shell and load this script:
 *    spark-shell -i SparkWordCount.scala
 *    (Note: Using -i loads the object but you may need to call SparkWordCount.main(Array("spark_input\\sample.txt")) manually in the shell)
 * 
 * Method 2: Compiling as a standalone application using SBT (Recommended)
 * 1. Ensure you have SBT (Scala Build Tool) installed.
 * 2. Setup your project structure (e.g., placing this in src/main/scala/)
 * 3. Add spark-core to your build.sbt:
 *    libraryDependencies += "org.apache.spark" %% "spark-core" % "3.4.1"
 * 4. Compile and package the application:
 *    sbt package
 * 5. Run using spark-submit:
 *    spark-submit --class SparkWordCount --master local[*] target/scala-2.12/your-jar-file.jar spark_input\sample.txt
 * 
 * Below is the standalone Scala program:
 */

import org.apache.spark.SparkConf
import org.apache.spark.SparkContext

object SparkWordCount {
  def main(args: Array[String]): Unit = {
    // Validate input arguments
    if (args.length < 1) {
      System.err.println("Usage: SparkWordCount <input_file_path>")
      System.exit(1)
    }

    // Initialize Spark Configuration
    val conf = new SparkConf()
      .setAppName("Simple Spark Word Count")
      .setMaster("local[*]") // Run locally using all available cores
    
    val sc = new SparkContext(conf)

    val inputFile = args(0)

    // Load text file into an RDD
    val textFile = sc.textFile(inputFile)

    // Perform Word Count:
    // 1. flatMap: splits each line into words
    // 2. map: maps each word to a (word, 1) tuple
    // 3. reduceByKey: sums up the counts for each word
    val counts = textFile.flatMap(line => line.split("\\s+"))
                         .map(word => (word, 1))
                         .reduceByKey(_ + _)

    // Collect the results and print them to the console
    counts.collect().foreach { case (word, count) => 
      println(s"$word: $count") 
    }

    // Stop the Spark context to free up resources
    sc.stop()
  }
}
