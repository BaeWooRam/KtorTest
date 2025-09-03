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
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.request
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.URLProtocol
import io.ktor.http.appendPathSegments
import io.ktor.http.path
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RequestUrlActivity : ComponentActivity() {
    private val client = HttpClient(OkHttp) {
        install(Logging) {
            logger = Logger.DEFAULT
            level = LogLevel.HEADERS
            filter { request ->
                request.url.host.contains("ktor.io")
            }
            sanitizeHeader { header -> header == HttpHeaders.Authorization }
        }
    }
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
                        //HttpClient Get 테스트
                        Button(onClick = {
                            scope.launch {
                                //Get 방법1
                                client.request("https://ktor.io/") {
                                    method = HttpMethod.Get
                                    /*method = HttpMethod.Put
                                    method = HttpMethod.Post
                                    method = HttpMethod.Delete
                                    method = HttpMethod.Patch*/
                                }

                                //Get 방법2
                                client.get("https://ktor.io/")

                                //Get 방법3
                                client.get {
                                    url {
                                        protocol = URLProtocol.HTTPS
                                        host = "ktor.io"
                                    }
                                }
                            }
                        }) {
                            Text("HttpClient Get 실행")
                        }

                        //HttpClient Request 테스트
                        Button(onClick = {
                            scope.launch {
                                //Post 방법1
                                client.request("https://ktor.io/") {
                                    method = HttpMethod.Post
                                }

                                //Post 방법2
                                client.post("https://ktor.io/")
                            }
                        }) {
                            Text("HttpClient Post 실행")
                        }

                        //HttpClient Path 테스트
                        Button(onClick = {
                            scope.launch {
                                //경로로 통한 탐색 방법1
                                client.get {
                                    url {
                                        protocol = URLProtocol.HTTPS
                                        host = "ktor.io"
                                        path("docs/welcome.html")
                                    }
                                }

                                //경로로 통한 탐색 방법2(세그먼트)
                                client.get("https://ktor.io") {
                                    url {
                                        appendPathSegments("docs", "welcome.html")
                                    }
                                }
                            }
                        }) {
                            Text("HttpClient 경로로 통한 탐색 실행")
                        }

                        //HttpClient 쿼리 매개 변수 테스트
                        Button(onClick = {
                            scope.launch {
                                client.get("https://ktor.io") {
                                    url {
                                        parameters.append("token", "abc123")
                                    }
                                }
                            }
                        }) {
                            Text("HttpClient 쿼리 매개 변수 실행")
                        }

                        //HttpClient URL Fragment - Hash Mark 테스트
                        Button(onClick = {
                            scope.launch {
                                client.get("https://ktor.io") {
                                    url {
                                        fragment = "some_anchor"
                                    }
                                }
                            }
                        }) {
                            Text("HttpClient URL Fragment - Hash Mark 실행")
                        }
                    }
                }
            }
        }
    }

}

