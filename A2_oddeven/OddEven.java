import java.io.*;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.*;
import org.apache.hadoop.mapreduce.lib.output.*;

public class OddEven {
  public static class M extends Mapper<LongWritable,Text,Text,IntWritable> {
    public void map(LongWritable k,Text v,Context c) throws IOException,InterruptedException {
      for(String w:v.toString().split("\\s+"))
        if(!w.isEmpty()){
          int n=Integer.parseInt(w);
          c.write(new Text("Sum"),new IntWritable(n));
          c.write(new Text(n%2==0?"Even Count":"Odd Count"),new IntWritable(1));
        }
    }
  }
  public static class R extends Reducer<Text,IntWritable,Text,IntWritable> {
    public void reduce(Text k,Iterable<IntWritable> v,Context c) throws IOException,InterruptedException {
      int s=0;
      for(IntWritable x:v) s+=x.get();
      c.write(k,new IntWritable(s));
    }
  }
  public static void main(String[] a) throws Exception {
    Job j=Job.getInstance();
    j.setJarByClass(OddEven.class);
    j.setMapperClass(M.class);
    j.setReducerClass(R.class);
    j.setOutputKeyClass(Text.class);
    j.setOutputValueClass(IntWritable.class);
    FileInputFormat.addInputPath(j,new Path(a[0]));
    FileOutputFormat.setOutputPath(j,new Path(a[1]));
    j.waitForCompletion(true);
  }
}
