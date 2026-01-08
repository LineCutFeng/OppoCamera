package com.oplus.gallery.foundation.codec;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: MediaCodecDetector.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/foundation/codec/CodecMediaType;", "", "(Ljava/lang/String;I)V", "HLG", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CodecMediaType extends Enum<CodecMediaType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CodecMediaType[] $VALUES;
    public static final CodecMediaType HLG = new CodecMediaType("HLG", 0);

    private static final /* synthetic */ CodecMediaType[] $values() {
        return new CodecMediaType[]{HLG};
    }

    static {
        CodecMediaType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CodecMediaType(String str, int i) {
    }

    public static EnumEntries<CodecMediaType> getEntries() {
        return $ENTRIES;
    }

    public static CodecMediaType valueOf(String str) {
        return (CodecMediaType) Enum.valueOf(CodecMediaType.class, str);
    }

    public static CodecMediaType[] values() {
        return (CodecMediaType[]) $VALUES.clone();
    }
}
