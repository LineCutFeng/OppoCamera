package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IGroupPhotoAbility.kt */
/* loaded from: classes9.dex */
public final class in7 {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f5560a;
    public final byte[] b;

    public in7(byte[] bArr, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(bArr, "data");
        this.f5560a = rect;
        this.b = bArr;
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
        if (!Intrinsics.areEqual(in7.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.groupphoto.FaceData");
        in7 in7 = (in7) obj;
        if (Intrinsics.areEqual(this.f5560a, in7.f5560a) && Arrays.equals(this.b, in7.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (this.f5560a.hashCode() * 31);
    }

    public final String toString() {
        return "FaceData(rect=" + this.f5560a + ", data=" + Arrays.toString(this.b) + ')';
    }
}
