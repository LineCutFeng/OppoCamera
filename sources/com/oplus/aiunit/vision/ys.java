package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionSendItemInfo.kt */
/* loaded from: classes10.dex */
public final class ys {

    /* renamed from: a  reason: collision with root package name */
    public String f12689a;
    public final String b;
    public final Drawable c;
    public final String d;
    public final ResolveInfo e;
    public boolean f = false;

    public ys(String str, String str2, Drawable drawable, String str3, ResolveInfo resolveInfo) {
        Intrinsics.checkNotNullParameter(str3, "itemTag");
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        this.f12689a = str;
        this.b = str2;
        this.c = drawable;
        this.d = str3;
        this.e = resolveInfo;
    }

    public final boolean a() {
        if (this.f12689a == null && this.b == null && this.c == null) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys)) {
            return false;
        }
        ys ysVar = (ys) obj;
        if (Intrinsics.areEqual(this.f12689a, ysVar.f12689a) && Intrinsics.areEqual(this.b, ysVar.b) && Intrinsics.areEqual(this.c, ysVar.c) && Intrinsics.areEqual(this.d, ysVar.d) && Intrinsics.areEqual(this.e, ysVar.e) && this.f == ysVar.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        String str = this.f12689a;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Drawable drawable = this.c;
        if (drawable != null) {
            i3 = drawable.hashCode();
        }
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + nl.b(this.d, (i5 + i3) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActionSendItemInfo(label=");
        sb.append(this.f12689a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", itemTag=");
        sb.append(this.d);
        sb.append(", resolveInfo=");
        sb.append(this.e);
        sb.append(", isPinned=");
        return lg2.c(sb, this.f, ')');
    }
}
