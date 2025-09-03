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
import io.ktor.client.plugins.resources.Resources
import io.ktor.client.request.get
import io.ktor.client.request.request
import io.ktor.http.HttpMethod
import io.ktor.http.URLProtocol
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RequestTypeSafeActivity : ComponentActivity() {
    private val client = HttpClient(OkHttp) {
        install(Resources)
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
                    }
                }
            }
        }
    }

}

