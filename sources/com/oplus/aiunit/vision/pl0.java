package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class pl0 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<StringBuilder> $sbLog;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pl0(Ref.ObjectRef<StringBuilder> objectRef) {
        super(0);
        this.$sbLog = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[restoreSortAndCoverIfNeed] error:" + ((Object) this.$sbLog.element);
    }
}
