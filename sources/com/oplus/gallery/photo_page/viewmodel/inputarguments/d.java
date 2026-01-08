package com.oplus.gallery.photo_page.viewmodel.inputarguments;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoInputArgumentsViewModel.c $feature;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(PhotoInputArgumentsViewModel.c cVar) {
        super(0);
        this.$feature = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collect] feature=" + this.$feature;
    }
}
