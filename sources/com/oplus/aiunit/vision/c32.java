package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;

/* compiled from: BitmapBytesTranscoder.java */
/* loaded from: classes5.dex */
public final class c32 implements dyi<Bitmap, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap.CompressFormat f2630a = Bitmap.CompressFormat.JPEG;
    public final int b = 100;

    @Override // com.oplus.aiunit.vision.dyi
    @Nullable
    public final zwi<byte[]> a(@NonNull zwi<Bitmap> zwi, @NonNull uie uie) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        zwi.get().compress(this.f2630a, this.b, byteArrayOutputStream);
        zwi.recycle();
        return new ji2(byteArrayOutputStream.toByteArray());
    }
}
