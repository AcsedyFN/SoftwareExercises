# §5 Building block view

## Top level

```
java-cheatsheet/
├── <Topic>Exercises/   # Eclipse JPMS modules (demos)
├── thread_test/          # Concurrency + lambdas (Eclipse)
├── junit-basics/         # Maven + JUnit 5
├── unit_testing/         # Maven + minimal JUnit example
├── scripts/              # Hub CI helpers
└── .github/workflows/    # PR CI
```

## Topic modules (Eclipse, IDE-run)

| Module | Package root | Topic |
|--------|--------------|-------|
| `TypeCastingExercises` | `javacheatsheet.typecasting` | Casts, boxing, `instanceof` |
| `InterfacesExercises` | `javacheatsheet.interfaces` | Interfaces, diamond problem |
| `PolymorphismExercises` | `javacheatsheet.polymorphism` | Subtype, strategy, overloading |
| `AbstractExercises` | `javacheatsheet.abstractclasses` | Abstract classes, sealed types |
| `EnumerationExercises` | `javacheatsheet.enumerations` | Enum patterns |
| `GenericsExercises` | `javacheatsheet.generics` | Generics and bounds |
| `ExceptionExercises` | `javacheatsheet.exceptions` | try/catch, TWR |
| `UtilExercises` | `javacheatsheet.collections` | `java.util` collections |
| `DesignPatternExercises` | `javacheatsheet.designpatterns` | Classic patterns |
| `thread_test` | `javacheatsheet.concurrency` | Concurrency, streams |

Each module typically contains:

- `src/module-info.java` (JPMS)
- `src/javacheatsheet/.../*Demo.java` — runnable `main`
- Optional `*Reference` / `*Overview` classes

## CI modules (Maven)

| Module | Artifact | Role |
|--------|----------|------|
| `junit-basics` | `junit-guide` | JUnit 5 basics with production + test sources |
| `unit_testing` | (module POM) | Minimal `CalculatorTest` example |

See [`diagrams/components.puml`](../diagrams/components.puml).
