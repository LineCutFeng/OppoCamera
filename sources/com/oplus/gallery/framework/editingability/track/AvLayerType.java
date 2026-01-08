package com.oplus.gallery.framework.editingability.track;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: FrameRenderingRequest.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/editingability/track/AvLayerType;", "", "(Ljava/lang/String;I)V", "VIDEO", "AUDIO", "SUBTITLE", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class AvLayerType extends Enum<AvLayerType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AvLayerType[] $VALUES;
    public static final AvLayerType VIDEO = new AvLayerType("VIDEO", 0);
    public static final AvLayerType AUDIO = new AvLayerType("AUDIO", 1);
    public static final AvLayerType SUBTITLE = new AvLayerType("SUBTITLE", 2);

    private static final /* synthetic */ AvLayerType[] $values() {
        return new AvLayerType[]{VIDEO, AUDIO, SUBTITLE};
    }

    static {
        AvLayerType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AvLayerType(String str, int i) {
    }

    public static EnumEntries<AvLayerType> getEntries() {
        return $ENTRIES;
    }

    public static AvLayerType valueOf(String str) {
        return (AvLayerType) Enum.valueOf(AvLayerType.class, str);
    }

    public static AvLayerType[] values() {
        return (AvLayerType[]) $VALUES.clone();
    }
}
