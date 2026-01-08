package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveMigrateExtendInfoTask.kt */
/* loaded from: classes10.dex */
public final class s0e extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s0e(Throwable th) {
        super(0);
        this.$it = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return hb5.b(this.$it, new StringBuilder("[migrateExtensionData] something is wrong, so we can not migrate: "));
    }
}
