package com.oplus.cardwidget.domain.command.data;

import com.oplus.cardwidget.domain.pack.BaseDataPack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/oplus/cardwidget/domain/command/data/CardUpdateCommand;", "Lcom/oplus/cardwidget/domain/command/data/BaseCardCommand;", "widgetCode", "", "data", "Lcom/oplus/cardwidget/domain/pack/BaseDataPack;", "(Ljava/lang/String;Lcom/oplus/cardwidget/domain/pack/BaseDataPack;)V", "getData", "()Lcom/oplus/cardwidget/domain/pack/BaseDataPack;", "getWidgetCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class CardUpdateCommand extends BaseCardCommand {
    private final BaseDataPack data;
    private final String widgetCode;

    public CardUpdateCommand(String str, BaseDataPack baseDataPack) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(baseDataPack, "data");
        this.widgetCode = str;
        this.data = baseDataPack;
        setGenTime(System.currentTimeMillis());
    }

    public static /* synthetic */ CardUpdateCommand copy$default(CardUpdateCommand cardUpdateCommand, String str, BaseDataPack baseDataPack, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cardUpdateCommand.widgetCode;
        }
        if ((i & 2) != 0) {
            baseDataPack = cardUpdateCommand.data;
        }
        return cardUpdateCommand.copy(str, baseDataPack);
    }

    public final String component1() {
        return this.widgetCode;
    }

    public final BaseDataPack component2() {
        return this.data;
    }

    public final CardUpdateCommand copy(String str, BaseDataPack baseDataPack) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(baseDataPack, "data");
        return new CardUpdateCommand(str, baseDataPack);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardUpdateCommand)) {
            return false;
        }
        CardUpdateCommand cardUpdateCommand = (CardUpdateCommand) obj;
        if (Intrinsics.areEqual(this.widgetCode, cardUpdateCommand.widgetCode) && Intrinsics.areEqual(this.data, cardUpdateCommand.data)) {
            return true;
        }
        return false;
    }

    public final BaseDataPack getData() {
        return this.data;
    }

    public final String getWidgetCode() {
        return this.widgetCode;
    }

    public int hashCode() {
        return this.data.hashCode() + (this.widgetCode.hashCode() * 31);
    }

    public String toString() {
        return "CardUpdateCommand(widgetCode=" + this.widgetCode + ", data=" + this.data + ')';
    }
}
