package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExportVideoToInternalDirTask.kt */
/* loaded from: classes10.dex */
public final class tk7 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $ex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tk7(Throwable th) {
        super(0);
        this.$ex = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getInputStream] openInputStream failed, " + this.$ex;
    }
}
