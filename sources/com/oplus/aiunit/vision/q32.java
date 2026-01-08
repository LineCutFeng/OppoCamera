package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* compiled from: BitmapDrawableDecoder.java */
/* loaded from: classes5.dex */
public final class q32<DataType> implements hxi<DataType, BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    public final hxi<DataType, Bitmap> f8795a;
    public final Resources b;

    public q32(@NonNull Resources resources, @NonNull hxi<DataType, Bitmap> hxi) {
        this.b = resources;
        this.f8795a = hxi;
    }

    @Override // com.oplus.aiunit.vision.hxi
    public final zwi<BitmapDrawable> a(@NonNull DataType datatype, int i, int i2, @NonNull uie uie) {
        zwi<Bitmap> a2 = this.f8795a.a(datatype, i, i2, uie);
        if (a2 == null) {
            return null;
        }
        return new wlb(this.b, a2);
    }

    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull DataType datatype, @NonNull uie uie) {
        return this.f8795a.b(datatype, uie);
    }
}
