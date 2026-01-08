package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class bn5 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DiySizeContentFragment f2438a;

    public /* synthetic */ bn5(DiySizeContentFragment diySizeContentFragment) {
        this.f2438a = diySizeContentFragment;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = DiySizeContentFragment.y;
        DiySizeContentFragment diySizeContentFragment = this.f2438a;
        Intrinsics.checkNotNullParameter(diySizeContentFragment, "this$0");
        diySizeContentFragment.O1(z, false);
        diySizeContentFragment.Q1(z);
        if (z) {
            diySizeContentFragment.o = 1;
            COUIEditText cOUIEditText = diySizeContentFragment.g;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heightEditText");
                cOUIEditText = null;
            }
            if (cOUIEditText.length() >= 9) {
                diySizeContentFragment.O1(false, false);
            }
        }
    }
}
