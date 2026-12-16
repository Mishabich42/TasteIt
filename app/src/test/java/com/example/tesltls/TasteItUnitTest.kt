package com.example.tesltls

import com.example.tesltls.data.local.FoodLocalStore
import com.example.tesltls.domain.model.AppLanguage
import com.example.tesltls.domain.model.Dish
import com.example.tesltls.domain.model.Place
import com.example.tesltls.domain.model.PlaceWithPrice
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TasteItUnitTest {

    @Test
    fun appLanguage_fromCode_resolvesSupportedCodesAndDefaultsToUkrainian() {
        assertEquals(AppLanguage.ENGLISH, AppLanguage.fromCode("en"))
        assertEquals(AppLanguage.POLISH, AppLanguage.fromCode("PL"))
        assertEquals(AppLanguage.GERMAN, AppLanguage.fromCode("de"))
        assertEquals(AppLanguage.UKRAINIAN, AppLanguage.fromCode(null))
        assertEquals(AppLanguage.UKRAINIAN, AppLanguage.fromCode("unknown"))
    }

    @Test
    fun foodLocalStore_inMemoryFallback_tracksSwipesLikesAndRemovals() {
        val store = FoodLocalStore { null }
        val userId = store.getOrCreateUserId()
        assertTrue(userId.isNotBlank())
        assertEquals(userId, store.getOrCreateUserId())

        val pasta = Dish(id = "101", name = "Carbonara", category = "Pasta")
        val soup = Dish(id = "102", name = "Borscht", category = "Soups")

        store.recordSwipe(pasta, isLike = true)
        store.recordSwipe(soup, isLike = false)

        assertEquals(setOf("101", "102"), store.getTodaySwipedDishIds())
        assertEquals(listOf(pasta), store.getLikedDishes())

        store.removeLikedDishes(setOf("101"))
        assertTrue(store.getLikedDishes().isEmpty())
    }

    @Test
    fun foodLocalStore_recordLikedDishAgain_movesItToTopWithoutDuplicates() {
        val store = FoodLocalStore { null }
        val first = Dish(id = "1", name = "Pizza", category = "Pizza")
        val second = Dish(id = "2", name = "Burger", category = "Burgers")

        store.recordSwipe(first, isLike = true)
        store.recordSwipe(second, isLike = true)
        store.recordSwipe(first, isLike = true)

        val liked = store.getLikedDishes()
        assertEquals(2, liked.size)
        assertEquals("1", liked.first().id)
        assertFalse(liked.count { it.id == "1" } > 1)
    }

    @Test
    fun dishAndPlaceModels_preserveFieldsAndOptionalDefaults() {
        val dish = Dish(id = "42", name = "Tacos", category = "Mexican")
        assertNull(dish.imageUrl)
        assertNull(dish.recipeText)
        assertNull(dish.youtubeUrl)

        val place = Place(
            id = "p-1",
            name = "Taste Hub",
            latitude = 49.8397,
            longitude = 24.0297
        )
        val offer = PlaceWithPrice(place = place, price = 195.0)
        assertEquals(195.0, offer.price)
        assertNotEquals(dish.id, place.id)
    }
}
