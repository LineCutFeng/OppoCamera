package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.ld6;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class xle implements haa, ld6.b, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f12174a;

    public /* synthetic */ xle(Object obj) {
        this.f12174a = obj;
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.d5.invoke$lambda$0((jle) this.f12174a);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return lda.b("cpc close: ", (String) this.f12174a);
    }

    @Override // com.oplus.aiunit.vision.ld6.b
    public final void onAnimationEnd() {
        rc6 rc6;
        r86 r86;
        BaseActivity baseActivity;
        zaa V0;
        oma F0;
        uc6 uc6 = (uc6) this.f12174a;
        Intrinsics.checkNotNullParameter(uc6, "this$0");
        q8h q8h = uc6.d;
        if (!(q8h == null || (F0 = q8h.F0()) == null)) {
            F0.a(1);
        }
        q8h q8h2 = uc6.d;
        if (!(q8h2 == null || (V0 = q8h2.V0()) == null)) {
            V0.setVisibility(1);
        }
        zd6 zd6 = uc6.p;
        PhotoEditorView photoEditorView = zd6.c;
        photoEditorView.g0(false);
        photoEditorView.V = false;
        uc6.c0.set(false);
        if (zd6 instanceof rc6) {
            rc6 = (rc6) zd6;
        } else {
            rc6 = null;
        }
        if (!(rc6 == null || (r86 = rc6.b) == null || (baseActivity = r86.c) == null)) {
            baseActivity.t();
        }
        zd6.S(false);
    }
}
