package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTimelineFragment.kt */
/* loaded from: classes10.dex */
public final class qgk extends Lambda implements Function1<Map<String, ? extends Object>, Unit> {
    final /* synthetic */ SharedAlbumTimelineFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qgk(SharedAlbumTimelineFragment sharedAlbumTimelineFragment) {
        super(1);
        this.this$0 = sharedAlbumTimelineFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map) {
        invoke(map);
        return Unit.INSTANCE;
    }

    public final void invoke(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "it");
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = this.this$0;
        int i = SharedAlbumTimelineFragment.y1;
        SharedAlbumTimelineViewModel Q4 = sharedAlbumTimelineFragment.Q4();
        Q4.getClass();
        Intrinsics.checkNotNullParameter(map, "trackMap");
        String str = Q4.f15457a;
        SharedAlbumResponse J = Q4.J();
        int type = J != null ? J.getType() : 0;
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(map, "trackMap");
        ynm.c(kom.b, "2006021010", "2006021", null, false, new uhk(str, type, map), 12);
    }
}
