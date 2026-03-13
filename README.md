# aris-handson6

Spring Boot + Thymeleaf example project.

## Required Java Version
This project is configured to compile and run using **Java 23 (JDK 23)** via Gradle toolchains.

If you have a JDK 23+ installed, make sure `JAVA_HOME` points to it before building/running:

```powershell
setx JAVA_HOME "C:\Program Files\Java\jdk-23"
```

## Run
From the project root:

```powershell
./gradlew.bat bootRun
```

Then open:

- `http://localhost:8080/`
- `http://localhost:8080/about`

## Notes
- The project uses Spring Boot 3.3.4, which requires Java 17+ to run.
- If your system only has Java 8, the build will fail (you need a JDK 23+).
