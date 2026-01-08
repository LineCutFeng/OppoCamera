package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ComponentMeta.kt */
@SourceDebugExtension({"SMAP\nComponentMeta.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentMeta.kt\ncom/oplus/gallery/router_lib/meta/ComponentMeta\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
/* loaded from: classes10.dex */
public final class xn4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f12195a;
    public final String b;

    public xn4(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.f12195a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xn4)) {
            return false;
        }
        xn4 xn4 = (xn4) obj;
        if (Intrinsics.areEqual(this.f12195a, xn4.f12195a) && Intrinsics.areEqual(this.b, xn4.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f12195a.hashCode() * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ComponentMeta(key='");
        sb.append(this.f12195a);
        sb.append("', clazz=");
        return q15.a(sb, this.b, ')');
    }
}
