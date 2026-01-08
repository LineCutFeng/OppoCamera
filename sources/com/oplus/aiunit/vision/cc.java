package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIFuncFeatureHelper.kt */
/* loaded from: classes9.dex */
public final class cc extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $contain;
    final /* synthetic */ String $device;
    final /* synthetic */ List<String> $whiteList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cc(boolean z, String str, List<String> list) {
        super(0);
        this.$contain = z;
        this.$device = str;
        this.$whiteList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isContainInDeviceList] contain:" + this.$contain + ", device:" + this.$device + ", whiteList:" + this.$whiteList;
    }
}
