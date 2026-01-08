package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IRendererLifecycleObserver.kt */
/* loaded from: classes8.dex */
public final class lsi implements vja {

    /* renamed from: a  reason: collision with root package name */
    public final vja f6903a;

    public lsi(zv5<? extends View, ? extends Drawable> zv5) {
        vja vja;
        Intrinsics.checkNotNullParameter(zv5, "drawableRenderer");
        if (zv5 instanceof vja) {
            vja = (vja) zv5;
        } else {
            vja = null;
        }
        this.f6903a = vja;
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void e() {
        vja vja = this.f6903a;
        if (vja != null) {
            vja.e();
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void m() {
        vja vja = this.f6903a;
        if (vja != null) {
            vja.m();
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void u(boolean z) {
        vja vja = this.f6903a;
        if (vja != null) {
            vja.u(z);
        }
    }
}
