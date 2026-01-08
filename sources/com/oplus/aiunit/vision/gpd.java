package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveEditorTracker.kt */
@SourceDebugExtension({"SMAP\nOLiveEditorTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveEditorTracker.kt\ncom/oplus/gallery/photoeditor/track/OLiveEditorTracker$trackOliveExportPhotoEvent$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,281:1\n215#2,2:282\n*S KotlinDebug\n*F\n+ 1 OLiveEditorTracker.kt\ncom/oplus/gallery/photoeditor/track/OLiveEditorTracker$trackOliveExportPhotoEvent$2\n*L\n227#1:282,2\n*E\n"})
/* loaded from: classes10.dex */
public final class gpd extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ ExtraMap $trackMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gpd(ExtraMap extraMap) {
        super(1);
        this.$trackMap = extraMap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "singleTrack");
        for (Map.Entry<String, Object> entry : this.$trackMap.entrySet()) {
            singleTrack.putProperty(entry.getKey(), entry.getValue());
        }
        singleTrack.save();
    }
}
