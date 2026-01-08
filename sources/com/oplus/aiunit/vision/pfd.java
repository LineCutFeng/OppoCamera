package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.f0n;
import com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetTabFragment;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class pfd implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8484a;

    public /* synthetic */ pfd(int i) {
        this.f8484a = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f8484a) {
            case 0:
                int i2 = MyAlbumSetTabFragment.p0;
                dialogInterface.dismiss();
                return;
            default:
                f0n.a aVar = f0n.f3916a;
                if (aVar != null) {
                    ((joc) aVar).b(false);
                    return;
                }
                return;
        }
    }
}
