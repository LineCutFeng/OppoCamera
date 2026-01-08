package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class an5 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DiySizeContentFragment f1999a;

    public /* synthetic */ an5(DiySizeContentFragment diySizeContentFragment) {
        this.f1999a = diySizeContentFragment;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = DiySizeContentFragment.y;
        DiySizeContentFragment diySizeContentFragment = this.f1999a;
        Intrinsics.checkNotNullParameter(diySizeContentFragment, "this$0");
        diySizeContentFragment.T1(z, false);
        diySizeContentFragment.Q1(z);
        if (z) {
            diySizeContentFragment.o = 0;
            COUIEditText cOUIEditText = diySizeContentFragment.f;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widthEditText");
                cOUIEditText = null;
            }
            if (cOUIEditText.length() >= 9) {
                diySizeContentFragment.T1(false, false);
            }
        }
    }
}
