package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TemplateFragment.kt */
/* loaded from: classes8.dex */
public final class cvl extends Lambda implements Function0<Unit> {
    final /* synthetic */ TemplateFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cvl(TemplateFragment templateFragment) {
        super(0);
        this.this$0 = templateFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        FragmentActivity activity = this.this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }
}
