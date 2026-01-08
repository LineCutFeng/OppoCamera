package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumInviteListFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumInviteMsgViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.sharealbum.bean.InviteMsg;
import com.oplus.sharealbum.bean.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumInviteListFragment.kt */
/* loaded from: classes10.dex */
public final class cdk extends Lambda implements Function2<DialogInterface, String, Unit> {
    final /* synthetic */ InviteMsg $inviteMsg;
    final /* synthetic */ SharedAlbumInviteListFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cdk(SharedAlbumInviteListFragment sharedAlbumInviteListFragment, InviteMsg inviteMsg) {
        super(2);
        this.this$0 = sharedAlbumInviteListFragment;
        this.$inviteMsg = inviteMsg;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, String str) {
        invoke(dialogInterface, str);
        return Unit.INSTANCE;
    }

    public final void invoke(DialogInterface dialogInterface, String str) {
        String albumId;
        Intrinsics.checkNotNullParameter(dialogInterface, "dialog");
        Intrinsics.checkNotNullParameter(str, "panel");
        SharedAlbumInviteListFragment sharedAlbumInviteListFragment = this.this$0;
        InviteMsg inviteMsg = this.$inviteMsg;
        int i = SharedAlbumInviteListFragment.W;
        sharedAlbumInviteListFragment.getClass();
        User invitee = inviteMsg.getInvitee();
        String realPhone = invitee != null ? invitee.getRealPhone() : null;
        if (realPhone == null) {
            kg8.o("SharedAlbumInviteListFragment", "againAddInvitee fail:realPhone == null", null);
        } else if (!NetworkMonitor.d) {
            Intrinsics.checkNotNullParameter("invitation_management", "tab");
            Intrinsics.checkNotNullParameter(str, "panel");
            Intrinsics.checkNotNullParameter("invite_again", "operType");
            ynm.c(kom.b, "2006021013", "2006021", null, false, new shk("invitation_management", str, "invite_again", "fail_01"), 12);
            kim.g(R$string.shared_album_no_network_connection_no_invitation);
        } else {
            SharedAlbumInviteMsgViewModel sharedAlbumInviteMsgViewModel = (SharedAlbumInviteMsgViewModel) sharedAlbumInviteListFragment.Q;
            if (sharedAlbumInviteMsgViewModel != null) {
                Intrinsics.checkNotNullParameter(inviteMsg, "inviteMsg");
                Intrinsics.checkNotNullParameter(realPhone, "phone");
                MutableLiveData mutableLiveData = new MutableLiveData();
                SharedAlbumResponse sharedAlbumResponse = sharedAlbumInviteMsgViewModel.i;
                if (!(sharedAlbumResponse == null || (albumId = sharedAlbumResponse.getAlbumId()) == null)) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new idk(sharedAlbumInviteMsgViewModel, albumId, realPhone, inviteMsg, mutableLiveData, null), 2, null);
                }
                mutableLiveData.observe(sharedAlbumInviteListFragment, new SharedAlbumInviteListFragment.d(new zck(str)));
            }
        }
        dialogInterface.dismiss();
    }
}
