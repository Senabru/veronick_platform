package com.veronick.app.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.media.MediaMetadataRetriever
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

object MediaAssets {

    const val IMAGE_COUNT = 10
    const val VIDEO_COUNT = 5

    fun imageAssetNames(): List<String> = TODO("withheld")
    fun videoAssetNames(): List<String> = TODO("withheld")

    fun loadImageOrPlaceholder(context: Context, assetPath: String, sizePx: Int): Bitmap { /* withheld */ }

    fun loadVideoThumbnailOrPlaceholder(context: Context, assetPath: String, sizePx: Int): Bitmap { /* withheld */ }

    fun assetExists(context: Context, assetPath: String): Boolean = TODO("withheld")

    fun cacheVideoAndGetUri(context: Context, assetPath: String): Uri? { /* withheld */ }

    private fun labelFor(assetPath: String): String = TODO("withheld")

    private fun scaleSquare(bitmap: Bitmap, sizePx: Int): Bitmap { /* withheld */ }

    private fun placeholder(sizePx: Int, label: String, isVideo: Boolean = false): Bitmap { /* withheld */ }
}
