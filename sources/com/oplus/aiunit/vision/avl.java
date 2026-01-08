package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TemplateFragment.kt */
/* loaded from: classes8.dex */
public final class avl extends Lambda implements Function0<Unit> {
    final /* synthetic */ ViewTreeObserver $observer;
    final /* synthetic */ TemplateFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public avl(ViewTreeObserver viewTreeObserver, TemplateFragment templateFragment) {
        super(0);
        this.$observer = viewTreeObserver;
        this.this$0 = templateFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.$observer.isAlive()) {
            this.$observer.removeOnWindowFocusChangeListener(this.this$0.R);
            this.this$0.R = null;
        }
    }
}
