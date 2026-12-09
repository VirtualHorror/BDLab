d = LOAD 'crop.csv' USING PigStorage(',') AS (State_Name, District_Name, Crop_Year:int, Season, Crop, Area:double, Production:double);

g1 = GROUP d BY Crop;
r1 = FOREACH g1 GENERATE group, SUM(d.Production);
DUMP r1;

g2 = GROUP d BY (Crop, Crop_Year);
r2 = FOREACH g2 GENERATE group, AVG(d.Production);
DUMP r2;

k = FILTER d BY State_Name == 'Karnataka';
k2 = FOREACH k GENERATE Crop;
r3 = DISTINCT k2;
DUMP r3;

y = FILTER d BY Crop_Year == 2010;
g4 = GROUP y BY Crop;
r4 = FOREACH g4 GENERATE group, SUM(y.Area);
DUMP r4;
