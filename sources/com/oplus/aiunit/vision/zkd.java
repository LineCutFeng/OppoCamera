package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* compiled from: NonOwnedDrawableResource.java */
/* loaded from: classes5.dex */
public final class zkd extends gw5<Drawable> {
    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: java.lang.Class<?>, java.lang.Class<android.graphics.drawable.Drawable> */
    @Override // com.oplus.aiunit.vision.zwi
    @NonNull
    public final Class<Drawable> a() {
        return this.f4813a.getClass();
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final int getSize() {
        T t = this.f4813a;
        return Math.max(1, t.getIntrinsicHeight() * t.getIntrinsicWidth() * 4);
    }

    @Override // com.oplus.aiunit.vision.zwi
    public final void recycle() {
    }
}
