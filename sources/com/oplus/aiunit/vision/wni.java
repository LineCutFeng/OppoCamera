package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wn2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class wni {

    /* renamed from: a  reason: collision with root package name */
    public final long f11788a;
    public final List<fue> b;
    public final int c;
    public final wn2.b d;
    public final boolean e;
    public final String f;
    public final boolean g;

    public wni(long j, List<fue> list, int i, wn2.b bVar, boolean z, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "selectedPaths");
        this.f11788a = j;
        this.b = list;
        this.c = i;
        this.d = bVar;
        this.e = z;
        this.f = str;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wni)) {
            return false;
        }
        wni wni = (wni) obj;
        if (this.f11788a == wni.f11788a && Intrinsics.areEqual(this.b, wni.b) && this.c == wni.c && Intrinsics.areEqual(this.d, wni.d) && this.e == wni.e && Intrinsics.areEqual(this.f, wni.f) && this.g == wni.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.c, ra3.a(this.b, Long.hashCode(this.f11788a) * 31, 31), 31);
        int i2 = 0;
        wn2.b bVar = this.d;
        if (bVar == null) {
            i = 0;
        } else {
            i = bVar.hashCode();
        }
        int a3 = rd5.a(this.e, (a2 + i) * 31, 31);
        String str = this.f;
        if (str != null) {
            i2 = str.hashCode();
        }
        return Boolean.hashCode(this.g) + ((a3 + i2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReleaseCShotData(cshotId=");
        sb.append(this.f11788a);
        sb.append(", selectedPaths=");
        sb.append(this.b);
        sb.append(", bestPicId=");
        sb.append(this.c);
        sb.append(", cshotInfo=");
        sb.append(this.d);
        sb.append(", isLockedMode=");
        sb.append(this.e);
        sb.append(", originSetPath=");
        sb.append(this.f);
        sb.append(", isMenuOperation=");
        return lg2.c(sb, this.g, ')');
    }
}
