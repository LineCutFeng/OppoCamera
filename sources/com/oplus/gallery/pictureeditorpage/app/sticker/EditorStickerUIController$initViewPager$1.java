package com.oplus.gallery.pictureeditorpage.app.sticker;

import androidx.viewpager2.widget.ViewPager2;
import com.oplus.aiunit.vision.jkh;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerCategoryAdapter;
import com.oplus.gallery.pictureeditorpage.app.sticker.viewmodel.StickerViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorStickerUIController.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/sticker/EditorStickerUIController$initViewPager$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorStickerUIController$initViewPager$1 extends ViewPager2.OnPageChangeCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorStickerUIController f15315a;

    public EditorStickerUIController$initViewPager$1(EditorStickerUIController editorStickerUIController) {
        this.f15315a = editorStickerUIController;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public final void onPageSelected(int i) {
        boolean z;
        super.onPageSelected(i);
        EditorStickerUIController editorStickerUIController = this.f15315a;
        editorStickerUIController.C0();
        if (i == 0 || editorStickerUIController.B) {
            z = false;
        } else {
            z = true;
        }
        StickerViewModel stickerViewModel = null;
        if (z) {
            editorStickerUIController.B = true ^ editorStickerUIController.B;
            ViewPager2 viewPager2 = editorStickerUIController.P;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewpager");
                viewPager2 = null;
            }
            viewPager2.setVisibility(0);
        }
        StickerCategoryAdapter stickerCategoryAdapter = editorStickerUIController.S;
        if (stickerCategoryAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
            stickerCategoryAdapter = null;
        }
        stickerCategoryAdapter.f15019a = i;
        StickerCategoryAdapter stickerCategoryAdapter2 = editorStickerUIController.S;
        if (stickerCategoryAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
            stickerCategoryAdapter2 = null;
        }
        stickerCategoryAdapter2.notifyDataSetChanged();
        StickerViewModel stickerViewModel2 = editorStickerUIController.T;
        if (stickerViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
        } else {
            stickerViewModel = stickerViewModel2;
        }
        stickerViewModel.h.setValue(new jkh(i));
    }
}
