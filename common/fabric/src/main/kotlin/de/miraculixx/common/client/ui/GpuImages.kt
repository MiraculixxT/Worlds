package de.miraculixx.common.client.ui

import com.mojang.blaze3d.platform.NativeImage
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.texture.ExternalTextureProvider
import net.minecraft.client.renderer.texture.TextureResources
import net.minecraft.resources.Identifier

/**
 * Images uploaded once and drawn by [Identifier], what `DynamicTexture` was before 26.4.
 * The texture manager never closes an external texture, so every [register] needs its [release].
 * Render thread only.
 */
object GpuImages {
    private val owned = HashMap<Identifier, TextureResources>()

    /** Uploads [image] as [id] and closes it, replacing whatever [id] showed before */
    fun register(id: Identifier, image: NativeImage) {
        val texture = image.use { TextureResources.from2dImage(id::toString, it) }
        Minecraft.getInstance().textureManager.registerProvider(id, ExternalTextureProvider(texture))
        owned.put(id, texture)?.close()
    }

    fun release(id: Identifier) {
        Minecraft.getInstance().textureManager.release(id)
        owned.remove(id)?.close()
    }
}
