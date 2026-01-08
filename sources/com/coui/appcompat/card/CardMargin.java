package com.coui.appcompat.card;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import kotlin.Metadata;

/* compiled from: CardMargin.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/coui/appcompat/card/CardMargin;", "", "firstRowTop", "", "otherRowTop", "firstColumnOuter", "firstColumnInner", "(IIII)V", "getFirstColumnInner", "()I", "getFirstColumnOuter", "getFirstRowTop", "getOtherRowTop", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CardMargin {
    private final int firstColumnInner;
    private final int firstColumnOuter;
    private final int firstRowTop;
    private final int otherRowTop;

    public CardMargin(int i, int i2, int i3, int i4) {
        this.firstRowTop = i;
        this.otherRowTop = i2;
        this.firstColumnOuter = i3;
        this.firstColumnInner = i4;
    }

    public static /* synthetic */ CardMargin copy$default(CardMargin cardMargin, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = cardMargin.firstRowTop;
        }
        if ((i5 & 2) != 0) {
            i2 = cardMargin.otherRowTop;
        }
        if ((i5 & 4) != 0) {
            i3 = cardMargin.firstColumnOuter;
        }
        if ((i5 & 8) != 0) {
            i4 = cardMargin.firstColumnInner;
        }
        return cardMargin.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.firstRowTop;
    }

    public final int component2() {
        return this.otherRowTop;
    }

    public final int component3() {
        return this.firstColumnOuter;
    }

    public final int component4() {
        return this.firstColumnInner;
    }

    public final CardMargin copy(int i, int i2, int i3, int i4) {
        return new CardMargin(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardMargin)) {
            return false;
        }
        CardMargin cardMargin = (CardMargin) obj;
        if (this.firstRowTop == cardMargin.firstRowTop && this.otherRowTop == cardMargin.otherRowTop && this.firstColumnOuter == cardMargin.firstColumnOuter && this.firstColumnInner == cardMargin.firstColumnInner) {
            return true;
        }
        return false;
    }

    public final int getFirstColumnInner() {
        return this.firstColumnInner;
    }

    public final int getFirstColumnOuter() {
        return this.firstColumnOuter;
    }

    public final int getFirstRowTop() {
        return this.firstRowTop;
    }

    public final int getOtherRowTop() {
        return this.otherRowTop;
    }

    public int hashCode() {
        return Integer.hashCode(this.firstColumnInner) + l65.a(this.firstColumnOuter, l65.a(this.otherRowTop, Integer.hashCode(this.firstRowTop) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CardMargin(firstRowTop=");
        sb.append(this.firstRowTop);
        sb.append(", otherRowTop=");
        sb.append(this.otherRowTop);
        sb.append(", firstColumnOuter=");
        sb.append(this.firstColumnOuter);
        sb.append(", firstColumnInner=");
        return kj1.a(sb, this.firstColumnInner, ')');
    }
}
