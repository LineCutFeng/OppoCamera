package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkEditingVM.kt */
/* loaded from: classes10.dex */
public final class vpn {

    /* renamed from: a  reason: collision with root package name */
    public final upn f11372a;
    public final RectF b;

    public vpn() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vpn)) {
            return false;
        }
        vpn vpn = (vpn) obj;
        if (Intrinsics.areEqual(this.f11372a, vpn.f11372a) && Intrinsics.areEqual(this.b, vpn.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        upn upn = this.f11372a;
        if (upn == null) {
            i = 0;
        } else {
            i = upn.hashCode();
        }
        int i3 = i * 31;
        RectF rectF = this.b;
        if (rectF != null) {
            i2 = rectF.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkDisplayRectData(arg=");
        sb.append(this.f11372a);
        sb.append(", displayRectF=");
        return ou8.a(sb, this.b, ')');
    }

    public vpn(upn upn, RectF rectF, int i) {
        upn = (i & 1) != 0 ? null : upn;
        rectF = (i & 2) != 0 ? null : rectF;
        this.f11372a = upn;
        this.b = rectF;
    }
}
