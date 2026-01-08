package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSongLibFragment.kt */
/* loaded from: classes11.dex */
public final class lr3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CloudSongLibFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lr3(CloudSongLibFragment cloudSongLibFragment) {
        super(0);
        this.this$0 = cloudSongLibFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.b("CloudSongLibFragment", 3, "[processUiState] SONG_LIST");
        CloudSongLibFragment cloudSongLibFragment = this.this$0;
        int i = CloudSongLibFragment.t;
        cloudSongLibFragment.T1().B(-1003);
    }
}
