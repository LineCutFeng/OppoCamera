package com.oplus.gallery.foundation.uikit.systembar;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: INavigationBehavior.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/uikit/systembar/NavigationBarDirection;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "LEFT", "TOP", "RIGHT", "BOTTOM", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class NavigationBarDirection extends Enum<NavigationBarDirection> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NavigationBarDirection[] $VALUES;
    public static final NavigationBarDirection UNKNOWN = new NavigationBarDirection("UNKNOWN", 0);
    public static final NavigationBarDirection LEFT = new NavigationBarDirection("LEFT", 1);
    public static final NavigationBarDirection TOP = new NavigationBarDirection("TOP", 2);
    public static final NavigationBarDirection RIGHT = new NavigationBarDirection("RIGHT", 3);
    public static final NavigationBarDirection BOTTOM = new NavigationBarDirection("BOTTOM", 4);

    private static final /* synthetic */ NavigationBarDirection[] $values() {
        return new NavigationBarDirection[]{UNKNOWN, LEFT, TOP, RIGHT, BOTTOM};
    }

    static {
        NavigationBarDirection[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private NavigationBarDirection(String str, int i) {
    }

    public static EnumEntries<NavigationBarDirection> getEntries() {
        return $ENTRIES;
    }

    public static NavigationBarDirection valueOf(String str) {
        return (NavigationBarDirection) Enum.valueOf(NavigationBarDirection.class, str);
    }

    public static NavigationBarDirection[] values() {
        return (NavigationBarDirection[]) $VALUES.clone();
    }
}
