package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.albumsetpage.cardcase.ui.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class i63 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f5363a;

    public /* synthetic */ i63(b bVar) {
        this.f5363a = bVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Function0<Unit> function0;
        b bVar = this.f5363a;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        if (view.getHeight() != i8 - i6 && (function0 = bVar.j) != null) {
            function0.invoke();
        }
    }
}
