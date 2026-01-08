package com.oplus.aiunit.vision;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewBottomFragment;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class qtj implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9162a;
    public final /* synthetic */ LifecycleOwner b;

    public /* synthetic */ qtj(LifecycleOwner lifecycleOwner, int i) {
        this.f9162a = i;
        this.b = lifecycleOwner;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.f9162a;
        LifecycleOwner lifecycleOwner = this.b;
        switch (i9) {
            case 0:
                SelectionPreviewBottomFragment selectionPreviewBottomFragment = (SelectionPreviewBottomFragment) lifecycleOwner;
                int i10 = SelectionPreviewBottomFragment.w0;
                Intrinsics.checkNotNullParameter(selectionPreviewBottomFragment, "this$0");
                if (i4 - i2 != i8 - i6) {
                    if (view.getHandler() != null && view.getHandler().hasCallbacks(selectionPreviewBottomFragment.j0)) {
                        view.removeCallbacks(selectionPreviewBottomFragment.j0);
                    }
                    view.post(selectionPreviewBottomFragment.j0);
                    return;
                }
                return;
            default:
                EditorStickerUIController.a.invoke$lambda$0((EditorStickerUIController) lifecycleOwner, view, i, i2, i3, i4, i5, i6, i7, i8);
                return;
        }
    }
}
