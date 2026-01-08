package com.oplus.aiunit.vision;

import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WidgetTrackHelper.kt */
/* loaded from: classes11.dex */
public final class j3o extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ fue $itemPath;
    final /* synthetic */ int $mode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j3o(int i, fue fue) {
        super(1);
        this.$mode = i;
        this.$itemPath = fue;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        int i = this.$mode;
        singleTrack.putProperty(RequestParamConstant.RSP_KEY_MODE, i != 1 ? i != 2 ? "" : "customed" : "feeded");
        fue fue = this.$itemPath;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 10;
        aVar.f = new String[]{"scene_id"};
        aVar.g = "_data = ? ";
        qlc i2 = fwb.i(fue, false, false);
        Intrinsics.checkNotNull(i2);
        aVar.h = new String[]{i2.w()};
        aVar.m = new vm2();
        List list = (List) qci.a(aVar);
        singleTrack.putProperty("label", list != null ? CollectionsKt___CollectionsKt.joinToString$default(list, "|", null, null, 0, null, null, 62, null) : null);
        singleTrack.save();
    }
}
