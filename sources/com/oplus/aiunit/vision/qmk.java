package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.coloros.gallery3d.app.sidepane.ui.a;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class qmk implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9064a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qmk(int i, Object obj, Object obj2) {
        this.f9064a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f9064a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                a aVar = (a) obj2;
                AlbumViewData albumViewData = (AlbumViewData) obj;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Intrinsics.checkNotNullParameter(albumViewData, "$data");
                a.AbstractC0069a aVar2 = aVar.q;
                if (aVar2 != null) {
                    aVar2.b(albumViewData);
                    return;
                }
                return;
            default:
                SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment = (SharedAlbumAccountInviteFragment) obj2;
                String str = (String) obj;
                int i3 = SharedAlbumAccountInviteFragment.q0;
                Intrinsics.checkNotNullParameter(sharedAlbumAccountInviteFragment, "this$0");
                Intrinsics.checkNotNullParameter(str, "$permission");
                z7j.b(sharedAlbumAccountInviteFragment.requireActivity(), str);
                dialogInterface.dismiss();
                return;
        }
    }
}
