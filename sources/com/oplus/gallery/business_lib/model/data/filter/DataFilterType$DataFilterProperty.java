package com.oplus.gallery.business_lib.model.data.filter;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DataFilterType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/oplus/gallery/business_lib/model/data/filter/DataFilterType$DataFilterProperty", "", "Lcom/oplus/gallery/business_lib/model/data/filter/DataFilterType$DataFilterProperty;", "<init>", "(Ljava/lang/String;I)V", "INNATE", "MEDIA_TYPE", "OTHER", "dataabilitytmp_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class DataFilterType$DataFilterProperty extends Enum<DataFilterType$DataFilterProperty> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DataFilterType$DataFilterProperty[] $VALUES;
    public static final DataFilterType$DataFilterProperty INNATE = new DataFilterType$DataFilterProperty("INNATE", 0);
    public static final DataFilterType$DataFilterProperty MEDIA_TYPE = new DataFilterType$DataFilterProperty("MEDIA_TYPE", 1);
    public static final DataFilterType$DataFilterProperty OTHER = new DataFilterType$DataFilterProperty("OTHER", 2);

    private static final /* synthetic */ DataFilterType$DataFilterProperty[] $values() {
        return new DataFilterType$DataFilterProperty[]{INNATE, MEDIA_TYPE, OTHER};
    }

    static {
        DataFilterType$DataFilterProperty[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private DataFilterType$DataFilterProperty(String str, int i) {
    }

    public static EnumEntries<DataFilterType$DataFilterProperty> getEntries() {
        return $ENTRIES;
    }

    public static DataFilterType$DataFilterProperty valueOf(String str) {
        return (DataFilterType$DataFilterProperty) Enum.valueOf(DataFilterType$DataFilterProperty.class, str);
    }

    public static DataFilterType$DataFilterProperty[] values() {
        return (DataFilterType$DataFilterProperty[]) $VALUES.clone();
    }
}
