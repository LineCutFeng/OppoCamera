package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.fragment.app.FragmentResultListener;
import com.oplus.gallery.pictureeditorpage.app.sticker.EditorStickerUIController;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class qs6 implements FragmentResultListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorStickerUIController f9144a;

    public /* synthetic */ qs6(EditorStickerUIController editorStickerUIController) {
        this.f9144a = editorStickerUIController;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        EditorStickerUIController.d.invokeSuspend$lambda$2$lambda$1(this.f9144a, str, bundle);
    }
}
