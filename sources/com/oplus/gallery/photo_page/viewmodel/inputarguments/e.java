package com.oplus.gallery.photo_page.viewmodel.inputarguments;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function0<Unit> {
    final /* synthetic */ Set<Long> $disableActions;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(Set<Long> set) {
        super(0);
        this.$disableActions = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$disableActions.add(131072L);
    }
}
