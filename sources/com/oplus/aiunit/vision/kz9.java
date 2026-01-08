package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HlogChannel.kt */
/* loaded from: classes9.dex */
public final class kz9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $businessPkg;
    final /* synthetic */ String $logPath;
    final /* synthetic */ String $processName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kz9(String str, String str2, String str3) {
        super(0);
        this.$processName = str;
        this.$businessPkg = str2;
        this.$logPath = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "init processName:" + this.$processName + " businessType:gallery, bizSubType:, businessPkg:" + this.$businessPkg + ", logPath:" + this.$logPath;
    }
}
