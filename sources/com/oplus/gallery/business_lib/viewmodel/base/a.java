package com.oplus.gallery.business_lib.viewmodel.base;

import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SectionDiffer.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ SectionDiffer.DiffUpdateEventListener $this_run;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(SectionDiffer.DiffUpdateEventListener diffUpdateEventListener) {
        super(0);
        this.$this_run = diffUpdateEventListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "transferInvisibleRemoval: invisibleRemoveCount=" + this.$this_run.d;
    }
}
