package com.northstar.gta6trailer

import android.app.Activity
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private lateinit var videoView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        videoView = WebView(this)
        videoView.settings.javaScriptEnabled = true
        videoView.settings.domStorageEnabled = true
        videoView.settings.mediaPlaybackRequiresUserGesture = false
        videoView.webViewClient = WebViewClient()
        videoView.webChromeClient = WebChromeClient()
        setContentView(videoView)

        if (savedInstanceState == null) {
            videoView.loadDataWithBaseURL(
                "https://www.youtube-nocookie.com",
                """
                <!doctype html>
                <html>
                <head>
                  <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1">
                  <style>
                    html, body { margin:0; width:100%; height:100%; background:#000; overflow:hidden; }
                    .frame { position:absolute; inset:0; display:flex; align-items:center; justify-content:center; }
                    iframe { width:100%; height:100%; border:0; }
                  </style>
                </head>
                <body>
                  <div class="frame">
                    <iframe
                      src="https://www.youtube-nocookie.com/embed/VQRLujxTm3c?autoplay=1&playsinline=1&rel=0"
                      title="Grand Theft Auto VI Trailer 2"
                      allow="accelerometer; autoplay; encrypted-media; gyroscope; picture-in-picture; web-share"
                      allowfullscreen>
                    </iframe>
                  </div>
                </body>
                </html>
                """.trimIndent(),
                "text/html",
                "UTF-8",
                null
            )
        } else {
            videoView.restoreState(savedInstanceState)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        videoView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    override fun onBackPressed() {
        if (videoView.canGoBack()) {
            videoView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        videoView.destroy()
        super.onDestroy()
    }
}
