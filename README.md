# vaxcer Maven template

Start a Kotlin web application with [vaxcer](https://vaxcer.org) and Maven. The sample serves JSON at `GET /hello`.

## Run the application

Install JDK 25 and set `JAVA_HOME` to its installation directory.
[Create a repository from this template](https://github.com/vaxcer/maven-template/generate), clone it, and open a terminal in the project root.

Start the server on macOS or Linux. The wrapper downloads Maven and the project dependencies on the first run.

```sh
./mvnw compile exec:java
```

On Windows, use PowerShell.

```powershell
.\mvnw.cmd compile exec:java
```

Open [http://localhost:8080/hello](http://localhost:8080/hello) in a browser. The server returns this response.

```json
{"message":"Hello, Vaxcer!"}
```

Press Ctrl+C in the terminal to stop the server.

## Customize the project

- Set the project `groupId` and `artifactId` in [`pom.xml`](pom.xml).
- Edit [`HelloController.kt`](src/main/kotlin/com/example/HelloController.kt) to change the route or response.
- Set `port` under `[vaxcer.server]` in [`application.toml`](src/main/resources/application.toml) to change the HTTP port.
