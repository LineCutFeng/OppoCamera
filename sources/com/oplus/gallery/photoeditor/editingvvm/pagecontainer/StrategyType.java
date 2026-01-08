package com.oplus.gallery.photoeditor.editingvvm.pagecontainer;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PageManagementVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/pagecontainer/StrategyType;", "", "(Ljava/lang/String;I)V", "EDITING_PAGE", "SPECIFIC_PAGE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StrategyType extends Enum<StrategyType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StrategyType[] $VALUES;
    public static final StrategyType EDITING_PAGE = new StrategyType("EDITING_PAGE", 0);
    public static final StrategyType SPECIFIC_PAGE = new StrategyType("SPECIFIC_PAGE", 1);

    private static final /* synthetic */ StrategyType[] $values() {
        return new StrategyType[]{EDITING_PAGE, SPECIFIC_PAGE};
    }

    static {
        StrategyType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private StrategyType(String str, int i) {
    }

    public static EnumEntries<StrategyType> getEntries() {
        return $ENTRIES;
    }

    public static StrategyType valueOf(String str) {
        return (StrategyType) Enum.valueOf(StrategyType.class, str);
    }

    public static StrategyType[] values() {
        return (StrategyType[]) $VALUES.clone();
    }
}
