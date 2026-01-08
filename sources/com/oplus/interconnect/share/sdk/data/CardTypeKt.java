package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;

/* compiled from: CardType.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toCardType", "Lcom/oplus/interconnect/share/sdk/data/CardType;", "", "share-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CardTypeKt {
    public static final CardType toCardType(String str) {
        switch (str.hashCode()) {
            case -1004661078:
                if (str.equals("personal_profile")) {
                    return CardType.PERSONAL_PROFILE;
                }
                break;
            case -891774765:
                if (str.equals("styled")) {
                    return CardType.STYLED;
                }
                break;
            case -732377866:
                if (str.equals("article")) {
                    return CardType.ARTICLE;
                }
                break;
            case 100313435:
                if (str.equals("image")) {
                    return CardType.IMAGE;
                }
                break;
            case 1544803905:
                if (str.equals("default")) {
                    return CardType.DEFAULT;
                }
                break;
        }
        return CardType.DEFAULT;
    }
}
