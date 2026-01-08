package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.collagepage.ui.menu.CollageFloatActionBarViewBinder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class v94 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollageFloatActionBarViewBinder.FloatActionBarAdapter f11150a;
    public final /* synthetic */ oa4 b;

    public /* synthetic */ v94(CollageFloatActionBarViewBinder.FloatActionBarAdapter floatActionBarAdapter, oa4 oa4) {
        this.f11150a = floatActionBarAdapter;
        this.b = oa4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CollageFloatActionBarViewBinder.FloatActionBarAdapter floatActionBarAdapter = this.f11150a;
        Intrinsics.checkNotNullParameter(floatActionBarAdapter, "this$0");
        oa4 oa4 = this.b;
        Intrinsics.checkNotNullParameter(oa4, "$item");
        floatActionBarAdapter.b.invoke(oa4);
    }
}
