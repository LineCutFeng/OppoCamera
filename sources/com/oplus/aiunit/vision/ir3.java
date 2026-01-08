package com.oplus.aiunit.vision;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity;
import com.oplus.gallery.videoeditorpage.utlis.NetworkPermissionHelper;
import com.oplus.gallery.videoeditorpage.video.business.music.BaseMusicFragment;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudSongLibFragment.kt */
/* loaded from: classes11.dex */
public final class ir3 implements SongLibraryAdapter.a<BaseMusicItem> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSongLibFragment f5609a;
    public final /* synthetic */ SongLibraryAdapter b;

    public ir3(CloudSongLibFragment cloudSongLibFragment, SongLibraryAdapter songLibraryAdapter) {
        this.f5609a = cloudSongLibFragment;
        this.b = songLibraryAdapter;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter.a
    public final void b(int i, BaseMusicItem baseMusicItem) {
        SongEntity songEntity;
        boolean z;
        a1l a1l;
        Intrinsics.checkNotNullParameter(baseMusicItem, Downloads.Impl.COLUMN_APP_DATA);
        if (baseMusicItem instanceof SongEntity) {
            songEntity = (SongEntity) baseMusicItem;
        } else {
            songEntity = null;
        }
        if (songEntity != null) {
            CloudSongLibFragment cloudSongLibFragment = this.f5609a;
            BaseMusicItem baseMusicItem2 = cloudSongLibFragment.s;
            if (baseMusicItem2 == null || baseMusicItem2.getSongId() != songEntity.getSongId()) {
                z = false;
            } else {
                z = true;
            }
            cloudSongLibFragment.s = baseMusicItem;
            boolean isDownloaded = songEntity.isDownloaded();
            SongLibraryAdapter songLibraryAdapter = this.b;
            if (isDownloaded || songLibraryAdapter.g != -1003) {
                songLibraryAdapter.z(i);
                if (!z || (a1l = cloudSongLibFragment.o) == null) {
                    cloudSongLibFragment.U1(songEntity, true, jr3.INSTANCE);
                } else if (a1l.b()) {
                    a1l.c();
                } else {
                    a1l.d();
                }
            } else if (!vid.d()) {
                NetworkPermissionHelper.Scene scene = NetworkPermissionHelper.Scene.SONG_ITEM_DOWNLOAD;
                hr3 hr3 = new hr3(cloudSongLibFragment, songEntity);
                FragmentActivity activity = cloudSongLibFragment.getActivity();
                if (activity != null) {
                    Lazy lazy = NetworkPermissionHelper.f15696a;
                    NetworkPermissionHelper.b(activity, R$string.authorizing_request_network_title, R$string.authorizing_request_network_music, scene, new nr3(hr3), null, null);
                }
            } else {
                cloudSongLibFragment.T1().z(songEntity.convertToSongItem().getItemUniqueId(), null);
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter.a
    public final void c(int i, BaseMusicItem baseMusicItem) {
        boolean z;
        Intrinsics.checkNotNullParameter(baseMusicItem, Downloads.Impl.COLUMN_APP_DATA);
        int i2 = CloudSongLibFragment.t;
        CloudSongLibFragment cloudSongLibFragment = this.f5609a;
        if (baseMusicItem != null) {
            StringBuilder sb = new StringBuilder("useMusicData,mOnMusicSelectListener is null : ");
            if (cloudSongLibFragment.g == null) {
                z = true;
            } else {
                z = false;
            }
            al2.b(sb, z, "CloudSongLibFragment", 3);
            BaseMusicFragment.b<BaseMusicItem> bVar = cloudSongLibFragment.g;
            if (bVar != null) {
                bVar.m(cloudSongLibFragment.q, cloudSongLibFragment.i, baseMusicItem);
                return;
            }
            return;
        }
        cloudSongLibFragment.getClass();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter.a
    public final /* bridge */ /* synthetic */ void a(View view, int i, BaseMusicItem baseMusicItem) {
    }
}
