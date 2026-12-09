import sys
from pyspark import SparkContext
y=sys.argv[2]
sc=SparkContext()
d=sc.textFile(sys.argv[1]).filter(lambda x:x[15:19]==y).map(lambda x:(x[4:10],int(x[87:92])))
print("Max:",d.max(lambda x:x[1]))
print("Min:",d.min(lambda x:x[1]))
