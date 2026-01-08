package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.a;
import com.bumptech.glide.load.resource.bitmap.b;
import com.oplus.aiunit.vision.h52;
import com.oplus.aiunit.vision.hd7;
import com.oplus.aiunit.vision.hxi;
import com.oplus.aiunit.vision.iji;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.n9c;
import com.oplus.aiunit.vision.u42;
import com.oplus.aiunit.vision.uie;
import com.oplus.aiunit.vision.zwi;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* compiled from: StreamBitmapDecoder.java */
/* loaded from: classes5.dex */
public final class c implements hxi<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final a f1268a;
    public final k61 b;

    /* compiled from: StreamBitmapDecoder.java */
    /* loaded from: classes5.dex */
    public static class a implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final iji f1269a;
        public final hd7 b;

        public a(iji iji, hd7 hd7) {
            this.f1269a = iji;
            this.b = hd7;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public final void a() {
            iji iji = this.f1269a;
            synchronized (iji) {
                iji.c = iji.f5523a.length;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.a.b
        public final void b(Bitmap bitmap, u42 u42) {
            IOException iOException = this.b.b;
            if (iOException != null) {
                if (bitmap != null) {
                    u42.a(bitmap);
                }
                throw iOException;
            }
        }
    }

    public c(a aVar, k61 k61) {
        this.f1268a = aVar;
        this.b = k61;
    }

    @Override // com.oplus.aiunit.vision.hxi
    public final zwi<Bitmap> a(@NonNull InputStream inputStream, int i, int i2, @NonNull uie uie) {
        boolean z;
        iji iji;
        hd7 hd7;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof iji) {
            iji = (iji) inputStream2;
            z = false;
        } else {
            z = true;
            iji = new iji(inputStream2, this.b);
        }
        ArrayDeque arrayDeque = hd7.c;
        synchronized (arrayDeque) {
            try {
                hd7 = (hd7) arrayDeque.poll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hd7 == null) {
            hd7 = new hd7();
        }
        hd7.f5026a = iji;
        n9c n9c = new n9c(hd7);
        a aVar = new a(iji, hd7);
        try {
            a aVar2 = this.f1268a;
            h52 a2 = aVar2.a(new b.C0060b(aVar2.c, n9c, aVar2.d), i, i2, uie, aVar);
            hd7.b = null;
            hd7.f5026a = null;
            synchronized (arrayDeque) {
                try {
                    arrayDeque.offer(hd7);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z) {
                iji.release();
            }
            return a2;
        } catch (Throwable th3) {
            hd7.b = null;
            hd7.f5026a = null;
            ArrayDeque arrayDeque2 = hd7.c;
            synchronized (arrayDeque2) {
                try {
                    arrayDeque2.offer(hd7);
                    if (z) {
                        iji.release();
                    }
                    throw th3;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.hxi
    public final boolean b(@NonNull InputStream inputStream, @NonNull uie uie) {
        this.f1268a.getClass();
        return true;
    }
}
