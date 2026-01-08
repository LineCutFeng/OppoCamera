package com.oplus.gallery.photo_page.viewmodel.reactivefold;

import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoReactiveFoldViewModel.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoReactiveFoldViewModel.a $displayInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(PhotoReactiveFoldViewModel.a aVar) {
        super(0);
        this.$displayInfo = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectDisplayInfo] displayInfo=" + this.$displayInfo;
    }
}
