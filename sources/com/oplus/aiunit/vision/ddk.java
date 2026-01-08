package com.oplus.aiunit.vision;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumInviteListFragment.kt */
/* loaded from: classes10.dex */
public final class ddk extends Lambda implements Function1<String, Unit> {
    public static final ddk INSTANCE = new ddk();

    public ddk() {
        super(1);
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "panel");
        Intrinsics.checkNotNullParameter("invitation_management", "tab");
        Intrinsics.checkNotNullParameter(str, "panel");
        Intrinsics.checkNotNullParameter(TrackHelper.KEY_CANCEL, "operType");
        ynm.c(kom.b, "2006021013", "2006021", null, false, new shk("invitation_management", str, TrackHelper.KEY_CANCEL, null), 12);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }
}
