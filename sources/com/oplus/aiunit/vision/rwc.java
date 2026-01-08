package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MenuActionView.kt */
/* loaded from: classes8.dex */
public final class rwc extends Lambda implements Function0<View> {
    final /* synthetic */ View $icon;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rwc(View view) {
        super(0);
        this.$icon = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final View invoke() {
        ViewParent parent = this.$icon.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.$icon);
        }
        return this.$icon;
    }
}
