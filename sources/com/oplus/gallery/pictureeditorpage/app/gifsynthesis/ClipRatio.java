package com.oplus.gallery.pictureeditorpage.app.gifsynthesis;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IGifSynthesisPreviewOperator.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ClipRatio;", "", "value", "", "(Ljava/lang/String;IF)V", "getValue", "()F", "RATIO_ORIGINAL", "RATIO_1X1", "RATIO_3X4", "RATIO_4X3", "RATIO_9X16", "RATIO_16X9", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ClipRatio extends Enum<ClipRatio> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClipRatio[] $VALUES;
    private final float value;
    public static final ClipRatio RATIO_ORIGINAL = new ClipRatio("RATIO_ORIGINAL", 0, Float.NaN);
    public static final ClipRatio RATIO_1X1 = new ClipRatio("RATIO_1X1", 1, 1.0f);
    public static final ClipRatio RATIO_3X4 = new ClipRatio("RATIO_3X4", 2, 0.75f);
    public static final ClipRatio RATIO_4X3 = new ClipRatio("RATIO_4X3", 3, 1.3333334f);
    public static final ClipRatio RATIO_9X16 = new ClipRatio("RATIO_9X16", 4, 0.5625f);
    public static final ClipRatio RATIO_16X9 = new ClipRatio("RATIO_16X9", 5, 1.7777778f);

    private static final /* synthetic */ ClipRatio[] $values() {
        return new ClipRatio[]{RATIO_ORIGINAL, RATIO_1X1, RATIO_3X4, RATIO_4X3, RATIO_9X16, RATIO_16X9};
    }

    static {
        ClipRatio[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ClipRatio(String str, int i, float f) {
        this.value = f;
    }

    public static EnumEntries<ClipRatio> getEntries() {
        return $ENTRIES;
    }

    public static ClipRatio valueOf(String str) {
        return (ClipRatio) Enum.valueOf(ClipRatio.class, str);
    }

    public static ClipRatio[] values() {
        return (ClipRatio[]) $VALUES.clone();
    }

    public final float getValue() {
        return this.value;
    }
}
