package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class zao {

    /* renamed from: a  reason: collision with root package name */
    public final String f12914a;
    public final int b;
    public final Map<String, String> c;

    public zao(String str, int i, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        this.f12914a = str;
        this.b = i;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zao)) {
            return false;
        }
        zao zao = (zao) obj;
        if (Intrinsics.areEqual(this.f12914a, zao.f12914a) && this.b == zao.b && Intrinsics.areEqual(this.c, zao.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, this.f12914a.hashCode() * 31, 31);
        Map<String, String> map = this.c;
        if (map == null) {
            i = 0;
        } else {
            i = map.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardAction(widgetCode=");
        sb.append(this.f12914a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", param=");
        return q15.b(sb, this.c, ')');
    }
}
