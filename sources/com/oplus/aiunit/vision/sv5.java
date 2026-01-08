package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* compiled from: DrawableBytesTranscoder.java */
/* loaded from: classes5.dex */
public final class sv5 implements dyi<Drawable, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final u42 f10094a;
    public final dyi<Bitmap, byte[]> b;
    public final dyi<GifDrawable, byte[]> c;

    public sv5(@NonNull u42 u42, @NonNull c32 c32, @NonNull h19 h19) {
        this.f10094a = u42;
        this.b = c32;
        this.c = h19;
    }

    @Override // com.oplus.aiunit.vision.dyi
    @Nullable
    public final zwi<byte[]> a(@NonNull zwi<Drawable> zwi, @NonNull uie uie) {
        Drawable drawable = zwi.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.a(h52.b(((BitmapDrawable) drawable).getBitmap(), this.f10094a), uie);
        } else if (drawable instanceof GifDrawable) {
            return this.c.a(zwi, uie);
        } else {
            return null;
        }
    }
}
