package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintStatusElement.kt */
/* loaded from: classes8.dex */
public final class thm extends dk5 {
    public final Activity f;
    public final float g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public thm(FragmentActivity fragmentActivity, gnb gnb, boolean z) {
        super(gnb);
        float f;
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.f = fragmentActivity;
        if (z) {
            f = 0.5f;
        } else {
            f = this.c;
        }
        this.g = f;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final float b() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void d(float f) {
        BaseActivity baseActivity;
        Activity activity = this.f;
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            baseActivity.q(true);
        }
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void e(float f) {
        gma gma;
        fma fma;
        Activity activity = this.f;
        BaseActivity baseActivity = null;
        if (activity instanceof gma) {
            gma = (gma) activity;
        } else {
            gma = null;
        }
        if (gma != null) {
            fma = gma.e();
        } else {
            fma = null;
        }
        if (!hma.i(fma) || COUIDarkModeUtil.isNightMode(activity)) {
            if (activity instanceof BaseActivity) {
                baseActivity = (BaseActivity) activity;
            }
            if (baseActivity != null) {
                baseActivity.q(false);
                return;
            }
            return;
        }
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        }
        if (baseActivity != null) {
            baseActivity.q(true);
        }
    }
}
