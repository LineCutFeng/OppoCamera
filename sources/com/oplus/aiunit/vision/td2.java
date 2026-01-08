package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenCompareComponent.kt */
/* loaded from: classes9.dex */
public final class td2 extends Lambda implements Function0<String> {
    final /* synthetic */ DynamicVisibility $dynamicVisibility;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public td2(DynamicVisibility dynamicVisibility) {
        super(0);
        this.$dynamicVisibility = dynamicVisibility;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateBrightenCompareVisibility: dynamicVisibility = " + this.$dynamicVisibility.name();
    }
}
