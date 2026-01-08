package com.oplus.aiunit.vision;

import com.allawn.cryptography.authentication.entity.AuthTypeEnum;

/* compiled from: AuthenticationFactory.java */
/* loaded from: classes.dex */
public final /* synthetic */ class fe1 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f4092a;

    static {
        int[] iArr = new int[AuthTypeEnum.values().length];
        f4092a = iArr;
        try {
            iArr[AuthTypeEnum.DEVICE_CERT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f4092a[AuthTypeEnum.PSK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f4092a[AuthTypeEnum.SIMPLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f4092a[AuthTypeEnum.REGISTER_PUB.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
