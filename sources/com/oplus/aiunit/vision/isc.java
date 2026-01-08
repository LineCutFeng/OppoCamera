package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nv1;
import com.oplus.aiunit.vision.xck;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.bean.Member;
import com.oplus.sharealbum.bean.QueryMemberRequest;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumMemberViewModel.kt */
/* loaded from: classes10.dex */
public final class isc extends kpi<Member> {
    public final kek b;
    public final SharedAlbumResponse c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public isc(kek kek, SharedAlbumResponse sharedAlbumResponse) {
        super(0);
        Intrinsics.checkNotNullParameter(kek, "repository");
        this.b = kek;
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
            kg8.o("MemberReloadTask", "reload fail:albumId == null", null);
            return;
        }
        gsc gsc = new gsc(aVar);
        hsc hsc = new hsc(bVar);
        this.b.getClass();
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(gsc, "successCallback");
        Intrinsics.checkNotNullParameter(hsc, "errorCallback");
        kg8.e("SharedAlbumMemberRepository", "reqMemberList call", null);
        QueryMemberRequest queryMemberRequest = new QueryMemberRequest(str);
        String str2 = xck.b;
        k2c.b(((cma) xck.b.a().a()).v(queryMemberRequest), gsc, hsc);
    }
}
