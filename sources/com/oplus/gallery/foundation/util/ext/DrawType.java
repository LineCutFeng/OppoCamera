package com.oplus.gallery.foundation.util.ext;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DrawableExt.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/util/ext/DrawType;", "", "(Ljava/lang/String;I)V", "CENTER_CROP", "CENTER_INSIDE", "CENTER", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class DrawType extends Enum<DrawType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DrawType[] $VALUES;
    public static final DrawType CENTER_CROP = new DrawType("CENTER_CROP", 0);
    public static final DrawType CENTER_INSIDE = new DrawType("CENTER_INSIDE", 1);
    public static final DrawType CENTER = new DrawType("CENTER", 2);

    private static final /* synthetic */ DrawType[] $values() {
        return new DrawType[]{CENTER_CROP, CENTER_INSIDE, CENTER};
    }

    static {
        DrawType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DrawType(String str, int i) {
    }

    public static EnumEntries<DrawType> getEntries() {
        return $ENTRIES;
    }

    public static DrawType valueOf(String str) {
        return (DrawType) Enum.valueOf(DrawType.class, str);
    }

    public static DrawType[] values() {
        return (DrawType[]) $VALUES.clone();
    }
}
