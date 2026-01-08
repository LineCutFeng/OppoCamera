package com.oplus.gallery.framework.abilities.scan.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: GalleryScanProgressCollector.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/framework/abilities/scan/manager/CollectorScanType;", "", "id", "", "weight", "", "(Ljava/lang/String;IIF)V", "getId", "()I", "getWeight", "()F", "FACE", "HD_FACE", "scanability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CollectorScanType extends Enum<CollectorScanType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CollectorScanType[] $VALUES;
    public static final CollectorScanType FACE = new CollectorScanType("FACE", 0, 2, 0.5f);
    public static final CollectorScanType HD_FACE = new CollectorScanType("HD_FACE", 1, 524288, 0.5f);
    private final int id;
    private final float weight;

    private static final /* synthetic */ CollectorScanType[] $values() {
        return new CollectorScanType[]{FACE, HD_FACE};
    }

    static {
        CollectorScanType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CollectorScanType(String str, int i, int i2, float f) {
        this.id = i2;
        this.weight = f;
    }

    public static EnumEntries<CollectorScanType> getEntries() {
        return $ENTRIES;
    }

    public static CollectorScanType valueOf(String str) {
        return (CollectorScanType) Enum.valueOf(CollectorScanType.class, str);
    }

    public static CollectorScanType[] values() {
        return (CollectorScanType[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }

    public final float getWeight() {
        return this.weight;
    }
}
