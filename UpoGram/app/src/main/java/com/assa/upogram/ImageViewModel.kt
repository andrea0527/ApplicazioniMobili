package com.assa.upogram

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.storage.storage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.util.UUID

class ImageViewModel: ViewModel() {
    private val firebaseStorage = Firebase.storage.reference
    private val imageDataList = MutableStateFlow<List<ImageData>>(emptyList())

    fun uploadImage(uri: Uri){
        val fileName = UUID.randomUUID().toString()  //to have a unique name for each image
        val fileLocation = firebaseStorage.child(fileName) //where to store the file

        viewModelScope.launch {
            try {
                fileLocation.putFile(uri).await()
                val fileURL = fileLocation.downloadUrl.await().toString()
                val uploadedImage = ImageData(fileName, fileURL)  //Image data object
                imageDataList.value = listOf(uploadedImage)+imageDataList.value
            } catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
}
