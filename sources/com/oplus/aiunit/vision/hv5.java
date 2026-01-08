package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DraggableListAdapter.kt */
/* loaded from: classes8.dex */
public final class hv5 extends Lambda implements Function0<String> {
    final /* synthetic */ DraggableListAdapter<uln> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hv5(DraggableListAdapter<uln> draggableListAdapter) {
        super(0);
        this.this$0 = draggableListAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifyDataMoved draggingMap=" + this.this$0.H;
    }
}
