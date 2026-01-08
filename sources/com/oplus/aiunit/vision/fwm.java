package com.oplus.aiunit.vision;

import com.coui.appcompat.chip.COUIChipGroup;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.gallery.albumsetpage.travel.ui.TravelAlbumSetTabFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class fwm implements COUIChipGroup.OnCheckedStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TravelAlbumSetTabFragment f4318a;

    public /* synthetic */ fwm(TravelAlbumSetTabFragment travelAlbumSetTabFragment) {
        this.f4318a = travelAlbumSetTabFragment;
    }

    @Override // com.coui.appcompat.chip.COUIChipGroup.OnCheckedStateChangeListener
    public final void onCheckedChanged(COUIChipGroup cOUIChipGroup, List list) {
        int i = TravelAlbumSetTabFragment.m0;
        TravelAlbumSetTabFragment travelAlbumSetTabFragment = this.f4318a;
        Intrinsics.checkNotNullParameter(travelAlbumSetTabFragment, "this$0");
        Intrinsics.checkNotNullParameter(cOUIChipGroup, "chipGroup");
        Intrinsics.checkNotNullParameter(list, "checkedIds");
        if (list.isEmpty()) {
            kg8.H("TravelAlbumSetTabFragment", 3, TravelAlbumSetTabFragment.a.INSTANCE);
            return;
        }
        Integer num = (Integer) list.get(0);
        COUIViewPager2 cOUIViewPager2 = travelAlbumSetTabFragment.l0;
        if (cOUIViewPager2 != null) {
            int childCount = cOUIChipGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                int id = cOUIChipGroup.getChildAt(i2).getId();
                if (num != null && id == num.intValue()) {
                    cOUIViewPager2.setCurrentItem(i2);
                }
            }
        }
    }
}
