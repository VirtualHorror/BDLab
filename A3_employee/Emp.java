import java.io.*;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.*;
import org.apache.hadoop.mapreduce.lib.output.*;

public class Emp {
  public static class M extends Mapper<LongWritable,Text,Text,DoubleWritable> {
    public void map(LongWritable k,Text v,Context c) throws IOException,InterruptedException {
      String[] f=v.toString().split("\t");
      if(f.length>8) c.write(new Text(f[3]),new DoubleWritable(Double.parseDouble(f[8])));
    }
  }
  public static class R extends Reducer<Text,DoubleWritable,Text,DoubleWritable> {
    public void reduce(Text k,Iterable<DoubleWritable> v,Context c) throws IOException,InterruptedException {
      double s=0;
      int n=0;
      for(DoubleWritable x:v){s+=x.get();n++;}
      c.write(new Text(k+" Count="+n+" AvgSalary"),new DoubleWritable(s/n));
    }
  }
  public static void main(String[] a) throws Exception {
    Job j=Job.getInstance();
    j.setJarByClass(Emp.class);
    j.setMapperClass(M.class);
    j.setReducerClass(R.class);
    j.setOutputKeyClass(Text.class);
    j.setOutputValueClass(DoubleWritable.class);
    FileInputFormat.addInputPath(j,new Path(a[0]));
    FileOutputFormat.setOutputPath(j,new Path(a[1]));
    j.waitForCompletion(true);
  }
}
