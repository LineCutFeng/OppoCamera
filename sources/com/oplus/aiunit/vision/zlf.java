package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class zlf extends Lambda implements Function0<String> {
    final /* synthetic */ String $chainFrom;
    final /* synthetic */ PhotoInputArgumentsViewModel.c $features;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zlf(PhotoInputArgumentsViewModel.c cVar, String str) {
        super(0);
        this.$features = cVar;
        this.$chainFrom = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyPageSource] chain From features:" + this.$features + " chainFrom:" + this.$chainFrom;
    }
}
