package com.oplus.gallery.plugins.portraitblur.file;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: ArcSoftFrontMatteInfo.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR\"\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftFrontMatteInfo;", "", "()V", "grayImg", "Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftImageData;", "getGrayImg", "()Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftImageData;", "setGrayImg", "(Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftImageData;)V", "heightSrc", "", "getHeightSrc", "()Ljava/lang/Integer;", "setHeightSrc", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "startXSrc", "getStartXSrc", "setStartXSrc", "startYSrc", "getStartYSrc", "setStartYSrc", "widthSrc", "getWidthSrc", "setWidthSrc", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ArcSoftFrontMatteInfo {
    @SerializedName("grayImg")
    private ArcSoftImageData grayImg;
    @SerializedName("startXSrc")
    private Integer startXSrc = 0;
    @SerializedName("startYSrc")
    private Integer startYSrc = 0;
    @SerializedName("widthSrc")
    private Integer widthSrc = 0;
    @SerializedName("heightSrc")
    private Integer heightSrc = 0;

    public final ArcSoftImageData getGrayImg() {
        return this.grayImg;
    }

    public final Integer getHeightSrc() {
        return this.heightSrc;
    }

    public final Integer getStartXSrc() {
        return this.startXSrc;
    }

    public final Integer getStartYSrc() {
        return this.startYSrc;
    }

    public final Integer getWidthSrc() {
        return this.widthSrc;
    }

    public final void setGrayImg(ArcSoftImageData arcSoftImageData) {
        this.grayImg = arcSoftImageData;
    }

    public final void setHeightSrc(Integer num) {
        this.heightSrc = num;
    }

    public final void setStartXSrc(Integer num) {
        this.startXSrc = num;
    }

    public final void setStartYSrc(Integer num) {
        this.startYSrc = num;
    }

    public final void setWidthSrc(Integer num) {
        this.widthSrc = num;
    }
}
