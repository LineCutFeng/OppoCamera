package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.App;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: App.kt */
/* loaded from: classes5.dex */
public final class n01 extends Lambda implements Function0<Unit> {
    final /* synthetic */ App this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n01(App app) {
        super(0);
        this.this$0 = app;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.registerActivityLifecycleCallbacks(nt.f7752a);
    }
}
