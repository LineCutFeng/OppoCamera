package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.util.draganddrop.DropPresenter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DropPresenter.kt */
/* loaded from: classes8.dex */
public final class ux5 extends Lambda implements Function0<String> {
    final /* synthetic */ DropPresenter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ux5(DropPresenter dropPresenter) {
        super(0);
        this.this$0 = dropPresenter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.this$0.b, new StringBuilder("generateTmpFile, count: "));
    }
}
