package com.oplus.gallery.photoeditor.editingvvm;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: SessionProxy.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/EffectRequestType;", "", "(Ljava/lang/String;I)V", "SINGLE_ADD", "MULTI_ADD", "REMOVE", "MODIFY", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EffectRequestType extends Enum<EffectRequestType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EffectRequestType[] $VALUES;
    public static final EffectRequestType SINGLE_ADD = new EffectRequestType("SINGLE_ADD", 0);
    public static final EffectRequestType MULTI_ADD = new EffectRequestType("MULTI_ADD", 1);
    public static final EffectRequestType REMOVE = new EffectRequestType("REMOVE", 2);
    public static final EffectRequestType MODIFY = new EffectRequestType("MODIFY", 3);

    private static final /* synthetic */ EffectRequestType[] $values() {
        return new EffectRequestType[]{SINGLE_ADD, MULTI_ADD, REMOVE, MODIFY};
    }

    static {
        EffectRequestType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EffectRequestType(String str, int i) {
    }

    public static EnumEntries<EffectRequestType> getEntries() {
        return $ENTRIES;
    }

    public static EffectRequestType valueOf(String str) {
        return (EffectRequestType) Enum.valueOf(EffectRequestType.class, str);
    }

    public static EffectRequestType[] values() {
        return (EffectRequestType[]) $VALUES.clone();
    }
}
