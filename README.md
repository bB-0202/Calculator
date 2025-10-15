# Calculations Done Right™

Ever wondered what 23 + 42 really equals?

Look no further! Just execute those two lines:
``` 
javac com/haegerconsulting/Calculator/Calculator.java
java src.main.java.haegerconsulting.Calculator.Calculator
```
and You will know the result very soon.

All of this made possible by the magic that are packages.

## NEW in This Version

### Comes With History

Stores the history in an H2 data base. To create the data base, initially uncomment the line `myDataBaseConnector.createTable();` in `Calculator.java`, and then comment it out again. In all subsequent runs, the history will be read out to You, including the maximum ever result. Who wins the calculation race? 

### Parameters FTW!

In case Your addition curiosity is boundless, You can also add virtually any integer values. Just supply two values in the call, like so:
```
java src.main.java.haegerconsulting.Calculator.Calculator 77 99
```
and the result of that addition will be supplied to You in no time!
