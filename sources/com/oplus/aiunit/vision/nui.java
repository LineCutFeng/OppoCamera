package com.oplus.aiunit.vision;

import com.heytap.common.bean.BoolConfig;
import com.heytap.common.bean.ConnectMode;
import com.heytap.common.bean.ReUseMode;
import com.heytap.trace.TraceLevel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RequestAttachInfo.kt */
/* loaded from: classes6.dex */
public final class nui {

    /* renamed from: a  reason: collision with root package name */
    public final an9 f7782a;
    public final bn9 b;
    public final cn9 c;
    public int d;
    public final boolean e;
    public final TraceLevel f;
    public final BoolConfig g;
    public final BoolConfig h;
    public final BoolConfig i;
    public String j;

    public nui() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nui) || !Intrinsics.areEqual(this.j, ((nui) obj).j)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.j;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return vdo.a(new StringBuilder("RequestAttachInfo(targetIp="), this.j, ")");
    }

    public nui(int i) {
        Intrinsics.checkNotNullParameter("", "targetIp");
        this.j = "";
        this.f7782a = new an9();
        this.b = new bn9();
        this.c = new cn9();
        this.e = true;
        this.f = TraceLevel.DEFAULT;
        ReUseMode reUseMode = ReUseMode.ALL;
        ConnectMode connectMode = ConnectMode.TCP;
        BoolConfig boolConfig = BoolConfig.NONE;
        this.g = boolConfig;
        this.h = boolConfig;
        this.i = boolConfig;
    }
}
