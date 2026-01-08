package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class dt1 implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BasePictureFragment f3403a;

    public /* synthetic */ dt1(BasePictureFragment basePictureFragment) {
        this.f3403a = basePictureFragment;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        int i = BasePictureFragment.Y;
        BasePictureFragment basePictureFragment = this.f3403a;
        Intrinsics.checkNotNullParameter(basePictureFragment, "this$0");
        r7l a1 = basePictureFragment.a1();
        if (!a1.c.isEmpty()) {
            a1.d().getClass();
        }
    }
}
