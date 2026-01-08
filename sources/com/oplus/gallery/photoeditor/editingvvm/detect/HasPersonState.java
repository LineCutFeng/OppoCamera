package com.oplus.gallery.photoeditor.editingvvm.detect;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: DetectingVM.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/detect/HasPersonState;", "", "(Ljava/lang/String;I)V", "UNKNOW", "PERSON", "NO_PERSON", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HasPersonState extends Enum<HasPersonState> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HasPersonState[] $VALUES;
    public static final HasPersonState UNKNOW = new HasPersonState("UNKNOW", 0);
    public static final HasPersonState PERSON = new HasPersonState("PERSON", 1);
    public static final HasPersonState NO_PERSON = new HasPersonState("NO_PERSON", 2);

    private static final /* synthetic */ HasPersonState[] $values() {
        return new HasPersonState[]{UNKNOW, PERSON, NO_PERSON};
    }

    static {
        HasPersonState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private HasPersonState(String str, int i) {
    }

    public static EnumEntries<HasPersonState> getEntries() {
        return $ENTRIES;
    }

    public static HasPersonState valueOf(String str) {
        return (HasPersonState) Enum.valueOf(HasPersonState.class, str);
    }

    public static HasPersonState[] values() {
        return (HasPersonState[]) $VALUES.clone();
    }
}
