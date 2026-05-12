plugins {
    id("java")
    id("application")
}

application {
    mainClass.set("com.example.helloworld.HelloWorld")
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
}
