package com.oplus.gallery.framework.abilities.videoedit;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IClip.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/videoedit/ClipType;", "", "(Ljava/lang/String;I)V", "VIDEO", "AUDIO", "PHOTO", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ClipType extends Enum<ClipType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClipType[] $VALUES;
    public static final ClipType VIDEO = new ClipType("VIDEO", 0);
    public static final ClipType AUDIO = new ClipType("AUDIO", 1);
    public static final ClipType PHOTO = new ClipType("PHOTO", 2);

    private static final /* synthetic */ ClipType[] $values() {
        return new ClipType[]{VIDEO, AUDIO, PHOTO};
    }

    static {
        ClipType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ClipType(String str, int i) {
    }

    public static EnumEntries<ClipType> getEntries() {
        return $ENTRIES;
    }

    public static ClipType valueOf(String str) {
        return (ClipType) Enum.valueOf(ClipType.class, str);
    }

    public static ClipType[] values() {
        return (ClipType[]) $VALUES.clone();
    }
}
