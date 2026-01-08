package com.oplus.aiunit.vision;

import com.heytap.httpdns.env.ApiEnv;

/* loaded from: classes6.dex */
public final /* synthetic */ class ryj {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f9696a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[ApiEnv.values().length];
        f9696a = iArr;
        ApiEnv apiEnv = ApiEnv.TEST;
        iArr[apiEnv.ordinal()] = 1;
        ApiEnv apiEnv2 = ApiEnv.DEV;
        iArr[apiEnv2.ordinal()] = 2;
        int[] iArr2 = new int[ApiEnv.values().length];
        b = iArr2;
        iArr2[apiEnv.ordinal()] = 1;
        iArr2[apiEnv2.ordinal()] = 2;
        int[] iArr3 = new int[ApiEnv.values().length];
        c = iArr3;
        iArr3[apiEnv.ordinal()] = 1;
        iArr3[apiEnv2.ordinal()] = 2;
        int[] iArr4 = new int[ApiEnv.values().length];
        d = iArr4;
        iArr4[apiEnv.ordinal()] = 1;
    }
}
