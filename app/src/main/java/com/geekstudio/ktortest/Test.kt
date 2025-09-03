package com.geekstudio.ktortest

import android.util.Log

@DslMarker
@Target(
    AnnotationTarget.CLASS,
    AnnotationTarget.TYPEALIAS,
    AnnotationTarget.TYPE,
    AnnotationTarget.FUNCTION
)
annotation class TestDsl

@TestDsl
typealias TestDslAlias = Test

@TestDsl
class Test {
    fun executeTest() {
        Log.d("Test", "executeTest")
    }
}

@TestDsl
fun test(): Test = Test()