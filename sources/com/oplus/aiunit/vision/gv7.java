package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileOperationByFuse.kt */
/* loaded from: classes10.dex */
public final class gv7 extends Lambda implements Function0<String> {
    final /* synthetic */ wli $recycleOperationEntry;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gv7(wli wli) {
        super(0);
        this.$recycleOperationEntry = wli;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return q62.a(que.b, this.$recycleOperationEntry.f11752a, new StringBuilder("restoreFileFromRecycleBatch, rename to fail, path = "));
    }
}
