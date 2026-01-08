package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: ResourceBitmapDecoder.java */
/* loaded from: classes5.dex */
public final class axi implements hxi<Uri, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final nxi f2137a;
    public final u42 b;

    public axi(nxi nxi, u42 u42) {
        this.f2137a = nxi;
        this.b = u42;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    @Nullable
    public final zwi<Bitmap> a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        zwi c = this.f2137a.c(uri, uie);
        if (c == null) {
            return null;
        }
        return iw5.a(this.b, (Drawable) ((gw5) c).get(), i, i2);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull Uri uri, @NonNull uie uie) {
        return "android.resource".equals(uri.getScheme());
    }
}
