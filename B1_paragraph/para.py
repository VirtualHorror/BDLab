import sys
from pyspark import SparkContext
sc=SparkContext()
r=sc.textFile(sys.argv[1])
print("Lines:",r.count())
print(r.flatMap(lambda l:l.split()).map(lambda w:(w,len(w))).collect())
