package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.InvokeFrom;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class ovf extends Lambda implements Function0<String> {
    final /* synthetic */ InvokeFrom $invokeFrom;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ovf(InvokeFrom invokeFrom) {
        super(0);
        this.$invokeFrom = invokeFrom;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collect] invokeFrom=" + this.$invokeFrom;
    }
}
