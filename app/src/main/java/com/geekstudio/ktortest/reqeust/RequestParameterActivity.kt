package com.geekstudio.ktortest.reqeust

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.geekstudio.ktortest.ui.theme.KtorTestTheme
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.cookie
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.util.date.GMTDate
import io.ktor.util.date.Month
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RequestParameterActivity : ComponentActivity() {
    private val client = HttpClient(CIO)
    private val scope = CoroutineScope(Dispatchers.IO)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KtorTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        //HttpClient Get Header 추가 테스트
                        Button(onClick = {
                            scope.launch {
                                client.get("https://ktor.io") {
                                    headers {
                                        append(HttpHeaders.Accept, "text/html")
                                        append(HttpHeaders.Authorization, "abc123")
                                        append(HttpHeaders.UserAgent, "ktor client")
                                    }
                                }
                            }
                        }) {
                            Text("HttpClient Get 실행")
                        }

                        //HttpClient Get Body 추가 테스트
                        Button(onClick = {
                            scope.launch {
                                client.post("http://localhost:8080/post") {
                                    setBody("Body content")
                                }

                                client.post("http://localhost:8080/customer") {
                                    contentType(ContentType.Application.Json)
                                    setBody(Person( "Jet Brains", 3))
                                }
                            }
                        }) {
                            Text("HttpClient Get 실행")
                        }

                        //HttpClient Cookie 테스트
                        Button(onClick = {
                            scope.launch {
                                client.get("https://ktor.io") {
                                    cookie(
                                        name = "user_name", value = "jetbrains", expires = GMTDate(
                                            seconds = 0,
                                            minutes = 0,
                                            hours = 10,
                                            dayOfMonth = 1,
                                            month = Month.APRIL,
                                            year = 2023
                                        )
                                    )
                                }
                            }
                        }) {
                            Text("HttpClient Post 실행")
                        }
                    }
                }
            }
        }
    }

    private data class Person(
        val name: String,
        val age: Int
    )
}

