package com.oplus.gallery.framework.abilities.scan.flaw;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DetectItem.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/framework/abilities/scan/flaw/FlawDetectType;", "", "(Ljava/lang/String;I)V", "PASSERBY", "DEBLUR", "DEREFLECTION", "IMAGE_QUALITY_ENHANCE", "BEST_TAKE", "AILIGHTING", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FlawDetectType extends Enum<FlawDetectType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlawDetectType[] $VALUES;
    public static final FlawDetectType PASSERBY = new FlawDetectType("PASSERBY", 0);
    public static final FlawDetectType DEBLUR = new FlawDetectType("DEBLUR", 1);
    public static final FlawDetectType DEREFLECTION = new FlawDetectType("DEREFLECTION", 2);
    public static final FlawDetectType IMAGE_QUALITY_ENHANCE = new FlawDetectType("IMAGE_QUALITY_ENHANCE", 3);
    public static final FlawDetectType BEST_TAKE = new FlawDetectType("BEST_TAKE", 4);
    public static final FlawDetectType AILIGHTING = new FlawDetectType("AILIGHTING", 5);

    private static final /* synthetic */ FlawDetectType[] $values() {
        return new FlawDetectType[]{PASSERBY, DEBLUR, DEREFLECTION, IMAGE_QUALITY_ENHANCE, BEST_TAKE, AILIGHTING};
    }

    static {
        FlawDetectType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FlawDetectType(String str, int i) {
    }

    public static EnumEntries<FlawDetectType> getEntries() {
        return $ENTRIES;
    }

    public static FlawDetectType valueOf(String str) {
        return (FlawDetectType) Enum.valueOf(FlawDetectType.class, str);
    }

    public static FlawDetectType[] values() {
        return (FlawDetectType[]) $VALUES.clone();
    }
}
