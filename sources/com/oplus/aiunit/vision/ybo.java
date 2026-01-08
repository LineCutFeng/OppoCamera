package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ybo extends yd1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f12489a;
    public final String b;
    public Bundle c;

    public ybo(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, "state");
        this.f12489a = str;
        this.b = str2;
        System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ybo)) {
            return false;
        }
        ybo ybo = (ybo) obj;
        if (Intrinsics.areEqual(this.f12489a, ybo.f12489a) && Intrinsics.areEqual(this.b, ybo.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f12489a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardStateEvent(widgetCode=");
        sb.append(this.f12489a);
        sb.append(", state=");
        return q15.a(sb, this.b, ')');
    }
}
