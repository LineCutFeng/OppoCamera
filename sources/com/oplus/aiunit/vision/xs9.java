package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.view.Display;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrSdrManager.kt */
@SuppressLint({"NewApi"})
/* loaded from: classes6.dex */
public final class xs9 implements uba {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f12248a;

    public xs9(boolean z, Display display) {
        this.f12248a = LazyKt.lazy(new ws9(z, display));
    }

    @Override // com.oplus.aiunit.vision.uba
    public final Integer a() {
        return ((uba) this.f12248a.getValue()).a();
    }

    @Override // com.oplus.aiunit.vision.uba
    public final void b(vba vba) {
        Intrinsics.checkNotNullParameter(vba, "listener");
        ((uba) this.f12248a.getValue()).b(vba);
    }

    @Override // com.oplus.aiunit.vision.uba
    public final void c(vba vba) {
        Intrinsics.checkNotNullParameter(vba, "listener");
        ((uba) this.f12248a.getValue()).c(vba);
    }

    @Override // com.oplus.aiunit.vision.uba
    public final boolean d() {
        return ((uba) this.f12248a.getValue()).d();
    }
}
