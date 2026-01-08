package com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.params;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SpeederParams.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/abilities/editengine/interfaces/params/SpeederMode;", "", "(Ljava/lang/String;I)V", "SPEEDER_CURVE", "SPEEDER_LINEAR", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SpeederMode extends Enum<SpeederMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SpeederMode[] $VALUES;
    public static final SpeederMode SPEEDER_CURVE = new SpeederMode("SPEEDER_CURVE", 0);
    public static final SpeederMode SPEEDER_LINEAR = new SpeederMode("SPEEDER_LINEAR", 1);

    private static final /* synthetic */ SpeederMode[] $values() {
        return new SpeederMode[]{SPEEDER_CURVE, SPEEDER_LINEAR};
    }

    static {
        SpeederMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SpeederMode(String str, int i) {
    }

    public static EnumEntries<SpeederMode> getEntries() {
        return $ENTRIES;
    }

    public static SpeederMode valueOf(String str) {
        return (SpeederMode) Enum.valueOf(SpeederMode.class, str);
    }

    public static SpeederMode[] values() {
        return (SpeederMode[]) $VALUES.clone();
    }
}
