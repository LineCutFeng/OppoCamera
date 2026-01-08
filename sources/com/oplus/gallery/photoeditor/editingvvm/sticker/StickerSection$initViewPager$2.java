package com.oplus.gallery.photoeditor.editingvvm.sticker;

import androidx.viewpager2.widget.ViewPager2;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.hbl;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerCategoryAdapter;
import kotlin.Metadata;
import kotlin.Unit;

/* compiled from: StickerSection.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/sticker/StickerSection$initViewPager$2", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class StickerSection$initViewPager$2 extends ViewPager2.OnPageChangeCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StickerSection f15014a;

    public StickerSection$initViewPager$2(StickerSection stickerSection) {
        this.f15014a = stickerSection;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        boolean z;
        ViewPager2 viewPager2;
        super.onPageSelected(i);
        StickerSection stickerSection = this.f15014a;
        stickerSection.x0();
        Boolean bool = (Boolean) han.d(stickerSection.j, "StickerVM/UpdateViewpagerState", Integer.valueOf(i));
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        if (z && (viewPager2 = stickerSection.s) != null) {
            viewPager2.setVisibility(0);
        }
        StickerCategoryAdapter stickerCategoryAdapter = stickerSection.r;
        if (stickerCategoryAdapter != null) {
            stickerCategoryAdapter.f15019a = i;
        }
        if (stickerCategoryAdapter != null) {
            stickerCategoryAdapter.notifyDataSetChanged();
        }
        gmd<Unit> gmd = stickerSection.E;
        if (gmd != null) {
            gmd.a(new hbl(StickerUiEventId.UPDATE_VIEWPAGER_CURRENT_POS, i, null, null, false, 502));
        }
    }
}
