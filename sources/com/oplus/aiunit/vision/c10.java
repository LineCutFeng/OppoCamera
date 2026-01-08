package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class c10 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2615a;
    public ea3 c;
    public boolean d;
    public final vn0<Bundle> b = new vn0<>(new Bundle());
    public final mt5 e = new mt5();
    public final b10 f = new b10(this);

    public c10(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.f2615a = baseActivity;
    }

    public final void a() {
        k3c.a(new StringBuilder("[destroy]:isDestroyed->"), this.d, "AiFilterDialogHelper", null);
        if (!this.d) {
            f10 f10 = f10.f3918a;
            f10.f(this.e);
            vn0<Bundle> vn0 = this.b;
            y2a y2a = vn0.c;
            if (y2a != null) {
                y2a.dismiss();
            }
            vn0.c = null;
            this.d = true;
        }
    }
}
