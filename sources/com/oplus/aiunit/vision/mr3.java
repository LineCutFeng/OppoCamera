package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import com.oplus.gallery.videoeditorpage.video.business.music.source.adapter.SongLibraryAdapter;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSongLibFragment.kt */
@SourceDebugExtension({"SMAP\nCloudSongLibFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSongLibFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/cloud/CloudSongLibFragment$refreshDownloadedItem$1$1$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,446:1\n215#2,2:447\n*S KotlinDebug\n*F\n+ 1 CloudSongLibFragment.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/source/cloud/CloudSongLibFragment$refreshDownloadedItem$1$1$1\n*L\n293#1:447,2\n*E\n"})
/* loaded from: classes11.dex */
public final class mr3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CloudSongLibFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mr3(CloudSongLibFragment cloudSongLibFragment) {
        super(0);
        this.this$0 = cloudSongLibFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        CloudSongLibFragment cloudSongLibFragment = this.this$0;
        int i = CloudSongLibFragment.t;
        CloudSongLibFragment cloudSongLibFragment2 = this.this$0;
        Iterator it = ((ArrayMap) cloudSongLibFragment.T1().e.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            Integer num2 = (Integer) entry.getValue();
            SongLibraryAdapter songLibraryAdapter = cloudSongLibFragment2.p;
            if (songLibraryAdapter != null) {
                Intrinsics.checkNotNull(num2);
                songLibraryAdapter.notifyItemChanged(num2.intValue());
            }
            ((ArrayMap) cloudSongLibFragment2.T1().f.getValue()).remove(num);
        }
        ((ArrayMap) this.this$0.T1().e.getValue()).clear();
    }
}
