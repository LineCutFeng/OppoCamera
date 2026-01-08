package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeInfo.kt */
/* loaded from: classes11.dex */
public final class m9m {

    /* renamed from: a  reason: collision with root package name */
    public final dnd f7093a;
    public List<String> b;
    public final long c;

    @JvmOverloads
    public m9m() {
        throw null;
    }

    public m9m(cnd cnd, long j) {
        this.c = j;
        this.f7093a = cnd;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || (!Intrinsics.areEqual(m9m.class, obj.getClass()))) {
            return false;
        }
        m9m m9m = (m9m) obj;
        if (this.c != m9m.c || !Intrinsics.areEqual(this.f7093a, m9m.f7093a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f7093a.hashCode() + (((int) this.c) * 31);
    }
}
