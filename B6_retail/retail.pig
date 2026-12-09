r = LOAD 'retail.csv' USING PigStorage(',') AS (InvoiceNo, StockCode, Description, Quantity, InvoiceDate, UnitPrice, CustomerID, Country);

uk = FILTER r BY Country == 'United Kingdom';
c1 = FOREACH uk GENERATE CustomerID;
u1 = DISTINCT c1;
g1 = GROUP u1 ALL;
n1 = FOREACH g1 GENERATE COUNT(u1);
DUMP n1;

y = FILTER r BY InvoiceDate == '2009';
c2 = FOREACH y GENERATE InvoiceNo;
u2 = DISTINCT c2;
g2 = GROUP u2 ALL;
n2 = FOREACH g2 GENERATE COUNT(u2);
DUMP n2;
