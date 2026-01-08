package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumTimelineTopTipView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class vgk extends Lambda implements Function0<Unit> {
    final /* synthetic */ SharedAlbumTimelineTopTipView $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vgk(SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView) {
        super(0);
        this.$it = sharedAlbumTimelineTopTipView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = this.$it;
        int i = SharedAlbumTimelineTopTipView.g;
        sharedAlbumTimelineTopTipView.a(true);
    }
}
