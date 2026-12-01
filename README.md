
 # CS1
-9th grade CS
-## Projects:
-
-- Robot Karel
  - basic karel environment
  
-- Mountain Climber
  - climb mountains
-- Shuttle Run
  - run a relay race
-- Hurdles
-  - Use polymorphism to make robots jump hurdles
-- Olympic training
-  - Run laps around a track
-- Graphics intro
-  - Make a basic picture
+
+A collection of ninth-grade Java coursework covering Karel the Robot, Java graphics, arrays, random-number simulations, and basic physics calculations. Most projects are independent IntelliJ IDEA modules.
+
+## Repository structure
+
+```text
+.
+├── Karel the Robot/       # JKarel projects
+├── Graphics/              # Java 2D and Swing projects
+├── Syntax Practice/       # Arrays, modulus, probability, and physics exercises
+├── Libraries/             # JKarel resources and XChart
+└── README.md
+```
+
+## Projects
+
+### Karel the Robot
+
+The `Karel the Robot` directory contains separate IntelliJ projects that use the JKarel robot API and map files:
+
+- **RobotKarel** - foundational robot movement and beeper exercises using `Athlete`.
+- **MountainClimber** - navigates mountain-style maps and demonstrates inherited robot behavior.
+- **ShuttleRun** - runs a relay exercise with beepers and repeated shuttle trips.
+- **Hurdles** - uses polymorphism and specialized racers (`Racer`, `HighJumper`, and `BoxTopper`) to clear different obstacles.
+- **OlympicTraining** - lets the user select a track map and records laps, miles, and steps for track racers.
+
+### Graphics
+
+The `Graphics` directory contains standalone Java 2D/Swing projects:
+
+- **Graphics Intro** - introduces `JFrame`, `JPanel`, shapes, colors, and text.
+- **Rocket** - draws multiple colorful rockets over a star field.
+- **FallFestival** - renders a fall scene with a sunset, road, trees, sign, and falling leaves.
+- **Raytracer** - implements a small software ray tracer with sphere intersections, lighting, shadows, and specular highlights.
+- **Game** - an animation-shell project for building a Swing/`Timer`-based scene. It is currently a template and is not a completed game.
+
+### Syntax Practice
+
+- **Arrays** - array printing, swapping, averages, minimum-index lookup, searching, and sorted-order checks.
+- **ModulusPractice** - converts days into years/months/weeks/days and demonstrates a multi-condition FizzBuzz variant.
+- **RandomNumberGames** - coin games, probability experiments, and XChart graphs.
+- **PhysicsProject** - calculates projectile motion, finds optimal launch angles, and plots the results with XChart.
+
+### Libraries
+
+- **JKarel Start Files** - contains `fcpsKarel9-09.jar`, `edu_fcps_Utilities.dll`, and the `.map` files used by the JKarel projects.
+- **xchart-4.0.4** - contains the XChart plotting library JAR used by the random-number and physics projects.
+
+## Running a project
+
+1. Open the repository in IntelliJ IDEA.
+2. Open one project directory, such as `Graphics/Raytracer` or `Syntax Practice/PhysicsProject`, as an IntelliJ module.
+3. Mark `src` as the sources root if IntelliJ does not detect it automatically.
+4. Add the required JAR to the module classpath:
+   - JKarel projects: `Libraries/JKarel Start Files/JKarel Start Files/fcpsKarel9-09.jar`
+   - XChart projects: `Libraries/xchart-4.0.4/xchart-4.0.4/xchart-4.0.4.jar`
+5. Run the project's `main` class.
+
+Several JKarel and graphics source files contain absolute file paths from the original development environment. These paths may need to be replaced with the corresponding repository-relative path before the project will open images or maps correctly.