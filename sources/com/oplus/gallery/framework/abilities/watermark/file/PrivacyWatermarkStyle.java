package com.oplus.gallery.framework.abilities.watermark.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/PrivacyWatermarkStyle;", "", "(Ljava/lang/String;I)V", "REGISTER", "APPLY_CERTIFICATE", "CUSTOM", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class PrivacyWatermarkStyle extends Enum<PrivacyWatermarkStyle> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrivacyWatermarkStyle[] $VALUES;
    public static final PrivacyWatermarkStyle REGISTER = new PrivacyWatermarkStyle("REGISTER", 0);
    public static final PrivacyWatermarkStyle APPLY_CERTIFICATE = new PrivacyWatermarkStyle("APPLY_CERTIFICATE", 1);
    public static final PrivacyWatermarkStyle CUSTOM = new PrivacyWatermarkStyle("CUSTOM", 2);

    private static final /* synthetic */ PrivacyWatermarkStyle[] $values() {
        return new PrivacyWatermarkStyle[]{REGISTER, APPLY_CERTIFICATE, CUSTOM};
    }

    static {
        PrivacyWatermarkStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PrivacyWatermarkStyle(String str, int i) {
    }

    public static EnumEntries<PrivacyWatermarkStyle> getEntries() {
        return $ENTRIES;
    }

    public static PrivacyWatermarkStyle valueOf(String str) {
        return (PrivacyWatermarkStyle) Enum.valueOf(PrivacyWatermarkStyle.class, str);
    }

    public static PrivacyWatermarkStyle[] values() {
        return (PrivacyWatermarkStyle[]) $VALUES.clone();
    }
}
