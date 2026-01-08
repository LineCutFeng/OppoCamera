package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DbTrackHelper.kt */
/* loaded from: classes9.dex */
public final class i75 extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Exception $e;
    final /* synthetic */ String $tableName;
    final /* synthetic */ String $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i75(String str, String str2, Exception exc) {
        super(1);
        this.$tableName = str;
        this.$type = str2;
        this.$e = exc;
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
        singleTrack.putProperty("table_name", this.$tableName);
        singleTrack.putProperty("op_type", this.$type);
        singleTrack.putProperty("err_msg", qi8.a(20, this.$e));
        singleTrack.save();
    }
}
