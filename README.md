# Unit of Work in Kotlin

**Pattern type:** Enterprise application architecture (persistence).

Stage account balances, validate them together, and commit through a single in-memory map replacement. This example assumes a single thread.

## Design tradeoff

The batch is visible as a whole. Copying the store on commit is simple but expensive for large stores.

## Big O complexity

Staging a balance costs O(1) expected amortized time. Committing k changes to n balances takes O(n + k) expected time and O(n + k) working space.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc UnitOfWorkExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar UnitOfWorkExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
100
```
