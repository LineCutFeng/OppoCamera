package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.coui.appcompat.panel.COUIBottomSheetBehavior;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class ebk extends COUIBottomSheetBehavior.COUIBottomSheetCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareViewBinding f3623a;
    public final /* synthetic */ Context b;

    public ebk(ShareViewBinding shareViewBinding, Context context) {
        this.f3623a = shareViewBinding;
        this.b = context;
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.COUIBottomSheetCallback
    public final void onSlide(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "bottomSheet");
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.COUIBottomSheetCallback
    public final void onStateChanged(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "bottomSheet");
        if (i == 4 || i == 5) {
            this.f3623a.g(this.b);
        }
    }
}
