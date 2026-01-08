package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberListFragment;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class hek implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = SharedAlbumMemberListFragment.U;
        Intrinsics.checkNotNullParameter("member_management", "tab");
        Intrinsics.checkNotNullParameter("member_delete", "panel");
        Intrinsics.checkNotNullParameter(TrackHelper.KEY_CANCEL, "operType");
        ynm.c(kom.b, "2006021013", "2006021", null, false, new shk("member_management", "member_delete", TrackHelper.KEY_CANCEL, null), 12);
        dialogInterface.dismiss();
    }
}
