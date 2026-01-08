package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.gallery.albumsetpage.allalbum.ui.MyAlbumSetTabFragment;
import com.oplus.gallery.searchpage.a;
import com.oplus.gallery.searchpage.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ofd implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8026a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ofd(Object obj, int i) {
        this.f8026a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f8026a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                MyAlbumSetTabFragment myAlbumSetTabFragment = (MyAlbumSetTabFragment) obj;
                int i3 = MyAlbumSetTabFragment.p0;
                Intrinsics.checkNotNullParameter(myAlbumSetTabFragment, "this$0");
                vid.h(true);
                Integer D3 = myAlbumSetTabFragment.D3();
                if (D3 != null) {
                    int intValue = D3.intValue();
                    COUIChipGroup cOUIChipGroup = myAlbumSetTabFragment.e0;
                    if (cOUIChipGroup != null) {
                        cOUIChipGroup.check(intValue);
                    }
                }
                COUIViewPager2 cOUIViewPager2 = myAlbumSetTabFragment.g0;
                if (cOUIViewPager2 != null) {
                    cOUIViewPager2.setCurrentItem(1);
                }
                dialogInterface.dismiss();
                return;
            case 1:
                qje qje = (qje) obj;
                Intrinsics.checkNotNullParameter(qje, "this$0");
                if (i != -1) {
                    qje.a();
                    return;
                }
                return;
            case 2:
                c cVar = (c) obj;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                c.a aVar = cVar.b;
                if (aVar != null) {
                    ((a) aVar).f15361a.R.H2();
                }
                cVar.f15364a = false;
                return;
            default:
                ae6 ae6 = (ae6) obj;
                ae6.getClass();
                dialogInterface.dismiss();
                ae6.t();
                return;
        }
    }
}
