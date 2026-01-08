package com.oplus.aiunit.vision;

import android.view.View;
import androidx.annotation.MainThread;
import com.oplus.gallery.photo_page.ui.section.details.widget.OverlayConstraintLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ITraversalStagger.kt */
/* loaded from: classes10.dex */
public abstract class ay1 implements woa {

    /* renamed from: a  reason: collision with root package name */
    public final View f2140a;
    public boolean b;
    public boolean c;

    public ay1(OverlayConstraintLayout overlayConstraintLayout) {
        Intrinsics.checkNotNullParameter(overlayConstraintLayout, "view");
        this.f2140a = overlayConstraintLayout;
    }

    @Override // com.oplus.aiunit.vision.woa
    @MainThread
    public final void a(Function0 function0, OverlayConstraintLayout.a aVar) {
        Intrinsics.checkNotNullParameter(function0, "onForbidDrawCallback");
        Intrinsics.checkNotNullParameter(aVar, "onAllowDrawCallback");
        if (((up4) this).e.f5719a.invoke().booleanValue()) {
            this.c = false;
            aVar.invoke();
            return;
        }
        this.c = true;
        function0.invoke();
    }

    @Override // com.oplus.aiunit.vision.woa
    public final boolean b() {
        boolean z;
        boolean z2;
        boolean z3 = this.b;
        View view = this.f2140a;
        if (z3 && ((up4) this).d.f5719a.invoke().booleanValue()) {
            view.requestLayout();
            z = true;
        } else {
            z = false;
        }
        if (this.c && ((up4) this).e.f5719a.invoke().booleanValue()) {
            view.invalidate();
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.woa
    public final boolean c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.woa
    public final boolean d() {
        return this.b;
    }

    public final void e(woa woa) {
        Intrinsics.checkNotNullParameter(woa, "other");
        this.b = woa.d();
        this.c = woa.c();
    }
}
