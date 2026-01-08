package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontViewData.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0006\u0010\u0016\u001a\u00020\u0017R\u001a\u0010\n\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/DownloadItem;", MasterWatermarkJsonReader.ElementPaintChild.FONT_URL, "", "fontId", "zhIconUrl", "enIconUrl", "fontNameId", "fontNameResourceUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "fontDisplayName", "getFontDisplayName", "()Ljava/lang/String;", "setFontDisplayName", "(Ljava/lang/String;)V", "getFontNameId", "setFontNameId", "fontNameResourceLocalPath", "getFontNameResourceLocalPath", "setFontNameResourceLocalPath", "getFontNameResourceUrl", "setFontNameResourceUrl", "toFontItem", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FontViewData extends DownloadItem {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "FontViewData";
    private String fontDisplayName;
    private String fontNameId;
    private String fontNameResourceLocalPath;
    private String fontNameResourceUrl;

    /* compiled from: FontViewData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData$Companion;", "", "()V", "TAG", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ FontViewData(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6);
    }

    public final String getFontDisplayName() {
        return this.fontDisplayName;
    }

    public final String getFontNameId() {
        return this.fontNameId;
    }

    public final String getFontNameResourceLocalPath() {
        return this.fontNameResourceLocalPath;
    }

    public final String getFontNameResourceUrl() {
        return this.fontNameResourceUrl;
    }

    public final void setFontDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontDisplayName = str;
    }

    public final void setFontNameId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontNameId = str;
    }

    public final void setFontNameResourceLocalPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontNameResourceLocalPath = str;
    }

    public final void setFontNameResourceUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fontNameResourceUrl = str;
    }

    public final CaptionFontItem toFontItem() {
        CaptionFontItem captionFontItem = new CaptionFontItem();
        captionFontItem.setResourceId(getResourceId());
        captionFontItem.setFontNameId(this.fontNameId);
        captionFontItem.setFontNameResourceUrl(this.fontNameResourceUrl);
        captionFontItem.setFontNameResourceLocalPath(this.fontNameResourceLocalPath);
        captionFontItem.setResourceUrl(getResourceUrl());
        captionFontItem.setZhIconUrl(getZhIconUrl());
        captionFontItem.setEnIconUrl(getEnIconUrl());
        captionFontItem.setBuiltin(getBuiltin());
        captionFontItem.setDownloadState(getDownloadState());
        captionFontItem.setLocalPath(getLocalPath());
        captionFontItem.setOrderNum(getOrderNum());
        captionFontItem.setResourceMd5(getResourceMd5());
        captionFontItem.setVersion(getVersion());
        return captionFontItem;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FontViewData(String str, String str2, String str3, String str4, String str5, String str6) {
        super(str, str2, str3, str4);
        Intrinsics.checkNotNullParameter(str, MasterWatermarkJsonReader.ElementPaintChild.FONT_URL);
        Intrinsics.checkNotNullParameter(str2, "fontId");
        Intrinsics.checkNotNullParameter(str3, "zhIconUrl");
        Intrinsics.checkNotNullParameter(str4, "enIconUrl");
        Intrinsics.checkNotNullParameter(str5, "fontNameId");
        Intrinsics.checkNotNullParameter(str6, "fontNameResourceUrl");
        this.fontNameId = str5;
        this.fontNameResourceUrl = str6;
        this.fontDisplayName = "";
        this.fontNameResourceLocalPath = "";
    }
}
