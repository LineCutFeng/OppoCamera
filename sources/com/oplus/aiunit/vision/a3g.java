package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoViewModel.kt */
/* loaded from: classes7.dex */
public final class a3g extends Lambda implements Function0<String> {
    final /* synthetic */ j $dataLoading;
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a3g(int i, j jVar) {
        super(0);
        this.$slot = i;
        this.$dataLoading = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[PhotoMediaItemGetter] cannot get mediaItem cause dataSet is null , slot : " + this.$slot + " , dataLoading : " + this.$dataLoading;
    }
}
