package com.northstar.gta6trailer

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private lateinit var videoView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        )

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
                <html><head>
                <meta name="viewport" content="width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no">
                <style>
                html,body{margin:0;padding:0;width:100%;height:100%;background:#000;overflow:hidden}
                iframe{position:fixed;inset:0;width:100vw;height:100vh;border:0}
                </style></head><body>
                <iframe src="https://www.youtube-nocookie.com/embed/VQRLujxTm3c?autoplay=1&playsinline=1&rel=0&controls=1"
                title="GTA VI Trailer 2" allow="autoplay; encrypted-media; picture-in-picture" allowfullscreen></iframe>
                </body></html>
                """.trimIndent(),
                "text/html","UTF-8",null
            )
        } else videoView.restoreState(savedInstanceState)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        videoView.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    override fun onDestroy() {
        videoView.destroy()
        super.onDestroy()
    }
}
