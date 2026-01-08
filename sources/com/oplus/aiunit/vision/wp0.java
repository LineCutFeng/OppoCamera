package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okhttp3.httpdns.IpInfo;

/* compiled from: AllnetDnsSub.kt */
/* loaded from: classes6.dex */
public final class wp0 extends Lambda implements Function1<List<? extends IpInfo>, Boolean> {
    public static final wp0 INSTANCE = new wp0();

    public wp0() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(List<? extends IpInfo> list) {
        return Boolean.valueOf(invoke((List<IpInfo>) list));
    }

    public final boolean invoke(List<IpInfo> list) {
        List<IpInfo> list2 = list;
        return true ^ (list2 == null || list2.isEmpty());
    }
}
