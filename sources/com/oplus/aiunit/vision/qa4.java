package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pa4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageFloatMenuItem.kt */
/* loaded from: classes8.dex */
public final class qa4 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8885a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final pa4 e;

    public qa4() {
        this(false, false, null, null, 31);
    }

    public final boolean equals(Object obj) {
        qa4 qa4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qa4) && this.f8885a == (qa4 = (qa4) obj).f8885a && this.b == qa4.b && this.c == qa4.c && Intrinsics.areEqual(this.d, qa4.d) && Intrinsics.areEqual(this.e, qa4.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f8885a) * 31, 31), 31);
        String str = this.d;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return this.e.hashCode() + ((a2 + i) * 31);
    }

    public final String toString() {
        return "CollageFloatMenuItemState(isSupport=" + this.f8885a + ", isEnabled=" + this.b + ", isSelected=" + this.c + ", disableMessage=" + this.d + ", downloadState=" + this.e + ')';
    }

    public qa4(boolean z, boolean z2, String str, pa4 pa4, int i) {
        boolean z3 = true;
        z = (i & 1) != 0 ? true : z;
        z3 = (i & 2) == 0 ? false : z3;
        z2 = (i & 4) != 0 ? false : z2;
        str = (i & 8) != 0 ? null : str;
        pa4 = (i & 16) != 0 ? new pa4.b() : pa4;
        Intrinsics.checkNotNullParameter(pa4, "downloadState");
        this.f8885a = z;
        this.b = z3;
        this.c = z2;
        this.d = str;
        this.e = pa4;
    }
}
