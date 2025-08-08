package com.example.domain.models

enum class SortOption {
    DEFAULT,
    PRICE_LOW_TO_HIGH,
    PRICE_HIGH_TO_LOW,
    ALPHABETICAL_ASCENDING,
    ALPHABETICAL_DESCENDING
}

enum class CategoryOption(val value: String) {
    BEAUTY("beauty"),
    FRAGRANCES("fragrances"),
    LAPTOPS("laptops")
}