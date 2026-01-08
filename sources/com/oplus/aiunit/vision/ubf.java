package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class ubf extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoCastingSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ubf(PhotoCastingSection photoCastingSection) {
        super(1);
        this.this$0 = photoCastingSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            PhotoPageManagementViewModel.PageTransitionState value = this.this$0.D().S().C.getValue();
            if (!(value != null ? value.isDoingTransition() : false)) {
                PhotoPageManagementViewModel.n(this.this$0.D().S(), false, null, 6);
            }
        }
    }
}
