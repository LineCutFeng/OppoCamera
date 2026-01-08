package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadFileInfo.kt */
/* loaded from: classes9.dex */
public final class cu5 {

    /* renamed from: a  reason: collision with root package name */
    public int f2991a;
    public int b;
    public long c;
    public String d;

    public cu5() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu5)) {
            return false;
        }
        cu5 cu5 = (cu5) obj;
        if (this.f2991a == cu5.f2991a && this.b == cu5.b && this.c == cu5.c && Intrinsics.areEqual(this.d, cu5.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = u8b.a(this.c, l65.a(this.b, Integer.hashCode(this.f2991a) * 31, 31), 31);
        String str = this.d;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadedFileInfo(width=");
        sb.append(this.f2991a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", cacheFilePath=");
        return q15.a(sb, this.d, ')');
    }

    public cu5(int i) {
        this.f2991a = 0;
        this.b = 0;
        this.c = 0;
        this.d = null;
    }
}
