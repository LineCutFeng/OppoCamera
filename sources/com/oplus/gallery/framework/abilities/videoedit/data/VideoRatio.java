package com.oplus.gallery.framework.abilities.videoedit.data;

import android.util.Size;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.zl2;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: VideoRatio.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010\u0014\u001a\u00020\u0015J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\u0017\u001a\u00020\u0000J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\b\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/VideoRatio;", "", "width", "", "height", "(II)V", "aspectRatioType", "getAspectRatioType", "()I", "getHeight", "setHeight", "(I)V", "getWidth", "setWidth", "component1", "component2", "copy", "equals", "", "other", "getRatio", "", "hashCode", "invert", "toString", "", "Companion", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class VideoRatio {
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_LIMIT = 8;
    private static final int DEFAULT_RATIO_HEIGHT = 1;
    private static final int DEFAULT_RATIO_WIDTH = 0;
    private static final int HEIGHT_LIMIT = 8;
    private static final String TAG = "VideoRatio";
    public static final int VIDEO_ASPECT_RATIO_16_9_TYPE = 3;
    private static final float VIDEO_ASPECT_RATIO_16_9_VALUE = 1.7777778f;
    public static final int VIDEO_ASPECT_RATIO_1_1_TYPE = 0;
    private static final float VIDEO_ASPECT_RATIO_1_1_VALUE = 1.0f;
    private static final float VIDEO_ASPECT_RATIO_21_9_VALUE = 2.3333333f;
    public static final int VIDEO_ASPECT_RATIO_3_4_TYPE = 2;
    private static final float VIDEO_ASPECT_RATIO_3_4_VALUE = 0.75f;
    public static final int VIDEO_ASPECT_RATIO_4_3_TYPE = 1;
    private static final float VIDEO_ASPECT_RATIO_4_3_VALUE = 1.3333334f;
    public static final int VIDEO_ASPECT_RATIO_9_16_TYPE = 4;
    private static final float VIDEO_ASPECT_RATIO_9_16_VALUE = 0.5625f;
    private static final float VIDEO_ASPECT_RATIO_9_21_VALUE = 0.42857143f;
    public static final int VIDEO_ASPECT_RATIO_INVALID_TYPE = -1;
    public static final int VIDEO_ASPECT_RATIO_ORIGINAL_REVERT_TYPE = 6;
    public static final int VIDEO_ASPECT_RATIO_ORIGINAL_TYPE = 5;
    private static final int WIDTH_LIMIT = 16;
    private final int aspectRatioType;
    private int height;
    private int width;

    /* compiled from: VideoRatio.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\fH\u0007J\"\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fXT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/data/VideoRatio$Companion;", "", "()V", "DEFAULT_LIMIT", "", "DEFAULT_RATIO_HEIGHT", "DEFAULT_RATIO_WIDTH", "HEIGHT_LIMIT", "TAG", "", "VIDEO_ASPECT_RATIO_16_9_TYPE", "VIDEO_ASPECT_RATIO_16_9_VALUE", "", "VIDEO_ASPECT_RATIO_1_1_TYPE", "VIDEO_ASPECT_RATIO_1_1_VALUE", "VIDEO_ASPECT_RATIO_21_9_VALUE", "VIDEO_ASPECT_RATIO_3_4_TYPE", "VIDEO_ASPECT_RATIO_3_4_VALUE", "VIDEO_ASPECT_RATIO_4_3_TYPE", "VIDEO_ASPECT_RATIO_4_3_VALUE", "VIDEO_ASPECT_RATIO_9_16_TYPE", "VIDEO_ASPECT_RATIO_9_16_VALUE", "VIDEO_ASPECT_RATIO_9_21_VALUE", "VIDEO_ASPECT_RATIO_INVALID_TYPE", "VIDEO_ASPECT_RATIO_ORIGINAL_REVERT_TYPE", "VIDEO_ASPECT_RATIO_ORIGINAL_TYPE", "WIDTH_LIMIT", "calculateFitSize", "", "targetRatio", "Lcom/oplus/gallery/framework/abilities/videoedit/data/VideoRatio;", MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH, "maxHeight", "correctSize", "Landroid/util/Size;", "originWidth", "originHeight", "useLimit", "", "getBestAspectRatioType", "originalRatio", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Size correctSize$default(Companion companion, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                z = true;
            }
            return companion.correctSize(i, i2, z);
        }

        @JvmStatic
        public final float[] calculateFitSize(VideoRatio videoRatio, float f, float f2) {
            float f3;
            float f4;
            Intrinsics.checkNotNullParameter(videoRatio, "targetRatio");
            if (Float.compare(videoRatio.getRatio(), 0.0f) <= 0 || f2 <= 0.0f) {
                return new float[]{f, f2};
            }
            if (videoRatio.getRatio() < f / f2) {
                f3 = videoRatio.getRatio() * f2;
                f4 = f2;
            } else {
                f4 = f / videoRatio.getRatio();
                f3 = f;
            }
            float coerceAtMost = RangesKt.coerceAtMost((float) Math.rint((double) f3), f);
            float coerceAtMost2 = RangesKt.coerceAtMost((float) Math.rint((double) f4), f2);
            StringBuilder sb = new StringBuilder("calculateFitSize targetRatio = ");
            sb.append(videoRatio);
            sb.append(", maxWidth = ");
            sb.append(f);
            sb.append(", maxHeight = ");
            zl2.a(sb, f2, ", fitW = ", f3, ", fitH = ");
            zl2.a(sb, f4, ", w = ", coerceAtMost, ", h = ");
            sb.append(coerceAtMost2);
            kg8.e(VideoRatio.TAG, sb.toString(), null);
            return new float[]{coerceAtMost, coerceAtMost2};
        }

        @JvmStatic
        public final Size correctSize(int i, int i2, boolean z) {
            int i3;
            k3c.a(bl2.a("alignSize originWidth ", i, ". originHeight ", i2, ". useLimit: "), z, VideoRatio.TAG, null);
            if (z) {
                i3 = 16;
            } else {
                i3 = 8;
            }
            return new Size((i / i3) * i3, (i2 / 8) * 8);
        }

        @JvmStatic
        public final int getBestAspectRatioType(float f) {
            if (f >= 2.611111f) {
                return 5;
            }
            if (f >= 1.5555556f) {
                return 3;
            }
            if (f >= 1.1666667f) {
                return 1;
            }
            if (f >= 0.875f) {
                return 0;
            }
            if (f >= 0.65625f) {
                return 2;
            }
            if (f >= 0.36160713f) {
                return 4;
            }
            return 6;
        }

        private Companion() {
        }
    }

    public VideoRatio() {
        this(0, 0, 3, null);
    }

    @JvmStatic
    public static final float[] calculateFitSize(VideoRatio videoRatio, float f, float f2) {
        return Companion.calculateFitSize(videoRatio, f, f2);
    }

    public static /* synthetic */ VideoRatio copy$default(VideoRatio videoRatio, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = videoRatio.width;
        }
        if ((i3 & 2) != 0) {
            i2 = videoRatio.height;
        }
        return videoRatio.copy(i, i2);
    }

    @JvmStatic
    public static final Size correctSize(int i, int i2, boolean z) {
        return Companion.correctSize(i, i2, z);
    }

    @JvmStatic
    public static final int getBestAspectRatioType(float f) {
        return Companion.getBestAspectRatioType(f);
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    public final VideoRatio copy(int i, int i2) {
        return new VideoRatio(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoRatio)) {
            return false;
        }
        VideoRatio videoRatio = (VideoRatio) obj;
        if (this.width == videoRatio.width && this.height == videoRatio.height) {
            return true;
        }
        return false;
    }

    public final int getAspectRatioType() {
        return this.aspectRatioType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final float getRatio() {
        return ((float) this.width) / ((float) this.height);
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
    }

    public final VideoRatio invert() {
        return new VideoRatio(this.height, this.width);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VideoRatio(width=");
        sb.append(this.width);
        sb.append(", height=");
        return kj1.a(sb, this.height, ')');
    }

    public VideoRatio(int i, int i2) {
        this.width = i;
        this.height = i2;
        this.aspectRatioType = Companion.getBestAspectRatioType(getRatio());
    }

    public /* synthetic */ VideoRatio(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 1 : i2);
    }
}
