package com.example.fridgecheck.data

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class PantryManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "fridge_check_pantry_prefs"
        private const val KEY_PANTRY_STAPLES = "pantry_staples"
        private const val KEY_ALL_STAPLES = "all_pantry_staples"

        val DEFAULT_INGREDIENTS = setOf(
            "Salt",
            "Pepper",
            "Sugar",
            "Water",
            "Olive Oil",
            "Vegetable Oil",
            "Flour",
            "Butter",
            "Garlic"
        )
    }

    fun getAllStaples(): Set<String> {
        val savedAll = prefs.getStringSet(KEY_ALL_STAPLES, null)
        if (savedAll != null) return savedAll.toSet()
        val savedActive = prefs.getStringSet(KEY_PANTRY_STAPLES, null)
        return if (savedActive != null) (savedActive.toSet() + DEFAULT_INGREDIENTS) else DEFAULT_INGREDIENTS
    }

    fun saveAllStaples(allStaples: Set<String>) {
        prefs.edit { putStringSet(KEY_ALL_STAPLES, allStaples) }
    }

    fun getDefaultIngredients(): Set<String> {
        val saved = prefs.getStringSet(KEY_PANTRY_STAPLES, null)
        return saved?.toSet() ?: DEFAULT_INGREDIENTS
    }

    fun saveDefaultIngredients(ingredients: Set<String>) {
        prefs.edit { putStringSet(KEY_PANTRY_STAPLES, ingredients) }
    }

    fun resetToDefaults(): Set<String> {
        saveAllStaples(DEFAULT_INGREDIENTS)
        saveDefaultIngredients(DEFAULT_INGREDIENTS)
        return DEFAULT_INGREDIENTS
    }
}
