package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumTimelineTopTipView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class tgk extends Lambda implements Function0<Unit> {
    final /* synthetic */ SharedAlbumTimelineTopTipView $it;
    final /* synthetic */ SharedAlbumTimelineFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tgk(SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView, SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        super(0);
        this.$it = sharedAlbumTimelineTopTipView;
        this.this$0 = sharedAlbumTimelineFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = this.$it;
        int i = SharedAlbumTimelineTopTipView.g;
        sharedAlbumTimelineTopTipView.a(true);
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
        int i2 = SharedAlbumTimelineFragment.y1;
        sharedAlbumTimelineFragment.R4();
    }
}
