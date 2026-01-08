package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumTrackHelper.kt */
/* loaded from: classes11.dex */
public final class ohk extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $invitationId;
    final /* synthetic */ String $operResult;
    final /* synthetic */ int $operType;
    final /* synthetic */ String $pageId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ohk(String str, String str2, int i, String str3) {
        super(1);
        this.$pageId = str;
        this.$invitationId = str2;
        this.$operType = i;
        this.$operResult = str3;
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
        singleTrack.putProperty("page_id", this.$pageId);
        singleTrack.putProperty("invitation_id", this.$invitationId);
        singleTrack.putProperty("oper_type", Integer.valueOf(this.$operType));
        singleTrack.putProperty("oper_result", this.$operResult);
    }
}
