package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import java.io.InputStream;

/* compiled from: StreamAssetPathFetcher.java */
/* loaded from: classes5.dex */
public final class fdl extends s71<InputStream> {
    @Override // com.oplus.aiunit.vision.x35
    @NonNull
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s71
    public final void c(InputStream inputStream) {
        inputStream.close();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.s71
    public final InputStream d(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
