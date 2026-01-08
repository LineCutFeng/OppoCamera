package com.oplus.aiunit.vision;

import android.os.DeadObjectException;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.ld6;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.standard_lib.ui.panel.ViewFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class nf5 implements ViewFragment.a, haa, ld6.b, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f7574a;

    public /* synthetic */ nf5(Object obj) {
        this.f7574a = obj;
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.e5.invoke$lambda$0((jle) this.f7574a);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return "insert DeadObjectException:" + ((DeadObjectException) this.f7574a);
    }

    @Override // com.oplus.aiunit.vision.ld6.b
    public final void onAnimationEnd() {
        BaseActivity r0;
        Integer num;
        uc6 uc6 = (uc6) this.f7574a;
        Intrinsics.checkNotNullParameter(uc6, "this$0");
        uc6.C = true;
        uc6.G();
        q8h q8h = uc6.d;
        if (q8h != null && (r0 = q8h.r0()) != null && (num = uc6.Z) != null) {
            r0.y(num.intValue());
        }
    }
}
