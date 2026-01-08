package com.oplus.aiunit.vision;

import com.allawn.cryptography.noiseprotocol.entity.NoiseHandshakeEnum;

/* compiled from: HandshakePattern.java */
/* loaded from: classes.dex */
public final class nn9 {

    /* renamed from: a  reason: collision with root package name */
    public static final short[] f7667a = {-1, -1, 2, 255, 2, 3};
    public static final short[] b = {-1, 1, 2, 4, 255, 2, 3};
    public static final short[] c = {1, 1, 2, 4, 6, 255, 2, 3, 5};
    public static final short[] d = {-1, 1, 2, 4, 1, 6, 255, 2, 3, 5};
    public static final short[] e = {-1, -1, 2, 1, 255, 2, 3, 5, 1, 4};
    public static final short[] f = {-1, -1, 15, 2, 255, 2, 3};

    /* compiled from: HandshakePattern.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7668a;

        static {
            int[] iArr = new int[NoiseHandshakeEnum.values().length];
            f7668a = iArr;
            try {
                iArr[NoiseHandshakeEnum.NN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7668a[NoiseHandshakeEnum.NK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7668a[NoiseHandshakeEnum.KK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7668a[NoiseHandshakeEnum.IK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7668a[NoiseHandshakeEnum.IX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7668a[NoiseHandshakeEnum.NNpsk0.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }
}
