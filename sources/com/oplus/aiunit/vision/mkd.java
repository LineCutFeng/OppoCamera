package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NodeData.kt */
/* loaded from: classes9.dex */
public final class mkd {

    /* renamed from: a  reason: collision with root package name */
    public final int f7213a = 0;
    public final int[] b;
    public final int c;

    public mkd(int i, int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "storageConfig");
        this.b = iArr;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(mkd.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilityapt.annotations.NodeData");
        mkd mkd = (mkd) obj;
        if (this.f7213a == mkd.f7213a && Arrays.equals(this.b, mkd.b) && this.c == mkd.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.b) + (this.f7213a * 31)) * 31) + this.c;
    }

    public final String toString() {
        String arrays = Arrays.toString(this.b);
        StringBuilder sb = new StringBuilder("NodeData(configType=");
        y8b.a(sb, this.f7213a, ", storageConfig=", arrays, ", dataType=");
        return cic.a(sb, this.c, ")");
    }
}
