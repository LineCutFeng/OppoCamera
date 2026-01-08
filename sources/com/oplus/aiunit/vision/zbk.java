package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumChooseFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumChooseFragment.kt */
/* loaded from: classes10.dex */
public final class zbk extends Lambda implements Function1<SharedAlbumResponse, Unit> {
    final /* synthetic */ SharedAlbumChooseFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zbk(SharedAlbumChooseFragment sharedAlbumChooseFragment) {
        super(1);
        this.this$0 = sharedAlbumChooseFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SharedAlbumResponse sharedAlbumResponse) {
        invoke(sharedAlbumResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, "it");
        SharedAlbumChooseFragment sharedAlbumChooseFragment = this.this$0;
        int i = SharedAlbumChooseFragment.X;
        sharedAlbumChooseFragment.a3(sharedAlbumResponse);
    }
}
