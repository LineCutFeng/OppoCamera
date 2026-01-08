package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextLine.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/TextLine;", "", "lineType", "Lcom/oplus/interconnect/share/sdk/data/LineType;", "content", "", "icon", "Lcom/oplus/interconnect/share/sdk/data/Thumbnail;", "alignment", "Lcom/oplus/interconnect/share/sdk/data/Alignment;", "(Lcom/oplus/interconnect/share/sdk/data/LineType;Ljava/lang/String;Lcom/oplus/interconnect/share/sdk/data/Thumbnail;Lcom/oplus/interconnect/share/sdk/data/Alignment;)V", "getAlignment", "()Lcom/oplus/interconnect/share/sdk/data/Alignment;", "getContent", "()Ljava/lang/String;", "getIcon", "()Lcom/oplus/interconnect/share/sdk/data/Thumbnail;", "getLineType", "()Lcom/oplus/interconnect/share/sdk/data/LineType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TextLine {
    private final Alignment alignment;
    private final String content;
    private final Thumbnail icon;
    private final LineType lineType;

    public TextLine(LineType lineType, String str, Thumbnail thumbnail, Alignment alignment) {
        this.lineType = lineType;
        this.content = str;
        this.icon = thumbnail;
        this.alignment = alignment;
    }

    public static /* synthetic */ TextLine copy$default(TextLine textLine, LineType lineType, String str, Thumbnail thumbnail, Alignment alignment, int i, Object obj) {
        if ((i & 1) != 0) {
            lineType = textLine.lineType;
        }
        if ((i & 2) != 0) {
            str = textLine.content;
        }
        if ((i & 4) != 0) {
            thumbnail = textLine.icon;
        }
        if ((i & 8) != 0) {
            alignment = textLine.alignment;
        }
        return textLine.copy(lineType, str, thumbnail, alignment);
    }

    public final LineType component1() {
        return this.lineType;
    }

    public final String component2() {
        return this.content;
    }

    public final Thumbnail component3() {
        return this.icon;
    }

    public final Alignment component4() {
        return this.alignment;
    }

    public final TextLine copy(LineType lineType, String str, Thumbnail thumbnail, Alignment alignment) {
        return new TextLine(lineType, str, thumbnail, alignment);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextLine)) {
            return false;
        }
        TextLine textLine = (TextLine) obj;
        if (this.lineType == textLine.lineType && Intrinsics.areEqual(this.content, textLine.content) && Intrinsics.areEqual(this.icon, textLine.icon) && this.alignment == textLine.alignment) {
            return true;
        }
        return false;
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final String getContent() {
        return this.content;
    }

    public final Thumbnail getIcon() {
        return this.icon;
    }

    public final LineType getLineType() {
        return this.lineType;
    }

    public int hashCode() {
        int i;
        int hashCode = this.lineType.hashCode() * 31;
        String str = this.content;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        Thumbnail thumbnail = this.icon;
        if (thumbnail != null) {
            i2 = thumbnail.hashCode();
        }
        return this.alignment.hashCode() + ((i3 + i2) * 31);
    }

    public String toString() {
        return "TextLine(lineType=" + this.lineType + ", content=" + this.content + ", icon=" + this.icon + ", alignment=" + this.alignment + ')';
    }

    public /* synthetic */ TextLine(LineType lineType, String str, Thumbnail thumbnail, Alignment alignment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lineType, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? new Thumbnail(null, null, null, 7, null) : thumbnail, alignment);
    }
}
