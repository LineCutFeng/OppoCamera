package com.oplus.interconnect.share.sdk.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardOptions.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0017\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010HÆ\u0003Jo\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/CardOptions;", "", "cardType", "Lcom/oplus/interconnect/share/sdk/data/CardType;", "title", "", "titleAlignment", "Lcom/oplus/interconnect/share/sdk/data/Alignment;", "description", "buttonOptions", "Lcom/oplus/interconnect/share/sdk/data/ButtonOptions;", "cardContent", "Lcom/oplus/interconnect/share/sdk/data/CardContent;", "thumbnail", "Lcom/oplus/interconnect/share/sdk/data/ThumbnailContent;", "extraData", "", "(Lcom/oplus/interconnect/share/sdk/data/CardType;Ljava/lang/String;Lcom/oplus/interconnect/share/sdk/data/Alignment;Ljava/lang/String;Lcom/oplus/interconnect/share/sdk/data/ButtonOptions;Lcom/oplus/interconnect/share/sdk/data/CardContent;Lcom/oplus/interconnect/share/sdk/data/ThumbnailContent;Ljava/util/Map;)V", "getButtonOptions", "()Lcom/oplus/interconnect/share/sdk/data/ButtonOptions;", "getCardContent", "()Lcom/oplus/interconnect/share/sdk/data/CardContent;", "getCardType", "()Lcom/oplus/interconnect/share/sdk/data/CardType;", "getDescription", "()Ljava/lang/String;", "getExtraData", "()Ljava/util/Map;", GalleryOpenProvider.GET_THUMBNAIL, "()Lcom/oplus/interconnect/share/sdk/data/ThumbnailContent;", "getTitle", "getTitleAlignment", "()Lcom/oplus/interconnect/share/sdk/data/Alignment;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CardOptions {
    private final ButtonOptions buttonOptions;
    private final CardContent cardContent;
    private final CardType cardType;
    private final String description;
    private final Map<String, String> extraData;
    private final ThumbnailContent thumbnail;
    private final String title;
    private final Alignment titleAlignment;

    public CardOptions() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ CardOptions copy$default(CardOptions cardOptions, CardType cardType, String str, Alignment alignment, String str2, ButtonOptions buttonOptions, CardContent cardContent, ThumbnailContent thumbnailContent, Map map, int i, Object obj) {
        CardType cardType2;
        String str3;
        Alignment alignment2;
        String str4;
        ButtonOptions buttonOptions2;
        CardContent cardContent2;
        ThumbnailContent thumbnailContent2;
        Map map2;
        if ((i & 1) != 0) {
            cardType2 = cardOptions.cardType;
        } else {
            cardType2 = cardType;
        }
        if ((i & 2) != 0) {
            str3 = cardOptions.title;
        } else {
            str3 = str;
        }
        if ((i & 4) != 0) {
            alignment2 = cardOptions.titleAlignment;
        } else {
            alignment2 = alignment;
        }
        if ((i & 8) != 0) {
            str4 = cardOptions.description;
        } else {
            str4 = str2;
        }
        if ((i & 16) != 0) {
            buttonOptions2 = cardOptions.buttonOptions;
        } else {
            buttonOptions2 = buttonOptions;
        }
        if ((i & 32) != 0) {
            cardContent2 = cardOptions.cardContent;
        } else {
            cardContent2 = cardContent;
        }
        if ((i & 64) != 0) {
            thumbnailContent2 = cardOptions.thumbnail;
        } else {
            thumbnailContent2 = thumbnailContent;
        }
        if ((i & 128) != 0) {
            map2 = cardOptions.extraData;
        } else {
            map2 = map;
        }
        return cardOptions.copy(cardType2, str3, alignment2, str4, buttonOptions2, cardContent2, thumbnailContent2, map2);
    }

    public final CardType component1() {
        return this.cardType;
    }

    public final String component2() {
        return this.title;
    }

    public final Alignment component3() {
        return this.titleAlignment;
    }

    public final String component4() {
        return this.description;
    }

    public final ButtonOptions component5() {
        return this.buttonOptions;
    }

    public final CardContent component6() {
        return this.cardContent;
    }

    public final ThumbnailContent component7() {
        return this.thumbnail;
    }

    public final Map<String, String> component8() {
        return this.extraData;
    }

    public final CardOptions copy(CardType cardType, String str, Alignment alignment, String str2, ButtonOptions buttonOptions, CardContent cardContent, ThumbnailContent thumbnailContent, Map<String, String> map) {
        return new CardOptions(cardType, str, alignment, str2, buttonOptions, cardContent, thumbnailContent, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardOptions)) {
            return false;
        }
        CardOptions cardOptions = (CardOptions) obj;
        if (this.cardType == cardOptions.cardType && Intrinsics.areEqual(this.title, cardOptions.title) && this.titleAlignment == cardOptions.titleAlignment && Intrinsics.areEqual(this.description, cardOptions.description) && Intrinsics.areEqual(this.buttonOptions, cardOptions.buttonOptions) && Intrinsics.areEqual(this.cardContent, cardOptions.cardContent) && Intrinsics.areEqual(this.thumbnail, cardOptions.thumbnail) && Intrinsics.areEqual(this.extraData, cardOptions.extraData)) {
            return true;
        }
        return false;
    }

    public final ButtonOptions getButtonOptions() {
        return this.buttonOptions;
    }

    public final CardContent getCardContent() {
        return this.cardContent;
    }

    public final CardType getCardType() {
        return this.cardType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Map<String, String> getExtraData() {
        return this.extraData;
    }

    public final ThumbnailContent getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Alignment getTitleAlignment() {
        return this.titleAlignment;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int hashCode = (this.titleAlignment.hashCode() + nl.b(this.title, this.cardType.hashCode() * 31, 31)) * 31;
        String str = this.description;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = (hashCode + i) * 31;
        ButtonOptions buttonOptions = this.buttonOptions;
        if (buttonOptions == null) {
            i2 = 0;
        } else {
            i2 = buttonOptions.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        CardContent cardContent = this.cardContent;
        if (cardContent == null) {
            i3 = 0;
        } else {
            i3 = cardContent.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        ThumbnailContent thumbnailContent = this.thumbnail;
        if (thumbnailContent == null) {
            i4 = 0;
        } else {
            i4 = thumbnailContent.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Map<String, String> map = this.extraData;
        if (map != null) {
            i5 = map.hashCode();
        }
        return i9 + i5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CardOptions(cardType=");
        sb.append(this.cardType);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", titleAlignment=");
        sb.append(this.titleAlignment);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", buttonOptions=");
        sb.append(this.buttonOptions);
        sb.append(", cardContent=");
        sb.append(this.cardContent);
        sb.append(", thumbnail=");
        sb.append(this.thumbnail);
        sb.append(", extraData=");
        return q15.b(sb, this.extraData, ')');
    }

    public CardOptions(CardType cardType, String str, Alignment alignment, String str2, ButtonOptions buttonOptions, CardContent cardContent, ThumbnailContent thumbnailContent, Map<String, String> map) {
        this.cardType = cardType;
        this.title = str;
        this.titleAlignment = alignment;
        this.description = str2;
        this.buttonOptions = buttonOptions;
        this.cardContent = cardContent;
        this.thumbnail = thumbnailContent;
        this.extraData = map;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CardOptions(com.oplus.interconnect.share.sdk.data.CardType r11, java.lang.String r12, com.oplus.interconnect.share.sdk.data.Alignment r13, java.lang.String r14, com.oplus.interconnect.share.sdk.data.ButtonOptions r15, com.oplus.interconnect.share.sdk.data.CardContent r16, com.oplus.interconnect.share.sdk.data.ThumbnailContent r17, java.util.Map r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
        /*
            r10 = this;
            r0 = r19
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0009
            com.oplus.interconnect.share.sdk.data.CardType r1 = com.oplus.interconnect.share.sdk.data.CardType.DEFAULT
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r2 = r0 & 2
            java.lang.String r3 = ""
            if (r2 == 0) goto L_0x0012
            r2 = r3
            goto L_0x0013
        L_0x0012:
            r2 = r12
        L_0x0013:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x001a
            com.oplus.interconnect.share.sdk.data.Alignment r4 = com.oplus.interconnect.share.sdk.data.Alignment.LEFT
            goto L_0x001b
        L_0x001a:
            r4 = r13
        L_0x001b:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r3 = r14
        L_0x0021:
            r5 = r0 & 16
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L_0x002d
            com.oplus.interconnect.share.sdk.data.ButtonOptions r5 = new com.oplus.interconnect.share.sdk.data.ButtonOptions
            r5.<init>(r6, r7, r6)
            goto L_0x002e
        L_0x002d:
            r5 = r15
        L_0x002e:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0038
            com.oplus.interconnect.share.sdk.data.CardContent r8 = new com.oplus.interconnect.share.sdk.data.CardContent
            r8.<init>(r6, r7, r6)
            goto L_0x003a
        L_0x0038:
            r8 = r16
        L_0x003a:
            r9 = r0 & 64
            if (r9 == 0) goto L_0x0044
            com.oplus.interconnect.share.sdk.data.ThumbnailContent r9 = new com.oplus.interconnect.share.sdk.data.ThumbnailContent
            r9.<init>(r6, r7, r6)
            goto L_0x0046
        L_0x0044:
            r9 = r17
        L_0x0046:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x004f
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            goto L_0x0051
        L_0x004f:
            r0 = r18
        L_0x0051:
            r11 = r1
            r12 = r2
            r13 = r4
            r14 = r3
            r15 = r5
            r16 = r8
            r17 = r9
            r18 = r0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.interconnect.share.sdk.data.CardOptions.<init>(com.oplus.interconnect.share.sdk.data.CardType, java.lang.String, com.oplus.interconnect.share.sdk.data.Alignment, java.lang.String, com.oplus.interconnect.share.sdk.data.ButtonOptions, com.oplus.interconnect.share.sdk.data.CardContent, com.oplus.interconnect.share.sdk.data.ThumbnailContent, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
