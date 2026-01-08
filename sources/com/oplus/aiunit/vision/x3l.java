package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeederCurveInfo.kt */
/* loaded from: classes11.dex */
public final class x3l {

    /* renamed from: a  reason: collision with root package name */
    public final String f11957a;
    public final String b;
    public final String c;
    public final int d;
    public final Drawable e;
    public boolean f = false;

    public x3l(String str, String str2, String str3, int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "speedCurveRawData");
        Intrinsics.checkNotNullParameter(str3, "imagePath");
        Intrinsics.checkNotNullParameter(drawable, "imageDrawable");
        this.f11957a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = drawable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3l)) {
            return false;
        }
        x3l x3l = (x3l) obj;
        if (Intrinsics.areEqual(this.f11957a, x3l.f11957a) && Intrinsics.areEqual(this.b, x3l.b) && Intrinsics.areEqual(this.c, x3l.c) && this.d == x3l.d && Intrinsics.areEqual(this.e, x3l.e) && this.f == x3l.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.d, nl.b(this.c, nl.b(this.b, this.f11957a.hashCode() * 31, 31), 31), 31);
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + a2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpeederCurveInfo(name=");
        sb.append(this.f11957a);
        sb.append(", speedCurveRawData=");
        sb.append(this.b);
        sb.append(", imagePath=");
        sb.append(this.c);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", imageDrawable=");
        sb.append(this.e);
        sb.append(", isSelected=");
        return lg2.c(sb, this.f, ')');
    }
}
