package com.oplus.gallery.foundation.codec.extend.portraitblur;

import com.oplus.aiunit.vision.kg2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FrontDepthStruct.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b2\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0001aBÏ\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b^\u0010_JÕ\u0003\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b.\u0010/J\b\u00101\u001a\u000200H\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u00104R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00105\u001a\u0004\b8\u00107R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b9\u00107R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b:\u00107R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b;\u00107R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b<\u00107R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b=\u00107R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b>\u00107R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b?\u00107R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b@\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\bA\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u00105\u001a\u0004\bB\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\bC\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u00105\u001a\u0004\bD\u00107R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u00105\u001a\u0004\bE\u00107R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u00105\u001a\u0004\bF\u00107R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u00105\u001a\u0004\bG\u00107R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u00105\u001a\u0004\bH\u00107R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u00105\u001a\u0004\bI\u00107R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u00105\u001a\u0004\bJ\u00107R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u00105\u001a\u0004\bK\u00107R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010L\u001a\u0004\bO\u0010NR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010L\u001a\u0004\bP\u0010NR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010L\u001a\u0004\bQ\u0010NR\u0019\u0010 \u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b \u00102\u001a\u0004\bR\u00104R\u0019\u0010!\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b!\u00102\u001a\u0004\bS\u00104R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u00105\u001a\u0004\bT\u00107R\u0019\u0010#\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u00105\u001a\u0004\bU\u00107R\u0019\u0010$\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\bV\u00107R\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010W\u001a\u0004\b&\u0010XR\u0019\u0010'\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b'\u00105\u001a\u0004\bY\u00107R\u0019\u0010+\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b+\u00105\u001a\u0004\bZ\u00107R\u0019\u0010,\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b,\u00105\u001a\u0004\b[\u00107R\u001c\u0010\\\u001a\u0004\u0018\u00010\u00038\u0016X\u0004¢\u0006\f\n\u0004\b\\\u00102\u001a\u0004\b]\u00104¨\u0006b"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/FrontDepthData;", "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/PortraitBlurDepthData;", "", "", "version", "", "depthWidth", "depthHeight", "segmentWidth", "segmentHeight", "hairmaskWidth", "hairmaskHeight", "matteinfoWidth", "matteinfoHeight", "startXSrc", "startYSrc", "widthSrc", "heightSrc", "negevimgWidth", "negevimgHeight", "format", "width", "height", "widthPadding", "heightPadding", "rotation", "faceCount", "", "faceLeft", "faceTop", "faceWidth", "faceHeight", "blurStrength", "lightStrength", "iso", "lux", "refocusModeAps", "", "isNegEVImgEnable", "mRenderMode", "", "blurApertures", "blurValue", "mirrorEnable", "cameraRoll", "fNumber", "copy", "(Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[I[I[I[ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;[F[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/oplus/gallery/foundation/codec/extend/portraitblur/FrontDepthData;", "", "toBytes", "Ljava/lang/Float;", "getVersion", "()Ljava/lang/Float;", "Ljava/lang/Integer;", "getDepthWidth", "()Ljava/lang/Integer;", "getDepthHeight", "getSegmentWidth", "getSegmentHeight", "getHairmaskWidth", "getHairmaskHeight", "getMatteinfoWidth", "getMatteinfoHeight", "getStartXSrc", "getStartYSrc", "getWidthSrc", "getHeightSrc", "getNegevimgWidth", "getNegevimgHeight", "getFormat", "getWidth", "getHeight", "getWidthPadding", "getHeightPadding", "getRotation", "getFaceCount", "[I", "getFaceLeft", "()[I", "getFaceTop", "getFaceWidth", "getFaceHeight", "getBlurStrength", "getLightStrength", "getIso", "getLux", "getRefocusModeAps", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getMRenderMode", "getMirrorEnable", "getCameraRoll", "blurStrengthParam", "getBlurStrengthParam", "<init>", "(Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[I[I[I[ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;[F[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFrontDepthStruct.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrontDepthStruct.kt\ncom/oplus/gallery/foundation/codec/extend/portraitblur/FrontDepthData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,398:1\n1#2:399\n*E\n"})
/* loaded from: classes9.dex */
public final class FrontDepthData extends PortraitBlurDepthData {
    public static final a Companion = new a();
    public static final int FACTOR_PERCENTAGE_TO_PROGRESS = 100;
    private final Float blurStrength;
    private final Float blurStrengthParam;
    private final Integer cameraRoll;
    private final Integer depthHeight;
    private final Integer depthWidth;
    private final Integer faceCount;
    private final int[] faceHeight;
    private final int[] faceLeft;
    private final int[] faceTop;
    private final int[] faceWidth;
    private final Integer format;
    private final Integer hairmaskHeight;
    private final Integer hairmaskWidth;
    private final Integer height;
    private final Integer heightPadding;
    private final Integer heightSrc;
    private final Boolean isNegEVImgEnable;
    private final Integer iso;
    private final Float lightStrength;
    private final Integer lux;
    private final Integer mRenderMode;
    private final Integer matteinfoHeight;
    private final Integer matteinfoWidth;
    private final Integer mirrorEnable;
    private final Integer negevimgHeight;
    private final Integer negevimgWidth;
    private final Integer refocusModeAps;
    private final Integer rotation;
    private final Integer segmentHeight;
    private final Integer segmentWidth;
    private final Integer startXSrc;
    private final Integer startYSrc;
    private final Float version;
    private final Integer width;
    private final Integer widthPadding;
    private final Integer widthSrc;

