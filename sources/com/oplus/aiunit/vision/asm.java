package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class asm extends Lambda implements Function0<k38> {
    final /* synthetic */ orm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public asm(orm orm) {
        super(0);
        this.this$0 = orm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final k38 invoke() {
        k38 x;
        LayoutManager layoutManager = (LayoutManager) this.this$0.p.getValue();
        return (layoutManager == null || (x = layoutManager.x()) == null) ? new k38(0, 0) : x;
    }
}
