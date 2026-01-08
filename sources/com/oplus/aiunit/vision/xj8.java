package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.lifecycle.MutableLiveData;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMemberListFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.sharealbum.bean.Member;
import com.oplus.sharealbum.bean.User;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xj8 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12146a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xj8(int i, Object obj, Object obj2) {
        this.f12146a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        boolean z;
        String albumId;
        switch (this.f12146a) {
            case 0:
                vwh vwh = (vwh) this.b;
                Activity activity = (Activity) this.c;
                Intrinsics.checkNotNullParameter(vwh, "$action");
                Intrinsics.checkNotNullParameter(activity, "$activity");
                dialogInterface.dismiss();
                vwh.j.d(activity);
                return;
            default:
                SharedAlbumMemberListFragment sharedAlbumMemberListFragment = (SharedAlbumMemberListFragment) this.b;
                Member member = (Member) this.c;
                int i2 = SharedAlbumMemberListFragment.U;
                Intrinsics.checkNotNullParameter(sharedAlbumMemberListFragment, "this$0");
                Intrinsics.checkNotNullParameter(member, "$member");
                sharedAlbumMemberListFragment.getClass();
                User user = member.getUser();
                if (user != null) {
                    str = user.getUserId();
                } else {
                    str = null;
                }
                if (str == null || str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    if (!NetworkMonitor.d) {
                        kim.g(R$string.shared_album_no_network_connection_no_removed);
                        Intrinsics.checkNotNullParameter("member_management", "tab");
                        Intrinsics.checkNotNullParameter("member_delete", "panel");
                        Intrinsics.checkNotNullParameter(IndexProtocol.METHOD_DELETE, "operType");
                        ynm.c(kom.b, "2006021013", "2006021", null, false, new shk("member_management", "member_delete", IndexProtocol.METHOD_DELETE, "fail_01"), 12);
                    } else {
                        SharedAlbumMemberViewModel sharedAlbumMemberViewModel = (SharedAlbumMemberViewModel) sharedAlbumMemberListFragment.Q;
                        if (sharedAlbumMemberViewModel != null) {
                            Intrinsics.checkNotNullParameter(member, "member");
                            Intrinsics.checkNotNullParameter(str, "userId");
                            MutableLiveData mutableLiveData = new MutableLiveData();
                            SharedAlbumResponse sharedAlbumResponse = sharedAlbumMemberViewModel.i;
                            if (!(sharedAlbumResponse == null || (albumId = sharedAlbumResponse.getAlbumId()) == null)) {
                                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new nek(sharedAlbumMemberViewModel, albumId, str, member, mutableLiveData, null), 2, null);
                            }
                            mutableLiveData.observe(sharedAlbumMemberListFragment, new SharedAlbumMemberListFragment.a(iek.INSTANCE));
                        }
                    }
                }
                dialogInterface.dismiss();
                return;
        }
    }
}
