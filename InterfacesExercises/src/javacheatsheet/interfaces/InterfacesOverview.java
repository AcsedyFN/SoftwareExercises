package javacheatsheet.interfaces;

/**
 * Notes on interfaces, initializer blocks, and anonymous classes.
 * Run {@link InterfacesRunnableDemo} for executable examples.
 */
public class InterfacesOverview {

    /*
     * @Override is optional for the compiler but recommended: it catches typos
     * when you think you are implementing an interface method.
     *
     * Anonymous classes (quick reference):
     *
     *   new SomeType() { ... }     — anonymous subclass, can override methods
     *   new SomeType() {{ ... }}   — anonymous subclass plus instance initializer
     *
     * Initializer blocks run before the constructor:
     *   static { ... }   — once per class
     *   { ... }          — once per instance
     *
     * Anonymous classes are useful for one-off adapters (listeners, small overrides)
     * without adding a named class to the codebase.
     */
}
