package com.oplus.gallery.framework.abilities.watermark.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PrivacyWatermarkEditableState.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/PrivacyWatermarkEditableState;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "EDITABLE", "UNEDITABLE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PrivacyWatermarkEditableState extends Enum<PrivacyWatermarkEditableState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrivacyWatermarkEditableState[] $VALUES;
    public static final PrivacyWatermarkEditableState UNKNOWN = new PrivacyWatermarkEditableState("UNKNOWN", 0);
    public static final PrivacyWatermarkEditableState EDITABLE = new PrivacyWatermarkEditableState("EDITABLE", 1);
    public static final PrivacyWatermarkEditableState UNEDITABLE = new PrivacyWatermarkEditableState("UNEDITABLE", 2);

    private static final /* synthetic */ PrivacyWatermarkEditableState[] $values() {
        return new PrivacyWatermarkEditableState[]{UNKNOWN, EDITABLE, UNEDITABLE};
    }

    static {
        PrivacyWatermarkEditableState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PrivacyWatermarkEditableState(String str, int i) {
    }

    public static EnumEntries<PrivacyWatermarkEditableState> getEntries() {
        return $ENTRIES;
    }

    public static PrivacyWatermarkEditableState valueOf(String str) {
        return (PrivacyWatermarkEditableState) Enum.valueOf(PrivacyWatermarkEditableState.class, str);
    }

    public static PrivacyWatermarkEditableState[] values() {
        return (PrivacyWatermarkEditableState[]) $VALUES.clone();
    }
}
