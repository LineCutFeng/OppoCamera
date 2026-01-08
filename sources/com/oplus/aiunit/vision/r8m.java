package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.o8m;
import com.oplus.aiunit.vision.w42;

/* compiled from: TileImageViewAdapter.java */
/* loaded from: classes10.dex */
public final class r8m implements o8m.a {

    /* renamed from: a  reason: collision with root package name */
    public egj f9331a;
    public boolean b;
    public qja c;
    public int d;
    public int e;
    public int f;
    public boolean g;

    public r8m() {
        this.g = false;
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final synchronized int a() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final synchronized int b() {
        return this.d;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0047 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [android.graphics.BitmapFactory$Options] */
    /* JADX WARN: Type inference failed for: r12v8, types: [android.graphics.Bitmap$Config] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00e5, code lost:
        if (r13 != null) goto L_0x00e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00e7, code lost:
        r13.e(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0117, code lost:
        if (r13 != null) goto L_0x00e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x011a, code lost:
        r12.inBitmap = null;
     */
    @Override // com.oplus.aiunit.vision.o8m.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa c(com.oplus.aiunit.vision.qja r8, int r9, int r10, int r11, int r12, com.oplus.aiunit.vision.w42.c r13) {
        /*
        // Method dump skipped, instructions count: 307
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r8m.c(com.oplus.aiunit.vision.qja, int, int, int, int, com.oplus.aiunit.vision.w42$c):com.oplus.aiunit.vision.dsa");
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final synchronized egj d() {
        return this.f9331a;
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final dsa e(int i, int i2, int i3, int i4, w42.c cVar) {
        return c(null, i, i2, i3, i4, cVar);
    }

    @Override // com.oplus.aiunit.vision.o8m.a
    public final synchronized int f() {
        return this.f;
    }

    public final synchronized int g() {
        if (this.f9331a.getWidth() <= 0) {
            return 0;
        }
        float width = ((float) this.d) / ((float) this.f9331a.getWidth());
        int i = 0;
        while (i < 31 && ((float) (1 << i)) < width) {
            i++;
        }
        return Math.max(0, i);
    }

    public final void h(m52 m52, boolean z) {
        egj egj = this.f9331a;
        if (egj != null && this.b) {
            egj.recycle();
        }
        this.f9331a = m52;
        this.b = z;
    }

    public r8m(Bitmap bitmap, qja qja, boolean z) {
        this.g = false;
        h(new m52(new dsa(bitmap, null), z), true);
        this.c = qja;
        this.d = qja.getWidth();
        this.e = qja.getHeight();
        this.f = g();
    }
}
