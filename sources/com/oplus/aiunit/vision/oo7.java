package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IFaceScanAbility.kt */
/* loaded from: classes9.dex */
public final class oo7 {

    /* renamed from: a  reason: collision with root package name */
    public final List<Rect> f8137a;
    public final int b;

    public oo7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo7)) {
            return false;
        }
        oo7 oo7 = (oo7) obj;
        if (Intrinsics.areEqual(this.f8137a, oo7.f8137a) && this.b == oo7.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        List<Rect> list = this.f8137a;
        if (list == null) {
            i = 0;
        } else {
            i = list.hashCode();
        }
        return Integer.hashCode(this.b) + (i * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceRectResult(rectList=");
        sb.append(this.f8137a);
        sb.append(", resultCode=");
        return kj1.a(sb, this.b, ')');
    }

    public /* synthetic */ oo7(int i) {
        this(null, 0);
    }

    public oo7(List<Rect> list, int i) {
        this.f8137a = list;
        this.b = i;
    }
}
