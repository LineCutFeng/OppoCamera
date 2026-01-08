package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumAccountInviteFragment.kt */
/* loaded from: classes10.dex */
public final class sbk extends Lambda implements Function2<hz9, Integer, Unit> {
    final /* synthetic */ SharedAlbumAccountInviteFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sbk(SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment) {
        super(2);
        this.this$0 = sharedAlbumAccountInviteFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(hz9 hz9, Integer num) {
        invoke(hz9, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(hz9 hz9, int i) {
        Intrinsics.checkNotNullParameter(hz9, "data");
        SharedAlbumAccountInviteFragment.B3(this.this$0, hz9, false);
    }
}
