package com.oplus.gallery.framework.editingability.codec;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CodecType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/editingability/codec/CodecType;", "", "(Ljava/lang/String;I)V", "SOFTWARE", "HARDWARE", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CodecType extends Enum<CodecType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CodecType[] $VALUES;
    public static final CodecType SOFTWARE = new CodecType("SOFTWARE", 0);
    public static final CodecType HARDWARE = new CodecType("HARDWARE", 1);

    private static final /* synthetic */ CodecType[] $values() {
        return new CodecType[]{SOFTWARE, HARDWARE};
    }

    static {
        CodecType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CodecType(String str, int i) {
    }

    public static EnumEntries<CodecType> getEntries() {
        return $ENTRIES;
    }

    public static CodecType valueOf(String str) {
        return (CodecType) Enum.valueOf(CodecType.class, str);
    }

    public static CodecType[] values() {
        return (CodecType[]) $VALUES.clone();
    }
}
