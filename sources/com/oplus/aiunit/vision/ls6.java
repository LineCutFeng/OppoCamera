package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerCategoryAdapter;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ls6 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6895a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ls6(Object obj, int i) {
        this.f6895a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f6895a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                EditorStickerUIController editorStickerUIController = (EditorStickerUIController) obj2;
                List list = (List) obj;
                int i2 = EditorStickerUIController.a0;
                Intrinsics.checkNotNullParameter(editorStickerUIController, "this$0");
                Intrinsics.checkNotNullParameter(list, "it");
                StickerCategoryAdapter stickerCategoryAdapter = editorStickerUIController.S;
                ViewPager2 viewPager2 = null;
                if (stickerCategoryAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryAdapter");
                    stickerCategoryAdapter = null;
                }
                stickerCategoryAdapter.submitList(CollectionsKt.toMutableList((Collection) list));
                ViewPager2 viewPager22 = editorStickerUIController.P;
                if (viewPager22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewpager");
                } else {
                    viewPager2 = viewPager22;
                }
                viewPager2.setOffscreenPageLimit(list.size());
                return;
            default:
                BaseProtocolTokenHandleBound.b((BaseProtocolTokenHandleBound) obj2, obj);
                return;
        }
    }
}
