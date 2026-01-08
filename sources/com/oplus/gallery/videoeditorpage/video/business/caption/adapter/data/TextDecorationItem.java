package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextDecorationItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecorationItem;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/BaseItem;", TtmlNode.ATTR_TTS_TEXT_DECORATION, "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecoration;", "backgroundResId", "", "isBoldEnabled", "", "(Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecoration;IZ)V", "getBackgroundResId", "()I", "()Z", "setBoldEnabled", "(Z)V", "getTextDecoration", "()Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/TextDecoration;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TextDecorationItem extends BaseItem {
    private final int backgroundResId;
    private boolean isBoldEnabled;
    private final TextDecoration textDecoration;

    public /* synthetic */ TextDecorationItem(TextDecoration textDecoration, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textDecoration, i, (i2 & 4) != 0 ? true : z);
    }

    public static /* synthetic */ TextDecorationItem copy$default(TextDecorationItem textDecorationItem, TextDecoration textDecoration, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textDecoration = textDecorationItem.textDecoration;
        }
        if ((i2 & 2) != 0) {
            i = textDecorationItem.backgroundResId;
        }
        if ((i2 & 4) != 0) {
            z = textDecorationItem.isBoldEnabled;
        }
        return textDecorationItem.copy(textDecoration, i, z);
    }

    public final TextDecoration component1() {
        return this.textDecoration;
    }

    public final int component2() {
        return this.backgroundResId;
    }

    public final boolean component3() {
        return this.isBoldEnabled;
    }

    public final TextDecorationItem copy(TextDecoration textDecoration, int i, boolean z) {
        Intrinsics.checkNotNullParameter(textDecoration, TtmlNode.ATTR_TTS_TEXT_DECORATION);
        return new TextDecorationItem(textDecoration, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextDecorationItem)) {
            return false;
        }
        TextDecorationItem textDecorationItem = (TextDecorationItem) obj;
        if (this.textDecoration == textDecorationItem.textDecoration && this.backgroundResId == textDecorationItem.backgroundResId && this.isBoldEnabled == textDecorationItem.isBoldEnabled) {
            return true;
        }
        return false;
    }

    public final int getBackgroundResId() {
        return this.backgroundResId;
    }

    public final TextDecoration getTextDecoration() {
        return this.textDecoration;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isBoldEnabled) + l65.a(this.backgroundResId, this.textDecoration.hashCode() * 31, 31);
    }

    public final boolean isBoldEnabled() {
        return this.isBoldEnabled;
    }

    public final void setBoldEnabled(boolean z) {
        this.isBoldEnabled = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TextDecorationItem(textDecoration=");
        sb.append(this.textDecoration);
        sb.append(", backgroundResId=");
        sb.append(this.backgroundResId);
        sb.append(", isBoldEnabled=");
        return lg2.c(sb, this.isBoldEnabled, ')');
    }

    public TextDecorationItem(TextDecoration textDecoration, int i, boolean z) {
        Intrinsics.checkNotNullParameter(textDecoration, TtmlNode.ATTR_TTS_TEXT_DECORATION);
        this.textDecoration = textDecoration;
        this.backgroundResId = i;
        this.isBoldEnabled = z;
    }
}
