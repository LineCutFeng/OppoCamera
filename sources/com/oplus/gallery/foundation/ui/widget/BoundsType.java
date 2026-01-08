package com.oplus.gallery.foundation.ui.widget;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BaseClipBoundTransitionView.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/ui/widget/BoundsType;", "", "(Ljava/lang/String;I)V", "DEFAULT", "SPECIAL", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class BoundsType extends Enum<BoundsType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BoundsType[] $VALUES;
    public static final BoundsType DEFAULT = new BoundsType("DEFAULT", 0);
    public static final BoundsType SPECIAL = new BoundsType("SPECIAL", 1);

    private static final /* synthetic */ BoundsType[] $values() {
        return new BoundsType[]{DEFAULT, SPECIAL};
    }

    static {
        BoundsType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BoundsType(String str, int i) {
    }

    public static EnumEntries<BoundsType> getEntries() {
        return $ENTRIES;
    }

    public static BoundsType valueOf(String str) {
        return (BoundsType) Enum.valueOf(BoundsType.class, str);
    }

    public static BoundsType[] values() {
        return (BoundsType[]) $VALUES.clone();
    }
}
