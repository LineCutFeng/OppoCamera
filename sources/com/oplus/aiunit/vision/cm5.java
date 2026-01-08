package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DisplayListItem.kt */
/* loaded from: classes8.dex */
public final class cm5 {

    /* renamed from: a  reason: collision with root package name */
    public final String f2893a;
    public final int b;

    public cm5(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f2893a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cm5)) {
            return false;
        }
        cm5 cm5 = (cm5) obj;
        if (Intrinsics.areEqual(this.f2893a, cm5.f2893a) && this.b == cm5.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f2893a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisplayListItem(filePath='");
        xr4.c(que.b, this.f2893a, sb, "', invalid=");
        return kj1.a(sb, this.b, ')');
    }
}
