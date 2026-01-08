package com.oplus.gallery.framework.abilities.scan.face;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IFaceScanAbility.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/scan/face/FaceKeyPointCount;", "", "(Ljava/lang/String;I)V", "POINT_COUNT_21", "POINT_COUNT_106", "POINT_COUNT_251", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FaceKeyPointCount extends Enum<FaceKeyPointCount> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FaceKeyPointCount[] $VALUES;
    public static final FaceKeyPointCount POINT_COUNT_21 = new FaceKeyPointCount("POINT_COUNT_21", 0);
    public static final FaceKeyPointCount POINT_COUNT_106 = new FaceKeyPointCount("POINT_COUNT_106", 1);
    public static final FaceKeyPointCount POINT_COUNT_251 = new FaceKeyPointCount("POINT_COUNT_251", 2);

    private static final /* synthetic */ FaceKeyPointCount[] $values() {
        return new FaceKeyPointCount[]{POINT_COUNT_21, POINT_COUNT_106, POINT_COUNT_251};
    }

    static {
        FaceKeyPointCount[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FaceKeyPointCount(String str, int i) {
    }

    public static EnumEntries<FaceKeyPointCount> getEntries() {
        return $ENTRIES;
    }

    public static FaceKeyPointCount valueOf(String str) {
        return (FaceKeyPointCount) Enum.valueOf(FaceKeyPointCount.class, str);
    }

    public static FaceKeyPointCount[] values() {
        return (FaceKeyPointCount[]) $VALUES.clone();
    }
}
