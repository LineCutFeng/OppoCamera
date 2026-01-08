package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import com.oplus.gallery.basebiz.R$style;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.ui.dialog.SafeBoxEntryTipsDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OPOldHiddenCollectionHelper.kt */
/* loaded from: classes8.dex */
public final class yrd extends Lambda implements Function0<SafeBoxEntryTipsDialog> {
    final /* synthetic */ zrd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yrd(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(zrd zrd, View view) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        zrd.d(zrd);
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(zrd zrd) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        zrd.d(zrd);
    }

    @Override // kotlin.jvm.functions.Function0
    public final SafeBoxEntryTipsDialog invoke() {
        Activity activity = this.this$0.f13110a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
        int i = R$style.BaseStatementAndGuideTheme;
        zrd zrd = this.this$0;
        return new SafeBoxEntryTipsDialog((BaseActivity) activity, i, new g36(zrd, 1), new xrd(zrd));
    }
}
