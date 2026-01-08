package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kbd;
import java.util.HashMap;

/* compiled from: DownloadSend.java */
/* loaded from: classes9.dex */
public final class ut5 implements kbd.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vt5 f10968a;

    public ut5(vt5 vt5) {
        this.f10968a = vt5;
    }

    public final void a(HashMap hashMap, ct5 ct5, y6i y6i) {
        long currentTimeMillis = System.currentTimeMillis();
        kg8.e("DownloadSend", "task start", null);
        fhd b = fhd.b();
        vt5 vt5 = this.f10968a;
        b.a(vt5.g, hashMap, vt5.i, new hb5(), new sei(vt5.l, ct5.d + ct5.f, ct5, new st5(y6i), new tt5(this)));
        xn.c(currentTimeMillis, new StringBuilder("task end: "), "DownloadSend", null);
    }
}
