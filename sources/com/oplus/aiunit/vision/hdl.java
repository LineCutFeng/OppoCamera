package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.a;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: StreamGifDecoder.java */
/* loaded from: classes5.dex */
public final class hdl implements hxi<InputStream, GifDrawable> {

    /* renamed from: a  reason: collision with root package name */
    public final List<ImageHeaderParser> f5030a;
    public final hxi<ByteBuffer, GifDrawable> b;
    public final k61 c;

    public hdl(ArrayList arrayList, wh2 wh2, k61 k61) {
        this.f5030a = arrayList;
        this.b = wh2;
        this.c = k61;
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.zwi' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final zwi<GifDrawable> a(@NonNull InputStream inputStream, int i, int i2, @NonNull uie uie) {
        byte[] bArr;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream2.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.b.a(ByteBuffer.wrap(bArr), i, i2, uie);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull InputStream inputStream, @NonNull uie uie) {
        InputStream inputStream2 = inputStream;
        if (!((Boolean) uie.c(z19.b)).booleanValue()) {
            if (a.b(this.c, inputStream2, this.f5030a) == ImageHeaderParser.ImageType.GIF) {
                return true;
            }
        }
        return false;
    }
}
