# §8 Cross-cutting concepts

## Error handling

Demos use standard Java exceptions for illustration (`ExceptionExercises`). No shared error-handling framework.

## Logging

Some polymorphism demos use simple console logging; no SLF4J/Logback dependency at repo level.

## Modules (JPMS)

Eclipse topic folders use `module-info.java` to declare module boundaries. Maven modules use classic classpath layout without JPMS in `junit-basics`.

## Testing

JUnit 5 only in Maven modules. Eclipse demos rely on manual run verification.

## Documentation in code

Comments explain non-obvious behavior (e.g. intentional `instanceof Serializable` inversion in `SerializableGuardDemo`).
