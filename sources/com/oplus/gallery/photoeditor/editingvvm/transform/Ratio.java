package com.oplus.gallery.photoeditor.editingvvm.transform;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TransformVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/Ratio;", "", "value", "", "(Ljava/lang/String;IF)V", "getValue", "()F", "RATIO_FREE", "RATIO_ORIGINAL", "RATIO_1X1", "RATIO_4X3", "RATIO_3X4", "RATIO_16X9", "RATIO_9X16", "RATIO_3X2", "RATIO_2X3", "RATIO_MOVIE", "RATIO_XPAN", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class Ratio extends Enum<Ratio> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Ratio[] $VALUES;
    private final float value;
    public static final Ratio RATIO_FREE = new Ratio("RATIO_FREE", 0, 0.0f);
    public static final Ratio RATIO_ORIGINAL = new Ratio("RATIO_ORIGINAL", 1, -1.0f);
    public static final Ratio RATIO_1X1 = new Ratio("RATIO_1X1", 2, 1.0f);
    public static final Ratio RATIO_4X3 = new Ratio("RATIO_4X3", 3, 1.3333334f);
    public static final Ratio RATIO_3X4 = new Ratio("RATIO_3X4", 4, 0.75f);
    public static final Ratio RATIO_16X9 = new Ratio("RATIO_16X9", 5, 1.7777778f);
    public static final Ratio RATIO_9X16 = new Ratio("RATIO_9X16", 6, 0.5625f);
    public static final Ratio RATIO_3X2 = new Ratio("RATIO_3X2", 7, 1.5f);
    public static final Ratio RATIO_2X3 = new Ratio("RATIO_2X3", 8, 0.6666667f);
    public static final Ratio RATIO_MOVIE = new Ratio("RATIO_MOVIE", 9, 2.4f);
    public static final Ratio RATIO_XPAN = new Ratio("RATIO_XPAN", 10, 2.7083333f);

    private static final /* synthetic */ Ratio[] $values() {
        return new Ratio[]{RATIO_FREE, RATIO_ORIGINAL, RATIO_1X1, RATIO_4X3, RATIO_3X4, RATIO_16X9, RATIO_9X16, RATIO_3X2, RATIO_2X3, RATIO_MOVIE, RATIO_XPAN};
    }

    static {
        Ratio[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Ratio(String str, int i, float f) {
        this.value = f;
    }

    public static EnumEntries<Ratio> getEntries() {
        return $ENTRIES;
    }

    public static Ratio valueOf(String str) {
        return (Ratio) Enum.valueOf(Ratio.class, str);
    }

    public static Ratio[] values() {
        return (Ratio[]) $VALUES.clone();
    }

    public final float getValue() {
        return this.value;
    }
}
