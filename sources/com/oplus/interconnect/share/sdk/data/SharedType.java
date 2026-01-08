package com.oplus.interconnect.share.sdk.data;

import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SharedType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/SharedType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LINK", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SharedType extends Enum<SharedType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SharedType[] $VALUES;
    public static final SharedType LINK = new SharedType("LINK", 0, HttpHeaders.LINK);
    private final String value;

    private static final /* synthetic */ SharedType[] $values() {
        return new SharedType[]{LINK};
    }

    static {
        SharedType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SharedType(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<SharedType> getEntries() {
        return $ENTRIES;
    }

    public static SharedType valueOf(String str) {
        return (SharedType) Enum.valueOf(SharedType.class, str);
    }

    public static SharedType[] values() {
        return (SharedType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
