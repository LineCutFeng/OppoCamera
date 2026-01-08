package com.oplus.gallery.cobox.systems.rendering;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: EntityDepthTraversal.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systems/rendering/TraverseOrder;", "", "(Ljava/lang/String;I)V", "DESC", "ASC", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class TraverseOrder extends Enum<TraverseOrder> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TraverseOrder[] $VALUES;
    public static final TraverseOrder DESC = new TraverseOrder("DESC", 0);
    public static final TraverseOrder ASC = new TraverseOrder("ASC", 1);

    private static final /* synthetic */ TraverseOrder[] $values() {
        return new TraverseOrder[]{DESC, ASC};
    }

    static {
        TraverseOrder[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TraverseOrder(String str, int i) {
    }

    public static EnumEntries<TraverseOrder> getEntries() {
        return $ENTRIES;
    }

    public static TraverseOrder valueOf(String str) {
        return (TraverseOrder) Enum.valueOf(TraverseOrder.class, str);
    }

    public static TraverseOrder[] values() {
        return (TraverseOrder[]) $VALUES.clone();
    }
}
