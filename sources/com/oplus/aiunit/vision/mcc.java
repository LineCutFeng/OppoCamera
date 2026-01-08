package com.oplus.aiunit.vision;

import android.window.OnBackInvokedCallback;
import com.google.android.material.motion.MaterialBackHandler;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class mcc implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialBackHandler f7119a;

    public /* synthetic */ mcc(MaterialBackHandler materialBackHandler) {
        this.f7119a = materialBackHandler;
    }

    public final void onBackInvoked() {
        this.f7119a.handleBackInvoked();
    }
}
