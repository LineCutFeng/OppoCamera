package com.oplus.gallery.business_lib.viewmodel.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: BaseDataDiffer.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/Operation;", "", "(Ljava/lang/String;I)V", "REMOVE", "INSERT", "MOVE", "CHANGE", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Operation extends Enum<Operation> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Operation[] $VALUES;
    public static final Operation REMOVE = new Operation("REMOVE", 0);
    public static final Operation INSERT = new Operation("INSERT", 1);
    public static final Operation MOVE = new Operation("MOVE", 2);
    public static final Operation CHANGE = new Operation("CHANGE", 3);

    private static final /* synthetic */ Operation[] $values() {
        return new Operation[]{REMOVE, INSERT, MOVE, CHANGE};
    }

    static {
        Operation[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private Operation(String str, int i) {
    }

    public static EnumEntries<Operation> getEntries() {
        return $ENTRIES;
    }

    public static Operation valueOf(String str) {
        return (Operation) Enum.valueOf(Operation.class, str);
    }

    public static Operation[] values() {
        return (Operation[]) $VALUES.clone();
    }
}
