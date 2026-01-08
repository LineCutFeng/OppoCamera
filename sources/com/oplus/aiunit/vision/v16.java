package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoBRComponent.kt */
/* loaded from: classes9.dex */
public final class v16 extends Lambda implements Function0<String> {
    final /* synthetic */ int $backupComponentVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v16(int i) {
        super(0);
        this.$backupComponentVersion = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("checkConfigIfCanRestore, backupVersion="), this.$backupComponentVersion, ", currentVersion=1");
    }
}
