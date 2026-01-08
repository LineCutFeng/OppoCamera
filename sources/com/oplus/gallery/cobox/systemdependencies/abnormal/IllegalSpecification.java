package com.oplus.gallery.cobox.systemdependencies.abnormal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CoBoxError.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/abnormal/IllegalSpecification;", "", "(Ljava/lang/String;I)V", "ASSET_SPEC_RESOLUTION", "ASSET_SPEC_BITRATE", "ASSET_SPEC_FPS", "ASSET_SPEC_COLOR_STANDARD", "ASSET_SPEC_DURATION", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class IllegalSpecification extends Enum<IllegalSpecification> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IllegalSpecification[] $VALUES;
    public static final IllegalSpecification ASSET_SPEC_RESOLUTION = new IllegalSpecification("ASSET_SPEC_RESOLUTION", 0);
    public static final IllegalSpecification ASSET_SPEC_BITRATE = new IllegalSpecification("ASSET_SPEC_BITRATE", 1);
    public static final IllegalSpecification ASSET_SPEC_FPS = new IllegalSpecification("ASSET_SPEC_FPS", 2);
    public static final IllegalSpecification ASSET_SPEC_COLOR_STANDARD = new IllegalSpecification("ASSET_SPEC_COLOR_STANDARD", 3);
    public static final IllegalSpecification ASSET_SPEC_DURATION = new IllegalSpecification("ASSET_SPEC_DURATION", 4);

    private static final /* synthetic */ IllegalSpecification[] $values() {
        return new IllegalSpecification[]{ASSET_SPEC_RESOLUTION, ASSET_SPEC_BITRATE, ASSET_SPEC_FPS, ASSET_SPEC_COLOR_STANDARD, ASSET_SPEC_DURATION};
    }

    static {
        IllegalSpecification[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private IllegalSpecification(String str, int i) {
    }

    public static EnumEntries<IllegalSpecification> getEntries() {
        return $ENTRIES;
    }

    public static IllegalSpecification valueOf(String str) {
        return (IllegalSpecification) Enum.valueOf(IllegalSpecification.class, str);
    }

    public static IllegalSpecification[] values() {
        return (IllegalSpecification[]) $VALUES.clone();
    }
}
