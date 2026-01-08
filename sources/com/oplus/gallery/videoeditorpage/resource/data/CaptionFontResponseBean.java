package com.oplus.gallery.videoeditorpage.resource.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionFontResponseBean.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010'\u001a\u00020(R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001e\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\b¨\u0006)"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/CaptionFontResponseBean;", "", "()V", "applicationScenarios", "", "getApplicationScenarios", "()Ljava/lang/String;", "setApplicationScenarios", "(Ljava/lang/String;)V", "fontEntryId", "getFontEntryId", "setFontEntryId", "fontEntryUrl", "getFontEntryUrl", "setFontEntryUrl", "fontId", "getFontId", "setFontId", "fontZipMd5", "getFontZipMd5", "setFontZipMd5", "fontZipUrl", "getFontZipUrl", "setFontZipUrl", "iconChineseMaterial", "getIconChineseMaterial", "setIconChineseMaterial", "iconEnglishMaterial", "getIconEnglishMaterial", "setIconEnglishMaterial", "orderNumber", "", "getOrderNumber", "()I", "setOrderNumber", "(I)V", "version", "getVersion", "setVersion", "toFontItem", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CaptionFontResponseBean {
    @SerializedName("orderNumber")
    private int orderNumber;
    @SerializedName("fontId")
    private String fontId = "";
    @SerializedName("fontEntryId")
    private String fontEntryId = "";
    @SerializedName("fontEntryUrl")
    private String fontEntryUrl = "";
    @SerializedName("fontZipUrl")
    private String fontZipUrl = "";
    @SerializedName("fontZipMd5")
    private String fontZipMd5 = "";
    @SerializedName("iconChineseMaterial")
    private String iconChineseMaterial = "";
    @SerializedName("iconEnglishMaterial")
    private String iconEnglishMaterial = "";
    @SerializedName("applicationScenarios")
    private String applicationScenarios = "";
    @SerializedName("version")
    private String version = "";

    public final String getApplicationScenarios() {
        return this.applicationScenarios;
    }

    public final String getFontEntryId() {
        return this.fontEntryId;
    }

    public final String getFontEntryUrl() {
        return this.fontEntryUrl;
    }

    public final String getFontId() {
        return this.fontId;
    }

    public final String getFontZipMd5() {
        return this.fontZipMd5;
    }

    public final String getFontZipUrl() {
        return this.fontZipUrl;
    }

    public final String getIconChineseMaterial() {
        return this.iconChineseMaterial;
    }

    public final String getIconEnglishMaterial() {
        return this.iconEnglishMaterial;
    }

    public final int getOrderNumber() {
        return this.orderNumber;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setApplicationScenarios(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.applicationScenarios = str;
    }

    public final void setFontEntryId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontEntryId = str;
    }

    public final void setFontEntryUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontEntryUrl = str;
    }

    public final void setFontId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontId = str;
    }

    public final void setFontZipMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontZipMd5 = str;
    }

    public final void setFontZipUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontZipUrl = str;
    }

    public final void setIconChineseMaterial(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconChineseMaterial = str;
    }

    public final void setIconEnglishMaterial(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconEnglishMaterial = str;
    }

    public final void setOrderNumber(int i) {
        this.orderNumber = i;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public final CaptionFontItem toFontItem() {
        CaptionFontItem captionFontItem = new CaptionFontItem();
        captionFontItem.setResourceId(this.fontId);
        captionFontItem.setResourceUrl(this.fontZipUrl);
        captionFontItem.setFontNameId(this.fontEntryId);
        captionFontItem.setFontNameResourceUrl(this.fontEntryUrl);
        captionFontItem.setZhIconUrl(this.iconChineseMaterial);
        captionFontItem.setEnIconUrl(this.iconEnglishMaterial);
        captionFontItem.setVersion(this.version);
        captionFontItem.setResourceMd5(this.fontZipMd5);
        captionFontItem.setOrderNum(this.orderNumber);
        return captionFontItem;
    }
}
