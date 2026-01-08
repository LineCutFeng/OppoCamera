package com.oplus.aiunit.vision;

import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumInviteListFragment.kt */
/* loaded from: classes10.dex */
public final class zck extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ String $panel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zck(String str) {
        super(1);
        this.$panel = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        String str;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            kim.g(R$string.shared_album_invited_again);
            str = "success";
        } else {
            str = "fail_02";
        }
        String str2 = this.$panel;
        Intrinsics.checkNotNullParameter("invitation_management", "tab");
        Intrinsics.checkNotNullParameter(str2, "panel");
        Intrinsics.checkNotNullParameter("invite_again", "operType");
        ynm.c(kom.b, "2006021013", "2006021", null, false, new shk("invitation_management", str2, "invite_again", str), 12);
    }
}
