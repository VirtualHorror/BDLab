import java.io.*;
import org.apache.hadoop.fs.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.*;
import org.apache.hadoop.mapreduce.lib.output.*;

public class Titanic {
  public static class M extends Mapper<LongWritable,Text,Text,DoubleWritable> {
    public void map(LongWritable k,Text v,Context c) throws IOException,InterruptedException {
      String[] f=v.toString().split(",");
      if(f[1].equals("0")) c.write(new Text("Died "+f[4]+" Average Age"),new DoubleWritable(Double.parseDouble(f[5])));
      if(f[1].equals("1")) c.write(new Text("Survived Class "+f[2]),new DoubleWritable(1));
    }
  }
  public static class R extends Reducer<Text,DoubleWritable,Text,DoubleWritable> {
    public void reduce(Text k,Iterable<DoubleWritable> v,Context c) throws IOException,InterruptedException {
      double s=0;
      int n=0;
      for(DoubleWritable x:v){s+=x.get();n++;}
      c.write(k,new DoubleWritable(k.toString().startsWith("Died")?s/n:s));
    }
  }
  public static void main(String[] a) throws Exception {
    Job j=Job.getInstance();
    j.setJarByClass(Titanic.class);
    j.setMapperClass(M.class);
    j.setReducerClass(R.class);
    j.setOutputKeyClass(Text.class);
    j.setOutputValueClass(DoubleWritable.class);
    FileInputFormat.addInputPath(j,new Path(a[0]));
    FileOutputFormat.setOutputPath(j,new Path(a[1]));
    j.waitForCompletion(true);
  }
}
