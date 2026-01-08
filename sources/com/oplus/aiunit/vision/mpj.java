package com.oplus.aiunit.vision;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SecurityShareTaskRequest.kt */
/* loaded from: classes8.dex */
public final class mpj {

    /* renamed from: a  reason: collision with root package name */
    public final String f7274a;
    public final HashMap<fue, qlc> b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public mpj(String str, HashMap<fue, qlc> hashMap, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(hashMap, "itemSelectMap");
        this.f7274a = str;
        this.b = hashMap;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mpj)) {
            return false;
        }
        mpj mpj = (mpj) obj;
        if (Intrinsics.areEqual(this.f7274a, mpj.f7274a) && Intrinsics.areEqual(this.b, mpj.b) && this.c == mpj.c && this.d == mpj.d && this.e == mpj.e && this.f == mpj.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f7274a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int hashCode = this.b.hashCode();
        return Boolean.hashCode(this.f) + rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, (hashCode + (i * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SecurityShareTaskRequest(packName=");
        sb.append(this.f7274a);
        sb.append(", itemSelectMap=");
        sb.append(this.b);
        sb.append(", isNeedEraseLocationInfo=");
        sb.append(this.c);
        sb.append(", isNeedEraseShotInfo=");
        sb.append(this.d);
        sb.append(", isNeedConvertImageFormat=");
        sb.append(this.e);
        sb.append(", isNeedConvertVideoFormat=");
        return lg2.c(sb, this.f, ')');
    }
}
