# Java Exercise Repository Instructions

## Repository overview

- This is an Eclipse Java project containing independent classroom exercises.
- Source files are under `src/`; compiled `.class` files are under `bin/`.
- The Eclipse project is configured for Java SE 21.
- There is no Maven or Gradle build, test framework, or package manager configuration.
- `bin/` is generated output and is ignored by Git.

## Working in the repository

- Keep each exercise isolated in its existing `src/<exercise-folder>/` directory.
- Match the folder name as the Java package name, for example `a15_03_arrayStatistics`.
- Add new public classes to the same package and exercise folder unless the request explicitly creates a new exercise.
- Preserve the existing exercise API when fixing or extending code. Do not rename public methods, fields, class names, or console prompts without a clear requirement.
- Prefer small, self-contained changes. Do not refactor an entire exercise, modernize unrelated code, or change another exercise's behavior.
- Use the `src/` source tree as the source of truth. Do not edit or commit files in `bin/`.
- Keep console exercise output and program flow easy to verify; the repository uses `Scanner`, `System.out.println`, and `main(String args[])` patterns extensively.

## Code conventions

- Follow the style of the closest existing exercise; formatting is not fully consistent across older files.
- For utility classes, retain public static methods where the exercise already exposes them.
- Avoid introducing external dependencies. Use the Java standard library and Swing/AWT already used by GUI exercises.
- Validate input and division-by-zero cases when the requested behavior involves numeric or interactive input, while preserving the exercise's intended output format.
- Use descriptive local variables and methods, but do not replace established exercise names or tests' expected names.
- Be careful with floating-point comparisons. Use tolerance when an exact `double` comparison would be inappropriate, unless the exercise specifically defines exact matching.
- In Swing exercises:
  - Keep Swing GUI creation and updates on the Event Dispatch Thread.
  - Preserve existing `JFrame` setup and exercise-specific utility method calls.
  - Do not move calculation logic into a GUI class when a dedicated utility class already exists.
- Close `Scanner` instances and resources when they are no longer needed, unless an existing exercise has a deliberate shared/static scanner pattern.

## Building and running

- Use the Eclipse project/JDK 21 configuration before adding build instructions or dependencies.
- Compile a specific exercise from the repository root:
  - `javac -d bin src/<exercise-folder>/*.java`
- Run a console or utility main class:
  - `java -cp bin <package-name>.<MainClass>`
- Run a Swing entry point with the package and class that contains `main`, for example:
  - `java -cp bin a14_21_aeroplane.AeroplaneSwing`
- Compile and run only the affected exercise first. There is no repository-wide test command.
- If a GUI is exercised, perform a launch check; if the environment cannot display it, report that limitation and verify compilation separately.
- The exercise commonly shown in the repository can contain a broken or intentionally incomplete implementation; verify the exact request before deciding whether surrounding code is also in scope.

## Validation

- After code changes, compile every modified source file or all Java files in the modified exercise folder.
- Run the relevant `main` class and test normal input plus at least the obvious edge cases for the behavior changed.
- For utility methods, add or run a small temporary harness outside `src` if no test framework exists; do not leave temporary test files in the repository.
- Report compilation/runtime limitations explicitly instead of claiming tests passed.
