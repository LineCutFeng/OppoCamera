package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PagingLogger.kt */
/* loaded from: classes9.dex */
public class jqe {

    /* renamed from: a  reason: collision with root package name */
    public final k12 f6003a = new k12();

    public final void a(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        this.f6003a.c(str, th, function0);
    }

    public final void b(String str, Throwable th, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        this.f6003a.e(str, th, function0);
    }
}
