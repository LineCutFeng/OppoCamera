package com.arcsoft.livebroadcast;

/* loaded from: classes.dex */
public class ArcSpotlightBeautyGPU extends ArcSpotlightBase {
    private static final int BLACKPROTECTED = 12;
    private static final int DEBLEMISH = 8;
    private static final int DEPOUCH = 7;
    private static final int ENLARGEMENTEYE = 4;
    private static final int EYEBRIGHT = 6;
    private static final int PERCENT = 11;
    private static final int PINK = 15;
    public static final String PLATFORM_MT6763 = "MT6763";
    public static final String PLATFORM_MT6771 = "MT6771";
    public static final String PLATFORM_MTKP70 = "MTKP70";
    public static final String PLATFORM_MTKP90 = "MTKP90";
    public static final String PLATFORM_SDM450 = "SDM450";
    public static final String PLATFORM_SDM660 = "SDM660";
    public static final String PLATFORM_SDM670 = "SDM670";
    public static final String PLATFORM_SDM710 = "SDM710";
    public static final String PLATFORM_SDM845 = "SDM845";
    public static final String PLATFORM_SDM855 = "SDM855";
    private static final int RUDDY = 14;
    private static final int SHARPEN = 13;
    private static final int SKINBRIGHT = 2;
    private static final int SKINSOFTEN = 1;
    private static final int SLENDERFACE = 3;
    private static final int STYLE = 16;
    private static final int TEETHWHITE = 5;

    /* renamed from: com.arcsoft.livebroadcast.ArcSpotlightBeautyGPU$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU;

        static {
            int[] iArr = new int[BeautyFeatureGPU.values().length];
            $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU = iArr;
            try {
                iArr[BeautyFeatureGPU.SkinSoften.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU[BeautyFeatureGPU.SkinBright.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU[BeautyFeatureGPU.SlenderFace.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU[BeautyFeatureGPU.EnlargementEye.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU[BeautyFeatureGPU.TeethWhite.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU[BeautyFeatureGPU.EyeBright.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU[BeautyFeatureGPU.Depouch.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU[BeautyFeatureGPU.Deblemish.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum BeautyFeatureGPU {
        SkinSoften,
        SkinBright,
        SlenderFace,
        EnlargementEye,
        TeethWhite,
        EyeBright,
        Depouch,
        Deblemish
    }

    public ArcSpotlightBeautyGPU() {
        this.nativeObjectRef = nativeCreateEngine();
    }

    private native long nativeCreateEngine();

    private native void nativeDestroyEngine(long j);

    private native int nativeInitial(long j);

    private native int nativeRenderWithRGB10A2Texture(long j, int i, int i2, int i3, boolean z, int i4, int[] iArr, long j2);

    private native int nativeRenderWithTexture(long j, int i, int i2, int i3, boolean z, int i4, int[] iArr, long j2);

    private native void nativeSetFeatureAdjustParamLevel(int i, int i2, long j);

    private native void nativeSetFeatureLevel(int i, int i2, long j);

    private native void nativeUninitial(long j);

    public void finalize() {
        nativeDestroyEngine(this.nativeObjectRef);
        super.finalize();
    }

    @Override // com.arcsoft.livebroadcast.ArcSpotlightBase
    public /* bridge */ /* synthetic */ ArcSpotlightVersion getVersion() {
        return super.getVersion();
    }

    public int initialize() {
        return nativeInitial(this.nativeObjectRef);
    }

    @Override // com.arcsoft.livebroadcast.ArcSpotlightBase
    public native Object nativeGetVersion(long j);

    public int renderWithRGB10A2Texture(ArcSpotlightBeautyProccess arcSpotlightBeautyProccess, int i, int i2, int i3, boolean z, int i4, int[] iArr) {
        return nativeRenderWithRGB10A2Texture(arcSpotlightBeautyProccess.getNativeHandle(), i, i2, i3, z, i4, iArr, this.nativeObjectRef);
    }

    public int renderWithTexture(ArcSpotlightBeautyProccess arcSpotlightBeautyProccess, int i, int i2, int i3, boolean z, int i4, int[] iArr) {
        return nativeRenderWithTexture(arcSpotlightBeautyProccess.getNativeHandle(), i, i2, i3, z, i4, iArr, this.nativeObjectRef);
    }

    public void setFeatureLevel(BeautyFeatureGPU beautyFeatureGPU, int i) {
        if (beautyFeatureGPU != null) {
            switch (AnonymousClass1.$SwitchMap$com$arcsoft$livebroadcast$ArcSpotlightBeautyGPU$BeautyFeatureGPU[beautyFeatureGPU.ordinal()]) {
                case 1:
                    nativeSetFeatureLevel(1, i, this.nativeObjectRef);
                    return;
                case 2:
                    nativeSetFeatureLevel(2, i, this.nativeObjectRef);
                    return;
                case 3:
                    nativeSetFeatureLevel(3, i, this.nativeObjectRef);
                    return;
                case 4:
                    nativeSetFeatureLevel(4, i, this.nativeObjectRef);
                    return;
                case 5:
                    nativeSetFeatureLevel(5, i, this.nativeObjectRef);
                    return;
                case 6:
                    nativeSetFeatureLevel(6, i, this.nativeObjectRef);
                    return;
                case 7:
                    nativeSetFeatureLevel(7, i, this.nativeObjectRef);
                    return;
                case 8:
                    nativeSetFeatureLevel(8, i, this.nativeObjectRef);
                    return;
                default:
                    return;
            }
        }
    }

    public void uninitialize() {
        nativeUninitial(this.nativeObjectRef);
    }
}
