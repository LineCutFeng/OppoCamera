package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class c4h extends Lambda implements Function1<ax1, Unit> {
    final /* synthetic */ PickedAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c4h(PickedAlbumSetViewModel pickedAlbumSetViewModel) {
        super(1);
        this.this$0 = pickedAlbumSetViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ax1 ax1) {
        invoke(ax1);
        return Unit.INSTANCE;
    }

    public final void invoke(ax1 ax1) {
        Intrinsics.checkNotNullParameter(ax1, "it");
        this.this$0.g.a(-1, ax1);
    }
}
