package com.oplus.gallery.framework.abilities.search.cvgraph.p000enum;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: RelationType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/framework/abilities/search/cvgraph/enum/RelationType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "SYNONYM_TYPE", "CORRECTING_TYPE", "COMPLETION_TYPE", "NEAR_TYPE", "UP_TYPE", "DOWN_TYPE", "POSSIBLE_TYPE", "INFORMALITY_SYNONYM_TYPE", "searchability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.oplus.gallery.framework.abilities.search.cvgraph.enum.RelationType  reason: invalid package */
/* loaded from: classes9.dex */
public final class RelationType extends Enum<RelationType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RelationType[] $VALUES;
    private final int value;
    public static final RelationType SYNONYM_TYPE = new RelationType("SYNONYM_TYPE", 0, 0);
    public static final RelationType CORRECTING_TYPE = new RelationType("CORRECTING_TYPE", 1, 1);
    public static final RelationType COMPLETION_TYPE = new RelationType("COMPLETION_TYPE", 2, 2);
    public static final RelationType NEAR_TYPE = new RelationType("NEAR_TYPE", 3, 3);
    public static final RelationType UP_TYPE = new RelationType("UP_TYPE", 4, 4);
    public static final RelationType DOWN_TYPE = new RelationType("DOWN_TYPE", 5, 5);
    public static final RelationType POSSIBLE_TYPE = new RelationType("POSSIBLE_TYPE", 6, 6);
    public static final RelationType INFORMALITY_SYNONYM_TYPE = new RelationType("INFORMALITY_SYNONYM_TYPE", 7, 7);

    private static final /* synthetic */ RelationType[] $values() {
        return new RelationType[]{SYNONYM_TYPE, CORRECTING_TYPE, COMPLETION_TYPE, NEAR_TYPE, UP_TYPE, DOWN_TYPE, POSSIBLE_TYPE, INFORMALITY_SYNONYM_TYPE};
    }

    static {
        RelationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private RelationType(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<RelationType> getEntries() {
        return $ENTRIES;
    }

    public static RelationType valueOf(String str) {
        return (RelationType) Enum.valueOf(RelationType.class, str);
    }

    public static RelationType[] values() {
        return (RelationType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
