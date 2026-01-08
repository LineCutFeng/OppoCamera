package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: ParsingRecords.kt */
/* loaded from: classes8.dex */
public final class b2n {

    /* renamed from: a  reason: collision with root package name */
    public Object f2198a;
    public KClass<?> b;
    public boolean c;

    public b2n(Object obj, KClass<?> kClass, boolean z) {
        Intrinsics.checkNotNullParameter(kClass, "type");
        this.f2198a = obj;
        this.b = kClass;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2n)) {
            return false;
        }
        b2n b2n = (b2n) obj;
        if (Intrinsics.areEqual(this.f2198a, b2n.f2198a) && Intrinsics.areEqual(this.b, b2n.b) && this.c == b2n.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Object obj = this.f2198a;
        if (obj == null) {
            i = 0;
        } else {
            i = obj.hashCode();
        }
        int hashCode = this.b.hashCode();
        return Boolean.hashCode(this.c) + ((hashCode + (i * 31)) * 31);
    }

    public final String toString() {
        Object obj = this.f2198a;
        KClass<?> kClass = this.b;
        boolean z = this.c;
        StringBuilder sb = new StringBuilder("TypedValue(value=");
        sb.append(obj);
        sb.append(", type=");
        sb.append(kClass);
        sb.append(", isReference=");
        return c21.b(sb, z, ")");
    }
}
