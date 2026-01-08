package com.oplus.gallery.photoeditor.editingvvm;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IEditingStrategy.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/EffectPattern;", "", "(Ljava/lang/String;I)V", "SINGLE_EFFECT", "SINGLE_EFFECT_WITH_CONTEXT", "MULTI_EFFECT", "MULTI_EFFECT_WITH_CONTEXT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EffectPattern extends Enum<EffectPattern> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EffectPattern[] $VALUES;
    public static final EffectPattern SINGLE_EFFECT = new EffectPattern("SINGLE_EFFECT", 0);
    public static final EffectPattern SINGLE_EFFECT_WITH_CONTEXT = new EffectPattern("SINGLE_EFFECT_WITH_CONTEXT", 1);
    public static final EffectPattern MULTI_EFFECT = new EffectPattern("MULTI_EFFECT", 2);
    public static final EffectPattern MULTI_EFFECT_WITH_CONTEXT = new EffectPattern("MULTI_EFFECT_WITH_CONTEXT", 3);

    private static final /* synthetic */ EffectPattern[] $values() {
        return new EffectPattern[]{SINGLE_EFFECT, SINGLE_EFFECT_WITH_CONTEXT, MULTI_EFFECT, MULTI_EFFECT_WITH_CONTEXT};
    }

    static {
        EffectPattern[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private EffectPattern(String str, int i) {
    }

    public static EnumEntries<EffectPattern> getEntries() {
        return $ENTRIES;
    }

    public static EffectPattern valueOf(String str) {
        return (EffectPattern) Enum.valueOf(EffectPattern.class, str);
    }

    public static EffectPattern[] values() {
        return (EffectPattern[]) $VALUES.clone();
    }
}
