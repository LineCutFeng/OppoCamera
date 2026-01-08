package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumInviteListFragment.kt */
/* loaded from: classes10.dex */
public final class adk extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ String $operType;
    final /* synthetic */ String $panel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public adk(String str, String str2) {
        super(1);
        this.$panel = str;
        this.$operType = str2;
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
        String str2 = this.$panel;
        String str3 = this.$operType;
        Intrinsics.checkNotNullParameter("invitation_management", "tab");
        Intrinsics.checkNotNullParameter(str2, "panel");
        Intrinsics.checkNotNullParameter(str3, "operType");
        ynm.c(kom.b, "2006021013", "2006021", null, false, new shk("invitation_management", str2, str3, str), 12);
    }
}
