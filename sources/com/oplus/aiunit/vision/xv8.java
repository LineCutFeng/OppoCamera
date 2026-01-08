package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.support.dmp.aiask.widget.COUIAnimateTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewStrategies.kt */
/* loaded from: classes8.dex */
public final class xv8 implements tmn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12285a;
    public final Function1<dmn, Unit> b;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.dmn, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public xv8(boolean z, Function1<? super dmn, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onComplete");
        this.f12285a = z;
        this.b = function1;
    }

    @Override // com.oplus.aiunit.vision.tmn
    public final void a(dmn dmn) {
        Intrinsics.checkNotNullParameter(dmn, "viewHolder");
        ViewGroup.LayoutParams layoutParams = dmn.g.getLayoutParams();
        boolean z = this.f12285a;
        COUIAnimateTextView cOUIAnimateTextView = dmn.g;
        if (z && layoutParams.width != -2) {
            layoutParams.width = -2;
            cOUIAnimateTextView.setLayoutParams(layoutParams);
        } else if (!z && layoutParams.width != -1) {
            layoutParams.width = -1;
            cOUIAnimateTextView.setLayoutParams(layoutParams);
        }
        wr4.j(0, dmn.d);
        wr4.j(0, dmn.e);
        int i = 8;
        lz0.a(8, dmn.f);
        if (z) {
            i = 0;
        }
        wr4.j(i, dmn.i);
        wr4.j(0, dmn.j);
        wr4.j(0, cOUIAnimateTextView);
        cOUIAnimateTextView.u = dmn.h;
        this.b.invoke(dmn);
    }
}
