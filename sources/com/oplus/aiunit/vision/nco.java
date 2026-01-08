package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class nco extends yd1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f7545a;
    public final Bundle b;

    public nco(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(bundle, "data");
        this.f7545a = str;
        this.b = bundle;
        System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nco)) {
            return false;
        }
        nco nco = (nco) obj;
        if (Intrinsics.areEqual(this.f7545a, nco.f7545a) && Intrinsics.areEqual(this.b, nco.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f7545a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardUpdateEvent(widgetCode=");
        sb.append(this.f7545a);
        sb.append(", data=");
        return kjd.a(sb, this.b, ')');
    }
}
