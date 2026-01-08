package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.TextView;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragment;
import com.oplus.gallery.albumsetpage.maptravel.ui.MapTravelTabFragmentAdapter;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.sharedalbumpage.ui.binding.InviteDynamicViewHolder;
import com.oplus.sharealbum.bean.InviteMsg;
import com.oplus.sharealbum.bean.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class e8c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3579a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e8c(int i, Object obj, Object obj2) {
        this.f3579a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object[] objArr;
        Function2<? super String, ? super String, Unit> function2;
        Object obj;
        TemplateFragment z;
        int i = this.f3579a;
        boolean z2 = false;
        String str = null;
        Boolean bool = null;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                MapTravelTabFragment mapTravelTabFragment = (MapTravelTabFragment) obj3;
                TextView textView = (TextView) obj2;
                int i2 = MapTravelTabFragment.C0;
                Intrinsics.checkNotNullParameter(mapTravelTabFragment, "this$0");
                Intrinsics.checkNotNullParameter(textView, "$segmentItemView");
                if (view != null) {
                    obj = view.getTag();
                } else {
                    obj = null;
                }
                if (obj instanceof Boolean) {
                    bool = (Boolean) obj;
                }
                if (bool != null) {
                    z2 = bool.booleanValue();
                }
                if (z2) {
                    kg8.c("MapTravelTabFragment", 3, new r8c(textView, mapTravelTabFragment));
                    MapTravelTabFragmentAdapter mapTravelTabFragmentAdapter = mapTravelTabFragment.n0;
                    if (mapTravelTabFragmentAdapter != null && (z = mapTravelTabFragmentAdapter.z(mapTravelTabFragment.q0)) != null) {
                        z.m0();
                        return;
                    }
                    return;
                }
                return;
            default:
                InviteMsg inviteMsg = (InviteMsg) obj3;
                InviteDynamicViewHolder inviteDynamicViewHolder = (InviteDynamicViewHolder) obj2;
                int i3 = InviteDynamicViewHolder.l;
                Intrinsics.checkNotNullParameter(inviteMsg, "$this_apply");
                Intrinsics.checkNotNullParameter(inviteDynamicViewHolder, "this$0");
                if (bc3.a()) {
                    String albumId = inviteMsg.getAlbumId();
                    if (albumId == null || albumId.length() == 0) {
                        objArr = 1;
                    } else {
                        objArr = null;
                    }
                    if (objArr == null) {
                        User inviter = inviteMsg.getInviter();
                        if (inviter != null) {
                            str = inviter.getUserId();
                        }
                        if (str == null || str.length() == 0) {
                            z2 = true;
                        }
                        if (!z2 && (function2 = inviteDynamicViewHolder.j) != null) {
                            String albumId2 = inviteMsg.getAlbumId();
                            Intrinsics.checkNotNull(albumId2);
                            User inviter2 = inviteMsg.getInviter();
                            Intrinsics.checkNotNull(inviter2);
                            String userId = inviter2.getUserId();
                            Intrinsics.checkNotNull(userId);
                            function2.invoke(albumId2, userId);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
