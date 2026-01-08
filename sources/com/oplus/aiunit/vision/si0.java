package com.oplus.aiunit.vision;

import android.widget.PopupWindow;
import com.oplus.gallery.albumsetpage.allalbum.ui.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class si0 implements PopupWindow.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f9934a;
    public final /* synthetic */ ti0 b;

    public /* synthetic */ si0(d dVar, ti0 ti0) {
        this.f9934a = dVar;
        this.b = ti0;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        Function0 function0 = this.f9934a;
        Intrinsics.checkNotNullParameter(function0, "$popupWindowDismissListener");
        ti0 ti0 = this.b;
        Intrinsics.checkNotNullParameter(ti0, "this$0");
        function0.invoke();
        a92 a92 = ti0.f;
        if (a92 == null) {
            return;
        }
        if (nj1.b()) {
            a92.a(80.0f, 0.0f, new v82(a92)).addListener(new w82(a92));
            a92.c();
            return;
        }
        a92.b(1.0f, 0.0f).addListener(new x82(a92));
    }
}
