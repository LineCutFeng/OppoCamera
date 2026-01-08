package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DropPresenter.kt */
/* loaded from: classes8.dex */
public final class vw5 extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $throwable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vw5(Throwable th) {
        super(0);
        this.$throwable = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "checkSpace openInputStream fail, error msg =" + this.$throwable;
    }
}
