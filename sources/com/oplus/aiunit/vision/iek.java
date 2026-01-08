package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.index.IndexProtocol;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumMemberListFragment.kt */
/* loaded from: classes10.dex */
public final class iek extends Lambda implements Function1<Boolean, Unit> {
    public static final iek INSTANCE = new iek();

    public iek() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        Intrinsics.checkNotNull(bool);
        String str = bool.booleanValue() ? "success" : "fail_02";
        Intrinsics.checkNotNullParameter("member_management", "tab");
        Intrinsics.checkNotNullParameter("member_delete", "panel");
        Intrinsics.checkNotNullParameter(IndexProtocol.METHOD_DELETE, "operType");
        ynm.c(kom.b, "2006021013", "2006021", null, false, new shk("member_management", "member_delete", IndexProtocol.METHOD_DELETE, str), 12);
    }
}
