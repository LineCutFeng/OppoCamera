package com.oplus.gallery.framework.abilities.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Params.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/data/Order;", "", "(Ljava/lang/String;I)V", "ASC", "DESC", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class Order extends Enum<Order> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Order[] $VALUES;
    public static final Order ASC = new Order("ASC", 0);
    public static final Order DESC = new Order("DESC", 1);

    private static final /* synthetic */ Order[] $values() {
        return new Order[]{ASC, DESC};
    }

    static {
        Order[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Order(String str, int i) {
    }

    public static EnumEntries<Order> getEntries() {
        return $ENTRIES;
    }

    public static Order valueOf(String str) {
        return (Order) Enum.valueOf(Order.class, str);
    }

    public static Order[] values() {
        return (Order[]) $VALUES.clone();
    }
}
