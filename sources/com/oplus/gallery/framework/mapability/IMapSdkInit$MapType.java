package com.oplus.gallery.framework.mapability;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IMapSdkInit.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/oplus/gallery/framework/mapability/IMapSdkInit$MapType", "", "Lcom/oplus/gallery/framework/mapability/IMapSdkInit$MapType;", "<init>", "(Ljava/lang/String;I)V", "AMAP", "BAIDU_MAP", "GOOGLE_MAP", "mapability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class IMapSdkInit$MapType extends Enum<IMapSdkInit$MapType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IMapSdkInit$MapType[] $VALUES;
    public static final IMapSdkInit$MapType AMAP = new IMapSdkInit$MapType("AMAP", 0);
    public static final IMapSdkInit$MapType BAIDU_MAP = new IMapSdkInit$MapType("BAIDU_MAP", 1);
    public static final IMapSdkInit$MapType GOOGLE_MAP = new IMapSdkInit$MapType("GOOGLE_MAP", 2);

    private static final /* synthetic */ IMapSdkInit$MapType[] $values() {
        return new IMapSdkInit$MapType[]{AMAP, BAIDU_MAP, GOOGLE_MAP};
    }

    static {
        IMapSdkInit$MapType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private IMapSdkInit$MapType(String str, int i) {
    }

    public static EnumEntries<IMapSdkInit$MapType> getEntries() {
        return $ENTRIES;
    }

    public static IMapSdkInit$MapType valueOf(String str) {
        return (IMapSdkInit$MapType) Enum.valueOf(IMapSdkInit$MapType.class, str);
    }

    public static IMapSdkInit$MapType[] values() {
        return (IMapSdkInit$MapType[]) $VALUES.clone();
    }
}
