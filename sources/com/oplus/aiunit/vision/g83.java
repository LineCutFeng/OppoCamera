package com.oplus.aiunit.vision;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CastSubViewModel.kt */
/* loaded from: classes8.dex */
public abstract class g83 implements gla, CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final uha f4457a;
    public final /* synthetic */ kmn b = new kmn();

    public g83(uha uha) {
        Intrinsics.checkNotNullParameter(uha, "pageViewModel");
        this.f4457a = uha;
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
    public final void onDestroy() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public final void onPause() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public final void onResume() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public void onStart() {
    }

    @Override // com.oplus.aiunit.vision.gla
    public void onStop() {
    }
}
