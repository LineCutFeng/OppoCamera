package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: BestTakeChoosePopView.kt */
/* loaded from: classes10.dex */
public final class el7 {

    /* renamed from: a  reason: collision with root package name */
    public final gn7 f3741a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = false;

    public el7(gn7 gn7) {
        Intrinsics.checkNotNullParameter(gn7, "faceContent");
        this.f3741a = gn7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof el7)) {
            return false;
        }
        el7 el7 = (el7) obj;
        if (Intrinsics.areEqual(this.f3741a, el7.f3741a) && this.b == el7.b && this.c == el7.c && this.d == el7.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + rd5.a(this.c, rd5.a(this.b, this.f3741a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExpressionItem(faceContent=");
        sb.append(this.f3741a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", isLoadingComplete=");
        sb.append(this.c);
        sb.append(", isStopLoadingImmediately=");
        return lg2.c(sb, this.d, ')');
    }
}
