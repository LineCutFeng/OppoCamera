package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizeContentFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class cn5 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DiySizeContentFragment f2907a;

    public /* synthetic */ cn5(DiySizeContentFragment diySizeContentFragment) {
        this.f2907a = diySizeContentFragment;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = DiySizeContentFragment.y;
        DiySizeContentFragment diySizeContentFragment = this.f2907a;
        Intrinsics.checkNotNullParameter(diySizeContentFragment, "this$0");
        diySizeContentFragment.S1(z, false);
        if (z) {
            diySizeContentFragment.o = 2;
            COUIEditText cOUIEditText = diySizeContentFragment.h;
            if (cOUIEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sizeEditText");
                cOUIEditText = null;
            }
            if (cOUIEditText.length() >= 9) {
                diySizeContentFragment.S1(false, false);
            }
        }
    }
}
