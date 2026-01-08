package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.oplus.aiunit.vision.o8m;
import com.oplus.aiunit.vision.w42;
import java.util.ArrayList;

/* compiled from: BitmapTileProvider.java */
/* loaded from: classes10.dex */
public final class s52 implements o8m.a {

    /* renamed from: a  reason: collision with root package name */
    public final m52 f9763a;
    public final Bitmap[] b;
    public final Bitmap.Config c;
    public final int d;
    public final int e;

    public s52(Bitmap bitmap, int i) {
        this.d = bitmap.getWidth();
        this.e = bitmap.getHeight();
        ArrayList arrayList = new ArrayList();
        arrayList.add(bitmap);
        while (true) {
            if (bitmap.getWidth() > i || bitmap.getHeight() > i) {
                bitmap = w52.u(bitmap, null, 0.5f, false);
                arrayList.add(bitmap);
            } else {
                this.f9763a = new m52(new dsa((Bitmap) arrayList.remove(arrayList.size() - 1), null), false);
                this.b = (Bitmap[]) arrayList.toArray(new Bitmap[arrayList.size()]);
                this.c = Bitmap.Config.ARGB_8888;
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final int a() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final int b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final dsa c(qja qja, int i, int i2, int i3, int i4, w42.c cVar) {
        return e(i, i2, i3, i4, cVar);
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final egj d() {
        return this.f9763a;
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final dsa e(int i, int i2, int i3, int i4, w42.c cVar) {
        Bitmap bitmap;
        int i5 = i3 >> i2;
        int i6 = i4 >> i2;
        if (cVar == null) {
            bitmap = null;
        } else {
            bitmap = cVar.c(1024, 1024, this.c);
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1024, 1024, this.c);
        } else {
            bitmap.eraseColor(0);
        }
        Bitmap bitmap2 = this.b[i2];
        Canvas canvas = new Canvas(bitmap);
        int i7 = (-i5) + 0;
        int i8 = (-i6) + 0;
        synchronized (bitmap2) {
            canvas.drawBitmap(bitmap2, (float) i7, (float) i8, (Paint) null);
        }
        return new dsa(bitmap, null);
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final int f() {
        return this.b.length;
    }
}
