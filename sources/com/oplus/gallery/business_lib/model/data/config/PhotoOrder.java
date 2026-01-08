package com.oplus.gallery.business_lib.model.data.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoOrder.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/business_lib/model/data/config/PhotoOrder;", "", "value", "", "(Ljava/lang/String;II)V", "orderValue", "NIL", "ASC", "DESC", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class PhotoOrder extends Enum<PhotoOrder> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PhotoOrder[] $VALUES;
    private final int orderValue;
    public static final PhotoOrder NIL = new PhotoOrder("NIL", 0, -1);
    public static final PhotoOrder ASC = new PhotoOrder("ASC", 1, 0);
    public static final PhotoOrder DESC = new PhotoOrder("DESC", 2, 1);

    private static final /* synthetic */ PhotoOrder[] $values() {
        return new PhotoOrder[]{NIL, ASC, DESC};
    }

    static {
        PhotoOrder[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PhotoOrder(String str, int i, int i2) {
        this.orderValue = i2;
    }

    public static EnumEntries<PhotoOrder> getEntries() {
        return $ENTRIES;
    }

    public static PhotoOrder valueOf(String str) {
        return (PhotoOrder) Enum.valueOf(PhotoOrder.class, str);
    }

    public static PhotoOrder[] values() {
        return (PhotoOrder[]) $VALUES.clone();
    }

    public final int value() {
        return this.orderValue;
    }
}
