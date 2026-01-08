package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedBindingData.kt */
/* loaded from: classes8.dex */
public final class qw4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9194a;
    public final int b;

    public qw4(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f9194a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw4)) {
            return false;
        }
        qw4 qw4 = (qw4) obj;
        if (Intrinsics.areEqual(this.f9194a, qw4.f9194a) && this.b == qw4.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f9194a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Cover(filePath=");
        sb.append(this.f9194a);
        sb.append(", orientation=");
        return kj1.a(sb, this.b, ')');
    }
}
