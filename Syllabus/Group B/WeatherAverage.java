/*
 * How to Compile and Run (Windows Standalone):
 * 
 * 1. Compile the Java file:
 *    javac -cp "%HADOOP_HOME%\share\hadoop\common\*;%HADOOP_HOME%\share\hadoop\mapreduce\*;%HADOOP_HOME%\share\hadoop\common\lib\*" WeatherAverage.java
 * 
 * 2. Create a Jar file:
 *    jar cf weather.jar WeatherAverage*.class
 * 
 * 3. Create input data (Format: Date,Temperature,DewPoint,WindSpeed):
 *    mkdir weather_input
 *    echo Date,Temp,DewPoint,WindSpeed > weather_input\sample_weather.txt
 *    echo 2023-01-01,25.5,15.2,10.5 >> weather_input\sample_weather.txt
 *    echo 2023-01-02,27.0,16.0,12.0 >> weather_input\sample_weather.txt
 *    echo 2023-01-03,24.5,14.5,9.5 >> weather_input\sample_weather.txt
 * 
 * 4. Run the MapReduce job:
 *    hadoop jar weather.jar WeatherAverage weather_input weather_output
 * 
 * 5. View the results:
 *    cat weather_output\part-r-00000
 */

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class WeatherAverage {

  public static class WeatherMapper extends Mapper<Object, Text, Text, DoubleWritable> {
    private Text metricName = new Text();
    private DoubleWritable metricValue = new DoubleWritable();

    public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
      String line = value.toString();
      // Skip the CSV header line
      if (line.startsWith("Date")) {
        return;
      }
      
      String[] parts = line.split(",");
      if (parts.length >= 4) {
        try {
          double temp = Double.parseDouble(parts[1]);
          double dew = Double.parseDouble(parts[2]);
          double wind = Double.parseDouble(parts[3]);

          // Emit Temperature
          metricName.set("Average Temperature");
          metricValue.set(temp);
          context.write(metricName, metricValue);

          // Emit DewPoint
          metricName.set("Average DewPoint");
          metricValue.set(dew);
          context.write(metricName, metricValue);

          // Emit WindSpeed
          metricName.set("Average WindSpeed");
          metricValue.set(wind);
          context.write(metricName, metricValue);
        } catch (NumberFormatException e) {
          // Ignore lines that cannot be parsed
        }
      }
    }
  }

  public static class AverageReducer extends Reducer<Text, DoubleWritable, Text, DoubleWritable> {
    private DoubleWritable result = new DoubleWritable();

    public void reduce(Text key, Iterable<DoubleWritable> values, Context context) throws IOException, InterruptedException {
      double sum = 0;
      int count = 0;
      
      for (DoubleWritable val : values) {
        sum += val.get();
        count++;
      }
      
      if (count > 0) {
        result.set(sum / count); // Calculate average
        context.write(key, result);
      }
    }
  }

  public static void main(String[] args) throws Exception {
    Configuration conf = new Configuration();
    Job job = Job.getInstance(conf, "weather average calculation");
    job.setJarByClass(WeatherAverage.class);
    
    job.setMapperClass(WeatherMapper.class);
    // Note: We cannot use the Reducer as a Combiner here because computing the average of averages 
    // does not yield the true mathematical average without keeping track of the count.
    job.setReducerClass(AverageReducer.class);
    
    job.setOutputKeyClass(Text.class);
    job.setOutputValueClass(DoubleWritable.class);
    
    FileInputFormat.addInputPath(job, new Path(args[0]));
    FileOutputFormat.setOutputPath(job, new Path(args[1]));
    
    System.exit(job.waitForCompletion(true) ? 0 : 1);
  }
}
