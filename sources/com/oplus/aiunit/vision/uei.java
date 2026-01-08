package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: RandomUtil.kt */
/* loaded from: classes6.dex */
public final class uei {
    public static final int a(IpInfo ipInfo, Function1<? super String, Integer> function1) {
        return Math.max(0, function1.invoke(ipInfo.getIp()).intValue() + ipInfo.getWeight());
    }

    public static final List<IpInfo> b(List<IpInfo> list, int i, int i2, Function1<? super String, Integer> function1) {
        int size = list.size();
        if (i >= size) {
            return list;
        }
        int nextInt = new Random().nextInt(Math.max(1, i2)) + 1;
        int i3 = 0;
        for (int i4 = i; i4 < size; i4++) {
            IpInfo ipInfo = list.get(i4);
            i3 += a(ipInfo, function1);
            if (i3 >= nextInt) {
                list.remove(i4);
                list.add(i, ipInfo);
                return b(list, i + 1, i2 - a(ipInfo, function1), function1);
            }
        }
        return list;
    }

    public static final List<IpInfo> c(List<IpInfo> list, Function1<? super String, Integer> function1) {
        Intrinsics.checkNotNullParameter(list, "ipList");
        Intrinsics.checkNotNullParameter(function1, "extra");
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() == 1) {
            return list;
        }
        int i = 0;
        for (IpInfo ipInfo : list) {
            i += a(ipInfo, function1);
        }
        return b(list, 0, i, function1);
    }
}
