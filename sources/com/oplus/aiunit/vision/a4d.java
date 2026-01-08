package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MoreAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MoreGroupViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class a4d extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ MoreAlbumSetViewModel $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a4d(MoreAlbumSetViewModel moreAlbumSetViewModel) {
        super(1);
        this.$this_apply = moreAlbumSetViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        MoreAlbumSetViewModel moreAlbumSetViewModel = this.$this_apply;
        Intrinsics.checkNotNull(bool);
        moreAlbumSetViewModel.updateRecycleBinAlbumVisibilityAsync(bool.booleanValue());
    }
}
