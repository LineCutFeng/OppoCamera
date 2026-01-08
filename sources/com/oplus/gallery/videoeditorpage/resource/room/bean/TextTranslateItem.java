package com.oplus.gallery.videoeditorpage.resource.room.bean;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextTranslateItem.kt */
@Entity(primaryKeys = {"text_id", "language_code"}, tableName = "text_translate")
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/room/bean/TextTranslateItem;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/Item;", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "languageCode", "getLanguageCode", "setLanguageCode", "languageText", "getLanguageText", "setLanguageText", "getItemDownloadState", "", "getItemUniqueId", "getItemVersion", "toString", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TextTranslateItem extends Item {
    @ColumnInfo(name = "text_id")
    private String id = "";
    @ColumnInfo(name = "language_code")
    private String languageCode = "";
    @ColumnInfo(name = "language_text")
    private String languageText = "";

    public final String getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public int getItemDownloadState() {
        return Integer.MAX_VALUE;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemUniqueId() {
        return this.id;
    }

    @Override // com.oplus.gallery.videoeditorpage.resource.room.bean.Item
    public String getItemVersion() {
        return "";
    }

    public final String getLanguageCode() {
        return this.languageCode;
    }

    public final String getLanguageText() {
        return this.languageText;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setLanguageCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.languageCode = str;
    }

    public final void setLanguageText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.languageText = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CaptionFontNameItem{text_id='");
        sb.append(this.id);
        sb.append("', languageCode='");
        sb.append(this.languageCode);
        sb.append("', languageText='");
        return vdo.a(sb, this.languageText, "'}");
    }
}
