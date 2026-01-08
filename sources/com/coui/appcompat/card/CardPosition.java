package com.coui.appcompat.card;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardPositionPredicate.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/coui/appcompat/card/CardPosition;", "", "cardPositionPredicate", "Lcom/coui/appcompat/card/CardPositionPredicate;", "position", "", "(Lcom/coui/appcompat/card/CardPositionPredicate;I)V", "isFirstColumn", "", "()Z", "isFirstRow", "isLastColumn", "isLastRow", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CardPosition {
    private final boolean isFirstColumn;
    private final boolean isFirstRow;
    private final boolean isLastColumn;
    private final boolean isLastRow;

    public CardPosition(CardPositionPredicate cardPositionPredicate, int i) {
        Intrinsics.checkNotNullParameter(cardPositionPredicate, "cardPositionPredicate");
        this.isFirstRow = cardPositionPredicate.isFirstRow().invoke(Integer.valueOf(i)).booleanValue();
        this.isLastRow = cardPositionPredicate.isLastRow().invoke(Integer.valueOf(i)).booleanValue();
        this.isFirstColumn = cardPositionPredicate.isFirstColumn().invoke(Integer.valueOf(i)).booleanValue();
        this.isLastColumn = cardPositionPredicate.isLastColumn().invoke(Integer.valueOf(i)).booleanValue();
    }

    public final boolean isFirstColumn() {
        return this.isFirstColumn;
    }

    public final boolean isFirstRow() {
        return this.isFirstRow;
    }

    public final boolean isLastColumn() {
        return this.isLastColumn;
    }

    public final boolean isLastRow() {
        return this.isLastRow;
    }
}
