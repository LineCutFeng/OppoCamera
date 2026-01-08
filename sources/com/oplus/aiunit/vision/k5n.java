package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: UnitDrawableDecoder.java */
/* loaded from: classes5.dex */
public final class k5n implements hxi<Drawable, Drawable> {
    /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    @Nullable
    public final zwi<Drawable> a(@NonNull Drawable drawable, int i, int i2, @NonNull uie uie) {
        Drawable drawable2 = drawable;
        if (drawable2 != null) {
            return new zkd(drawable2);
        }
        return null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final /* bridge */ /* synthetic */ boolean b(@NonNull Drawable drawable, @NonNull uie uie) {
        return true;
    }
}
