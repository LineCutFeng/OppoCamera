package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class kgf extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ int $finalVisibility;
    final /* synthetic */ Function0<Unit> $onEnd;
    final /* synthetic */ View $this_hide;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kgf(View view, int i, Function0<Unit> function0, PhotoContainerSection photoContainerSection) {
        super(1);
        this.$this_hide = view;
        this.$finalVisibility = i;
        this.$onEnd = function0;
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        this.$this_hide.setVisibility(this.$finalVisibility);
        Function0<Unit> function0 = this.$onEnd;
        if (function0 != null) {
            function0.invoke();
        }
        this.this$0.r.remove(this.$this_hide);
    }
}
