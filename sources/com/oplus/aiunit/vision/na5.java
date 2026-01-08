package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultInvoker.kt */
/* loaded from: classes11.dex */
public final class na5 extends gq1 {

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f7508a;

    public na5(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.f7508a = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.gq1
    public final RectF l() {
        Lazy lazy = v3n.f11090a;
        kw6.t(this.f7508a.k());
        return v3n.b(true, false);
    }
}
