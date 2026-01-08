package com.oplus.gallery.standard_lib.graphics;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: StyleDrawableMaker.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/standard_lib/graphics/GridDrawableType;", "", "thumbnailNum", "", "(Ljava/lang/String;II)V", "getThumbnailNum", "()I", "FOUR_GRID", "FIVE_GRID", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GridDrawableType extends Enum<GridDrawableType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GridDrawableType[] $VALUES;
    private final int thumbnailNum;
    public static final GridDrawableType FOUR_GRID = new GridDrawableType("FOUR_GRID", 0, 4);
    public static final GridDrawableType FIVE_GRID = new GridDrawableType("FIVE_GRID", 1, 5);

    private static final /* synthetic */ GridDrawableType[] $values() {
        return new GridDrawableType[]{FOUR_GRID, FIVE_GRID};
    }

    static {
        GridDrawableType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GridDrawableType(String str, int i, int i2) {
        this.thumbnailNum = i2;
    }

    public static EnumEntries<GridDrawableType> getEntries() {
        return $ENTRIES;
    }

    public static GridDrawableType valueOf(String str) {
        return (GridDrawableType) Enum.valueOf(GridDrawableType.class, str);
    }

    public static GridDrawableType[] values() {
        return (GridDrawableType[]) $VALUES.clone();
    }

    public final int getThumbnailNum() {
        return this.thumbnailNum;
    }
}
