package com.oplus.aiunit.vision;

import com.videoeditor.requestconverter.utils.TextUtil;

/* compiled from: IMediaCache.kt */
/* loaded from: classes9.dex */
public final class cu2 {

    /* renamed from: a  reason: collision with root package name */
    public final long f2988a;
    public final int b;
    public final long c;
    public final long d;
    public final int e;
    public final long f;

    public cu2() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu2)) {
            return false;
        }
        cu2 cu2 = (cu2) obj;
        if (this.f2988a == cu2.f2988a && this.b == cu2.b && this.c == cu2.c && this.d == cu2.d && this.e == cu2.e && this.f == cu2.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + l65.a(this.e, u8b.a(this.d, u8b.a(this.c, l65.a(this.b, Long.hashCode(this.f2988a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheConfig(maxMemorySize=");
        sb.append(this.f2988a);
        sb.append(", maxMemoryCount=");
        sb.append(this.b);
        sb.append(", ramCacheDateExpires=");
        sb.append(this.c);
        sb.append(", maxDiskSize=");
        sb.append(this.d);
        sb.append(", maxDiskCount=");
        sb.append(this.e);
        sb.append(", diskCacheDateExpires=");
        return mu7.a(sb, this.f, ')');
    }

    public cu2(int i) {
        float f = fsc.f4264a;
        this.f2988a = (long) (((float) 104857600) * f);
        this.b = (int) (((float) 10) * f);
        this.c = TextUtil.ONE_HOUR;
        this.d = 5368709120L;
        this.e = 10000;
        this.f = TextUtil.ONE_DAY;
    }
}
