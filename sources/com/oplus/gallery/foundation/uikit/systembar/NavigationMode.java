package com.oplus.gallery.foundation.uikit.systembar;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: INavigationBehavior.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/foundation/uikit/systembar/NavigationMode;", "", "(Ljava/lang/String;I)V", "VIRTUAL_KEY", "GESTURE", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class NavigationMode extends Enum<NavigationMode> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NavigationMode[] $VALUES;
    public static final NavigationMode VIRTUAL_KEY = new NavigationMode("VIRTUAL_KEY", 0);
    public static final NavigationMode GESTURE = new NavigationMode("GESTURE", 1);

    private static final /* synthetic */ NavigationMode[] $values() {
        return new NavigationMode[]{VIRTUAL_KEY, GESTURE};
    }

    static {
        NavigationMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private NavigationMode(String str, int i) {
    }

    public static EnumEntries<NavigationMode> getEntries() {
        return $ENTRIES;
    }

    public static NavigationMode valueOf(String str) {
        return (NavigationMode) Enum.valueOf(NavigationMode.class, str);
    }

    public static NavigationMode[] values() {
        return (NavigationMode[]) $VALUES.clone();
    }
}
