package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterEntry.kt */
/* loaded from: classes10.dex */
public final class e10 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3500a;
    public final String b;
    public final Bitmap c;

    public e10(Bitmap bitmap, int i, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f3500a = i;
        this.b = str;
        this.c = bitmap;
    }

    public final boolean equals(Object obj) {
        e10 e10;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof e10) && this.f3500a == (e10 = (e10) obj).f3500a && Intrinsics.areEqual(this.b, e10.b) && Intrinsics.areEqual(this.c, e10.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, Integer.hashCode(this.f3500a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiFilterEntry(id=");
        sb.append(this.f3500a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", bitmap=");
        return lg2.b(sb, this.c, ')');
    }
}
