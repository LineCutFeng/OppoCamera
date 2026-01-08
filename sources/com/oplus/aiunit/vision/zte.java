package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PasserbyListener.kt */
/* loaded from: classes10.dex */
public final class zte {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f13133a;
    public final Bitmap b;
    public final List<vkb> c;

    public zte(Bitmap bitmap, List list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "layersInfo");
        this.f13133a = z;
        this.b = bitmap;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        zte zte;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zte) && this.f13133a == (zte = (zte) obj).f13133a && Intrinsics.areEqual(this.b, zte.b) && Intrinsics.areEqual(this.c, zte.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Boolean.hashCode(this.f13133a) * 31;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        return this.c.hashCode() + ((hashCode + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PasserbyLayers(hasPasserby=");
        sb.append(this.f13133a);
        sb.append(", allMask=");
        sb.append(this.b);
        sb.append(", layersInfo=");
        return irl.a(sb, this.c, ')');
    }
}
