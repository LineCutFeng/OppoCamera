package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.a;
import com.bumptech.glide.load.resource.bitmap.b;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: ByteBufferBitmapDecoder.java */
/* loaded from: classes5.dex */
public final class sh2 implements hxi<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final a f9926a;

    public sh2(a aVar) {
        this.f9926a = aVar;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final zwi<Bitmap> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull uie uie) {
        a aVar = this.f9926a;
        List<ImageHeaderParser> list = aVar.d;
        return aVar.a(new b.a(aVar.c, byteBuffer, list), i, i2, uie, a.j);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull ByteBuffer byteBuffer, @NonNull uie uie) {
        this.f9926a.getClass();
        return true;
    }
}
