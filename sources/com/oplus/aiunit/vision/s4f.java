package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class s4f extends Lambda implements Function0<String> {
    final /* synthetic */ String $newVersion;
    final /* synthetic */ String $oldVersion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s4f(String str, String str2) {
        super(0);
        this.$oldVersion = str;
        this.$newVersion = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "init,  oldVersion = " + this.$oldVersion + ", newVersion = " + this.$newVersion;
    }
}
