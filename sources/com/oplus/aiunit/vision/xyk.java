package com.oplus.aiunit.vision;

import android.widget.ImageView;
import com.oplus.support.dmp.aiask.widget.COUIAnimateTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewStrategies.kt */
/* loaded from: classes8.dex */
public final class xyk implements tmn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12328a;
    public final Function1<dmn, Unit> b;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.dmn, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public xyk(boolean z, Function1<? super dmn, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onComplete");
        this.f12328a = z;
        this.b = function1;
    }

    @Override // com.oplus.aiunit.vision.tmn
    public final void a(dmn dmn) {
        int i;
        Intrinsics.checkNotNullParameter(dmn, "viewHolder");
        wr4.j(0, dmn.d);
        wr4.j(0, dmn.e);
        if (this.f12328a) {
            i = 0;
        } else {
            i = 8;
        }
        lz0.a(i, dmn.f);
        wr4.j(8, dmn.i);
        wr4.j(8, dmn.h);
        COUIAnimateTextView cOUIAnimateTextView = dmn.g;
        ImageView imageView = cOUIAnimateTextView.u;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        cOUIAnimateTextView.u = null;
        cOUIAnimateTextView.setTextIsSelectable(false);
        this.b.invoke(dmn);
    }
}
