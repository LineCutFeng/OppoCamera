package com.oplus.aiunit.vision;

import android.view.MenuItem;
import android.view.View;
import com.oplus.gallery.albumsetpage.albumset.view.MediaAlbumSetView;
import com.oplus.gallery.explorepage.person.PersonDetailAlbumFragment;
import com.oplus.gallery.sharedalbumpage.ui.binding.InviteDynamicViewHolder;
import com.oplus.sharealbum.bean.InviteMsg;
import com.oplus.sharealbum.bean.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vhc implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11263a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vhc(int i, Object obj, Object obj2) {
        this.f11263a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        Function2<? super String, ? super String, Unit> function2;
        String userId;
        Function1<? super thc, Unit> function1;
        int i = this.f11263a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                MediaAlbumSetView mediaAlbumSetView = (MediaAlbumSetView) obj2;
                thc thc = (thc) obj;
                int i2 = MediaAlbumSetView.i;
                Intrinsics.checkNotNullParameter(mediaAlbumSetView, "this$0");
                Intrinsics.checkNotNullParameter(thc, "$entry");
                if (!e8k.g() && (function1 = mediaAlbumSetView.h) != null) {
                    function1.invoke(thc);
                    return;
                }
                return;
            case 1:
                PersonDetailAlbumFragment personDetailAlbumFragment = (PersonDetailAlbumFragment) obj2;
                MenuItem menuItem = (MenuItem) obj;
                int i3 = PersonDetailAlbumFragment.x1;
                Intrinsics.checkNotNullParameter(personDetailAlbumFragment, "this$0");
                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                bc3.a();
                personDetailAlbumFragment.onOptionsItemSelected(menuItem);
                return;
            default:
                InviteMsg inviteMsg = (InviteMsg) obj2;
                InviteDynamicViewHolder inviteDynamicViewHolder = (InviteDynamicViewHolder) obj;
                int i4 = InviteDynamicViewHolder.l;
                Intrinsics.checkNotNullParameter(inviteMsg, "$this_apply");
                Intrinsics.checkNotNullParameter(inviteDynamicViewHolder, "this$0");
                if (bc3.a()) {
                    String albumId = inviteMsg.getAlbumId();
                    String str = "";
                    if (albumId == null) {
                        albumId = str;
                    }
                    User inviter = inviteMsg.getInviter();
                    if (!(inviter == null || (userId = inviter.getUserId()) == null)) {
                        str = userId;
                    }
                    boolean z2 = true;
                    if (albumId.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (str.length() <= 0) {
                            z2 = false;
                        }
                        if (z2 && (function2 = inviteDynamicViewHolder.k) != null) {
                            function2.invoke(albumId, str);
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
