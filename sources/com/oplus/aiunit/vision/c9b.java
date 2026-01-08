package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nv1;
import com.oplus.aiunit.vision.xck;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.bean.InviteMsg;
import com.oplus.sharealbum.bean.QueryInviteMsgRequest;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumInviteMsgViewModel.kt */
/* loaded from: classes10.dex */
public final class c9b extends kpi<InviteMsg> {
    public final hdk b;
    public final SharedAlbumResponse c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c9b(hdk hdk, SharedAlbumResponse sharedAlbumResponse) {
        super(0);
        Intrinsics.checkNotNullParameter(hdk, "repository");
        this.b = hdk;
        this.c = sharedAlbumResponse;
    }

    @Override // com.oplus.aiunit.vision.kpi
    public final void b(nv1.b bVar, nv1.a aVar) {
        String str;
        Intrinsics.checkNotNullParameter(aVar, "successCallback");
        Intrinsics.checkNotNullParameter(bVar, "errorCallback");
        SharedAlbumResponse sharedAlbumResponse = this.c;
        if (sharedAlbumResponse != null) {
            str = sharedAlbumResponse.getAlbumId();
        } else {
            str = null;
        }
        if (str == null) {
            kg8.o("InviteMsgReloadTask", "reload fail:albumId == null", null);
            return;
        }
        a9b a9b = new a9b(aVar);
        b9b b9b = new b9b(bVar);
        this.b.getClass();
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(a9b, "successCallback");
        Intrinsics.checkNotNullParameter(b9b, "errorCallback");
        kg8.e("SharedAlbumInviteMsgRepository", "reqInviteMsgList call", null);
        QueryInviteMsgRequest queryInviteMsgRequest = new QueryInviteMsgRequest(str);
        String str2 = xck.b;
        k2c.b(((cma) xck.b.a().a()).e(queryInviteMsgRequest), a9b, b9b);
    }
}
