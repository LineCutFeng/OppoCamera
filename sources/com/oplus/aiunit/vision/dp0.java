package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AllAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class dp0 extends Lambda implements Function0<String> {
    final /* synthetic */ a<?> $model;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dp0(a<?> aVar) {
        super(0);
        this.$model = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCreateDataModel count=" + this.$model.getCount();
    }
}
