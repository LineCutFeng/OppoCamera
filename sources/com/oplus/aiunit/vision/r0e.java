package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveMigrateExtendInfoTask.kt */
/* loaded from: classes10.dex */
public final class r0e extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r0e(boolean z) {
        super(0);
        this.$it = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return c21.b(new StringBuilder("[migrateExtensionData] clone result="), this.$it, " .");
    }
}
