package com.oplus.gallery.pictureeditorpage.app.aiidphoto.common;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import com.meicam.sdk.NvsFxDescription;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackgroundConfig.kt */
/* loaded from: classes10.dex */
public final class BackgroundConfig {

    /* renamed from: a  reason: collision with root package name */
    public final BgType f15250a;
    public final int b;
    public final GradientBgType c;
    public final int d;
    public final int e;

    /* compiled from: BackgroundConfig.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/BackgroundConfig$BgType;", "", "(Ljava/lang/String;I)V", NvsFxDescription.ParamInfoObject.PARAM_TYPE_COLOR, "GRADIENT", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class BgType extends Enum<BgType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BgType[] $VALUES;
        public static final BgType COLOR = new BgType(NvsFxDescription.ParamInfoObject.PARAM_TYPE_COLOR, 0);
        public static final BgType GRADIENT = new BgType("GRADIENT", 1);

        private static final /* synthetic */ BgType[] $values() {
            return new BgType[]{COLOR, GRADIENT};
        }

        static {
            BgType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BgType(String str, int i) {
        }

        public static EnumEntries<BgType> getEntries() {
            return $ENTRIES;
        }

        public static BgType valueOf(String str) {
            return (BgType) Enum.valueOf(BgType.class, str);
        }

        public static BgType[] values() {
            return (BgType[]) $VALUES.clone();
        }
    }

    /* compiled from: BackgroundConfig.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/BackgroundConfig$GradientBgType;", "", "(Ljava/lang/String;I)V", "LINEAR_GRADIENT", "RADIAL_GRADIENT", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class GradientBgType extends Enum<GradientBgType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ GradientBgType[] $VALUES;
        public static final GradientBgType LINEAR_GRADIENT = new GradientBgType("LINEAR_GRADIENT", 0);
        public static final GradientBgType RADIAL_GRADIENT = new GradientBgType("RADIAL_GRADIENT", 1);

        private static final /* synthetic */ GradientBgType[] $values() {
            return new GradientBgType[]{LINEAR_GRADIENT, RADIAL_GRADIENT};
        }

        static {
            GradientBgType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private GradientBgType(String str, int i) {
        }

        public static EnumEntries<GradientBgType> getEntries() {
            return $ENTRIES;
        }

        public static GradientBgType valueOf(String str) {
            return (GradientBgType) Enum.valueOf(GradientBgType.class, str);
        }

        public static GradientBgType[] values() {
            return (GradientBgType[]) $VALUES.clone();
        }
    }

    /* compiled from: BackgroundConfig.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15251a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[BgType.values().length];
            try {
                iArr[BgType.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BgType.GRADIENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15251a = iArr;
            int[] iArr2 = new int[GradientBgType.values().length];
            try {
                iArr2[GradientBgType.LINEAR_GRADIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[GradientBgType.RADIAL_GRADIENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    public BackgroundConfig(int i) {
        this.f15250a = BgType.COLOR;
        this.b = i;
        this.c = GradientBgType.LINEAR_GRADIENT;
        this.d = -1;
        this.e = -1;
    }

    public final Bitmap a(int i, int i2) {
        int i3 = a.f15251a[this.f15250a.ordinal()];
        if (i3 == 1) {
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            createBitmap.eraseColor(this.b);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
            return createBitmap;
        } else if (i3 == 2) {
            Bitmap createBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(...)");
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{this.d, this.e});
            gradientDrawable.setBounds(0, 0, i, i2);
            int i4 = a.b[this.c.ordinal()];
            if (i4 == 1) {
                gradientDrawable.setGradientType(0);
                gradientDrawable.draw(new Canvas(createBitmap2));
                return createBitmap2;
            } else if (i4 != 2) {
                return createBitmap2;
            } else {
                gradientDrawable.setGradientType(1);
                gradientDrawable.setGradientCenter(0.5f, 0.5f);
                gradientDrawable.setGradientRadius((float) (Math.sqrt((double) ((i2 * i2) + (i * i))) / ((double) 2)));
                gradientDrawable.draw(new Canvas(createBitmap2));
                return createBitmap2;
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BackgroundConfig)) {
            return false;
        }
        BackgroundConfig backgroundConfig = (BackgroundConfig) obj;
        if (backgroundConfig != this) {
            BgType bgType = backgroundConfig.f15250a;
            BgType bgType2 = this.f15250a;
            if (bgType != bgType2) {
                return false;
            }
            int i = a.f15251a[bgType2.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                } else if (!(backgroundConfig.c == this.c && backgroundConfig.d == this.d && backgroundConfig.e == this.e)) {
                    return false;
                }
            } else if (backgroundConfig.b != this.b) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.c.hashCode() + (((this.f15250a.hashCode() * 31) + this.b) * 31)) * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        return "gradientBgType=" + this.c + ", color=" + this.b + ", beginColor=" + this.d + ", endColor=" + this.e;
    }

    public BackgroundConfig(int i, int i2, GradientBgType gradientBgType) {
        Intrinsics.checkNotNullParameter(gradientBgType, MasterWatermarkJsonReader.ElementPaintChild.GRADIENT_TYPE);
        this.f15250a = BgType.GRADIENT;
        this.b = -1;
        this.c = gradientBgType;
        this.d = i;
        this.e = i2;
    }
}
