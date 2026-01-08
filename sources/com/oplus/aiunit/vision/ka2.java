package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class ka2 extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ka2(TrackCallerEntry trackCallerEntry) {
        super(1);
        this.$trackCallerEntry = trackCallerEntry;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String albumsActionCurrentPage = this.$trackCallerEntry.getAlbumsActionCurrentPage();
        String valueOf = String.valueOf(bundle.getInt("key_image_count", 0));
        fn0.g(null, null, "4", this.$trackCallerEntry.getCurrentAlbumName(), this.$trackCallerEntry.getPath(), albumsActionCurrentPage, String.valueOf(bundle.getInt("key_video_count", 0)), valueOf, null, null, null, 7687);
    }
}
