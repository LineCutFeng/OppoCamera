package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: DebugBean.java */
/* loaded from: classes11.dex */
public final class h85 extends imm {
    public final boolean d;

    public h85(Context context, boolean z) {
        super(context);
        this.d = false;
        this.d = z;
        this.b.put("debug", Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.imm
    public final int b() {
        return 1009;
    }

    public final String toString() {
        return c21.b(new StringBuilder("type is :1009\nflag is :"), this.d, "\n");
    }
}
