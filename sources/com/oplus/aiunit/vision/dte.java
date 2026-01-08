package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.resource.bitmap.a;
import com.bumptech.glide.load.resource.bitmap.b;

/* compiled from: ParcelFileDescriptorBitmapDecoder.java */
@RequiresApi(21)
/* loaded from: classes5.dex */
public final class dte implements hxi<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final a f3411a;

    public dte(a aVar) {
        this.f3411a = aVar;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    @Nullable
    public final zwi<Bitmap> a(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @NonNull uie uie) {
        a aVar = this.f3411a;
        return aVar.a(new b.c(parcelFileDescriptor, aVar.d, aVar.c), i, i2, uie, a.j);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull uie uie) {
        boolean z;
        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptor;
        String str = Build.MANUFACTURER;
        if (("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) && parcelFileDescriptor2.getStatSize() > 536870912) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        this.f3411a.getClass();
        if (!"robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        return false;
    }
}
