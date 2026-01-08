package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.gallery.foundation.ui.systembar.a;
import com.support.appcompat.R$attr;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivitySystemBarStyle.kt */
/* loaded from: classes9.dex */
public class zya extends hma {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f13188a;

    public zya(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f13188a = activity;
    }

    @Override // com.oplus.aiunit.vision.hma
    public void n() {
        Activity activity = this.f13188a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.systembar.IActivitySystemBarController");
        a aVar = (a) activity;
        aVar.N0();
        aVar.q(!COUIDarkModeUtil.isNightMode(activity));
        aVar.y(COUIContextUtil.getAttrColor(activity, R$attr.couiColorBackground));
    }

    @Override // com.oplus.aiunit.vision.hma
    public void o(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Activity activity = this.f13188a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.foundation.ui.systembar.IActivitySystemBarController");
        a aVar = (a) activity;
        if (!aVar.W()) {
            aVar.y(0);
        }
    }
}
