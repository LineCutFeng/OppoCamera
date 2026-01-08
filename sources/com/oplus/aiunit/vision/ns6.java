package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.oplus.gallery.photoeditor.R$plurals;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ns6 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7745a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ns6(Object obj, int i) {
        this.f7745a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f7745a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                EditorStickerUIController editorStickerUIController = (EditorStickerUIController) obj2;
                StickerItem stickerItem = (StickerItem) obj;
                int i2 = EditorStickerUIController.a0;
                Intrinsics.checkNotNullParameter(editorStickerUIController, "this$0");
                Intrinsics.checkNotNullParameter(stickerItem, "stickItem");
                if (Intrinsics.areEqual(stickerItem.getName(), "sticker-enter-custom")) {
                    editorStickerUIController.C0();
                    editorStickerUIController.B0();
                    return;
                }
                kg8.c("EditorStickerUIController", 3, new us6(editorStickerUIController));
                StickerView stickerView = editorStickerUIController.H;
                if (stickerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                    stickerView = null;
                }
                int size = stickerView.getDrawableStack().size();
                int i3 = EditorStickerUIController.a0;
                if (size == i3) {
                    kim.h(editorStickerUIController.c.getResources().getQuantityString(R$plurals.picture_editor_add_sticker_num_limit_remind, i3, Integer.valueOf(i3)));
                    return;
                } else {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(editorStickerUIController), tfj.b(Dispatchers.INSTANCE), null, new vs6(stickerItem, editorStickerUIController, null), 2, null);
                    return;
                }
            default:
                BaseProtocolTokenHandleBound.g((BaseProtocolTokenHandleBound) obj2, obj);
                return;
        }
    }
}
