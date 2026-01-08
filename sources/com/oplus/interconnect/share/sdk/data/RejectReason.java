package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RejectReason.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/RejectReason;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UNKNOWN", "NO_CONTENT", "CONDITION_LIMIT", "USER_REJECT", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class RejectReason extends Enum<RejectReason> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RejectReason[] $VALUES;
    private final String value;
    public static final RejectReason UNKNOWN = new RejectReason("UNKNOWN", 0, "unknown");
    public static final RejectReason NO_CONTENT = new RejectReason("NO_CONTENT", 1, "no_content_share");
    public static final RejectReason CONDITION_LIMIT = new RejectReason("CONDITION_LIMIT", 2, "condition_limit");
    public static final RejectReason USER_REJECT = new RejectReason("USER_REJECT", 3, "user_reject");

    private static final /* synthetic */ RejectReason[] $values() {
        return new RejectReason[]{UNKNOWN, NO_CONTENT, CONDITION_LIMIT, USER_REJECT};
    }

    static {
        RejectReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RejectReason(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<RejectReason> getEntries() {
        return $ENTRIES;
    }

    public static RejectReason valueOf(String str) {
        return (RejectReason) Enum.valueOf(RejectReason.class, str);
    }

    public static RejectReason[] values() {
        return (RejectReason[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
