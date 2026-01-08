package com.oplus.aiunit.vision;

import android.content.res.Configuration;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaddingActivitySystemBarStyle.kt */
/* loaded from: classes8.dex */
public final class tgd extends zya {
    public final BaseActivity b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tgd(BaseActivity baseActivity) {
        super(baseActivity);
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.b = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
    public final void o(WindowInsetsCompat windowInsetsCompat) {
        int i;
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        super.o(windowInsetsCompat);
        Insets d = qol.d(windowInsetsCompat, true);
        BaseActivity baseActivity = this.b;
        if (baseActivity.W()) {
            i = d.bottom;
        } else {
            i = 0;
        }
        int dimensionPixelSize = baseActivity.getResources().getDimensionPixelSize(R$dimen.common_content_not_flexible_padding_top);
        Configuration configuration = baseActivity.getWindow().getDecorView().getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        if (v28.b(configuration)) {
            dimensionPixelSize = baseActivity.getResources().getDimensionPixelSize(R$dimen.common_content_padding_top);
        }
        baseActivity.I0(d.left, dimensionPixelSize, d.right, i);
    }
}
