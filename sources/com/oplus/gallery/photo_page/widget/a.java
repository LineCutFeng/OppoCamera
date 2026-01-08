package com.oplus.gallery.photo_page.widget;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoAnimatedReplacementView.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function0<Unit> $onEnd;
    final /* synthetic */ boolean $removeView;
    final /* synthetic */ View $this_hideWithAnimation;
    final /* synthetic */ PhotoAnimatedReplacementView this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(PhotoAnimatedReplacementView photoAnimatedReplacementView, boolean z, View view, Function0<Unit> function0) {
        super(1);
        this.this$0 = photoAnimatedReplacementView;
        this.$removeView = z;
        this.$this_hideWithAnimation = view;
        this.$onEnd = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        PhotoAnimatedReplacementView photoAnimatedReplacementView = this.this$0;
        photoAnimatedReplacementView.g = null;
        photoAnimatedReplacementView.setHideAnimation(null);
        if (this.$removeView) {
            this.this$0.removeView(this.$this_hideWithAnimation);
        }
        Function0<Unit> function0 = this.$onEnd;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
