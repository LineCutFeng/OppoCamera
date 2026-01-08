package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class uff extends Lambda implements Function0<Unit> {
    final /* synthetic */ e.c $showDecorationState;
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uff(e.c cVar, PhotoContainerSection photoContainerSection) {
        super(0);
        this.$showDecorationState = cVar;
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$showDecorationState.b.d.invoke();
        PhotoContainerSection.c0(this.this$0).L().j(true);
    }
}
