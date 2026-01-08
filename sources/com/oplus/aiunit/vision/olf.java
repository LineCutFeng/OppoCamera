package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class olf extends Lambda implements Function0<Unit> {
    final /* synthetic */ ij5 $diffedPhotoFocusHint;
    final /* synthetic */ j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public olf(j jVar, ij5 ij5) {
        super(0);
        this.this$0 = jVar;
        this.$diffedPhotoFocusHint = ij5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        bd2.f(this.this$0.e, this.$diffedPhotoFocusHint);
    }
}
