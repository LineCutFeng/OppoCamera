package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StyleViewData.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0014\u001a\u00020\u0015R\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/StyleViewData;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/DownloadItem;", "styleUrl", "", "styleId", "zhIconUrl", "enIconUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "captionType", "", "getCaptionType", "()I", "setCaptionType", "(I)V", "fontViewData", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;", "getFontViewData", "()Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;", "setFontViewData", "(Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;)V", "toStyleItem", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionStyleItem;", "Companion", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StyleViewData extends DownloadItem {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "StyleViewData";
    private int captionType;
    private FontViewData fontViewData;

    /* compiled from: StyleViewData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/StyleViewData$Companion;", "", "()V", "TAG", "", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StyleViewData(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
        Intrinsics.checkNotNullParameter(str, "styleUrl");
        Intrinsics.checkNotNullParameter(str2, "styleId");
        Intrinsics.checkNotNullParameter(str3, "zhIconUrl");
        Intrinsics.checkNotNullParameter(str4, "enIconUrl");
    }

    public final int getCaptionType() {
        return this.captionType;
    }

    public final FontViewData getFontViewData() {
        return this.fontViewData;
    }

    public final void setCaptionType(int i) {
        this.captionType = i;
    }

    public final void setFontViewData(FontViewData fontViewData) {
        this.fontViewData = fontViewData;
    }

    public final CaptionStyleItem toStyleItem() {
        String str;
        CaptionFontItem captionFontItem;
        CaptionStyleItem captionStyleItem = new CaptionStyleItem();
        captionStyleItem.setResourceId(getResourceId());
        captionStyleItem.setResourceUrl(getResourceUrl());
        captionStyleItem.setZhIconUrl(getZhIconUrl());
        captionStyleItem.setEnIconUrl(getEnIconUrl());
        captionStyleItem.setDownloadState(getDownloadState());
        captionStyleItem.setLocalPath(getLocalPath());
        captionStyleItem.setBuiltin(getBuiltin());
        captionStyleItem.setOrderNum(getOrderNum());
        captionStyleItem.setResourceMd5(getResourceMd5());
        captionStyleItem.setVersion(getVersion());
        FontViewData fontViewData = this.fontViewData;
        if (fontViewData == null || (str = fontViewData.getResourceId()) == null) {
            str = "";
        }
        captionStyleItem.setFontId(str);
        FontViewData fontViewData2 = this.fontViewData;
        if (fontViewData2 != null) {
            captionFontItem = fontViewData2.toFontItem();
        } else {
            captionFontItem = null;
        }
        captionStyleItem.setFontItem(captionFontItem);
        return captionStyleItem;
    }
}
