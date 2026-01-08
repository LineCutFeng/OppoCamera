package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class c20 extends Lambda implements Function0<String> {
    final /* synthetic */ odb $configEntry;
    final /* synthetic */ int $configVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c20(int i, odb odb) {
        super(0);
        this.$configVersion = i;
        this.$configEntry = odb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "upgradeInnerStyle:configVersion->" + this.$configVersion + ",id->" + this.$configEntry.b();
    }
}
