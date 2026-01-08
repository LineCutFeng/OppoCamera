package com.oplus.gallery.photo_page.ui.section.details;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DetailsPanelUtils.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/PanelStructure;", "", "(Ljava/lang/String;I)V", "VERTICAL_SLIDE_UP_SINGLE", "VERTICAL_SLIDE_UP_DOUBLE", "HORIZONTAL_SLIDE_SINGLE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PanelStructure extends Enum<PanelStructure> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PanelStructure[] $VALUES;
    public static final PanelStructure VERTICAL_SLIDE_UP_SINGLE = new PanelStructure("VERTICAL_SLIDE_UP_SINGLE", 0);
    public static final PanelStructure VERTICAL_SLIDE_UP_DOUBLE = new PanelStructure("VERTICAL_SLIDE_UP_DOUBLE", 1);
    public static final PanelStructure HORIZONTAL_SLIDE_SINGLE = new PanelStructure("HORIZONTAL_SLIDE_SINGLE", 2);

    private static final /* synthetic */ PanelStructure[] $values() {
        return new PanelStructure[]{VERTICAL_SLIDE_UP_SINGLE, VERTICAL_SLIDE_UP_DOUBLE, HORIZONTAL_SLIDE_SINGLE};
    }

    static {
        PanelStructure[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PanelStructure(String str, int i) {
    }

    public static EnumEntries<PanelStructure> getEntries() {
        return $ENTRIES;
    }

    public static PanelStructure valueOf(String str) {
        return (PanelStructure) Enum.valueOf(PanelStructure.class, str);
    }

    public static PanelStructure[] values() {
        return (PanelStructure[]) $VALUES.clone();
    }
}
