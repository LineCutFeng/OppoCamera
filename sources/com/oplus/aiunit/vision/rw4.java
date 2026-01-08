package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.support.v4.media.session.PlaybackStateCompat;
import com.oplus.aiunit.vision.j2l;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.business_lib.cache.CacheType;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;

/* compiled from: CoverBgProcessor.java */
/* loaded from: classes9.dex */
public final class rw4 {
    public b b;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<a> f9666a = new ArrayList<>();
    public boolean c = false;

    /* compiled from: CoverBgProcessor.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f9667a;
        public int b;
        public int c;
        public Rect d;
        public qlc e;
        public Bitmap f;
    }

    /* compiled from: CoverBgProcessor.java */
    /* loaded from: classes9.dex */
    public class b extends Thread {
        public b() {
            super("CoverBgProcessor");
        }

        public static Bitmap a(int i, qlc qlc, int i2) {
            sxi b = txi.b(qlc);
            dka dka = (dka) ((GalleryApplication) zt4.f13129a.getApplicationContext()).a(dka.class);
            rxi rxi = new rxi(1, i, i2, j93.f5809a, yu2.f.b, j2l.c.b);
            if (!(b == null || dka == null)) {
                try {
                    pxa<Bitmap> I = dka.I(b, rxi, null, null);
                    if (I != null) {
                        return I.f8733a;
                    }
                } finally {
                    dka.close();
                }
            }
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            boolean z;
            Bitmap bitmap;
            a aVar;
            byte[] bArr;
            while (!isInterrupted()) {
                synchronized (rw4.this.f9666a) {
                    z = false;
                    bitmap = null;
                    try {
                    } catch (Exception unused) {
                        interrupt();
                    }
                    if (rw4.this.f9666a.isEmpty()) {
                        rw4 rw4 = rw4.this;
                        if (!rw4.c) {
                            fke.c(rw4.f9666a);
                        } else {
                            interrupt();
                        }
                        aVar = null;
                    } else {
                        aVar = rw4.this.f9666a.remove(0);
                    }
                }
                if (aVar != null) {
                    qlc qlc = aVar.e;
                    kg8.A("CoverBgProcessor", "CoverTask, thumbNail: " + aVar.f + ", personId: " + aVar.f9667a + ", thumbW: " + aVar.b + ", thumbH: " + aVar.c + ", faceRect: " + aVar.d + ", modifyTime: " + qlc.p());
                    if (aVar.f == null) {
                        if (aVar.e.G() == 1) {
                            bitmap = sw4.a(aVar.b, aVar.d, a(aVar.b, aVar.e, aVar.c), aVar.c);
                        } else if (qlc.G() == 3) {
                            bitmap = a(aVar.b, aVar.e, aVar.c);
                        }
                        if (bitmap != null) {
                            if (qlc.O(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) == PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                                z = true;
                            }
                            bn7 bn7 = new bn7(qlc.b, CacheType.FACE_BLOB_CACHE, aVar.f9667a, qlc.p());
                            if (!z) {
                                bArr = w52.d(bitmap, Bitmap.CompressFormat.JPEG, 100);
                            } else {
                                bArr = w52.d(bitmap, Bitmap.CompressFormat.PNG, 100);
                            }
                            bl5.i(bn7, bArr);
                        }
                    }
                }
            }
        }
    }
}
