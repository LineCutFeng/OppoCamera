package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.blur.BlurBeanId;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurUiBean.kt */
/* loaded from: classes10.dex */
public final class h82 {

    /* renamed from: a  reason: collision with root package name */
    public BlurBeanId f4953a;
    public int b;
    public int c;
    public int d;
    public float e;
    public float f;

    public h82() {
        this(null, 0, 0, 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h82)) {
            return false;
        }
        h82 h82 = (h82) obj;
        if (this.f4953a == h82.f4953a && this.b == h82.b && this.c == h82.c && this.d == h82.d && Float.compare(this.e, h82.e) == 0 && Float.compare(this.f, h82.f) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + ym4.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, this.f4953a.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlurUiBean(id=");
        sb.append(this.f4953a);
        sb.append(", selectedIndex=");
        sb.append(this.b);
        sb.append(", circleProgress=");
        sb.append(this.c);
        sb.append(", linearProgress=");
        sb.append(this.d);
        sb.append(", circleLoadProgress=");
        sb.append(this.e);
        sb.append(", linearLoadProgress=");
        return tue.b(sb, this.f, ')');
    }

    public h82(BlurBeanId blurBeanId, int i, int i2, int i3, int i4) {
        blurBeanId = (i4 & 1) != 0 ? BlurBeanId.NONE : blurBeanId;
        i = (i4 & 2) != 0 ? 0 : i;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? 0 : i3;
        Intrinsics.checkNotNullParameter(blurBeanId, "id");
        this.f4953a = blurBeanId;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = 0.0f;
        this.f = 0.0f;
    }
}
