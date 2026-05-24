import java.io.IOException;
import java.util.StringTokenizer;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class WordCount {

  public static class TokenizerMapper
      extends Mapper<Object, Text, Text, IntWritable> {

    private final static IntWritable one = new IntWritable(1);
    private Text word = new Text();

    public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
      StringTokenizer itr = new StringTokenizer(value.toString());
      while (itr.hasMoreTokens()) {
        word.set(itr.nextToken());
        context.write(word, one);
      }
    }
  }

  public static class IntSumReducer
      extends Reducer<Text, IntWritable, Text, IntWritable> {
    private IntWritable result = new IntWritable();

    public void reduce(Text key, Iterable<IntWritable> values,
        Context context) throws IOException, InterruptedException {
      int sum = 0;
      for (IntWritable val : values) {
        sum += val.get();
      }
      result.set(sum);
      context.write(key, result);
    }
  }

  public static void main(String[] args) throws Exception {
    Configuration conf = new Configuration();
    Job job = Job.getInstance(conf, "word count");
    job.setJarByClass(WordCount.class);
    job.setMapperClass(TokenizerMapper.class);
    job.setCombinerClass(IntSumReducer.class);
    job.setReducerClass(IntSumReducer.class);
    job.setOutputKeyClass(Text.class);
    job.setOutputValueClass(IntWritable.class);
    FileInputFormat.addInputPath(job, new Path(args[0]));
    FileOutputFormat.setOutputPath(job, new Path(args[1]));
    System.exit(job.waitForCompletion(true) ? 0 : 1);
  }
}

/*
 * How to Compile and Run in Local-Standalone Mode
 * To run this on a standard local Hadoop standalone setup, you'll need the
 * Hadoop binaries available in your system path.
 * 
 * 1. Set up your environment variables Ensure your HADOOP_HOME and JAVA_HOME
 * are correctly configured in your system environment variables.
 * 
 * 2. Compile the Java file Open your terminal/command prompt, navigate to
 * c:\Users\Omkar Ahirrao\Desktop\Group B, and compile the WordCount.java file
 * using the Hadoop classpath:
 * 
 * bash
 * # On Windows (using PowerShell or CMD), set the classpath to the Hadoop core
 * and dependency JARs:
 * javac -cp
 * "%HADOOP_HOME%\share\hadoop\common\*;%HADOOP_HOME%\share\hadoop\mapreduce\*;%HADOOP_HOME%\share\hadoop\common\lib\*"
 * WordCount.java
 * 3. Create a Jar File Package the compiled .class files into a JAR archive:
 * 
 * bash
 * jar cf wc.jar WordCount*.class
 * 4. Prepare Input Data Create an input directory and a text file with some
 * words to count:
 * 
 * bash
 * mkdir input
 * echo "Hello Hadoop Hello World" > input\file01.txt
 * echo "Hello MapReduce" > input\file02.txt
 * 5. Run the Hadoop MapReduce Job Execute the MapReduce job passing the input
 * and output directories as arguments. In local standalone mode, this will run
 * in a single JVM.
 * 
 * bash
 * hadoop jar wc.jar WordCount input output
 * (Note: The output directory must not exist prior to running the command, as
 * Hadoop will create it automatically.)
 * 
 * 6. View the Results Once the job completes, you can check the output files
 * generated in the output directory:
 * 
 * bash
 * cat output\part-r-00000
 * You should see an output similar to:
 * 
 * Hadoop 1
 * Hello 3
 * MapReduce 1
 * World 1
 */