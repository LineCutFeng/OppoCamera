package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: AppStartBean.java */
/* loaded from: classes11.dex */
public final class b51 extends imm {
    public final String d;

    public b51(Context context, String str) {
        super(context);
        this.d = "0";
        this.d = str;
        a("loginTime", str);
    }

    @Override // com.oplus.aiunit.vision.imm
    public final int b() {
        return 1000;
    }

    public final String toString() {
        return vdo.a(new StringBuilder("loginTime is :"), this.d, "\n");
    }
}
