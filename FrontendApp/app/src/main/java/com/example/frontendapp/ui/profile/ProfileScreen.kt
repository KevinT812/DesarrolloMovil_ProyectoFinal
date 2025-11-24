@file:Suppress("DEPRECATION")

package com.example.frontendapp.ui.profile

import android.graphics.Bitmap
import android.provider.MediaStore
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.frontendapp.ui.viewmodel.UserViewModel
import com.example.frontendapp.utils.ImageUtil
import com.example.frontendapp.utils.Preferences


@Composable
fun ProfileScreen() {

    val context = LocalContext.current
    val prefs = Preferences(context)
    val vm = UserViewModel()

    val token = prefs.getToken() ?: ""
    val userId = prefs.getUserId() ?: ""

    var user by remember { mutableStateOf<com.example.frontendapp.data.model.UserModel?>(null) }
    var error by remember { mutableStateOf("") }

    // ───────────────────────────────
    // 1) CARGAR DATOS DEL USUARIO
    // ───────────────────────────────
    LaunchedEffect(true) {
        vm.getUser(token, userId) { result ->
            if (result != null) user = result
            else error = "Error cargando usuario"
        }
    }

    // ───────────────────────────────
    // 2) LANZADORES DE CÁMARA y GALERÍA
    // ───────────────────────────────

    // Elegir desde la galería
    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            val bitmap =
                MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
            updatePhoto(bitmap, vm, token, userId) { newUser ->
                if (newUser != null) user = newUser
            }
        }
    }

    // Tomar foto con cámara
    val cameraLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
            bitmap?.let {
                updatePhoto(it, vm, token, userId) { newUser ->
                    if (newUser != null) user = newUser
                }
            }
        }


    // ───────────────────────────────
    // UI
    // ───────────────────────────────

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Perfil", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(20.dp))

        // FOTO DE PERFIL
        val imageBitmap = remember(user?.photo) {
            user?.photo?.let { base64 -> ImageUtil.base64ToBitmap(base64) }
        }
        Spacer(modifier = Modifier.height(20.dp))

        if (imageBitmap != null) {
            Image(
                bitmap = imageBitmap.asImageBitmap(),
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(160.dp)
                    .clip(CircleShape)
            )
        } else {
            Text("Sin imagen", modifier = Modifier.size(160.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { galleryLauncher.launch("image/*") }) {
            Text("Seleccionar de galería")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = { cameraLauncher.launch(null) }) {
            Text("Tomar fotografía")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (user != null) {
            Text("Nombre: ${user!!.name}")
            Text("Edad: ${user!!.age ?: "---"}")
            Text("Correo: ${user!!.email}")
        }

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }
    }
}

// ─────────────────────────────────────
// FUNCIÓN PARA ACTUALIZAR FOTO (subir a backend)
// ─────────────────────────────────────
private fun updatePhoto(
    bitmap: Bitmap,
    vm: UserViewModel,
    token: String,
    id: String,
    onResult: (com.example.frontendapp.data.model.UserModel?) -> Unit
) {
    val base64 = ImageUtil.bitmapToBase64(bitmap)

    vm.updatePhoto(token, id, base64) { user ->
        onResult(user)
    }
}