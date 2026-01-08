package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.coui.appcompat.toolbar.COUIToolbar;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoIsolationTopMenu.kt */
/* loaded from: classes9.dex */
public final class bxf extends Lambda implements Function1<COUIToolbar, Unit> {
    final /* synthetic */ List<Integer> $menuResId;
    final /* synthetic */ axf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bxf(axf axf, List<Integer> list) {
        super(1);
        this.this$0 = axf;
        this.$menuResId = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(COUIToolbar cOUIToolbar) {
        invoke(cOUIToolbar);
        return Unit.INSTANCE;
    }

    public final void invoke(COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "it");
        axf axf = this.this$0;
        if (Intrinsics.areEqual(this.$menuResId, axf.e)) {
            FrameLayout e = axf.e();
            ViewParent parent = cOUIToolbar.getParent();
            if (!Intrinsics.areEqual(e, parent != null ? parent.getParent() : null)) {
                FrameLayout e2 = axf.e();
                if (e2 != null) {
                    e2.removeAllViews();
                }
                FrameLayout e3 = axf.e();
                if (e3 != null) {
                    ViewParent parent2 = cOUIToolbar.getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                    e3.addView((View) parent2, -1, -2);
                }
                cOUIToolbar.setOnMenuItemClickListener(new nok(axf));
                pia pia = axf.b;
                if (pia != null) {
                    pia.a(cOUIToolbar);
                    pia.b(cOUIToolbar);
                    pia.d(cOUIToolbar);
                    pia.e();
                }
            }
        }
        this.this$0.g.compareAndSet(true, false);
    }
}
