package com.example.mobileexam

// =====================================================
// IMPORTS
// =====================================================
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

// =====================================================
// 1️⃣ GENERIC HTTP RESULT (FOR ALL RESPONSES)
// =====================================================
/*
This class represents ANY HTTP response:
- code        → HTTP status (200, 404, etc.)
- contentType → MIME type (text/plain, application/json, image/png…)
- bytes       → RAW response data
*/
data class HttpResult(
    val code: Int,
    val contentType: String?,
    val bytes: ByteArray
)

// =====================================================
// 2️⃣ GENERIC GET REQUEST
// =====================================================
suspend fun httpGet(url: String): HttpResult {
    return withContext(Dispatchers.IO) {
        val connection = URL(url).openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            val code = connection.responseCode
            val stream =
                if (code in 200..299) connection.inputStream
                else connection.errorStream

            HttpResult(
                code = code,
                contentType = connection.contentType,
                bytes = stream.readBytes()
            )
        } finally {
            connection.disconnect()
        }
    }
}

// =====================================================
// 3️⃣ GENERIC POST REQUEST
// =====================================================
/*
POSTS ANY DATA:
- JSON
- form data
- text
- binary (image, file, etc.)
*/
suspend fun httpPost(
    url: String,
    body: ByteArray,
    contentType: String,
    headers: Map<String, String> = emptyMap()
): HttpResult {
    return withContext(Dispatchers.IO) {
        val connection = URL(url).openConnection() as HttpURLConnection
        try {
            connection.requestMethod = "POST"
            connection.doOutput = true
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            connection.setRequestProperty("Content-Type", contentType)
            headers.forEach { (k, v) ->
                connection.setRequestProperty(k, v)
            }

            connection.outputStream.use { it.write(body) }

            val code = connection.responseCode
            val stream =
                if (code in 200..299) connection.inputStream
                else connection.errorStream

            HttpResult(
                code = code,
                contentType = connection.contentType,
                bytes = stream.readBytes()
            )
        } finally {
            connection.disconnect()
        }
    }
}

// =====================================================
// 4️⃣ RESPONSE DECODERS (HOW TO INTERPRET BY TYPE)
// =====================================================

// TEXT (text/plain, text/html, etc.)
fun HttpResult.asText(): String =
    bytes.toString(Charsets.UTF_8)

// JSON (application/json)
fun HttpResult.asJson(): JSONObject =
    JSONObject(asText())

// IMAGE (image/png, image/jpeg)
fun HttpResult.asBitmap(): Bitmap =
    BitmapFactory.decodeByteArray(bytes, 0, bytes.size)

// =====================================================
// 5️⃣ COMPOSE DEMO — HOW TO USE EVERYTHING
// =====================================================
@Composable
fun HttpDemoScreen() {

    var textResult by remember { mutableStateOf("No text fetched") }
    var jsonResult by remember { mutableStateOf("No JSON fetched") }
    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var postStatus by remember { mutableStateOf("No POST yet") }
    val scope = rememberCoroutineScope()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        // -------------------------------
        // A) FETCH TEXT
        // -------------------------------
        Button(onClick = {
            scope.launch {
                val result = httpGet("https://example.com")
                textResult =
                    if (result.code == 200) result.asText()
                    else "Error ${result.code}"
            }
        }) {
            Text("Fetch TEXT")
        }
        Text(textResult)

        // -------------------------------
        // B) FETCH JSON
        // -------------------------------
        Button(onClick = {
            scope.launch {
                val result = httpGet("https://api.example.com/data")
                jsonResult =
                    if (result.code == 200) result.asJson().toString(2)
                    else "Error ${result.code}"
            }
        }) {
            Text("Fetch JSON")
        }
        Text(jsonResult)

        // -------------------------------
        // C) FETCH IMAGE
        // -------------------------------
        Button(onClick = {
            scope.launch {
                val result = httpGet("https://example.com/image.png")
                if (result.code == 200) {
                    bitmap = result.asBitmap()
                }
            }
        }) {
            Text("Fetch IMAGE")
        }

        bitmap?.let {
            Image(
                bitmap = it.asImageBitmap(),
                contentDescription = "Fetched image",
                modifier = Modifier.size(200.dp)
            )
        }

        // -------------------------------
        // D) POST JSON
        // -------------------------------
        Button(onClick = {
            scope.launch {
                val json = JSONObject().apply {
                    put("email", "test@example.com")
                    put("difficulty", 3)
                }

                val result = httpPost(
                    url = "https://example.com/api",
                    body = json.toString().toByteArray(),
                    contentType = "application/json"
                )

                postStatus =
                    if (result.code == 200) "POST SUCCESS"
                    else "POST ERROR ${result.code}: ${result.asText()}"
            }
        }) {
            Text("POST JSON")
        }
        Text(postStatus)
    }
}
