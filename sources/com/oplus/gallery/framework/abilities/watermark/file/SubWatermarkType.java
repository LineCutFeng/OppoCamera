package com.oplus.gallery.framework.abilities.watermark.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: WatermarkInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/framework/abilities/watermark/file/SubWatermarkType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "SUB_WATERMARK_DEFAULT", "SUB_WATERMARK_HYPEIMAGE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class SubWatermarkType extends Enum<SubWatermarkType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubWatermarkType[] $VALUES;
    public static final SubWatermarkType SUB_WATERMARK_DEFAULT = new SubWatermarkType("SUB_WATERMARK_DEFAULT", 0, 0);
    public static final SubWatermarkType SUB_WATERMARK_HYPEIMAGE = new SubWatermarkType("SUB_WATERMARK_HYPEIMAGE", 1, 1);
    private final int value;

    private static final /* synthetic */ SubWatermarkType[] $values() {
        return new SubWatermarkType[]{SUB_WATERMARK_DEFAULT, SUB_WATERMARK_HYPEIMAGE};
    }

    static {
        SubWatermarkType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private SubWatermarkType(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<SubWatermarkType> getEntries() {
        return $ENTRIES;
    }

    public static SubWatermarkType valueOf(String str) {
        return (SubWatermarkType) Enum.valueOf(SubWatermarkType.class, str);
    }

    public static SubWatermarkType[] values() {
        return (SubWatermarkType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
