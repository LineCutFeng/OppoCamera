package com.oplus.dmp.sdk.aisearch.chunk;

import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public class ChunkSetterFactory {
    @Nullable
    public static IChunkSetter create(String str) {
        return GetterAndSetterChunkConverter.fromValue(str);
    }
}
