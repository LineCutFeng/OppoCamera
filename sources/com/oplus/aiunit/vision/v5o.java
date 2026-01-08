package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WorkerSession.kt */
/* loaded from: classes10.dex */
public final class v5o implements ecb<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<fcb, Object> f11110a;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.fcb, java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    public v5o(Function1<? super fcb, Object> function1) {
        this.f11110a = function1;
    }

    @Override // com.oplus.aiunit.vision.ecb
    public final Object e(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        return this.f11110a.invoke(fcb);
    }
}
