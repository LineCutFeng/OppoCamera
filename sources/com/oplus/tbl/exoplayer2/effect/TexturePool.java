package com.oplus.tbl.exoplayer2.effect;

import androidx.annotation.OptIn;
import com.google.common.collect.Iterables;
import com.oplus.tbl.exoplayer2.GlObjectsProvider;
import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.util.Assertions;
import com.oplus.tbl.exoplayer2.util.GlUtil;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;

/* loaded from: classes11.dex */
public final class TexturePool {
    private final int capacity;
    private final Queue<GlTextureInfo> freeTextures;
    private final Queue<GlTextureInfo> inUseTextures;
    private final boolean useHighPrecisionColorComponents;

    public TexturePool(boolean z, int i) {
        this.capacity = i;
        this.useHighPrecisionColorComponents = z;
        this.freeTextures = new ArrayDeque(i);
        this.inUseTextures = new ArrayDeque(i);
    }

    @OptIn(markerClass = {UnstableApi.class})
    private void createTextures(GlObjectsProvider glObjectsProvider, int i, int i2) {
        Assertions.checkState(this.freeTextures.isEmpty());
        Assertions.checkState(this.inUseTextures.isEmpty());
        for (int i3 = 0; i3 < this.capacity; i3++) {
            this.freeTextures.add(glObjectsProvider.createBuffersForTexture(GlUtil.createTexture(i, i2, this.useHighPrecisionColorComponents), i, i2));
        }
    }

    private Iterator<GlTextureInfo> getIteratorToAllTextures() {
        return Iterables.concat(this.freeTextures, this.inUseTextures).iterator();
    }

    public int capacity() {
        return this.capacity;
    }

    @OptIn(markerClass = {UnstableApi.class})
    public void deleteAllTextures() {
        Iterator<GlTextureInfo> iteratorToAllTextures = getIteratorToAllTextures();
        while (iteratorToAllTextures.hasNext()) {
            iteratorToAllTextures.next().release();
        }
        this.freeTextures.clear();
        this.inUseTextures.clear();
    }

    @OptIn(markerClass = {UnstableApi.class})
    public void ensureConfigured(GlObjectsProvider glObjectsProvider, int i, int i2) {
        if (!isConfigured()) {
            createTextures(glObjectsProvider, i, i2);
            return;
        }
        GlTextureInfo next = getIteratorToAllTextures().next();
        if (next.width != i || next.height != i2) {
            deleteAllTextures();
            createTextures(glObjectsProvider, i, i2);
        }
    }

    public void freeAllTextures() {
        this.freeTextures.addAll(this.inUseTextures);
        this.inUseTextures.clear();
    }

    public void freeTexture(GlTextureInfo glTextureInfo) {
        Assertions.checkState(this.inUseTextures.contains(glTextureInfo));
        this.inUseTextures.remove(glTextureInfo);
        this.freeTextures.add(glTextureInfo);
    }

    public int freeTextureCount() {
        if (!isConfigured()) {
            return this.capacity;
        }
        return this.freeTextures.size();
    }

    public boolean isConfigured() {
        return getIteratorToAllTextures().hasNext();
    }

    public boolean isUsingTexture(GlTextureInfo glTextureInfo) {
        return this.inUseTextures.contains(glTextureInfo);
    }

    public GlTextureInfo useTexture() {
        if (!this.freeTextures.isEmpty()) {
            GlTextureInfo remove = this.freeTextures.remove();
            this.inUseTextures.add(remove);
            return remove;
        }
        throw new IllegalStateException("Textures are all in use. Please release in-use textures before calling useTexture.");
    }

    public void freeTexture() {
        Assertions.checkState(!this.inUseTextures.isEmpty());
        this.freeTextures.add(this.inUseTextures.remove());
    }
}
