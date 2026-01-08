package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import com.oplus.gallery.pictureeditorpage.BasePictureFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BasePictureFragment.kt */
/* loaded from: classes10.dex */
public final class ft1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ViewTreeObserver $observer;
    final /* synthetic */ BasePictureFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ft1(ViewTreeObserver viewTreeObserver, BasePictureFragment basePictureFragment) {
        super(0);
        this.$observer = viewTreeObserver;
        this.this$0 = basePictureFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.$observer.isAlive()) {
            this.$observer.removeOnWindowFocusChangeListener(this.this$0.O);
        }
    }
}
