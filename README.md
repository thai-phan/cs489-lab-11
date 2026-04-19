# Lab 11 - Array Components

This project includes two Java console components:

- `ArrayFlattener` with `flattenArray(int[][])`
- `ArrayReversor` with `reverseArray(int[][])`

`ArrayReversor` depends on `ArrayFlattenerService` to flatten a 2-D array before reversing it.

## Key files

- `src/main/java/ArrayFlattenerService.java`
- `src/main/java/ArrayFlattenerServiceImpl.java`
- `src/main/java/ArrayReversor.java`
- `src/main/java/ArrayReversorApp.java`
- `src/test/java/ArrayReversorTest.java`
- `src/test/java/ArrayReversorTestSuite.java`

## Run tests

```bash
./gradlew test
```

## Run the ArrayReversor console app

```bash
./gradlew build
java -cp build/classes/java/main ArrayReversorApp
```

