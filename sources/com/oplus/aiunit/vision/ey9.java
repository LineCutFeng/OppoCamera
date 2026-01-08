package com.oplus.aiunit.vision;

import com.heytap.httpdns.webkit.extension.util.DnsEnv;
import com.heytap.httpdns.webkit.extension.util.DnsLogLevel;

/* loaded from: classes6.dex */
public final /* synthetic */ class ey9 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f3894a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DnsLogLevel.values().length];
        f3894a = iArr;
        iArr[DnsLogLevel.LEVEL_VERBOSE.ordinal()] = 1;
        iArr[DnsLogLevel.LEVEL_DEBUG.ordinal()] = 2;
        iArr[DnsLogLevel.LEVEL_INFO.ordinal()] = 3;
        iArr[DnsLogLevel.LEVEL_WARNING.ordinal()] = 4;
        iArr[DnsLogLevel.LEVEL_ERROR.ordinal()] = 5;
        iArr[DnsLogLevel.LEVEL_NONE.ordinal()] = 6;
        int[] iArr2 = new int[DnsEnv.values().length];
        b = iArr2;
        iArr2[DnsEnv.RELEASE.ordinal()] = 1;
        iArr2[DnsEnv.TEST.ordinal()] = 2;
        iArr2[DnsEnv.DEV.ordinal()] = 3;
    }
}
