# The Java Cheatsheet

Runnable Java examples and short notes for core language features, the collections framework, concurrency, design patterns, and JUnit 5. Each demo is a small `main` (or test) you can run from your IDE.

**Requirements:** JDK 22 (matches the Maven modules). Eclipse projects import each module folder separately.

## Naming convention

| Element | Pattern | Example |
|---------|---------|---------|
| Package | `javacheatsheet.<topic>[.<subtopic>]` | `javacheatsheet.typecasting` |
| Runnable demo | `<Concept>Demo` | `WideningPrimitiveCastDemo` |
| Reference / notes | `<Concept>Reference` or `<Topic>Overview` | `ExecutorServicePoolsReference`, `TypeCastingOverview` |

## Modules

| Eclipse project | Topic | Start here |
|-----------------|-------|------------|
| `TypeCastingExercises` | Casts, boxing, `instanceof` | `TypeCastingOverview` → numbered `*Demo` classes |
| `InterfacesExercises` | Interfaces, diamond problem, serialization guard | `InterfacesOverview`, `InterfacesRunnableDemo` |
| `PolymorphismExercises` | Subtype, logging, strategy, overloading | `SubtypePolymorphismDemo`, `LoggerPolymorphismDemo` |
| `AbstractExercises` | Abstract classes, sealed types, modern syntax | `Animal`, `BankAccountCliDemo`, `DataProcessor` |
| `EnumerationExercises` | Enum styles and strategy-like enums | `EnumerationsOverview` |
| `GenericsExercises` | Generics and bounds | `GenericClassDemo` |
| `ExceptionExercises` | try/catch, nesting, try-with-resources | `BasicTryCatchDemo` |
| `UtilExercises` | `java.util` collections | `ArrayListDemo`, `HashSetDemo`, … |
| `DesignPatternExercises` | Singleton, observer, state, template, decorator | `HolderIdiom`, `WeatherStation`, `TextDecoratorDemo` |
| `thread_test` | Concurrency and lambdas | `AtomicCounterThreadsDemo`, `LambdaAndStreamsDemo` |
| `junit-basics` | JUnit 5 (Maven) | `mvn test` in project root |
| `unit_testing` | Minimal JUnit example (Maven) | `CalculatorTest` |

## Run

**Eclipse:** Import existing projects, open a `*Demo` class, Run As → Java Application.

**Maven (JUnit modules only):**

```bash
cd junit-basics && mvn test
cd unit_testing && mvn test
```

## Notes

- `StripedLocksDemo` references Guava (`com.google.common.util.concurrent.Striped`); add the dependency or treat it as a read-only reference.
- `SerializableGuardDemo` inverts `instanceof Serializable` on purpose to show guard-style checks; see the comment in that file.

## History

Evolved from a personal exercise collection (`SoftwareExercises`) into a publication-oriented cheatsheet layout.

## Architecture

Module layout, ADRs, and CI mapping: [`docs/architecture/README.md`](docs/architecture/README.md).
