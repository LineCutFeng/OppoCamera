package com.oplus.aiunit.vision;

import androidx.viewpager2.widget.ViewPager2;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorStickerUIController.kt */
/* loaded from: classes10.dex */
public final class ss6 implements iae {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorStickerUIController f10054a;

    public ss6(EditorStickerUIController editorStickerUIController) {
        this.f10054a = editorStickerUIController;
    }

    @Override // com.oplus.aiunit.vision.iae
    public final void M(StickerAdapter.a aVar, boolean z) {
        Intrinsics.checkNotNullParameter(aVar, "block");
    }

    @Override // com.oplus.aiunit.vision.iae
    public final void W(StickerItem stickerItem, String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "type");
        EditorStickerUIController editorStickerUIController = this.f10054a;
        editorStickerUIController.C0();
        if (num != null) {
            int intValue = num.intValue();
            ViewPager2 viewPager2 = editorStickerUIController.P;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewpager");
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(intValue, false);
        }
    }
}
