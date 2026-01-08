package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.oplus.gallery.settingpage.SettingPrivacyWatermarkInfoActivity;

/* compiled from: SettingPrivacyWatermarkInfoActivity.kt */
/* loaded from: classes10.dex */
public final class w1k implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingPrivacyWatermarkInfoActivity f11524a;

    public w1k(SettingPrivacyWatermarkInfoActivity settingPrivacyWatermarkInfoActivity) {
        this.f11524a = settingPrivacyWatermarkInfoActivity;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        SettingPrivacyWatermarkInfoActivity settingPrivacyWatermarkInfoActivity = this.f11524a;
        LinearLayout linearLayout = settingPrivacyWatermarkInfoActivity.A;
        if (!(linearLayout == null || (viewTreeObserver = linearLayout.getViewTreeObserver()) == null)) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        settingPrivacyWatermarkInfoActivity.i0();
    }
}
