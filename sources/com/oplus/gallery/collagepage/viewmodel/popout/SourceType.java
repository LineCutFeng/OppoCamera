package com.oplus.gallery.collagepage.viewmodel.popout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PopoutEntities.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/popout/SourceType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "IMAGE", "VIDEO", "LIVE_PHOTO", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SourceType extends Enum<SourceType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SourceType[] $VALUES;
    private final String value;
    public static final SourceType IMAGE = new SourceType("IMAGE", 0, "image");
    public static final SourceType VIDEO = new SourceType("VIDEO", 1, "video");
    public static final SourceType LIVE_PHOTO = new SourceType("LIVE_PHOTO", 2, "livephoto");

    private static final /* synthetic */ SourceType[] $values() {
        return new SourceType[]{IMAGE, VIDEO, LIVE_PHOTO};
    }

    static {
        SourceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SourceType(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<SourceType> getEntries() {
        return $ENTRIES;
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
