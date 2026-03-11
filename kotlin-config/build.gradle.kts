plugins {
    // 1. 코틀린 언어/컴파일러 버전 (2026년 기준 최신 안정 버전 예시)
    kotlin("jvm") version "2.1.0" 
    id("org.springframework.boot") version "3.2.x"
}

kotlin {
    // 2. 이 코틀린 코드를 어떤 자바 버전으로 컴파일할 것인가?
    jvmToolchain(21) // JDK 21 기반으로 동작하게 설정
}