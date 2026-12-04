package com.assa.upogram

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.storage.storage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.util.UUID

class ImageViewModel: ViewModel() {
    private val firebaseStorage = Firebase.storage.reference
    private val imageDataList = MutableStateFlow<List<ImageData>>(emptyList())

    //To diplay image
    val imageList: StateFlow<List<ImageData>> = imageDataList //This is a read only list for UI

    fun fetchImages() {
        viewModelScope.launch {
            try {
                val allImages = firebaseStorage.listAll().await() //get the list of all images
                val allURLS = allImages.items.mapNotNull { image ->
                    try {
                        val url = image.downloadUrl.await().toString()
                        ImageData(image.name, url) //create an ImageData object for all images
                    } catch (e: Exception) {
                        null
                    }
                }
                imageDataList.value =
                    allURLS.sortedByDescending { it.imageName } //Last images uploaded will show first
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun uploadImage(uri: Uri) {
        val fileName = UUID.randomUUID().toString() + ".jpg"
        val fileLocation = firebaseStorage.child(fileName)

        viewModelScope.launch {
            try {
                fileLocation.putFile(uri).await()
                val fileURL = fileLocation.downloadUrl.await().toString()
                val uploadedImage = ImageData(fileName, fileURL)
                imageDataList.value = listOf(uploadedImage) + imageDataList.value
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }
    }

    fun deleteImage(imageData: ImageData) {
        viewModelScope.launch {
            try {
                firebaseStorage.child(imageData.imageName).delete().await()
                imageDataList.value =
                    imageDataList.value.filterNot { it.imageName == imageData.imageName }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
