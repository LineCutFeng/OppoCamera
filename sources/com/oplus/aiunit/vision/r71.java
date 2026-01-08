package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetManager.kt */
/* loaded from: classes8.dex */
public final class r71 implements q71 {
    public final tii c;
    public final boolean d;
    public final h3b e;

    public r71() {
        this(false, (h3b) null, 7);
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.asset.a
    public final h3b a() {
        return this.e;
    }

    @Override // com.oplus.gallery.cobox.systemdependencies.asset.a
    public final boolean b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.q71
    public final tii c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r71)) {
            return false;
        }
        r71 r71 = (r71) obj;
        if (Intrinsics.areEqual(this.c, r71.c) && this.d == r71.d && Intrinsics.areEqual(this.e, r71.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + rd5.a(this.d, this.c.hashCode() * 31, 31);
    }

    public final String toString() {
        return "AssetOptionsCtrlImpl(preferBound=" + this.c + ", isOnlyImportThumbnail=" + this.d + ", limitSize=" + this.e + ")";
    }

    public r71(tii tii, boolean z, h3b h3b) {
        Intrinsics.checkNotNullParameter(tii, "preferBound");
        Intrinsics.checkNotNullParameter(h3b, "limitSize");
        this.c = tii;
        this.d = z;
        this.e = h3b;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r71(boolean r3, com.oplus.aiunit.vision.h3b r4, int r5) {
        /*
            r2 = this;
            r0 = r5 & 1
            if (r0 == 0) goto L_0x000b
            java.util.LinkedList r0 = com.oplus.aiunit.vision.tii.d
            com.oplus.aiunit.vision.tii r0 = com.oplus.aiunit.vision.tii.b.a()
            goto L_0x000c
        L_0x000b:
            r0 = 0
        L_0x000c:
            r1 = r5 & 2
            if (r1 == 0) goto L_0x0011
            r3 = 0
        L_0x0011:
            r5 = r5 & 4
            if (r5 == 0) goto L_0x0017
            com.oplus.aiunit.vision.h3b r4 = com.oplus.aiunit.vision.h3b.c
        L_0x0017:
            r2.<init>(r0, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r71.<init>(boolean, com.oplus.aiunit.vision.h3b, int):void");
    }
}
