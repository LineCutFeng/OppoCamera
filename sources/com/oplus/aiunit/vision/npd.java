package com.oplus.aiunit.vision;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: OLivePhoto.kt */
/* loaded from: classes9.dex */
public final class npd {

    /* renamed from: a  reason: collision with root package name */
    public int f7699a;
    public String b;
    public Boolean c;
    public Boolean d;
    public Integer e;
    public Long f;
    public List<a1b> g;
    public i0d h;
    public long i;
    public long j;
    public final Logger k;

    public npd() {
        this(null);
    }

    public final boolean a(InputStream inputStream, OutputStream outputStream) {
        int read;
        Intrinsics.checkNotNullParameter(inputStream, "livePhotoInputStream");
        Intrinsics.checkNotNullParameter(outputStream, "targetOutputStream");
        i0d i0d = this.h;
        if (i0d == null) {
            this.k.info("OLivePhoto, You have not microVideo info yet. Please decode livePhoto first.");
            return false;
        }
        long j = i0d.b;
        long j2 = i0d.d;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        long j3 = 0;
        while (j3 < j) {
            try {
                j3 += inputStream.skip(j - j3);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        }
        byte[] bArr = new byte[4096];
        while (j2 > 0 && (read = inputStream.read(bArr, 0, RangesKt.coerceAtMost(4096, (int) j2))) != -1) {
            outputStream.write(bArr, 0, read);
            j2 -= (long) read;
        }
        Unit unit = Unit.INSTANCE;
        CloseableKt.closeFinally(outputStream, null);
        CloseableKt.closeFinally(inputStream, null);
        return true;
    }

    public final a1b b() {
        List<a1b> list = this.g;
        if (list == null) {
            return null;
        }
        for (a1b a1b : list) {
            if (Intrinsics.areEqual(a1b.b, "Primary")) {
                return a1b;
            }
        }
        return null;
    }

    public final long c() {
        return this.i;
    }

    public final Boolean d() {
        return this.c;
    }

    public final a1b e() {
        List<a1b> list = this.g;
        if (list == null) {
            return null;
        }
        for (a1b a1b : list) {
            if (Intrinsics.areEqual(a1b.b, "Original")) {
                return a1b;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof npd)) {
            return false;
        }
        npd npd = (npd) obj;
        if (this.f7699a == npd.f7699a && Intrinsics.areEqual(this.b, npd.b) && Intrinsics.areEqual(this.c, npd.c) && Intrinsics.areEqual(this.d, npd.d) && Intrinsics.areEqual(this.e, npd.e) && Intrinsics.areEqual(this.f, npd.f) && Intrinsics.areEqual(this.g, npd.g) && Intrinsics.areEqual(this.h, npd.h) && this.i == npd.i && this.j == npd.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int hashCode = Integer.hashCode(this.f7699a) * 31;
        String str = this.b;
        int i7 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i8 = (hashCode + i) * 31;
        Boolean bool = this.c;
        if (bool == null) {
            i2 = 0;
        } else {
            i2 = bool.hashCode();
        }
        int i9 = (i8 + i2) * 31;
        Boolean bool2 = this.d;
        if (bool2 == null) {
            i3 = 0;
        } else {
            i3 = bool2.hashCode();
        }
        int i10 = (i9 + i3) * 31;
        Integer num = this.e;
        if (num == null) {
            i4 = 0;
        } else {
            i4 = num.hashCode();
        }
        int i11 = (i10 + i4) * 31;
        Long l = this.f;
        if (l == null) {
            i5 = 0;
        } else {
            i5 = l.hashCode();
        }
        int i12 = (i11 + i5) * 31;
        List<a1b> list = this.g;
        if (list == null) {
            i6 = 0;
        } else {
            i6 = list.hashCode();
        }
        int i13 = (i12 + i6) * 31;
        i0d i0d = this.h;
        if (i0d != null) {
            i7 = i0d.hashCode();
        }
        return Long.hashCode(this.j) + u8b.a(this.i, (i13 + i7) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OLivePhoto(\n            version=");
        sb.append(this.f7699a);
        sb.append("\n            olivePhotoEnable=");
        sb.append(this.c);
        sb.append("\n            oliveEditorFlag=");
        sb.append(this.e);
        sb.append("\n            oliveFeatureFlag=");
        sb.append(this.f);
        sb.append("\n            owner=");
        sb.append((Object) this.b);
        sb.append(",\n            images=");
        sb.append(this.g);
        sb.append(", \n            microVideo=");
        sb.append(this.h);
        sb.append(", \n            coverTimeInUs=");
        sb.append(this.i);
        sb.append(",\n            primaryImageTimeInUs=");
        return tmc.a(sb, this.j, "\n            )");
    }

    public npd(Object obj) {
        this.f7699a = 1;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.i = 0;
        this.j = -1;
        this.k = Logger.getLogger("OLivePhoto");
    }
}
