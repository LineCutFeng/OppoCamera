package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class grk extends Lambda implements Function0<Boolean> {
    final /* synthetic */ a<?> $model;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public grk(a<?> aVar) {
        super(0);
        this.$model = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(this.$model.getCount() > 0);
    }
}
