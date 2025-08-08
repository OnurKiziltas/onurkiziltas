package com.example.data.dao.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.domain.models.Dimensions
import com.example.domain.models.Meta
import com.example.domain.models.Product

@Entity(tableName = "favorites")
data class FavoritesEntity(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "price")
    val price: Double,
    @ColumnInfo(name = "discountPercentage")
    val discountPercentage: Double,
    @ColumnInfo(name = "images")
    val image: String,
    @ColumnInfo(name = "description")
    val description: String,


)

fun Product.toFavoritesEntity(): FavoritesEntity {
    return FavoritesEntity(
        id = this.id,
        title = this.title,
        price = this.price,
        discountPercentage = this.discountPercentage,
        image = this.images.firstOrNull() ?: "",
        description = this.description
    )
}


fun FavoritesEntity.toProduct(): Product {
    return Product(
        id = this.id,
        title = this.title,
        description = this.description,
        category = "",
        price = this.price,
        discountPercentage = this.discountPercentage,
        rating = 0.0,
        stock = 0,
        tags = emptyList(),
        brand = "",
        sku = "",
        weight = 0,
        dimensions = Dimensions(0.0, 0.0, 0.0),
        warrantyInformation = "",
        shippingInformation = "",
        availabilityStatus = "",
        reviews = emptyList(),
        returnPolicy = "",
        minimumOrderQuantity = 0,
        meta = Meta("", "","",""),
        images = listOf(this.image),
        thumbnail = this.image
    )
}