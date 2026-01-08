package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.support.dmp.aiask.AIAskContainer;
import com.oplus.support.dmp.aiask.widget.COUIAnimateTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewStrategies.kt */
/* loaded from: classes8.dex */
public final class n4j implements tmn {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<dmn, Unit> f7434a;

    public n4j(AIAskContainer.g.e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "onComplete");
        this.f7434a = e0Var;
    }

    @Override // com.oplus.aiunit.vision.tmn
    public final void a(dmn dmn) {
        Intrinsics.checkNotNullParameter(dmn, "viewHolder");
        ViewGroup.LayoutParams layoutParams = dmn.g.getLayoutParams();
        int i = layoutParams.width;
        COUIAnimateTextView cOUIAnimateTextView = dmn.g;
        if (i != -1) {
            layoutParams.width = -1;
            cOUIAnimateTextView.setLayoutParams(layoutParams);
        }
        wr4.j(0, dmn.d);
        wr4.j(0, dmn.e);
        lz0.a(8, dmn.f);
        wr4.j(8, dmn.i);
        wr4.j(0, dmn.j);
        cOUIAnimateTextView.u = dmn.h;
        wr4.j(0, cOUIAnimateTextView);
        this.f7434a.invoke(dmn);
    }
}
