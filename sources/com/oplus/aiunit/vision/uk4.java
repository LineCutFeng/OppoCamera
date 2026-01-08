package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorPickerItemData.kt */
/* loaded from: classes11.dex */
public final class uk4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f10842a;
    public final Drawable b;
    public final Object c;

    public uk4() {
        this(null, 0, null);
    }

    public final boolean equals(Object obj) {
        uk4 uk4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof uk4) && this.f10842a == (uk4 = (uk4) obj).f10842a && Intrinsics.areEqual(this.c, uk4.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = this.f10842a * 31;
        Object obj = this.c;
        if (obj != null) {
            i = obj.hashCode();
        } else {
            i = 0;
        }
        return i2 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorPickerItemData(color=");
        sb.append(this.f10842a);
        sb.append(", drawable=");
        sb.append(this.b);
        sb.append(", tag=");
        return hsd.a(sb, this.c, ')');
    }

    public uk4(Object obj, int i, Drawable drawable) {
        this.f10842a = i;
        this.b = drawable;
        this.c = obj;
    }
}
