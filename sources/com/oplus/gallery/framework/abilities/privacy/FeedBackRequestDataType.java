package com.oplus.gallery.framework.abilities.privacy;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PrivacyPersonalInfoHelper.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/privacy/FeedBackRequestDataType;", "", "(Ljava/lang/String;I)V", "OPENID", "BRAND", "MODEL", "OS", "CONTACT", "LOG", "STATISTICS", "FEEDBACK", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FeedBackRequestDataType extends Enum<FeedBackRequestDataType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeedBackRequestDataType[] $VALUES;
    public static final FeedBackRequestDataType OPENID = new FeedBackRequestDataType("OPENID", 0);
    public static final FeedBackRequestDataType BRAND = new FeedBackRequestDataType("BRAND", 1);
    public static final FeedBackRequestDataType MODEL = new FeedBackRequestDataType("MODEL", 2);
    public static final FeedBackRequestDataType OS = new FeedBackRequestDataType("OS", 3);
    public static final FeedBackRequestDataType CONTACT = new FeedBackRequestDataType("CONTACT", 4);
    public static final FeedBackRequestDataType LOG = new FeedBackRequestDataType("LOG", 5);
    public static final FeedBackRequestDataType STATISTICS = new FeedBackRequestDataType("STATISTICS", 6);
    public static final FeedBackRequestDataType FEEDBACK = new FeedBackRequestDataType("FEEDBACK", 7);

    private static final /* synthetic */ FeedBackRequestDataType[] $values() {
        return new FeedBackRequestDataType[]{OPENID, BRAND, MODEL, OS, CONTACT, LOG, STATISTICS, FEEDBACK};
    }

    static {
        FeedBackRequestDataType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FeedBackRequestDataType(String str, int i) {
    }

    public static EnumEntries<FeedBackRequestDataType> getEntries() {
        return $ENTRIES;
    }

    public static FeedBackRequestDataType valueOf(String str) {
        return (FeedBackRequestDataType) Enum.valueOf(FeedBackRequestDataType.class, str);
    }

    public static FeedBackRequestDataType[] values() {
        return (FeedBackRequestDataType[]) $VALUES.clone();
    }
}
