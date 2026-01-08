package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.j2l;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ResourceGetOptions.kt */
@SourceDebugExtension({"SMAP\nResourceGetOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceGetOptions.kt\ncom/oplus/gallery/framework/abilities/resourcing/options/ResourceGetOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,156:1\n1#2:157\n*E\n"})
/* loaded from: classes9.dex */
public class rxi extends fo {

    /* renamed from: a  reason: collision with root package name */
    public int f9686a;
    public final int b;
    public final int c;
    public float d;
    public StorageQuality e;
    public sy4 f;
    public yu2 g;
    public j2l h;
    public boolean i;
    public boolean j;
    public final boolean k;
    public boolean l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;

    public rxi() {
        this(0, 0, 0, 0.0f, null, null, null, null, false, false, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
    }

    public yu2 a() {
        return this.g;
    }

    public final int b() {
        boolean z;
        Integer valueOf = Integer.valueOf(this.n);
        if (valueOf.intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return m6m.e(this.f9686a);
    }

    public final int c() {
        boolean z;
        Integer valueOf = Integer.valueOf(this.m);
        if (valueOf.intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return m6m.e(this.f9686a);
    }

    public final boolean d() {
        return this.q;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ResourceGetOptions(thumbType=");
        sb.append(m6m.f(this.f9686a));
        sb.append(", cacheOpt=");
        sb.append(a());
        sb.append(", quality=");
        sb.append(this.e);
        sb.append(", skipResize=");
        return lg2.c(sb, this.k, ')');
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public rxi(int r8, int r9, int r10, com.oplus.aiunit.vision.sy4 r11, com.oplus.aiunit.vision.yu2 r12, com.oplus.aiunit.vision.j2l r13, int r14) {
        /*
            r7 = this;
            r0 = r14 & 1
            if (r0 == 0) goto L_0x0005
            r8 = 0
        L_0x0005:
            r1 = r8
            r8 = r14 & 2
            r0 = -1
            if (r8 == 0) goto L_0x000d
            r2 = r0
            goto L_0x000e
        L_0x000d:
            r2 = r9
        L_0x000e:
            r8 = r14 & 4
            if (r8 == 0) goto L_0x0014
            r3 = r0
            goto L_0x0015
        L_0x0014:
            r3 = r10
        L_0x0015:
            r8 = r14 & 8
            if (r8 == 0) goto L_0x001b
            com.oplus.aiunit.vision.j93 r11 = com.oplus.aiunit.vision.j93.f5809a
        L_0x001b:
            r4 = r11
            r8 = r14 & 16
            if (r8 == 0) goto L_0x002e
            com.oplus.aiunit.vision.yu2$g r8 = com.oplus.aiunit.vision.yu2.g.b
            java.lang.String r9 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r9)
            com.oplus.aiunit.vision.yu2$a r12 = new com.oplus.aiunit.vision.yu2$a
            r8 = 11
            r12.<init>(r8)
        L_0x002e:
            r5 = r12
            r8 = r14 & 32
            if (r8 == 0) goto L_0x0035
            com.oplus.aiunit.vision.j2l$a r13 = com.oplus.aiunit.vision.j2l.a.b
        L_0x0035:
            r6 = r13
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rxi.<init>(int, int, int, com.oplus.aiunit.vision.sy4, com.oplus.aiunit.vision.yu2, com.oplus.aiunit.vision.j2l, int):void");
    }

    public rxi(int i, int i2, int i3, float f, StorageQuality storageQuality, sy4 sy4, yu2 yu2, j2l j2l, boolean z, boolean z2, int i4) {
        i = (i4 & 1) != 0 ? 0 : i;
        i2 = (i4 & 2) != 0 ? -1 : i2;
        i3 = (i4 & 4) != 0 ? -1 : i3;
        f = (i4 & 8) != 0 ? 0.0f : f;
        storageQuality = (i4 & 16) != 0 ? StorageQuality.NOT_CARE : storageQuality;
        sy4 = (i4 & 64) != 0 ? j93.f5809a : sy4;
        if ((i4 & 128) != 0) {
            Intrinsics.checkNotNullParameter(yu2.g.b, "other");
            yu2 = new yu2.a(11);
        }
        j2l = (i4 & 256) != 0 ? j2l.a.b : j2l;
        z = (i4 & 512) != 0 ? false : z;
        z2 = (i4 & 2048) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(storageQuality, "inStorageQuality");
        Intrinsics.checkNotNullParameter(sy4, "inCropParams");
        Intrinsics.checkNotNullParameter(yu2, "inCacheOperation");
        Intrinsics.checkNotNullParameter(j2l, "inSourceOperation");
        this.f9686a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = storageQuality;
        this.f = sy4;
        this.g = yu2;
        this.h = j2l;
        this.i = z;
        this.j = false;
        this.k = z2;
        this.m = -1;
        this.n = -1;
        this.p = true;
        this.q = true;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public rxi(int i, int i2, int i3, sy4 sy4, yu2 yu2, j2l j2l) {
        this(i, i2, i3, 0.0f, StorageQuality.NOT_CARE, sy4, yu2, j2l, false, false, ConfigPackage.FRAME_SIZE_4);
        Intrinsics.checkNotNullParameter(sy4, "inCropParams");
        Intrinsics.checkNotNullParameter(yu2, "inCacheOperation");
        Intrinsics.checkNotNullParameter(j2l, "inSourceOperation");
    }
}
