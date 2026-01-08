package com.oplus.gallery.cast_page.viewmodel;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentViewModel.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ PresentationContentViewModel.e $focusHint;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(PresentationContentViewModel.e eVar) {
        super(0);
        this.$focusHint = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkFocusHint] updating cache focusHint=" + this.$focusHint;
    }
}
