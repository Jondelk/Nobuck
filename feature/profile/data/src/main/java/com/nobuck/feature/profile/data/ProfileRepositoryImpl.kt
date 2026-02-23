package com.nobuck.feature.profile.data

import com.nobuck.feature.profile.domain.ProfileItem
import com.nobuck.feature.profile.domain.ProfileRepository

class ProfileRepositoryImpl : ProfileRepository {
    override suspend fun getItems(): List<ProfileItem> = listOf(ProfileItem("1", "Profile demo"))
}
