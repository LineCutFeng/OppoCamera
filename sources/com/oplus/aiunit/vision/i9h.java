package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureTrackHelper.kt */
/* loaded from: classes8.dex */
public final class i9h extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ String $imageLabel;
    final /* synthetic */ boolean $isCardCaseAlbum;
    final /* synthetic */ boolean $isShowEnter;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i9h(String str, boolean z, boolean z2) {
        super(1);
        this.$imageLabel = str;
        this.$isCardCaseAlbum = z;
        this.$isShowEnter = z2;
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
        String str = this.$imageLabel;
        if (str == null) {
            str = "";
        }
        singleTrack.putProperty("image_label_id", str);
        singleTrack.putProperty("is_cardcase_album", Integer.valueOf(this.$isCardCaseAlbum ? 1 : 0));
        ln0.a(this.$isShowEnter ? 1 : 0, singleTrack, "is_show_enter");
    }
}
