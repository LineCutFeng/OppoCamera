package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AllAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ int $count;
    final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> $model;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, int i) {
        super(0);
        this.$model = aVar;
        this.$count = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateVirtualItem model=" + this.$model + " model.count=" + this.$count;
    }
}
