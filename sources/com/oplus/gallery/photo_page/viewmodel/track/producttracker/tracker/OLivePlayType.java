package com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: OliveProductTracker.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/track/producttracker/tracker/OLivePlayType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "LONG_PRESS_PHOTO", "CLICK_PLAY_BUTTON", "LONG_PRESS_PLAY_BUTTON", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class OLivePlayType extends Enum<OLivePlayType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OLivePlayType[] $VALUES;
    private final int type;
    public static final OLivePlayType LONG_PRESS_PHOTO = new OLivePlayType("LONG_PRESS_PHOTO", 0, 0);
    public static final OLivePlayType CLICK_PLAY_BUTTON = new OLivePlayType("CLICK_PLAY_BUTTON", 1, 1);
    public static final OLivePlayType LONG_PRESS_PLAY_BUTTON = new OLivePlayType("LONG_PRESS_PLAY_BUTTON", 2, 2);

    private static final /* synthetic */ OLivePlayType[] $values() {
        return new OLivePlayType[]{LONG_PRESS_PHOTO, CLICK_PLAY_BUTTON, LONG_PRESS_PLAY_BUTTON};
    }

    static {
        OLivePlayType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OLivePlayType(String str, int i, int i2) {
        this.type = i2;
    }

    public static EnumEntries<OLivePlayType> getEntries() {
        return $ENTRIES;
    }

    public static OLivePlayType valueOf(String str) {
        return (OLivePlayType) Enum.valueOf(OLivePlayType.class, str);
    }

    public static OLivePlayType[] values() {
        return (OLivePlayType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
