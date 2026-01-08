package com.oplus.aiunit.vision;

import android.content.res.ColorStateList;
import android.view.View;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumInviteListFragment;
import com.oplus.gallery.sharedalbumpage.view.a;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NoLineClickSpan.kt */
@SourceDebugExtension({"SMAP\nNoLineClickSpan.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineClickSpanKt$setNoLineClickableSpan$1$1\n+ 2 SharedAlbumInviteListFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumInviteListFragment\n*L\n1#1,137:1\n204#2,3:138\n*E\n"})
/* loaded from: classes10.dex */
public final class edk extends xjd {
    public final /* synthetic */ SharedAlbumInviteListFragment b;
    public final /* synthetic */ COUIToolTips c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public edk(ColorStateList colorStateList, SharedAlbumInviteListFragment sharedAlbumInviteListFragment, COUIToolTips cOUIToolTips) {
        super(colorStateList);
        this.b = sharedAlbumInviteListFragment;
        this.c = cOUIToolTips;
        Intrinsics.checkNotNull(colorStateList);
    }

    @Override // com.oplus.aiunit.vision.xjd, android.text.style.ClickableSpan
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SharedAlbumInviteListFragment sharedAlbumInviteListFragment = this.b;
        if (((SharedAlbumMemberViewModel) sharedAlbumInviteListFragment.U.getValue()).K()) {
            kim.g(R$string.shared_album_full_no_invite);
        } else {
            ((a) sharedAlbumInviteListFragment.V.getValue()).a();
        }
        this.c.dismiss();
    }
}
