package com.oplus.supertext.core.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LinkType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/supertext/core/data/LinkType;", "", "(Ljava/lang/String;I)V", "None", "Email", "Phone", "Web", "Address", "ostatic_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LinkType extends Enum<LinkType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LinkType[] $VALUES;
    public static final LinkType None = new LinkType("None", 0);
    public static final LinkType Email = new LinkType("Email", 1);
    public static final LinkType Phone = new LinkType("Phone", 2);
    public static final LinkType Web = new LinkType("Web", 3);
    public static final LinkType Address = new LinkType("Address", 4);

    private static final /* synthetic */ LinkType[] $values() {
        return new LinkType[]{None, Email, Phone, Web, Address};
    }

    static {
        LinkType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LinkType(String str, int i) {
    }

    public static EnumEntries<LinkType> getEntries() {
        return $ENTRIES;
    }

    public static LinkType valueOf(String str) {
        return (LinkType) Enum.valueOf(LinkType.class, str);
    }

    public static LinkType[] values() {
        return (LinkType[]) $VALUES.clone();
    }
}
