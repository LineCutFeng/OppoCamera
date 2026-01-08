package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class bgf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bgf(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        boolean areEqual = Intrinsics.areEqual(PhotoContainerSection.c0(this.this$0).S().U.getValue(), Boolean.TRUE);
        e value = PhotoContainerSection.c0(this.this$0).S().z.getValue();
        if (!areEqual && (value instanceof e.c)) {
            this.this$0.A0((e.c) value);
        }
    }
}
