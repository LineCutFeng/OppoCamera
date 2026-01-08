package com.oplus.gallery.cobox.systemdependencies.task;

import com.oplus.aiunit.vision.rd8;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TaskManager.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function1 {
    public static final e INSTANCE = new e();

    public e() {
        super(1);
    }

    public final void invoke(rd8 rd8) {
        Intrinsics.checkNotNullParameter(rd8, "it");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((rd8) obj);
        return Unit.INSTANCE;
    }
}
