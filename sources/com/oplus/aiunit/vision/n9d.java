package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.draganddrop.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MoveToDrawable.kt */
/* loaded from: classes8.dex */
public final class n9d extends Lambda implements Function0<Float> {
    final /* synthetic */ p9d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n9d(p9d p9d) {
        super(0);
        this.this$0 = p9d;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        return Float.valueOf(this.this$0.f8398a.getResources().getDimension(R$dimen.common_drag_shadow_small_photo_padding));
    }
}
