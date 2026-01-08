package com.coloros.gallery3d.app.sidepane;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SidePaneController.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/SidePaneEventType;", "", "(Ljava/lang/String;I)V", "ITEM_CLICK", "HEADER_CLICK", "EXIT_EDIT_MODE", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SidePaneEventType extends Enum<SidePaneEventType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SidePaneEventType[] $VALUES;
    public static final SidePaneEventType ITEM_CLICK = new SidePaneEventType("ITEM_CLICK", 0);
    public static final SidePaneEventType HEADER_CLICK = new SidePaneEventType("HEADER_CLICK", 1);
    public static final SidePaneEventType EXIT_EDIT_MODE = new SidePaneEventType("EXIT_EDIT_MODE", 2);

    private static final /* synthetic */ SidePaneEventType[] $values() {
        return new SidePaneEventType[]{ITEM_CLICK, HEADER_CLICK, EXIT_EDIT_MODE};
    }

    static {
        SidePaneEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SidePaneEventType(String str, int i) {
    }

    public static EnumEntries<SidePaneEventType> getEntries() {
        return $ENTRIES;
    }

    public static SidePaneEventType valueOf(String str) {
        return (SidePaneEventType) Enum.valueOf(SidePaneEventType.class, str);
    }

    public static SidePaneEventType[] values() {
        return (SidePaneEventType[]) $VALUES.clone();
    }
}
