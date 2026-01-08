package com.oplus.aiunit.vision;

import android.window.OnBackInvokedCallback;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class sim implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f9946a;

    public /* synthetic */ sim(Runnable runnable) {
        this.f9946a = runnable;
    }

    public final void onBackInvoked() {
        this.f9946a.run();
    }
}
