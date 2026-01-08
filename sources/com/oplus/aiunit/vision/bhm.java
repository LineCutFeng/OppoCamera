package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ahm;

/* compiled from: TimeoutDefect.kt */
/* loaded from: classes9.dex */
public final class bhm extends ahm.a {
    public final /* synthetic */ String b;
    public final /* synthetic */ long c = 2000;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bhm(String str, String str2) {
        super(str, str2);
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = new StringBuilder("logTimeOut, Thread Id={");
        sb.append(this.b);
        sb.append("}, tag={");
        sb.append(this.f1935a);
        sb.append("} spend more than {");
        kg8.e("TimeoutDefect", tmc.a(sb, this.c, "}ms"), null);
    }
}
