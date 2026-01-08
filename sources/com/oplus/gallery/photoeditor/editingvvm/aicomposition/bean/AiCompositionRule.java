package com.oplus.gallery.photoeditor.editingvvm.aicomposition.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: AiCompositionRule.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/bean/AiCompositionRule;", "", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "Companion", com.baidu.mapauto.auth.net.a.b, "RULE_OF_THIRDS", "VERTICAL", "HORIZONTAL", "DIAGONAL", "CURVED", "TRIANGLE", "CENTER", "SYMMETRIC", "PATTERN", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AiCompositionRule extends Enum<AiCompositionRule> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiCompositionRule[] $VALUES;
    private final int value;
    public static final AiCompositionRule RULE_OF_THIRDS = new AiCompositionRule("RULE_OF_THIRDS", 0, 0);
    public static final AiCompositionRule VERTICAL = new AiCompositionRule("VERTICAL", 1, 1);
    public static final AiCompositionRule HORIZONTAL = new AiCompositionRule("HORIZONTAL", 2, 2);
    public static final AiCompositionRule DIAGONAL = new AiCompositionRule("DIAGONAL", 3, 3);
    public static final AiCompositionRule CURVED = new AiCompositionRule("CURVED", 4, 4);
    public static final AiCompositionRule TRIANGLE = new AiCompositionRule("TRIANGLE", 5, 5);
    public static final AiCompositionRule CENTER = new AiCompositionRule("CENTER", 6, 6);
    public static final AiCompositionRule SYMMETRIC = new AiCompositionRule("SYMMETRIC", 7, 7);
    public static final AiCompositionRule PATTERN = new AiCompositionRule("PATTERN", 8, 8);
    public static final a Companion = new a();

    /* compiled from: AiCompositionRule.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    private static final /* synthetic */ AiCompositionRule[] $values() {
        return new AiCompositionRule[]{RULE_OF_THIRDS, VERTICAL, HORIZONTAL, DIAGONAL, CURVED, TRIANGLE, CENTER, SYMMETRIC, PATTERN};
    }

    static {
        AiCompositionRule[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private AiCompositionRule(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumEntries<AiCompositionRule> getEntries() {
        return $ENTRIES;
    }

    public static AiCompositionRule valueOf(String str) {
        return (AiCompositionRule) Enum.valueOf(AiCompositionRule.class, str);
    }

    public static AiCompositionRule[] values() {
        return (AiCompositionRule[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
