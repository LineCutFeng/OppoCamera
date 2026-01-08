package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VersionController.kt */
/* loaded from: classes9.dex */
public final class ebn {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3626a;
    public final j7a b;
    public int c = -1;
    public int d;
    public int e;
    public String f;

    public ebn(Context context, y6o y6o) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(y6o, "parser");
        this.f3626a = context;
        this.b = y6o;
    }

    public final void a(oq4 oq4) {
        StringBuilder sb = new StringBuilder("lastLoadVersion:");
        sb.append(this.c);
        sb.append(", localVersion:");
        d3c.a(sb, this.d, "VersionController", null);
        int i = this.d;
        int i2 = this.e;
        if (i > i2 && i != this.c) {
            oq4.a();
        } else if (i2 > i && i2 != this.c) {
            oq4.b();
            r8j.j(this.f3626a, null, "last_load_config_current_version", this.e);
        }
    }
}
