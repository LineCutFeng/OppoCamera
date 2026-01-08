package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SyncLinkTrackManager.kt */
@SourceDebugExtension({"SMAP\nSyncLinkTrackManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncLinkTrackManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackManager$trackSyncLink$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n215#2:315\n216#2:317\n1#3:316\n*S KotlinDebug\n*F\n+ 1 SyncLinkTrackManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/statistics/details/SyncLinkTrackManager$trackSyncLink$1\n*L\n286#1:315\n286#1:317\n*E\n"})
/* loaded from: classes9.dex */
public final class cnl extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Map<String, String> $map;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cnl(Map<String, String> map) {
        super(1);
        this.$map = map;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "singleTrack");
        kg8.e("SyncLinkTrackManager", "trackSyncLink", null);
        for (Map.Entry<String, String> entry : this.$map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value != null) {
                singleTrack.putProperty(key, value);
            }
        }
        singleTrack.save();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }
}
