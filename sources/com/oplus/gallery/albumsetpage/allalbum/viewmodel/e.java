package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function0<String> {
    final /* synthetic */ a<?> $model;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(a<?> aVar) {
        super(0);
        this.$model = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onRunning load mtp count=" + this.$model.getCount();
    }
}