    /* compiled from: FrontDepthStruct.kt */
    /* loaded from: classes9.dex */
    public static final class a {
    }

    public FrontDepthData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 63, null);
    }

    public final FrontDepthData copy(Float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, Float f2, Float f3, Integer num22, Integer num23, Integer num24, Boolean bool, Integer num25, float[] fArr, float[] fArr2, Integer num26, Integer num27, Float f4) {
        return new FrontDepthData(f, num, num2, num3, num4, num5, num6, num7, num8, num9, num10, num11, num12, num13, num14, num15, num16, num17, num18, num19, num20, num21, iArr, iArr2, iArr3, iArr4, f2, f3, num22, num23, num24, bool, num25, fArr, fArr2, num26, num27, f4);
    }

    public final Float getBlurStrength() {
        return this.blurStrength;
    }

    @Override // com.oplus.gallery.foundation.codec.extend.portraitblur.PortraitBlurDepthData
    public Float getBlurStrengthParam() {
        return this.blurStrengthParam;
    }

    public final Integer getCameraRoll() {
        return this.cameraRoll;
    }

    public final Integer getDepthHeight() {
        return this.depthHeight;
    }

    public final Integer getDepthWidth() {
        return this.depthWidth;
    }

    public final Integer getFaceCount() {
        return this.faceCount;
    }

    public final int[] getFaceHeight() {
        return this.faceHeight;
    }

    public final int[] getFaceLeft() {
        return this.faceLeft;
    }

    public final int[] getFaceTop() {
        return this.faceTop;
    }

    public final int[] getFaceWidth() {
        return this.faceWidth;
    }

    public final Integer getFormat() {
        return this.format;
    }

    public final Integer getHairmaskHeight() {
        return this.hairmaskHeight;
    }

    public final Integer getHairmaskWidth() {
        return this.hairmaskWidth;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getHeightPadding() {
        return this.heightPadding;
    }

    public final Integer getHeightSrc() {
        return this.heightSrc;
    }

    public final Integer getIso() {
        return this.iso;
    }

    public final Float getLightStrength() {
        return this.lightStrength;
    }

    public final Integer getLux() {
        return this.lux;
    }

    public final Integer getMRenderMode() {
        return this.mRenderMode;
    }

    public final Integer getMatteinfoHeight() {
        return this.matteinfoHeight;
    }

    public final Integer getMatteinfoWidth() {
        return this.matteinfoWidth;
    }

    public final Integer getMirrorEnable() {
        return this.mirrorEnable;
    }

    public final Integer getNegevimgHeight() {
        return this.negevimgHeight;
    }

    public final Integer getNegevimgWidth() {
        return this.negevimgWidth;
    }

    public final Integer getRefocusModeAps() {
        return this.refocusModeAps;
    }

    public final Integer getRotation() {
        return this.rotation;
    }

    public final Integer getSegmentHeight() {
        return this.segmentHeight;
    }

    public final Integer getSegmentWidth() {
        return this.segmentWidth;
    }

    public final Integer getStartXSrc() {
        return this.startXSrc;
    }

    public final Integer getStartYSrc() {
        return this.startYSrc;
    }

    public final Float getVersion() {
        return this.version;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final Integer getWidthPadding() {
        return this.widthPadding;
    }

    public final Integer getWidthSrc() {
        return this.widthSrc;
    }

    public final Boolean isNegEVImgEnable() {
        return this.isNegEVImgEnable;
    }

    public byte[] toBytes() {
        boolean z;
        ByteBuffer allocate = ByteBuffer.allocate(40000);
        Intrinsics.checkNotNullExpressionValue(allocate, "allocate(...)");
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        Float f = this.version;
        if (f != null) {
            allocate.putFloat(f.floatValue());
        }
        Integer num = this.depthWidth;
        if (num != null) {
            allocate.putInt(num.intValue());
        }
        Integer num2 = this.depthHeight;
        if (num2 != null) {
            allocate.putInt(num2.intValue());
        }
        Integer num3 = this.segmentWidth;
        if (num3 != null) {
            allocate.putInt(num3.intValue());
        }
        Integer num4 = this.segmentHeight;
        if (num4 != null) {
            allocate.putInt(num4.intValue());
        }
        Integer num5 = this.hairmaskWidth;
        if (num5 != null) {
            allocate.putInt(num5.intValue());
        }
        Integer num6 = this.hairmaskHeight;
        if (num6 != null) {
            allocate.putInt(num6.intValue());
        }
        Integer num7 = this.matteinfoWidth;
        if (num7 != null) {
            allocate.putInt(num7.intValue());
        }
        Integer num8 = this.matteinfoHeight;
        if (num8 != null) {
            allocate.putInt(num8.intValue());
        }
        Integer num9 = this.startXSrc;
        if (num9 != null) {
            allocate.putInt(num9.intValue());
        }
        Integer num10 = this.startYSrc;
        if (num10 != null) {
            allocate.putInt(num10.intValue());
        }
        Integer num11 = this.widthSrc;
        if (num11 != null) {
            allocate.putInt(num11.intValue());
        }
        Integer num12 = this.heightSrc;
        if (num12 != null) {
            allocate.putInt(num12.intValue());
        }
        Integer num13 = this.negevimgWidth;
        if (num13 != null) {
            allocate.putInt(num13.intValue());
        }
        Integer num14 = this.negevimgHeight;
        if (num14 != null) {
            allocate.putInt(num14.intValue());
        }
        Integer num15 = this.format;
        if (num15 != null) {
            allocate.putInt(num15.intValue());
        }
        Integer num16 = this.width;
        if (num16 != null) {
            allocate.putInt(num16.intValue());
        }
        Integer num17 = this.height;
        if (num17 != null) {
            allocate.putInt(num17.intValue());
        }
        Integer num18 = this.widthPadding;
        if (num18 != null) {
            allocate.putInt(num18.intValue());
        }
        Integer num19 = this.heightPadding;
        if (num19 != null) {
            allocate.putInt(num19.intValue());
        }
        Integer num20 = this.rotation;
        if (num20 != null) {
            allocate.putInt(num20.intValue());
        }
        Integer num21 = this.faceCount;
        if (num21 != null) {
            allocate.putInt(num21.intValue());
        }
        int[] iArr = this.faceLeft;
        if (iArr != null) {
            kg2.g(iArr, allocate);
        }
        int[] iArr2 = this.faceTop;
        if (iArr2 != null) {
            kg2.g(iArr2, allocate);
        }
        int[] iArr3 = this.faceWidth;
        if (iArr3 != null) {
            kg2.g(iArr3, allocate);
        }
        int[] iArr4 = this.faceHeight;
        if (iArr4 != null) {
            kg2.g(iArr4, allocate);
        }
        Float f2 = this.blurStrength;
        if (f2 != null) {
            allocate.putFloat(f2.floatValue());
        }
        Float f3 = this.lightStrength;
        if (f3 != null) {
            allocate.putFloat(f3.floatValue());
        }
        Integer num22 = this.iso;
        if (num22 != null) {
            allocate.putInt(num22.intValue());
        }
        Integer num23 = this.lux;
        if (num23 != null) {
            allocate.putInt(num23.intValue());
        }
        Integer num24 = this.refocusModeAps;
        if (num24 != null) {
            allocate.putInt(num24.intValue());
        }
        Boolean bool = this.isNegEVImgEnable;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            Intrinsics.checkNotNullParameter(allocate, "<this>");
            allocate.putInt(booleanValue ? 1 : 0);
        }
        Integer num25 = this.mRenderMode;
        if (num25 != null) {
            allocate.putInt(num25.intValue());
        }
        float[] blurApertures = getBlurApertures();
        if (blurApertures != null) {
            kg2.e(allocate, blurApertures);
        }
        float[] blurValue = getBlurValue();
        if (blurValue != null) {
            kg2.e(allocate, blurValue);
        }
        Integer num26 = this.mirrorEnable;
        if (num26 != null) {
            allocate.putInt(num26.intValue());
        }
        Integer num27 = this.cameraRoll;
        if (num27 != null) {
            allocate.putInt(num27.intValue());
        }
        Float f4 = this.version;
        if (f4 != null) {
            if (f4.floatValue() >= 1.1f) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                f4 = null;
            }
            if (f4 != null) {
                f4.floatValue();
                Float fNumber = getFNumber();
                if (fNumber != null) {
                    allocate.putFloat(fNumber.floatValue());
                }
            }
        }
        allocate.limit(allocate.position());
        allocate.rewind();
        byte[] bArr = new byte[allocate.limit()];
        allocate.get(bArr);
        return bArr;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FrontDepthData(java.lang.Float r11, java.lang.Integer r12, java.lang.Integer r13, java.lang.Integer r14, java.lang.Integer r15, java.lang.Integer r16, java.lang.Integer r17, java.lang.Integer r18, java.lang.Integer r19, java.lang.Integer r20, java.lang.Integer r21, java.lang.Integer r22, java.lang.Integer r23, java.lang.Integer r24, java.lang.Integer r25, java.lang.Integer r26, java.lang.Integer r27, java.lang.Integer r28, java.lang.Integer r29, java.lang.Integer r30, java.lang.Integer r31, java.lang.Integer r32, int[] r33, int[] r34, int[] r35, int[] r36, java.lang.Float r37, java.lang.Float r38, java.lang.Integer r39, java.lang.Integer r40, java.lang.Integer r41, java.lang.Boolean r42, java.lang.Integer r43, float[] r44, float[] r45, java.lang.Integer r46, java.lang.Integer r47, java.lang.Float r48) {
        /*
        // Method dump skipped, instructions count: 191
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.codec.extend.portraitblur.FrontDepthData.<init>(java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, int[], int[], int[], int[], java.lang.Float, java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Boolean, java.lang.Integer, float[], float[], java.lang.Integer, java.lang.Integer, java.lang.Float):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FrontDepthData(java.lang.Float r38, java.lang.Integer r39, java.lang.Integer r40, java.lang.Integer r41, java.lang.Integer r42, java.lang.Integer r43, java.lang.Integer r44, java.lang.Integer r45, java.lang.Integer r46, java.lang.Integer r47, java.lang.Integer r48, java.lang.Integer r49, java.lang.Integer r50, java.lang.Integer r51, java.lang.Integer r52, java.lang.Integer r53, java.lang.Integer r54, java.lang.Integer r55, java.lang.Integer r56, java.lang.Integer r57, java.lang.Integer r58, java.lang.Integer r59, int[] r60, int[] r61, int[] r62, int[] r63, java.lang.Float r64, java.lang.Float r65, java.lang.Integer r66, java.lang.Integer r67, java.lang.Integer r68, java.lang.Boolean r69, java.lang.Integer r70, float[] r71, float[] r72, java.lang.Integer r73, java.lang.Integer r74, java.lang.Float r75, int r76, int r77, kotlin.jvm.internal.DefaultConstructorMarker r78) {
        /*
        // Method dump skipped, instructions count: 520
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.codec.extend.portraitblur.FrontDepthData.<init>(java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, int[], int[], int[], int[], java.lang.Float, java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Boolean, java.lang.Integer, float[], float[], java.lang.Integer, java.lang.Integer, java.lang.Float, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
