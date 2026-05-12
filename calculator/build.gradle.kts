plugins {
    id("java")
    id("application")
}

application {
    mainClass.set("com.example.calculator.CalculatorApp")
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.0")
}
