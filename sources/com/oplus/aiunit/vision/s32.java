package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: BitmapDrawableTranscoder.java */
/* loaded from: classes5.dex */
public final class s32 implements dyi<Bitmap, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f9744a;

    public s32(@NonNull Resources resources) {
        this.f9744a = resources;
    }

    @Override // com.oplus.aiunit.vision.dyi
    @Nullable
    public final zwi<BitmapDrawable> a(@NonNull zwi<Bitmap> zwi, @NonNull uie uie) {
        if (zwi == null) {
            return null;
        }
        return new wlb(this.f9744a, zwi);
    }
}
