package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StyleViewData.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toStyle", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/StyleViewData;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionStyleItem;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StyleViewDataKt {
    public static final StyleViewData toStyle(CaptionStyleItem captionStyleItem) {
        FontViewData fontViewData;
        Intrinsics.checkNotNullParameter(captionStyleItem, "<this>");
        StyleViewData styleViewData = new StyleViewData(captionStyleItem.getResourceUrl(), captionStyleItem.getResourceId(), captionStyleItem.getZhIconUrl(), captionStyleItem.getEnIconUrl());
        styleViewData.setDownloadState(captionStyleItem.getDownloadState());
        styleViewData.setLocalPath(captionStyleItem.getLocalPath());
        styleViewData.setOrderNum(captionStyleItem.getOrderNum());
        styleViewData.setResourceMd5(captionStyleItem.getResourceMd5());
        styleViewData.setVersion(captionStyleItem.getVersion());
        styleViewData.setBuiltin(captionStyleItem.getBuiltin());
        CaptionFontItem fontItem = captionStyleItem.getFontItem();
        if (fontItem != null) {
            fontViewData = FontViewDataKt.toFont(fontItem);
        } else {
            fontViewData = null;
        }
        styleViewData.setFontViewData(fontViewData);
        return styleViewData;
    }
}
