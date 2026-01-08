package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;

/* compiled from: MosaicSaveJob.java */
/* loaded from: classes10.dex */
public final class a5d implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final gri f1795a;
    public final yyl b;
    public final pzl c;

    public a5d(yyl yyl, gri gri, pzl pzl) {
        this.b = yyl;
        this.f1795a = gri;
        this.c = pzl;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        gri gri;
        pzl pzl;
        if (this.b == null || (gri = this.f1795a) == null || !gri.c || (pzl = this.c) == null || pzl.f8759a.isEmpty()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e1, code lost:
        if (r10 != false) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00fd, code lost:
        if (r10 == false) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ff, code lost:
        android.opengl.GLES20.glEnable(3089);
        com.oplus.aiunit.vision.pe8.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0105, code lost:
        android.opengl.GLES20.glBlendFunc(1, 771);
        com.oplus.aiunit.vision.pe8.q();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x010f, code lost:
        return r16.b;
     */
    @Override // com.oplus.aiunit.vision.re8.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(com.oplus.aiunit.vision.re8.c r17) {
        /*
        // Method dump skipped, instructions count: 306
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a5d.b(com.oplus.aiunit.vision.re8$c):java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return false;
    }
}
