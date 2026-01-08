package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SettingTrackHelper.kt */
/* loaded from: classes10.dex */
public final class n2k extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ boolean $enable;
    final /* synthetic */ boolean $isAccountLogin;
    final /* synthetic */ boolean $isUserAuthorized;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n2k(boolean z, boolean z2, boolean z3) {
        super(1);
        this.$enable = z;
        this.$isUserAuthorized = z2;
        this.$isAccountLogin = z3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    public final void invoke(SingleTrack singleTrack) {
        String str;
        Intrinsics.checkNotNullParameter(singleTrack, "it");
        String str2 = "0";
        if (this.$enable) {
            singleTrack.putProperty("share_album", "1");
            if (this.$isUserAuthorized) {
                str = "1";
            } else {
                str = str2;
            }
            singleTrack.putProperty("share_album_authorization", str);
            if (this.$isAccountLogin) {
                str2 = "1";
            }
            singleTrack.putProperty("share_album_log_in", str2);
        } else {
            singleTrack.putProperty("share_album", str2);
        }
        singleTrack.save();
    }
}
