package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestoreTask.kt */
/* loaded from: classes9.dex */
public final class izi extends Lambda implements Function0<String> {
    final /* synthetic */ tt7 $appFile;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public izi(tt7 tt7) {
        super(0);
        this.$appFile = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "restoreBaseFile, copyFile failed! data=" + que.b.a(this.$appFile.f());
    }
}
