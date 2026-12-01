# CS1

9th grade CS coursework covering Karel the Robot, Java graphics, arrays, random-number simulations, and basic physics calculations.

## Repository Structure

- `Karel the Robot/` - JKarel projects
- `Graphics/` - Java 2D and Swing projects
- `Syntax Practice/` - Arrays, modulus, probability, and physics exercises
- `Libraries/` - JKarel resources and XChart

## Projects

### Karel the Robot

- **RobotKarel** - Foundational robot movement and beeper exercises using `Athlete`.
- **MountainClimber** - Navigates mountain-style maps and demonstrates inherited robot behavior.
- **ShuttleRun** - Runs a relay exercise with beepers and repeated shuttle trips.
- **Hurdles** - Uses polymorphism and specialized racers (`Racer`, `HighJumper`, and `BoxTopper`) to clear different obstacles.
- **OlympicTraining** - Lets the user select a track map and records laps, miles, and steps for track racers.

### Graphics

- **Graphics Intro** - Introduces `JFrame`, `JPanel`, shapes, colors, and text.
- **Rocket** - Draws multiple colorful rockets over a star field.
- **FallFestival** - Renders a fall scene with a sunset, road, trees, sign, and falling leaves.
- **Raytracer** - Implements a small software ray tracer with sphere intersections, lighting, shadows, and specular highlights.
- **Game** - An animation-shell project for building a Swing/`Timer`-based scene. It is currently a template and is not a completed game.

### Syntax Practice

- **Arrays** - Array printing, swapping, averages, minimum-index lookup, searching, and sorted-order checks.
- **ModulusPractice** - Converts days into years/months/weeks/days and demonstrates a multi-condition FizzBuzz variant.
- **RandomNumberGames** - Coin games, probability experiments, and XChart graphs.
- **PhysicsProject** - Calculates projectile motion, finds optimal launch angles, and plots the results with XChart.

### Libraries

- **JKarel Start Files** - Contains `fcpsKarel9-09.jar`, `edu_fcps_Utilities.dll`, and the `.map` files used by the JKarel projects.
- **xchart-4.0.4** - Contains the XChart plotting library JAR used by the random-number and physics projects.

## Running a Project

1. Open the repository in IntelliJ IDEA.
2. Open one project directory, such as `Graphics/Raytracer` or `Syntax Practice/PhysicsProject`, as an IntelliJ module.
3. Mark `src` as the sources root if IntelliJ does not detect it automatically.
4. Add the required JAR to the module classpath:
   - JKarel projects: `Libraries/JKarel Start Files/fcpsKarel9-09.jar`
   - XChart projects: `Libraries/xchart-4.0.4/xchart-4.0.4/xchart-4.0.4.jar`
5. Run the project's `main` class.

Several JKarel and graphics source files contain absolute file paths from the original development environment. These paths may need to be replaced with the corresponding repository-relative path before the project will open images or maps correctly.
