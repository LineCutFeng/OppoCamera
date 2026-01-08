package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* compiled from: BitmapImageDecoderResourceDecoder.java */
@RequiresApi(api = 28)
/* loaded from: classes5.dex */
public final class l42 implements hxi<ImageDecoder.Source, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final v42 f6608a = new v42();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final /* bridge */ /* synthetic */ boolean b(@NonNull ImageDecoder.Source source, @NonNull uie uie) {
        return true;
    }

    /* renamed from: c */
    public final h52 a(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull uie uie) {
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new nb5(i, i2, uie));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + decodeBitmap.getWidth() + "x" + decodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new h52(decodeBitmap, this.f6608a);
    }
}
