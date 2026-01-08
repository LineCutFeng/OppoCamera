package com.oplus.gallery.business_lib.cardcase.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CardCaseType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/business_lib/cardcase/data/CardCaseType;", "", "position", "", "(Ljava/lang/String;II)V", "getPosition", "()I", "ALL", "CERTIFICATES_AND_TICKETS", "HEALTHCARE", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CardCaseType extends Enum<CardCaseType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CardCaseType[] $VALUES;
    public static final CardCaseType ALL = new CardCaseType("ALL", 0, 0);
    public static final CardCaseType CERTIFICATES_AND_TICKETS = new CardCaseType("CERTIFICATES_AND_TICKETS", 1, 1);
    public static final CardCaseType HEALTHCARE = new CardCaseType("HEALTHCARE", 2, 2);
    private final int position;

    private static final /* synthetic */ CardCaseType[] $values() {
        return new CardCaseType[]{ALL, CERTIFICATES_AND_TICKETS, HEALTHCARE};
    }

    static {
        CardCaseType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CardCaseType(String str, int i, int i2) {
        this.position = i2;
    }

    public static EnumEntries<CardCaseType> getEntries() {
        return $ENTRIES;
    }

    public static CardCaseType valueOf(String str) {
        return (CardCaseType) Enum.valueOf(CardCaseType.class, str);
    }

    public static CardCaseType[] values() {
        return (CardCaseType[]) $VALUES.clone();
    }

    public final int getPosition() {
        return this.position;
    }
}
