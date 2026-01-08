package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vj8 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11287a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vj8(Object obj, int i) {
        this.f11287a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f11287a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                p8n p8n = (p8n) obj;
                Intrinsics.checkNotNullParameter(p8n, "$action");
                dialogInterface.dismiss();
                p8n.j.a();
                return;
            case 1:
                mwe.c cVar = (mwe.c) obj;
                int i3 = mwe.f7357a;
                Intrinsics.checkNotNullParameter(cVar, "$positiveClick");
                cVar.b();
                return;
            default:
                SharedAlbumMainFragment sharedAlbumMainFragment = (SharedAlbumMainFragment) obj;
                int i4 = SharedAlbumMainFragment.e0;
                Intrinsics.checkNotNullParameter(sharedAlbumMainFragment, "this$0");
                au3.d().C(true);
                sharedAlbumMainFragment.B3();
                return;
        }
    }
}
