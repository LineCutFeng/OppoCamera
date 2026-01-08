package com.oplus.aiunit.vision;

import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaddingActivitySystemBarStyle.kt */
/* loaded from: classes8.dex */
public class ape extends zya {
    public final BaseActivity b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ape(BaseActivity baseActivity) {
        super(baseActivity);
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.b = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
    public void o(WindowInsetsCompat windowInsetsCompat) {
        int i;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.o(windowInsetsCompat);
        Insets d = qol.d(windowInsetsCompat, true);
        BaseActivity baseActivity = this.b;
        int B = baseActivity.B(true);
        if (baseActivity.W()) {
            i = d.bottom;
        } else {
            i = 0;
        }
        baseActivity.I0(d.left, B, d.right, i);
    }
}
