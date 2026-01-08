package com.oplus.dmp.sdk.aisearch.chunk;

import androidx.annotation.Nullable;

/* loaded from: classes5.dex */
public class ChunkGetterFactory {
    @Nullable
    public static IChunkGetter create(String str) {
        GetterAndSetterChunkConverter fromValue = GetterAndSetterChunkConverter.fromValue(str);
        if (fromValue != null) {
            return fromValue;
        }
        return OnlyGetterChunkConverter.fromValue(str);
    }
}
