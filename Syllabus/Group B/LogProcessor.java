/*
 * How to Compile and Run (Windows Standalone):
 * 
 * 1. Compile the Java file:
 *    javac -cp "%HADOOP_HOME%\share\hadoop\common\*;%HADOOP_HOME%\share\hadoop\mapreduce\*;%HADOOP_HOME%\share\hadoop\common\lib\*" LogProcessor.java
 * 
 * 2. Create a Jar file:
 *    jar cf logprocessor.jar LogProcessor*.class
 * 
 * 3. Create input data:
 *    mkdir log_input
 *    echo [2023-10-01] [INFO] System started > log_input\syslog.txt
 *    echo [2023-10-01] [ERROR] Null pointer exception >> log_input\syslog.txt
 *    echo [2023-10-01] [INFO] User logged in >> log_input\syslog.txt
 *    echo [2023-10-01] [WARN] High memory usage >> log_input\syslog.txt
 * 
 * 4. Run the MapReduce job:
 *    hadoop jar logprocessor.jar LogProcessor log_input log_output
 * 
 * 5. View the results:
 *    cat log_output\part-r-00000
 */

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class LogProcessor {

  public static class LogMapper extends Mapper<Object, Text, Text, IntWritable> {
    private final static IntWritable one = new IntWritable(1);
    private Text logLevel = new Text();

    public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
      String line = value.toString();
      // Simple log parsing to count log levels
      if (line.contains("[INFO]")) {
        logLevel.set("INFO");
        context.write(logLevel, one);
      } else if (line.contains("[ERROR]")) {
        logLevel.set("ERROR");
        context.write(logLevel, one);
      } else if (line.contains("[WARN]")) {
        logLevel.set("WARN");
        context.write(logLevel, one);
      } else if (line.contains("[DEBUG]")) {
        logLevel.set("DEBUG");
        context.write(logLevel, one);
      }
    }
  }

  public static class LogReducer extends Reducer<Text, IntWritable, Text, IntWritable> {
    private IntWritable result = new IntWritable();

    public void reduce(Text key, Iterable<IntWritable> values, Context context)
        throws IOException, InterruptedException {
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
    Job job = Job.getInstance(conf, "log processor");
    job.setJarByClass(LogProcessor.class);
    job.setMapperClass(LogMapper.class);
    job.setCombinerClass(LogReducer.class);
    job.setReducerClass(LogReducer.class);
    job.setOutputKeyClass(Text.class);
    job.setOutputValueClass(IntWritable.class);
    FileInputFormat.addInputPath(job, new Path(args[0]));
    FileOutputFormat.setOutputPath(job, new Path(args[1]));
    System.exit(job.waitForCompletion(true) ? 0 : 1);
  }
}
