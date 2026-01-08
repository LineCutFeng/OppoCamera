package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class old implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8105a;
    public final /* synthetic */ Object b;

    public /* synthetic */ old(Object obj, int i) {
        this.f8105a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f8105a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                qld qld = (qld) obj;
                Intrinsics.checkNotNullParameter(qld, "this$0");
                b3a<qld> b3a = qld.h;
                if (b3a != null) {
                    b3a.a(qld);
                    return;
                }
                return;
            default:
                SharedAlbumMainFragment sharedAlbumMainFragment = (SharedAlbumMainFragment) obj;
                int i3 = SharedAlbumMainFragment.e0;
                Intrinsics.checkNotNullParameter(sharedAlbumMainFragment, "this$0");
                dialogInterface.dismiss();
                vck.a(sharedAlbumMainFragment);
                return;
        }
    }
}
