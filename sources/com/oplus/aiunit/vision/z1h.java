package com.oplus.aiunit.vision;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.a;
import com.oplus.gallery.photo_page.widget.menu.MenuActionView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoTopMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class z1h extends View.AccessibilityDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f12807a;
    public final /* synthetic */ MenuActionView b;

    public z1h(a aVar, MenuActionView menuActionView) {
        this.f12807a = aVar;
        this.b = menuActionView;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(CompoundButton.class.getName());
        boolean z = this.f12807a.e;
        MenuActionView menuActionView = this.b;
        if (z) {
            str = menuActionView.getResources().getString(R$string.base_talkback_checkbox_checked);
        } else {
            str = menuActionView.getResources().getString(R$string.base_talkback_checkbox_uncheck);
        }
        accessibilityNodeInfo.setStateDescription(str);
    }
}
