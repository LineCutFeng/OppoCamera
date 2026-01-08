package com.oplus.gallery.foundation.cvimageprocess.autocrop;

import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IAutoCrop.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\f\b\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/foundation/cvimageprocess/autocrop/CropRatio;", "", "", "typeName", "Ljava/lang/String;", "getTypeName", "()Ljava/lang/String;", "", "aspectRatio", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getAspectRatio", "()F", "<init>", "(Ljava/lang/String;ILjava/lang/String;F)V", "Companion", "b", "RATIO_1_1", "RATIO_16_9", "RATIO_9_16", "libcvimageprocess_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CropRatio extends Enum<CropRatio> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CropRatio[] $VALUES;
    private final float aspectRatio;
    private final String typeName;
    public static final CropRatio RATIO_1_1 = new CropRatio("RATIO_1_1", 0, "1x1", 1.0f);
    public static final CropRatio RATIO_16_9 = new CropRatio("RATIO_16_9", 1, "16x9", 1.7777778f);
    public static final CropRatio RATIO_9_16 = new CropRatio("RATIO_9_16", 2, "9x16", 0.5625f);
    public static final b Companion = new b();
    private static final Lazy<List<CropRatio>> sortedCropRatios$delegate = LazyKt.lazy(a.INSTANCE);

    /* compiled from: IAutoCrop.kt */
    @SourceDebugExtension({"SMAP\nIAutoCrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IAutoCrop.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/CropRatio$Companion$sortedCropRatios$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,132:1\n6442#2:133\n*S KotlinDebug\n*F\n+ 1 IAutoCrop.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/CropRatio$Companion$sortedCropRatios$2\n*L\n69#1:133\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<? extends CropRatio>> {
        public static final a INSTANCE = new a();

        /* compiled from: Comparisons.kt */
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 IAutoCrop.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/CropRatio$Companion$sortedCropRatios$2\n*L\n1#1,328:1\n69#2:329\n*E\n"})
        /* renamed from: com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0761a<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((CropRatio) t).getAspectRatio()), Float.valueOf(((CropRatio) t2).getAspectRatio()));
            }
        }

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.List<com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends CropRatio> invoke() {
            return ArraysKt.sortedWith(CropRatio.values(), new C0761a());
        }
    }

    /* compiled from: IAutoCrop.kt */
    @SourceDebugExtension({"SMAP\nIAutoCrop.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IAutoCrop.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/CropRatio$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,132:1\n1855#2,2:133\n*S KotlinDebug\n*F\n+ 1 IAutoCrop.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/CropRatio$Companion\n*L\n82#1:133,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b {
        @JvmStatic
        public static CropRatio a(float f) {
            Object obj = ((List) CropRatio.sortedCropRatios$delegate.getValue()).get(0);
            float f2 = -1.0f;
            for (CropRatio cropRatio : (List) CropRatio.sortedCropRatios$delegate.getValue()) {
                float abs = Math.abs(f - cropRatio.getAspectRatio());
                if (f2 < 0.0f || abs <= f2) {
                    obj = cropRatio;
                    f2 = abs;
                }
            }
            return (CropRatio) obj;
        }

        @JvmStatic
        public static CropRatio b(int i, int i2, int i3) {
            float f;
            if (i <= 0 || i2 <= 0 || i3 % 90 != 0) {
                return CropRatio.RATIO_1_1;
            }
            if (i3 % 180 == 90) {
                f = ((float) i2) / ((float) i);
            } else {
                f = ((float) i) / ((float) i2);
            }
            return a(f);
        }

        @JvmStatic
        public static boolean c(float f, float f2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            if (f <= 0.75f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (f2 >= 1.3333334f) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    return true;
                }
            }
            if (f >= 1.3333334f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (f2 <= 0.75f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
            }
            return false;
        }
    }

    private static final /* synthetic */ CropRatio[] $values() {
        return new CropRatio[]{RATIO_1_1, RATIO_16_9, RATIO_9_16};
    }

    static {
        CropRatio[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CropRatio(String str, int i, String str2, float f) {
        this.typeName = str2;
        this.aspectRatio = f;
    }

    @JvmStatic
    public static final CropRatio getCropRatio(float f) {
        Companion.getClass();
        return b.a(f);
    }

    public static EnumEntries<CropRatio> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final boolean isRatioLand(float f) {
        Companion.getClass();
        if (f >= 1.3333334f) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isRatioPort(float f) {
        Companion.getClass();
        if (f <= 0.75f) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isReverseRatio(float f, float f2) {
        Companion.getClass();
        return b.c(f, f2);
    }

    public static CropRatio valueOf(String str) {
        return (CropRatio) Enum.valueOf(CropRatio.class, str);
    }

    public static CropRatio[] values() {
        return (CropRatio[]) $VALUES.clone();
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    @JvmStatic
    public static final CropRatio getCropRatio(int i, int i2, int i3) {
        Companion.getClass();
        return b.b(i, i2, i3);
    }
}
