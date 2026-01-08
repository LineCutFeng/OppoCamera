package com.oplus.gallery.framework.abilities.watermark.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/WatermarkSwitchAnimType;", "", "(Ljava/lang/String;I)V", "ANIM_NO_WATERMARK", "ANIM_NORMAL", "ANIM_PRIVACY", "ANIM_FRAME", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class WatermarkSwitchAnimType extends Enum<WatermarkSwitchAnimType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatermarkSwitchAnimType[] $VALUES;
    public static final WatermarkSwitchAnimType ANIM_NO_WATERMARK = new WatermarkSwitchAnimType("ANIM_NO_WATERMARK", 0);
    public static final WatermarkSwitchAnimType ANIM_NORMAL = new WatermarkSwitchAnimType("ANIM_NORMAL", 1);
    public static final WatermarkSwitchAnimType ANIM_PRIVACY = new WatermarkSwitchAnimType("ANIM_PRIVACY", 2);
    public static final WatermarkSwitchAnimType ANIM_FRAME = new WatermarkSwitchAnimType("ANIM_FRAME", 3);

    private static final /* synthetic */ WatermarkSwitchAnimType[] $values() {
        return new WatermarkSwitchAnimType[]{ANIM_NO_WATERMARK, ANIM_NORMAL, ANIM_PRIVACY, ANIM_FRAME};
    }

    static {
        WatermarkSwitchAnimType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private WatermarkSwitchAnimType(String str, int i) {
    }

    public static EnumEntries<WatermarkSwitchAnimType> getEntries() {
        return $ENTRIES;
    }

    public static WatermarkSwitchAnimType valueOf(String str) {
        return (WatermarkSwitchAnimType) Enum.valueOf(WatermarkSwitchAnimType.class, str);
    }

    public static WatermarkSwitchAnimType[] values() {
        return (WatermarkSwitchAnimType[]) $VALUES.clone();
    }
}
