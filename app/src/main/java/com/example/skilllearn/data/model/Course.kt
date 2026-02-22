package com.example.skilllearn.data.model

import com.google.gson.annotations.SerializedName

data class Course(
            @SerializedName("_id") val _id: String,
            val title: String,
            val thumbnail: String,
            val shortDescription: String,
            val level: String,
            // Change to Any or Number to be safe, or keep String if you are 100% sure the API sends a string "49"
            // Using Number and converting to String is safer for prices.
            val price: Any?
) {
            // Helper to get price as string regardless of API format
            fun getPriceString(): String = price?.toString() ?: "Free"
}
