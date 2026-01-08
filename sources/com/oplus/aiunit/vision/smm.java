package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackExt.kt */
/* loaded from: classes11.dex */
public final class smm implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f9997a;

    public smm(Function0 function0) {
        this.f9997a = function0;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        Intrinsics.checkExpressionValueIsNotNull(this.f9997a.invoke(), "invoke(...)");
    }
}
