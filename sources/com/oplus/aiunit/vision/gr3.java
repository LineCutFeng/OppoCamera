package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.resource.room.entity.BaseMusicItem;
import com.oplus.gallery.videoeditorpage.resource.room.entity.SongEntity;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.oplus.gallery.videoeditorpage.utlis.NetworkPermissionHelper;
import com.oplus.gallery.videoeditorpage.video.business.base.a;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSongLibFragment.kt */
/* loaded from: classes11.dex */
public final class gr3 extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ CloudSongLibFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gr3(CloudSongLibFragment cloudSongLibFragment) {
        super(1);
        this.this$0 = cloudSongLibFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        CloudSongLibFragment cloudSongLibFragment = this.this$0;
        Intrinsics.checkNotNull(aVar);
        int i = CloudSongLibFragment.t;
        cloudSongLibFragment.getClass();
        StringBuilder sb = new StringBuilder("[processUiState],state:");
        sb.append(aVar.f15710a);
        sb.append(", errorCode:");
        ErrorCode errorCode = aVar.b;
        sb.append(errorCode);
        kg8.b("CloudSongLibFragment", 3, sb.toString());
        int i2 = CloudSongLibFragment.a.b[aVar.f15710a.ordinal()];
        if (i2 == 1 || i2 == 2) {
            Iterator it = ((ArrayMap) cloudSongLibFragment.T1().f.getValue()).entrySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) ((Map.Entry) it.next()).getValue();
                SongLibraryAdapter songLibraryAdapter = cloudSongLibFragment.p;
                if (songLibraryAdapter != null) {
                    Intrinsics.checkNotNull(num);
                    songLibraryAdapter.notifyItemChanged(num.intValue());
                }
            }
            return;
        }
        SongEntity songEntity = null;
        int i3 = -1;
        if (i2 == 3) {
            ArrayMap arrayMap = (ArrayMap) cloudSongLibFragment.T1().e.getValue();
            BaseMusicItem baseMusicItem = cloudSongLibFragment.s;
            Integer num2 = (Integer) arrayMap.get(baseMusicItem != null ? Integer.valueOf(baseMusicItem.getSongId()) : null);
            if (num2 != null) {
                i3 = num2.intValue();
            }
            SongLibraryAdapter songLibraryAdapter2 = cloudSongLibFragment.p;
            if (songLibraryAdapter2 != null && i3 >= 0) {
                Object orNull = CollectionsKt.getOrNull(songLibraryAdapter2.d, i3);
                if (orNull instanceof SongEntity) {
                    songEntity = (SongEntity) orNull;
                }
                if (songEntity != null) {
                    songLibraryAdapter2.z(i3);
                    cloudSongLibFragment.U1(songEntity, false, new mr3(cloudSongLibFragment));
                }
            }
        } else if (i2 == 4 && nt.c() && errorCode != ErrorCode.NOT_PRIVACY_AUTHORIZATION) {
            if (errorCode != null) {
                i3 = CloudSongLibFragment.a.f15758a[errorCode.ordinal()];
            }
            if (i3 == 1) {
                kim.g(R$string.videoeditor_download_network_disconnect);
            } else if (i3 == 2) {
                kim.g(R$string.videoeditor_editor_no_network);
            } else if (i3 == 3) {
                NetworkPermissionHelper.Scene scene = NetworkPermissionHelper.Scene.SONG_LIST;
                lr3 lr3 = new lr3(cloudSongLibFragment);
                FragmentActivity activity = cloudSongLibFragment.getActivity();
                if (activity != null) {
                    Lazy lazy = NetworkPermissionHelper.f15696a;
                    NetworkPermissionHelper.b(activity, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_title, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_music, scene, new nr3(lr3), null, null);
                }
            } else if (i3 != 4) {
                kim.g(R$string.videoeditor_download_fail);
            } else {
                kg8.l("CloudSongLibFragment", 3, "[processUiState], generate_key_error", null);
            }
        }
    }
}
