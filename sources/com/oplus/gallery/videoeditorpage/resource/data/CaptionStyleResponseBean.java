package com.oplus.gallery.videoeditorpage.resource.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionStyleResponseBean.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010%\u001a\u00020&R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\u001e\u0010\u0010\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\bR\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001e\u0010\u001c\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\u001e\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR\u001e\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\b¨\u0006'"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/resource/data/CaptionStyleResponseBean;", "", "()V", "applicationScenarios", "", "getApplicationScenarios", "()Ljava/lang/String;", "setApplicationScenarios", "(Ljava/lang/String;)V", "fontConfig", "Lcom/oplus/gallery/videoeditorpage/resource/data/CaptionFontResponseBean;", "getFontConfig", "()Lcom/oplus/gallery/videoeditorpage/resource/data/CaptionFontResponseBean;", "iconChineseMaterial", "getIconChineseMaterial", "setIconChineseMaterial", "iconEnglishMaterial", "getIconEnglishMaterial", "setIconEnglishMaterial", "orderNumber", "", "getOrderNumber", "()I", "setOrderNumber", "(I)V", "styleId", "getStyleId", "setStyleId", "styleZipMd5", "getStyleZipMd5", "setStyleZipMd5", "styleZipUrl", "getStyleZipUrl", "setStyleZipUrl", "version", "getVersion", "setVersion", "toStyleItem", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionStyleItem;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CaptionStyleResponseBean {
    @SerializedName("fontConfig")
    private final CaptionFontResponseBean fontConfig;
    @SerializedName("orderNumber")
    private int orderNumber;
    @SerializedName("styleId")
    private String styleId = "";
    @SerializedName("styleZipUrl")
    private String styleZipUrl = "";
    @SerializedName("styleZipMd5")
    private String styleZipMd5 = "";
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

    public final CaptionFontResponseBean getFontConfig() {
        return this.fontConfig;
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

    public final String getStyleId() {
        return this.styleId;
    }

    public final String getStyleZipMd5() {
        return this.styleZipMd5;
    }

    public final String getStyleZipUrl() {
        return this.styleZipUrl;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setApplicationScenarios(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.applicationScenarios = str;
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

    public final void setStyleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.styleId = str;
    }

    public final void setStyleZipMd5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.styleZipMd5 = str;
    }

    public final void setStyleZipUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.styleZipUrl = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public final CaptionStyleItem toStyleItem() {
        CaptionFontItem captionFontItem;
        String str;
        CaptionStyleItem captionStyleItem = new CaptionStyleItem();
        captionStyleItem.setResourceId(this.styleId);
        captionStyleItem.setResourceUrl(this.styleZipUrl);
        captionStyleItem.setZhIconUrl(this.iconChineseMaterial);
        captionStyleItem.setEnIconUrl(this.iconEnglishMaterial);
        captionStyleItem.setVersion(this.version);
        captionStyleItem.setResourceMd5(this.styleZipMd5);
        captionStyleItem.setOrderNum(this.orderNumber);
        CaptionFontResponseBean captionFontResponseBean = this.fontConfig;
        if (captionFontResponseBean != null) {
            captionFontItem = captionFontResponseBean.toFontItem();
        } else {
            captionFontItem = null;
        }
        captionStyleItem.setFontItem(captionFontItem);
        CaptionFontResponseBean captionFontResponseBean2 = this.fontConfig;
        if (captionFontResponseBean2 == null || (str = captionFontResponseBean2.getFontId()) == null) {
            str = "";
        }
        captionStyleItem.setFontId(str);
        return captionStyleItem;
    }
}
