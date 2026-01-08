package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: LineType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/LineType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TOP_LINE_TYPE", "TEXT_LINE_TYPE", "BOTTOM_LINE_TYPE", "EXEGESIS_LINE_TYPE", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class LineType extends Enum<LineType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LineType[] $VALUES;
    private final String value;
    public static final LineType TOP_LINE_TYPE = new LineType("TOP_LINE_TYPE", 0, "top_line");
    public static final LineType TEXT_LINE_TYPE = new LineType("TEXT_LINE_TYPE", 1, "text_line");
    public static final LineType BOTTOM_LINE_TYPE = new LineType("BOTTOM_LINE_TYPE", 2, "bottom_line");
    public static final LineType EXEGESIS_LINE_TYPE = new LineType("EXEGESIS_LINE_TYPE", 3, "exegesis_line");

    private static final /* synthetic */ LineType[] $values() {
        return new LineType[]{TOP_LINE_TYPE, TEXT_LINE_TYPE, BOTTOM_LINE_TYPE, EXEGESIS_LINE_TYPE};
    }

    static {
        LineType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private LineType(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<LineType> getEntries() {
        return $ENTRIES;
    }

    public static LineType valueOf(String str) {
        return (LineType) Enum.valueOf(LineType.class, str);
    }

    public static LineType[] values() {
        return (LineType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
