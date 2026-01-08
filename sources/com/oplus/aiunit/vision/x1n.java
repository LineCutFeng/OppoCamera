package com.oplus.aiunit.vision;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SimpleAnimaScene.kt */
@SourceDebugExtension({"SMAP\nSimpleAnimaScene.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleAnimaScene.kt\ncom/oplus/support/dmp/aiask/anima/TvToResultAnimaScene$doOnLayoutWithTimeout$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,560:1\n1#2:561\n*E\n"})
/* loaded from: classes8.dex */
public final class x1n implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y1n f11939a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Function0<Unit> c;

    public x1n(View view, y1n y1n, v1n v1n) {
        this.f11939a = y1n;
        this.b = view;
        this.c = v1n;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Handler handler;
        y1n y1n = this.f11939a;
        cu6 cu6 = y1n.s;
        if (!(cu6 == null || (handler = y1n.r) == null)) {
            handler.removeCallbacks(cu6);
        }
        ViewTreeObserver viewTreeObserver = this.b.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        this.c.invoke();
    }
}
