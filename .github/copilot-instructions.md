Project: madlibs — AI coding agent instructions

Summary
- Single-file Java console program: primary source is `Madlibs.java`.
- No build system or tests detected; app compiles with `javac` and runs with `java`.

What to know up front
- Codebase is minimal and interactive: `Madlibs.java` reads from `System.in` via `Scanner`.
- Filename and public class must match (`Madlibs.java` -> `public class Madlibs`).
- There are no external dependencies, frameworks, or config files.

Common tasks & commands
- Compile: `javac Madlibs.java`
- Run: `java Madlibs`
- Quick edit checklist when modifying `Madlibs.java`:
  - Ensure `import java.util.Scanner;` is present when using `Scanner`.
  - Keep the `public class Madlibs` name in sync with the filename.
  - Close resources (e.g., `input.close();`) before exiting main.

Project-specific patterns and examples
- Interactive console I/O: prefer `Scanner` with `nextLine()` for prompts and parsing.
  Example fix (common change): add the missing import and close the scanner:

  ```java
  import java.util.Scanner;

  public class Madlibs {
      public static void main(String[] args) {
          Scanner input = new Scanner(System.in);
          // ... prompts ...
          input.close();
      }
  }
  ```

- Minimal single-class layout: keep logic straightforward — split into helper methods only if adding clarity. If you create new classes, add matching filenames and avoid package declarations unless necessary.

Conventions for edits and PRs
- Small, focused commits are preferred (one change per PR). Example commit message: "Fix Scanner import and complete prompts in Madlibs.java".
- Run `javac` locally after edits to verify compilation before opening a PR.
- If you add a build system (Maven/Gradle) or tests, document it in `README.md` and update these instructions.

What to avoid
- Don't introduce frameworks or heavy toolchains for this tiny repo — keep changes proportional to the project.

If something's unclear
- Look at `Madlibs.java` first — it demonstrates the I/O pattern to follow.
- Ask for clarification if you plan to add packages or external dependencies.

Feedback
- If any of the guidance is inaccurate or you add more files, tell me which files changed so I can update these instructions.
