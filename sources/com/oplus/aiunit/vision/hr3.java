package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSongLibFragment.kt */
/* loaded from: classes11.dex */
public final class hr3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SongEntity $musicEntity;
    final /* synthetic */ CloudSongLibFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hr3(CloudSongLibFragment cloudSongLibFragment, SongEntity songEntity) {
        super(0);
        this.this$0 = cloudSongLibFragment;
        this.$musicEntity = songEntity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.b("CloudSongLibFragment", 3, "[onItemViewClick] SONG_ITEM_DOWNLOAD");
        CloudSongLibFragment cloudSongLibFragment = this.this$0;
        SongEntity songEntity = this.$musicEntity;
        int i = CloudSongLibFragment.t;
        cloudSongLibFragment.getClass();
        cloudSongLibFragment.T1().z(songEntity.convertToSongItem().getItemUniqueId(), null);
    }
}
