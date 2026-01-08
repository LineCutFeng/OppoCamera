package com.oplus.aiunit.vision;

import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class wfk extends Lambda implements Function0<Unit> {
    final /* synthetic */ SharedAlbumTimelineFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wfk(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        super(0);
        this.this$0 = sharedAlbumTimelineFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kim.h(this.this$0.getString(R$string.shared_album_backstage_continue_upload));
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
        int i = SharedAlbumTimelineFragment.y1;
        sharedAlbumTimelineFragment.Q4().X();
    }
}
