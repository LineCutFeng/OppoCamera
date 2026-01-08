package com.oplus.gallery.photoeditor.editingvvm.operating.stack;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OperatingStack.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/stack/TravelOrder;", "", "(Ljava/lang/String;I)V", "FIFO", "FILO", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TravelOrder extends Enum<TravelOrder> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TravelOrder[] $VALUES;
    public static final TravelOrder FIFO = new TravelOrder("FIFO", 0);
    public static final TravelOrder FILO = new TravelOrder("FILO", 1);

    private static final /* synthetic */ TravelOrder[] $values() {
        return new TravelOrder[]{FIFO, FILO};
    }

    static {
        TravelOrder[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TravelOrder(String str, int i) {
    }

    public static EnumEntries<TravelOrder> getEntries() {
        return $ENTRIES;
    }

    public static TravelOrder valueOf(String str) {
        return (TravelOrder) Enum.valueOf(TravelOrder.class, str);
    }

    public static TravelOrder[] values() {
        return (TravelOrder[]) $VALUES.clone();
    }
}
