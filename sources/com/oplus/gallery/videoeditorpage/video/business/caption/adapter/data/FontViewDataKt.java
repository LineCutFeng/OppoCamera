package com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data;

import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FontViewData.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toFont", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/data/FontViewData;", "Lcom/oplus/gallery/videoeditorpage/resource/room/bean/CaptionFontItem;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class FontViewDataKt {
    public static final FontViewData toFont(CaptionFontItem captionFontItem) {
        Intrinsics.checkNotNullParameter(captionFontItem, "<this>");
        FontViewData fontViewData = new FontViewData(captionFontItem.getResourceUrl(), captionFontItem.getResourceId(), captionFontItem.getZhIconUrl(), captionFontItem.getEnIconUrl(), captionFontItem.getFontNameId(), captionFontItem.getFontNameResourceUrl());
        fontViewData.setDownloadState(captionFontItem.getDownloadState());
        fontViewData.setLocalPath(captionFontItem.getLocalPath());
        fontViewData.setFontNameResourceLocalPath(captionFontItem.getFontNameResourceLocalPath());
        fontViewData.setOrderNum(captionFontItem.getOrderNum());
        fontViewData.setResourceMd5(captionFontItem.getResourceMd5());
        fontViewData.setBuiltin(captionFontItem.getBuiltin());
        fontViewData.setVersion(captionFontItem.getVersion());
        return fontViewData;
    }
}
