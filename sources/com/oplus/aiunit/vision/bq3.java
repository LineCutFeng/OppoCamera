package com.oplus.aiunit.vision;

import android.view.View;

/* compiled from: CloudQuickClickListener.java */
/* loaded from: classes6.dex */
public abstract class bq3 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public long f2466a;

    public abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long currentTimeMillis = System.currentTimeMillis();
        StringBuilder a2 = gq.a("onClick currentTimeMillis:", currentTimeMillis, ",lastClickTime:");
        a2.append(this.f2466a);
        el3.d("CloudQuickClickListener", a2.toString());
        if (Math.abs(currentTimeMillis - this.f2466a) >= 800) {
            this.f2466a = currentTimeMillis;
            a(view);
            return;
        }
        el3.b("CloudQuickClickListener", "Click too fast not response!!!");
    }
}
