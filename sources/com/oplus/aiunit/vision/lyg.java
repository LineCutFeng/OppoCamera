package com.oplus.aiunit.vision;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: PhotoSubViewModel.kt */
/* loaded from: classes7.dex */
public abstract class lyg implements gla, CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final uha f6971a;
    public final /* synthetic */ kmn b = new kmn();

    public lyg(uha uha) {
        Intrinsics.checkNotNullParameter(uha, "pageViewModel");
        this.f6971a = uha;
    }

    @Override // com.oplus.aiunit.vision.gla
    public void d() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override // com.oplus.aiunit.vision.gla
    public void b() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public void onCreate() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public void onPause() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public void onResume() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public void onStart() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public void onStop() {
    }
}
