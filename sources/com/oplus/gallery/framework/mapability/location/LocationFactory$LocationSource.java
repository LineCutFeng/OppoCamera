package com.oplus.gallery.framework.mapability.location;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LocationFactory.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/oplus/gallery/framework/mapability/location/LocationFactory$LocationSource", "", "Lcom/oplus/gallery/framework/mapability/location/LocationFactory$LocationSource;", "<init>", "(Ljava/lang/String;I)V", "SystemNet", "SystemGps", "Other", "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LocationFactory$LocationSource extends Enum<LocationFactory$LocationSource> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LocationFactory$LocationSource[] $VALUES;
    public static final LocationFactory$LocationSource SystemNet = new LocationFactory$LocationSource("SystemNet", 0);
    public static final LocationFactory$LocationSource SystemGps = new LocationFactory$LocationSource("SystemGps", 1);
    public static final LocationFactory$LocationSource Other = new LocationFactory$LocationSource("Other", 2);

    private static final /* synthetic */ LocationFactory$LocationSource[] $values() {
        return new LocationFactory$LocationSource[]{SystemNet, SystemGps, Other};
    }

    static {
        LocationFactory$LocationSource[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LocationFactory$LocationSource(String str, int i) {
    }

    public static EnumEntries<LocationFactory$LocationSource> getEntries() {
        return $ENTRIES;
    }

    public static LocationFactory$LocationSource valueOf(String str) {
        return (LocationFactory$LocationSource) Enum.valueOf(LocationFactory$LocationSource.class, str);
    }

    public static LocationFactory$LocationSource[] values() {
        return (LocationFactory$LocationSource[]) $VALUES.clone();
    }
}
