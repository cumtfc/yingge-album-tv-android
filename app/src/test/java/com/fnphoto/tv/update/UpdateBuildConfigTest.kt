package com.fnphoto.tv.update

import com.fnphoto.tv.BuildConfig
import kotlin.test.Test
import kotlin.test.assertEquals

class UpdateBuildConfigTest {
    @Test
    fun updateRepoDefaultsToYinggeAlbumReleaseRepo() {
        assertEquals("cumtfc/yingge-album-tv", BuildConfig.FN_UPDATE_REPO)
        assertEquals(
            "https://github.com/cumtfc/yingge-album-tv/releases/latest/download/yingge-album-tv-update.json",
            BuildConfig.FN_UPDATE_MANIFEST_URL,
        )
    }
}
