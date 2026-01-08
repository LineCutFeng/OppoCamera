package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.oplus.gallery.settingpage.SettingAutomaticCodingInfoActivity;

/* compiled from: SettingAutomaticCodingInfoActivity.kt */
/* loaded from: classes10.dex */
public final class r1k implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingAutomaticCodingInfoActivity f9241a;

    public r1k(SettingAutomaticCodingInfoActivity settingAutomaticCodingInfoActivity) {
        this.f9241a = settingAutomaticCodingInfoActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        SettingAutomaticCodingInfoActivity settingAutomaticCodingInfoActivity = this.f9241a;
        LinearLayout linearLayout = settingAutomaticCodingInfoActivity.A;
        if (!(linearLayout == null || (viewTreeObserver = linearLayout.getViewTreeObserver()) == null)) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        settingAutomaticCodingInfoActivity.i0();
    }
}
