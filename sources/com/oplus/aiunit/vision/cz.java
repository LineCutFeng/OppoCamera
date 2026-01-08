package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiCompositionResult.kt */
/* loaded from: classes10.dex */
public final class cz {

    /* renamed from: a  reason: collision with root package name */
    public final int f3050a;
    public final int b;
    public final String c;
    public Bitmap d;
    public final float e;
    public final float f;
    public final float g;
    public final List<zw> h;

    public cz(int i, int i2, String str, Bitmap bitmap, float f, float f2, float f3, List<zw> list) {
        Intrinsics.checkNotNullParameter(list, "cropInfoList");
        this.f3050a = i;
        this.b = i2;
        this.c = str;
        this.d = bitmap;
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.h = list;
    }

    public final boolean equals(Object obj) {
        cz czVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof cz) && this.f3050a == (czVar = (cz) obj).f3050a && this.b == czVar.b && Intrinsics.areEqual(this.c, czVar.c) && Intrinsics.areEqual(this.d, czVar.d) && Float.compare(this.e, czVar.e) == 0 && Float.compare(this.f, czVar.f) == 0 && Float.compare(this.g, czVar.g) == 0 && Intrinsics.areEqual(this.h, czVar.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, Integer.hashCode(this.f3050a) * 31, 31);
        int i2 = 0;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        }
        return this.h.hashCode() + ym4.a(this.g, ym4.a(this.f, ym4.a(this.e, (i3 + i2) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiCompositionResult(code=");
        sb.append(this.f3050a);
        sb.append(", specificCode=");
        sb.append(this.b);
        sb.append(", msg=");
        sb.append(this.c);
        sb.append(", bitmap=");
        sb.append(this.d);
        sb.append(", rotation=");
        sb.append(this.e);
        sb.append(", tiltX=");
        sb.append(this.f);
        sb.append(", tiltY=");
        sb.append(this.g);
        sb.append(", cropInfoList=");
        return irl.a(sb, this.h, ')');
    }
}
