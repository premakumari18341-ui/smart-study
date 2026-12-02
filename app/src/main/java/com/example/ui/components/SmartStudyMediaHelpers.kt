package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import com.example.data.model.AvatarPreset
import com.example.ui.theme.RoyalBlueDeep
import com.example.ui.theme.WarmYellow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

suspend fun copyPickedImageToInternalStorage(context: Context, uri: Uri): String? =
    withContext(Dispatchers.IO) {
        try {
            val mediaDir = File(context.filesDir, "picked_media").apply { mkdirs() }
            val outFile = File(mediaDir, "img_${UUID.randomUUID().toString().take(8)}.jpg")
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(outFile).use { output ->
                    input.copyTo(output)
                }
            } ?: return@withContext null
            Uri.fromFile(outFile).toString()
        } catch (_: Exception) {
            uri.toString()
        }
    }

@Composable
fun PickedPhotoImage(
    photoUri: String?,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    fallback: @Composable () -> Unit
) {
    val context = LocalContext.current
    val bitmapState = produceState<ImageBitmap?>(initialValue = null, key1 = photoUri) {
        value = if (photoUri.isNullOrBlank()) {
            null
        } else {
            withContext(Dispatchers.IO) {
                try {
                    val uri = Uri.parse(photoUri)
                    val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                    context.contentResolver.openInputStream(uri)?.use {
                        BitmapFactory.decodeStream(it, null, options)
                    }
                    val maxDim = maxOf(options.outWidth, options.outHeight)
                    var sample = 1
                    while (maxDim / sample > 1024) {
                        sample *= 2
                    }
                    val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sample }
                    context.contentResolver.openInputStream(uri)?.use {
                        BitmapFactory.decodeStream(it, null, decodeOpts)?.asImageBitmap()
                    }
                } catch (_: Exception) {
                    null
                }
            }
        }
    }

    val bmp = bitmapState.value
    if (bmp != null) {
        Image(
            bitmap = bmp,
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = contentScale
        )
    } else {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            fallback()
        }
    }
}

@Composable
fun StudentAvatarVisual(
    photoUri: String?,
    avatarPresetId: String,
    displayName: String,
    modifier: Modifier = Modifier
) {
    PickedPhotoImage(
        photoUri = photoUri,
        contentDescription = "Profile photo of $displayName",
        modifier = modifier
    ) {
        val icon = when (avatarPresetId) {
            AvatarPreset.OWL_SCHOLAR.id -> Icons.Rounded.School
            AvatarPreset.ATOM_EXPLORER.id -> Icons.Rounded.Science
            AvatarPreset.MATH_COMPASS.id -> Icons.Rounded.Person
            else -> Icons.Rounded.AutoStories
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(RoyalBlueDeep),
            contentAlignment = Alignment.Center
        ) {
            if (displayName.isNotBlank() && avatarPresetId == AvatarPreset.BOOK_LIGHT.id) {
                Text(
                    text = displayName.first().uppercase(),
                    style = MaterialTheme.typography.headlineMedium,
                    color = WarmYellow,
                    fontWeight = FontWeight.Bold
                )
            } else {
                Icon(
                    imageVector = icon,
                    contentDescription = displayName,
                    tint = WarmYellow
                )
            }
        }
    }
}

fun shareEducationalItemSafely(
    context: Context,
    chooserTitle: String,
    shareText: String
) {
    try {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        context.startActivity(Intent.createChooser(intent, chooserTitle))
    } catch (_: Exception) {
        // Ignore if no share target is available in minimal environments
    }
}

fun formatRemainingMillis(remainingMillis: Long): String {
    val totalSecs = (remainingMillis / 1000L).coerceAtLeast(0L)
    val mins = totalSecs / 60L
    val secs = totalSecs % 60L
    return "%02d:%02d".format(mins, secs)
}

fun formatStoryExpiryRemaining(expiresAtMillis: Long, nowMillis: Long): String {
    val diffHours = ((expiresAtMillis - nowMillis) / 3600_000L).coerceAtLeast(0L)
    val diffMins = (((expiresAtMillis - nowMillis) % 3600_000L) / 60_000L).coerceAtLeast(0L)
    return if (diffHours > 0) "${diffHours}h ${diffMins}m left" else "${diffMins}m left"
}
