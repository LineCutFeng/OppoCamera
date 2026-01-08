package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.InputStream;

/* compiled from: InputStreamBitmapImageDecoderResourceDecoder.java */
@RequiresApi(api = 28)
/* loaded from: classes5.dex */
public final class w2b implements hxi<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final l42 f11532a = new l42();

    /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final zwi<Bitmap> a(@NonNull InputStream inputStream, int i, int i2, @NonNull uie uie) {
        return this.f11532a.a(ImageDecoder.createSource(zh2.b(inputStream)), i, i2, uie);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final /* bridge */ /* synthetic */ boolean b(@NonNull InputStream inputStream, @NonNull uie uie) {
        return true;
    }
}
