package com.oplus.gallery.sharedalbumpage.viewmodel;

import android.app.Application;
import com.oplus.aiunit.vision.c9b;
import com.oplus.aiunit.vision.hdk;
import com.oplus.aiunit.vision.kpi;
import com.oplus.aiunit.vision.rv1;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.bean.InviteMsg;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumInviteMsgViewModel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumInviteMsgViewModel;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/BaseSharedAlbumListViewModel;", "Lcom/oplus/sharealbum/bean/InviteMsg;", "Lcom/oplus/aiunit/vision/rv1;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumInviteMsgViewModel extends BaseSharedAlbumListViewModel<InviteMsg, rv1<InviteMsg>> {
    public final hdk h = new hdk();
    public SharedAlbumResponse i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumInviteMsgViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final kpi<InviteMsg> D() {
        return new c9b(this.h, this.i);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final rv1<InviteMsg> E(InviteMsg inviteMsg) {
        InviteMsg inviteMsg2 = inviteMsg;
        Intrinsics.checkNotNullParameter(inviteMsg2, "data");
        return new rv1<>(inviteMsg2);
    }

    @Override // com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel
    public final boolean F() {
        return false;
    }
}
