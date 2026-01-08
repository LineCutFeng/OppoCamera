package com.oplus.gallery.cast_page.viewmodel;

import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentViewModel.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isChanged;
    final /* synthetic */ PresentationContentViewModel.h $newViewData;
    final /* synthetic */ Integer $oldFocusSlot;
    final /* synthetic */ PresentationContentViewModel.h $oldViewData;
    final /* synthetic */ int $slot;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(Integer num, int i, boolean z, PresentationContentViewModel.h hVar, PresentationContentViewModel.h hVar2) {
        super(0);
        this.$oldFocusSlot = num;
        this.$slot = i;
        this.$isChanged = z;
        this.$oldViewData = hVar;
        this.$newViewData = hVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[postFocusSlot] focusSlot=(" + this.$oldFocusSlot + " --> " + this.$slot + "), viewData=(isChanged=" + this.$isChanged + ", " + this.$oldViewData + " --> " + this.$newViewData + ')';
    }
}
