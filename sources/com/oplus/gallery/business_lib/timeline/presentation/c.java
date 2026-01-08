package com.oplus.gallery.business_lib.timeline.presentation;

import com.oplus.aiunit.vision.bhh;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationSwitchProcessor.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ bhh $pivot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(bhh bhh) {
        super(0);
        this.$pivot = bhh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "findVisibleItemUnder. Cannot find visible item. pivot=" + this.$pivot;
    }
}
