package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class qk0 extends Lambda implements Function0<String> {
    final /* synthetic */ int $insertAlbumCount;
    final /* synthetic */ Ref.IntRef $insertEntryCount;
    final /* synthetic */ Ref.ObjectRef<StringBuilder> $sbLog;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qk0(int i, Ref.IntRef intRef, Ref.ObjectRef<StringBuilder> objectRef) {
        super(0);
        this.$insertAlbumCount = i;
        this.$insertEntryCount = intRef;
        this.$sbLog = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "insertTable: aCount=" + this.$insertAlbumCount + ",bCount=" + this.$insertEntryCount.element + ' ' + ((Object) this.$sbLog.element);
    }
}
