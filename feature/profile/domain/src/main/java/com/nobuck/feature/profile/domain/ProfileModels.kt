package com.nobuck.feature.profile.domain

data class ProfileItem(val id: String, val title: String)

interface ProfileRepository {
    suspend fun getItems(): List<ProfileItem>
}

class GetProfileItemsUseCase(private val repository: ProfileRepository) {
    suspend operator fun invoke(): List<ProfileItem> = repository.getItems()
}
