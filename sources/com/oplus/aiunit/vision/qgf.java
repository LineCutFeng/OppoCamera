package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class qgf extends Lambda implements Function0<Unit> {
    final /* synthetic */ e.b $decorationState;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qgf(e.b bVar, PhotoContainerSection photoContainerSection) {
        super(0);
        this.$decorationState = bVar;
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$decorationState.b.e.invoke();
        PhotoContainerSection.c0(this.this$0).L().j(true);
        View view = this.this$0.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDecorationView");
            view = null;
        }
        view.setAlpha(0.0f);
    }
}
