package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.diff.ElementAdapter;
import com.oplus.gallery.business_lib.timeline.diff.ElementHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ElementAdapter.kt */
/* loaded from: classes8.dex */
public final class n07 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ElementAdapter<ElementHolder> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n07(ElementAdapter<ElementHolder> elementAdapter) {
        super(0);
        this.this$0 = elementAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.f13624a.invalidate();
    }
}
