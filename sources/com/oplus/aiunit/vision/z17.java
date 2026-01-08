package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class z17 implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a27 f12802a;

    public /* synthetic */ z17(a27 a27) {
        this.f12802a = a27;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        a27 a27 = this.f12802a;
        Intrinsics.checkNotNullParameter(a27, "this$0");
        kg8.e("EliminatePermissionObserver", "[create] focusChang:" + z, null);
        if (z) {
            a27.a();
        }
    }
}
