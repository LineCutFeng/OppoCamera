package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImmersiveDecorationSection.kt */
/* loaded from: classes9.dex */
public final class dza extends Lambda implements Function0<String> {
    final /* synthetic */ e $decorationState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dza(e eVar) {
        super(0);
        this.$decorationState = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleDecorationStateChange] unhandled state: " + this.$decorationState;
    }
}
