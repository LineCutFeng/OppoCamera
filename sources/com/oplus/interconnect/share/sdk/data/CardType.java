package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: CardType.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/CardType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "DEFAULT", "STYLED", "PERSONAL_PROFILE", "ARTICLE", "IMAGE", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CardType extends Enum<CardType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CardType[] $VALUES;
    private final String value;
    public static final CardType DEFAULT = new CardType("DEFAULT", 0, "default");
    public static final CardType STYLED = new CardType("STYLED", 1, "styled");
    public static final CardType PERSONAL_PROFILE = new CardType("PERSONAL_PROFILE", 2, "personal_profile");
    public static final CardType ARTICLE = new CardType("ARTICLE", 3, "article");
    public static final CardType IMAGE = new CardType("IMAGE", 4, "image");

    private static final /* synthetic */ CardType[] $values() {
        return new CardType[]{DEFAULT, STYLED, PERSONAL_PROFILE, ARTICLE, IMAGE};
    }

    static {
        CardType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CardType(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumEntries<CardType> getEntries() {
        return $ENTRIES;
    }

    public static CardType valueOf(String str) {
        return (CardType) Enum.valueOf(CardType.class, str);
    }

    public static CardType[] values() {
        return (CardType[]) $VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}
