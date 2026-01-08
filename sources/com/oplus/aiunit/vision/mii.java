package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wn;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecoveryDataResult.kt */
/* loaded from: classes7.dex */
public final class mii<T extends wn<?>> {

    /* renamed from: a  reason: collision with root package name */
    public int f7194a;
    public final List<T> b;

    public mii() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mii)) {
            return false;
        }
        mii mii = (mii) obj;
        if (this.f7194a == mii.f7194a && Intrinsics.areEqual(this.b, mii.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f7194a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecoveryDataResult(recoveryRemainCount=");
        sb.append(this.f7194a);
        sb.append(", successList=");
        return irl.a(sb, this.b, ')');
    }

    public mii(ArrayList arrayList, int i) {
        arrayList = (i & 2) != 0 ? new ArrayList() : arrayList;
        Intrinsics.checkNotNullParameter(arrayList, "successList");
        this.f7194a = 0;
        this.b = arrayList;
    }
}
