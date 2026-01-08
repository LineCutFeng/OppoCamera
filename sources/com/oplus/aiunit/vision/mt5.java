package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hm4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiFilterDialogHelper.kt */
/* loaded from: classes10.dex */
public final class mt5 implements hm4.a {

    /* renamed from: a  reason: collision with root package name */
    public et5 f7323a;
    public y2b b;
    public Integer c;

    @Override // com.oplus.aiunit.vision.hm4.a
    public final void a() {
        et5 et5 = this.f7323a;
        if (et5 != null) {
            f10 f10 = f10.f3918a;
            et5.b(f10.a());
        }
    }

    @Override // com.oplus.aiunit.vision.hm4.a
    public final void b(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        et5 et5 = this.f7323a;
        if (et5 != null) {
            et5.c(c5i);
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void c(c5i c5i) {
        long j;
        Intrinsics.checkNotNullParameter(c5i, "code");
        kg8.e("AiFilterDialogHelper", "onSourceCheckFail->" + this.b, null);
        if (this.b == null) {
            j = 1000;
        } else {
            j = 0;
        }
        t3c.a().postDelayed(new o4(1, this, c5i), j);
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onProgress(int i) {
        et5 et5 = this.f7323a;
        if (et5 != null) {
            et5.a(i);
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onSuccess() {
        y2b y2b = this.b;
        if (y2b != null) {
            y2b.a();
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onCancel() {
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onStart() {
    }
}
