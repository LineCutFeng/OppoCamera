package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchEntry.kt */
/* loaded from: classes9.dex */
public final class djj {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3307a;
    public boolean c;
    public boolean d;
    public String[] e;
    public String f;
    public String g;
    public wij i;
    public int b = -1;
    public int h = -1;

    public djj(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3307a = context;
        this.i = new wij(context);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof djj) && Intrinsics.areEqual(this.f3307a, ((djj) obj).f3307a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3307a.hashCode();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SearchEntry(searchType=");
        sb.append(this.b);
        sb.append(", searchOcrQuery=");
        sb.append(this.c);
        sb.append(", searchForceQuery=");
        sb.append(this.d);
        sb.append(", searchKeywords=");
        String[] strArr = this.e;
        if (strArr != null) {
            str = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", searchKeyword=");
        sb.append(this.f);
        sb.append(", searchGroupId=");
        sb.append(this.g);
        sb.append(", searchLabelId=");
        return kj1.a(sb, this.h, ')');
    }
}
