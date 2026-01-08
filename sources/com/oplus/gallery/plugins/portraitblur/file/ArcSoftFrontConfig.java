package com.oplus.gallery.plugins.portraitblur.file;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ArcSoftFrontConfig.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010r\u001a\u00020;2\b\u0010s\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010t\u001a\u00020\u0014H\u0016R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u001a\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000eR\"\u0010#\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018R2\u0010&\u001a\u0016\u0012\u0004\u0012\u00020(\u0018\u00010'j\n\u0012\u0004\u0012\u00020(\u0018\u0001`)8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R \u00101\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010\u001fR\"\u00104\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018R\"\u00107\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b8\u0010\u0016\"\u0004\b9\u0010\u0018R\"\u0010:\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010?\u001a\u0004\b:\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R\"\u0010C\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\bD\u0010\f\"\u0004\bE\u0010\u000eR\"\u0010F\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\bG\u0010\u0016\"\u0004\bH\u0010\u0018R\"\u0010I\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\bJ\u0010\u0016\"\u0004\bK\u0010\u0018R \u0010L\u001a\u0004\u0018\u00010M8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010R\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\bS\u0010\u0016\"\u0004\bT\u0010\u0018R \u0010U\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u001d\"\u0004\bW\u0010\u001fR\"\u0010X\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\bY\u0010\u0016\"\u0004\bZ\u0010\u0018R\"\u0010[\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\\\u0010\u0016\"\u0004\b]\u0010\u0018R\"\u0010^\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b_\u0010\u0016\"\u0004\b`\u0010\u0018R\"\u0010a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\bb\u0010\u0016\"\u0004\bc\u0010\u0018R \u0010d\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u001d\"\u0004\bf\u0010\u001fR\u001a\u0010g\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010l\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\bm\u0010\u0016\"\u0004\bn\u0010\u0018R\"\u0010o\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\bp\u0010\u0016\"\u0004\bq\u0010\u0018¨\u0006u"}, d2 = {"Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftFrontConfig;", "", "()V", "blurApertures", "", "getBlurApertures", "()[F", "setBlurApertures", "([F)V", "blurStrength", "", "getBlurStrength", "()Ljava/lang/Float;", "setBlurStrength", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "blurValue", "getBlurValue", "setBlurValue", "cameraRoll", "", "getCameraRoll", "()Ljava/lang/Integer;", "setCameraRoll", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "depth", "Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftImageData;", "getDepth", "()Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftImageData;", "setDepth", "(Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftImageData;)V", "fNumber", "getFNumber", "setFNumber", "faceCount", "getFaceCount", "setFaceCount", "faceRect", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getFaceRect", "()Ljava/util/ArrayList;", "setFaceRect", "(Ljava/util/ArrayList;)V", "format", "getFormat", "setFormat", "hairMask", "getHairMask", "setHairMask", "height", "getHeight", "setHeight", "heightPadding", "getHeightPadding", "setHeightPadding", "isNegEVImgEnable", "", "()Ljava/lang/Boolean;", "setNegEVImgEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "iso", "getIso", "setIso", "lightStrength", "getLightStrength", "setLightStrength", "lux", "getLux", "setLux", "mRenderMode", "getMRenderMode", "setMRenderMode", "matteinfo", "Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftFrontMatteInfo;", "getMatteinfo", "()Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftFrontMatteInfo;", "setMatteinfo", "(Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftFrontMatteInfo;)V", "mirrorEnable", "getMirrorEnable", "setMirrorEnable", "negevimg", "getNegevimg", "setNegevimg", "negevimgHeight", "getNegevimgHeight", "setNegevimgHeight", "negevimgWidth", "getNegevimgWidth", "setNegevimgWidth", "refocusModeAps", "getRefocusModeAps", "setRefocusModeAps", "rotation", "getRotation", "setRotation", "segment", "getSegment", "setSegment", "version", "getVersion", "()F", "setVersion", "(F)V", "width", "getWidth", "setWidth", "widthPadding", "getWidthPadding", "setWidthPadding", "equals", "other", "hashCode", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ArcSoftFrontConfig {
    @SerializedName("blurApertures")
    private float[] blurApertures;
    @SerializedName("blurStrength")
    private Float blurStrength;
    @SerializedName("blurValue")
    private float[] blurValue;
    @SerializedName("cameraRoll")
    private Integer cameraRoll;
    @SerializedName("depth")
    private ArcSoftImageData depth;
    @SerializedName("fNumber")
    private Float fNumber;
    @SerializedName("faceRect")
    private ArrayList<int[]> faceRect;
    @SerializedName("hairMask")
    private ArcSoftImageData hairMask;
    @SerializedName("lightStrength")
    private Float lightStrength;
    @SerializedName("matteinfo")
    private ArcSoftFrontMatteInfo matteinfo;
    @SerializedName("negevimg")
    private ArcSoftImageData negevimg;
    @SerializedName("segment")
    private ArcSoftImageData segment;
    private float version;
    @SerializedName("format")
    private Integer format = 0;
    @SerializedName("width")
    private Integer width = 0;
    @SerializedName("height")
    private Integer height = 0;
    @SerializedName("widthPadding")
    private Integer widthPadding = 0;
    @SerializedName("heightPadding")
    private Integer heightPadding = 0;
    @SerializedName("rotation")
    private Integer rotation = 0;
    @SerializedName("faceCount")
    private Integer faceCount = 0;
    @SerializedName("iso")
    private Integer iso = 0;
    @SerializedName("lux")
    private Integer lux = 0;
    @SerializedName("refocusModeAps")
    private Integer refocusModeAps = 0;
    @SerializedName("isNegEVImgEnable")
    private Boolean isNegEVImgEnable = Boolean.FALSE;
    @SerializedName("negevimgWidth")
    private Integer negevimgWidth = 0;
    @SerializedName("negevimgHeight")
    private Integer negevimgHeight = 0;
    @SerializedName("mRenderMode")
    private Integer mRenderMode = 0;
    @SerializedName("mirrorEnable")
    private Integer mirrorEnable = 0;

    public ArcSoftFrontConfig() {
        Float valueOf = Float.valueOf(0.0f);
        this.blurStrength = valueOf;
        this.lightStrength = valueOf;
        this.fNumber = valueOf;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ArcSoftFrontConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.plugins.portraitblur.file.ArcSoftFrontConfig");
        ArcSoftFrontConfig arcSoftFrontConfig = (ArcSoftFrontConfig) obj;
        if (!Intrinsics.areEqual(this.format, arcSoftFrontConfig.format) || !Intrinsics.areEqual(this.width, arcSoftFrontConfig.width) || !Intrinsics.areEqual(this.height, arcSoftFrontConfig.height) || !Intrinsics.areEqual(this.widthPadding, arcSoftFrontConfig.widthPadding) || !Intrinsics.areEqual(this.heightPadding, arcSoftFrontConfig.heightPadding) || !Intrinsics.areEqual(this.rotation, arcSoftFrontConfig.rotation) || !Intrinsics.areEqual(this.faceCount, arcSoftFrontConfig.faceCount) || !Intrinsics.areEqual(this.faceRect, arcSoftFrontConfig.faceRect) || !Intrinsics.areEqual(this.blurStrength, arcSoftFrontConfig.blurStrength) || !Intrinsics.areEqual(this.lightStrength, arcSoftFrontConfig.lightStrength) || !Intrinsics.areEqual(this.iso, arcSoftFrontConfig.iso) || !Intrinsics.areEqual(this.lux, arcSoftFrontConfig.lux) || !Intrinsics.areEqual(this.refocusModeAps, arcSoftFrontConfig.refocusModeAps) || !Intrinsics.areEqual(this.isNegEVImgEnable, arcSoftFrontConfig.isNegEVImgEnable) || !Intrinsics.areEqual(this.negevimgWidth, arcSoftFrontConfig.negevimgWidth) || !Intrinsics.areEqual(this.negevimgHeight, arcSoftFrontConfig.negevimgHeight) || !Intrinsics.areEqual(this.mRenderMode, arcSoftFrontConfig.mRenderMode) || !Intrinsics.areEqual(this.matteinfo, arcSoftFrontConfig.matteinfo) || !Intrinsics.areEqual(this.depth, arcSoftFrontConfig.depth) || !Intrinsics.areEqual(this.segment, arcSoftFrontConfig.segment) || !Intrinsics.areEqual(this.hairMask, arcSoftFrontConfig.hairMask) || !Intrinsics.areEqual(this.negevimg, arcSoftFrontConfig.negevimg)) {
            return false;
        }
        float[] fArr = this.blurApertures;
        if (fArr != null) {
            float[] fArr2 = arcSoftFrontConfig.blurApertures;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (arcSoftFrontConfig.blurApertures != null) {
            return false;
        }
        float[] fArr3 = this.blurValue;
        if (fArr3 != null) {
            float[] fArr4 = arcSoftFrontConfig.blurValue;
            if (fArr4 == null || !Arrays.equals(fArr3, fArr4)) {
                return false;
            }
        } else if (arcSoftFrontConfig.blurValue != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.mirrorEnable, arcSoftFrontConfig.mirrorEnable) && Intrinsics.areEqual(this.cameraRoll, arcSoftFrontConfig.cameraRoll) && Intrinsics.areEqual(this.fNumber, arcSoftFrontConfig.fNumber)) {
            return true;
        }
        return false;
    }

    public final float[] getBlurApertures() {
        return this.blurApertures;
    }

    public final Float getBlurStrength() {
        return this.blurStrength;
    }

    public final float[] getBlurValue() {
        return this.blurValue;
    }

    public final Integer getCameraRoll() {
        return this.cameraRoll;
    }

    public final ArcSoftImageData getDepth() {
        return this.depth;
    }

    public final Float getFNumber() {
        return this.fNumber;
    }

    public final Integer getFaceCount() {
        return this.faceCount;
    }

    public final ArrayList<int[]> getFaceRect() {
        return this.faceRect;
    }

    public final Integer getFormat() {
        return this.format;
    }

    public final ArcSoftImageData getHairMask() {
        return this.hairMask;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getHeightPadding() {
        return this.heightPadding;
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

    public final ArcSoftFrontMatteInfo getMatteinfo() {
        return this.matteinfo;
    }

    public final Integer getMirrorEnable() {
        return this.mirrorEnable;
    }

    public final ArcSoftImageData getNegevimg() {
        return this.negevimg;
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

    public final ArcSoftImageData getSegment() {
        return this.segment;
    }

    public final float getVersion() {
        return this.version;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final Integer getWidthPadding() {
        return this.widthPadding;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Integer num = this.format;
        int i27 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        int i28 = i * 31;
        Integer num2 = this.width;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        int i29 = (i28 + i2) * 31;
        Integer num3 = this.height;
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 0;
        }
        int i30 = (i29 + i3) * 31;
        Integer num4 = this.widthPadding;
        if (num4 != null) {
            i4 = num4.intValue();
        } else {
            i4 = 0;
        }
        int i31 = (i30 + i4) * 31;
        Integer num5 = this.heightPadding;
        if (num5 != null) {
            i5 = num5.intValue();
        } else {
            i5 = 0;
        }
        int i32 = (i31 + i5) * 31;
        Integer num6 = this.rotation;
        if (num6 != null) {
            i6 = num6.intValue();
        } else {
            i6 = 0;
        }
        int i33 = (i32 + i6) * 31;
        Integer num7 = this.faceCount;
        if (num7 != null) {
            i7 = num7.intValue();
        } else {
            i7 = 0;
        }
        int i34 = (i33 + i7) * 31;
        ArrayList<int[]> arrayList = this.faceRect;
        if (arrayList != null) {
            i8 = arrayList.hashCode();
        } else {
            i8 = 0;
        }
        int i35 = (i34 + i8) * 31;
        Float f = this.blurStrength;
        if (f != null) {
            i9 = f.hashCode();
        } else {
            i9 = 0;
        }
        int i36 = (i35 + i9) * 31;
        Float f2 = this.lightStrength;
        if (f2 != null) {
            i10 = f2.hashCode();
        } else {
            i10 = 0;
        }
        int i37 = (i36 + i10) * 31;
        Integer num8 = this.iso;
        if (num8 != null) {
            i11 = num8.intValue();
        } else {
            i11 = 0;
        }
        int i38 = (i37 + i11) * 31;
        Integer num9 = this.lux;
        if (num9 != null) {
            i12 = num9.intValue();
        } else {
            i12 = 0;
        }
        int i39 = (i38 + i12) * 31;
        Integer num10 = this.refocusModeAps;
        if (num10 != null) {
            i13 = num10.intValue();
        } else {
            i13 = 0;
        }
        int i40 = (i39 + i13) * 31;
        Boolean bool = this.isNegEVImgEnable;
        if (bool != null) {
            i14 = bool.hashCode();
        } else {
            i14 = 0;
        }
        int i41 = (i40 + i14) * 31;
        Integer num11 = this.negevimgWidth;
        if (num11 != null) {
            i15 = num11.intValue();
        } else {
            i15 = 0;
        }
        int i42 = (i41 + i15) * 31;
        Integer num12 = this.negevimgHeight;
        if (num12 != null) {
            i16 = num12.intValue();
        } else {
            i16 = 0;
        }
        int i43 = (i42 + i16) * 31;
        Integer num13 = this.mRenderMode;
        if (num13 != null) {
            i17 = num13.intValue();
        } else {
            i17 = 0;
        }
        int i44 = (i43 + i17) * 31;
        ArcSoftFrontMatteInfo arcSoftFrontMatteInfo = this.matteinfo;
        if (arcSoftFrontMatteInfo != null) {
            i18 = arcSoftFrontMatteInfo.hashCode();
        } else {
            i18 = 0;
        }
        int i45 = (i44 + i18) * 31;
        ArcSoftImageData arcSoftImageData = this.depth;
        if (arcSoftImageData != null) {
            i19 = arcSoftImageData.hashCode();
        } else {
            i19 = 0;
        }
        int i46 = (i45 + i19) * 31;
        ArcSoftImageData arcSoftImageData2 = this.segment;
        if (arcSoftImageData2 != null) {
            i20 = arcSoftImageData2.hashCode();
        } else {
            i20 = 0;
        }
        int i47 = (i46 + i20) * 31;
        ArcSoftImageData arcSoftImageData3 = this.hairMask;
        if (arcSoftImageData3 != null) {
            i21 = arcSoftImageData3.hashCode();
        } else {
            i21 = 0;
        }
        int i48 = (i47 + i21) * 31;
        ArcSoftImageData arcSoftImageData4 = this.negevimg;
        if (arcSoftImageData4 != null) {
            i22 = arcSoftImageData4.hashCode();
        } else {
            i22 = 0;
        }
        int i49 = (i48 + i22) * 31;
        float[] fArr = this.blurApertures;
        if (fArr != null) {
            i23 = Arrays.hashCode(fArr);
        } else {
            i23 = 0;
        }
        int i50 = (i49 + i23) * 31;
        float[] fArr2 = this.blurValue;
        if (fArr2 != null) {
            i24 = Arrays.hashCode(fArr2);
        } else {
            i24 = 0;
        }
        int i51 = (i50 + i24) * 31;
        Integer num14 = this.mirrorEnable;
        if (num14 != null) {
            i25 = num14.intValue();
        } else {
            i25 = 0;
        }
        int i52 = (i51 + i25) * 31;
        Integer num15 = this.cameraRoll;
        if (num15 != null) {
            i26 = num15.intValue();
        } else {
            i26 = 0;
        }
        int i53 = (i52 + i26) * 31;
        Float f3 = this.fNumber;
        if (f3 != null) {
            i27 = f3.hashCode();
        }
        return i53 + i27;
    }

    public final Boolean isNegEVImgEnable() {
        return this.isNegEVImgEnable;
    }

    public final void setBlurApertures(float[] fArr) {
        this.blurApertures = fArr;
    }

    public final void setBlurStrength(Float f) {
        this.blurStrength = f;
    }

    public final void setBlurValue(float[] fArr) {
        this.blurValue = fArr;
    }

    public final void setCameraRoll(Integer num) {
        this.cameraRoll = num;
    }

    public final void setDepth(ArcSoftImageData arcSoftImageData) {
        this.depth = arcSoftImageData;
    }

    public final void setFNumber(Float f) {
        this.fNumber = f;
    }

    public final void setFaceCount(Integer num) {
        this.faceCount = num;
    }

    public final void setFaceRect(ArrayList<int[]> arrayList) {
        this.faceRect = arrayList;
    }

    public final void setFormat(Integer num) {
        this.format = num;
    }

    public final void setHairMask(ArcSoftImageData arcSoftImageData) {
        this.hairMask = arcSoftImageData;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setHeightPadding(Integer num) {
        this.heightPadding = num;
    }

    public final void setIso(Integer num) {
        this.iso = num;
    }

    public final void setLightStrength(Float f) {
        this.lightStrength = f;
    }

    public final void setLux(Integer num) {
        this.lux = num;
    }

    public final void setMRenderMode(Integer num) {
        this.mRenderMode = num;
    }

    public final void setMatteinfo(ArcSoftFrontMatteInfo arcSoftFrontMatteInfo) {
        this.matteinfo = arcSoftFrontMatteInfo;
    }

    public final void setMirrorEnable(Integer num) {
        this.mirrorEnable = num;
    }

    public final void setNegEVImgEnable(Boolean bool) {
        this.isNegEVImgEnable = bool;
    }

    public final void setNegevimg(ArcSoftImageData arcSoftImageData) {
        this.negevimg = arcSoftImageData;
    }

    public final void setNegevimgHeight(Integer num) {
        this.negevimgHeight = num;
    }

    public final void setNegevimgWidth(Integer num) {
        this.negevimgWidth = num;
    }

    public final void setRefocusModeAps(Integer num) {
        this.refocusModeAps = num;
    }

    public final void setRotation(Integer num) {
        this.rotation = num;
    }

    public final void setSegment(ArcSoftImageData arcSoftImageData) {
        this.segment = arcSoftImageData;
    }

    public final void setVersion(float f) {
        this.version = f;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public final void setWidthPadding(Integer num) {
        this.widthPadding = num;
    }
}
