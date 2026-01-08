package com.oplus.gallery.framework.abilities.scan.flaw;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DetectItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/scan/flaw/FlawDetectFlag;", "", "(Ljava/lang/String;I)V", "NOT_RECOMMEND", "RECOMMEND", "UNDETECTED", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FlawDetectFlag extends Enum<FlawDetectFlag> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlawDetectFlag[] $VALUES;
    public static final FlawDetectFlag NOT_RECOMMEND = new FlawDetectFlag("NOT_RECOMMEND", 0);
    public static final FlawDetectFlag RECOMMEND = new FlawDetectFlag("RECOMMEND", 1);
    public static final FlawDetectFlag UNDETECTED = new FlawDetectFlag("UNDETECTED", 2);

    private static final /* synthetic */ FlawDetectFlag[] $values() {
        return new FlawDetectFlag[]{NOT_RECOMMEND, RECOMMEND, UNDETECTED};
    }

    static {
        FlawDetectFlag[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FlawDetectFlag(String str, int i) {
    }

    public static EnumEntries<FlawDetectFlag> getEntries() {
        return $ENTRIES;
    }

    public static FlawDetectFlag valueOf(String str) {
        return (FlawDetectFlag) Enum.valueOf(FlawDetectFlag.class, str);
    }

    public static FlawDetectFlag[] values() {
        return (FlawDetectFlag[]) $VALUES.clone();
    }
}
