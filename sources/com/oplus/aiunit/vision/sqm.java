package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformParams.kt */
/* loaded from: classes11.dex */
public final class sqm {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f10042a;
    public final Map<String, Object> b;

    public sqm(float[] fArr, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(fArr, "transMatrix");
        Intrinsics.checkNotNullParameter(map, "transUIData");
        this.f10042a = fArr;
        this.b = map;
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
        if (!Intrinsics.areEqual(sqm.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.params.TransformParams");
        sqm sqm = (sqm) obj;
        if (Arrays.equals(this.f10042a, sqm.f10042a) && Intrinsics.areEqual(this.b, sqm.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Arrays.hashCode(this.f10042a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformParams(transMatrix=");
        zd8.a(this.f10042a, sb, ", transUIData=");
        return q15.b(sb, this.b, ')');
    }
}
