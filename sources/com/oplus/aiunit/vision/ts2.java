package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CacheAlbumBackupRestore.kt */
/* loaded from: classes8.dex */
public final class ts2 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<StringBuilder> $sbLog;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ts2(Ref.ObjectRef<StringBuilder> objectRef) {
        super(0);
        this.$sbLog = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateOldPhoneAlbumInfoIfNeed] error:" + ((Object) this.$sbLog.element);
    }
}
