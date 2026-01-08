package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.gallery.sharedalbumpage.ui.widget.SharedAlbumTimelineTopTipView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class ugk extends Lambda implements Function0<Unit> {
    final /* synthetic */ SharedAlbumTimelineTopTipView $it;
    final /* synthetic */ SharedAlbumTimelineFragment this$0;

    /* compiled from: SharedAlbumTimelineFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ SharedAlbumTimelineFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
            super(0);
            this.this$0 = sharedAlbumTimelineFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
            int i = SharedAlbumTimelineFragment.y1;
            sharedAlbumTimelineFragment.Q4().X();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ugk(SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView, SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        super(0);
        this.$it = sharedAlbumTimelineTopTipView;
        this.this$0 = sharedAlbumTimelineFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        FragmentActivity activity;
        SharedAlbumTimelineTopTipView sharedAlbumTimelineTopTipView = this.$it;
        int i = SharedAlbumTimelineTopTipView.g;
        boolean z = true;
        sharedAlbumTimelineTopTipView.a(true);
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
        int i2 = SharedAlbumTimelineFragment.y1;
        SharedAlbumResponse J = sharedAlbumTimelineFragment.Q4().J();
        if (J == null || !J.getMaster()) {
            z = false;
        }
        if (z && (activity = this.this$0.getActivity()) != null) {
            do3.p(activity, CloudUpgradeDialogFromType.FROM_BAR, null, null, new a(this.this$0), 12);
        }
    }
}
