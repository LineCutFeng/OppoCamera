package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ShareEvent.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/ShareEvent;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TAP_SHARE", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ShareEvent extends Enum<ShareEvent> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ShareEvent[] $VALUES;
    public static final ShareEvent TAP_SHARE = new ShareEvent("TAP_SHARE", 0, "tap_share");
    private final String value;

    private static final /* synthetic */ ShareEvent[] $values() {
        return new ShareEvent[]{TAP_SHARE};
    }

    static {
        ShareEvent[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ShareEvent(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<ShareEvent> getEntries() {
        return $ENTRIES;
    }

    public static ShareEvent valueOf(String str) {
        return (ShareEvent) Enum.valueOf(ShareEvent.class, str);
    }

    public static ShareEvent[] values() {
        return (ShareEvent[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
