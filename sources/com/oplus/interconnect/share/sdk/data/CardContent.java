package com.oplus.interconnect.share.sdk.data;

import com.oplus.aiunit.vision.irl;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardContent.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/CardContent;", "", "textLines", "", "Lcom/oplus/interconnect/share/sdk/data/TextLine;", "(Ljava/util/List;)V", "getTextLines", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CardContent {
    private final List<TextLine> textLines;

    public CardContent() {
        this(null, 1, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.interconnect.share.sdk.data.CardContent */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardContent copy$default(CardContent cardContent, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = cardContent.textLines;
        }
        return cardContent.copy(list);
    }

    public final List<TextLine> component1() {
        return this.textLines;
    }

    public final CardContent copy(List<TextLine> list) {
        return new CardContent(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CardContent) && Intrinsics.areEqual(this.textLines, ((CardContent) obj).textLines)) {
            return true;
        }
        return false;
    }

    public final List<TextLine> getTextLines() {
        return this.textLines;
    }

    public int hashCode() {
        return this.textLines.hashCode();
    }

    public String toString() {
        return irl.a(new StringBuilder("CardContent(textLines="), this.textLines, ')');
    }

    public CardContent(List<TextLine> list) {
        this.textLines = list;
    }

    public /* synthetic */ CardContent(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
