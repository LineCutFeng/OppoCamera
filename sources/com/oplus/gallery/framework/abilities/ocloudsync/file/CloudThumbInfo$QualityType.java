package com.oplus.gallery.framework.abilities.ocloudsync.file;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CloudThumbInfo.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"com/oplus/gallery/framework/abilities/ocloudsync/file/CloudThumbInfo$QualityType", "", "Lcom/oplus/gallery/framework/abilities/ocloudsync/file/CloudThumbInfo$QualityType;", "", "qualityType", "Ljava/lang/String;", "getQualityType", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Q_65", "Q_90", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class CloudThumbInfo$QualityType extends Enum<CloudThumbInfo$QualityType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudThumbInfo$QualityType[] $VALUES;
    public static final CloudThumbInfo$QualityType Q_65 = new CloudThumbInfo$QualityType("Q_65", 0, "Q_65");
    public static final CloudThumbInfo$QualityType Q_90 = new CloudThumbInfo$QualityType("Q_90", 1, "Q_90");
    private final String qualityType;

    private static final /* synthetic */ CloudThumbInfo$QualityType[] $values() {
        return new CloudThumbInfo$QualityType[]{Q_65, Q_90};
    }

    static {
        CloudThumbInfo$QualityType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CloudThumbInfo$QualityType(String str, int i, String str2) {
        this.qualityType = str2;
    }

    public static EnumEntries<CloudThumbInfo$QualityType> getEntries() {
        return $ENTRIES;
    }

    public static CloudThumbInfo$QualityType valueOf(String str) {
        return (CloudThumbInfo$QualityType) Enum.valueOf(CloudThumbInfo$QualityType.class, str);
    }

    public static CloudThumbInfo$QualityType[] values() {
        return (CloudThumbInfo$QualityType[]) $VALUES.clone();
    }

    public final String getQualityType() {
        return this.qualityType;
    }
}
