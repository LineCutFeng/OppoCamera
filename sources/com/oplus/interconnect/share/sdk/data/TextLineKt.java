package com.oplus.interconnect.share.sdk.data;

import com.oplus.interconnect.share.InternalSharedTextLineParams;
import com.oplus.interconnect.share.InternalThumbnailParams;
import kotlin.Metadata;

/* compiled from: TextLine.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toInternalTextLineParams", "Lcom/oplus/interconnect/share/InternalSharedTextLineParams;", "Lcom/oplus/interconnect/share/sdk/data/TextLine;", "share-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TextLineKt {
    public static final InternalSharedTextLineParams toInternalTextLineParams(TextLine textLine) {
        InternalThumbnailParams internalThumbnailParams;
        InternalSharedTextLineParams.Builder newBuilder = InternalSharedTextLineParams.newBuilder();
        newBuilder.setLineType(textLine.getLineType().getValue());
        String content = textLine.getContent();
        if (content == null) {
            content = "";
        }
        newBuilder.setContent(content);
        Thumbnail icon = textLine.getIcon();
        if (icon == null || (internalThumbnailParams = ThumbnailKt.toInternalThumbnailParams(icon)) == null) {
            internalThumbnailParams = InternalThumbnailParams.getDefaultInstance();
        }
        newBuilder.setIcon(internalThumbnailParams);
        newBuilder.setAlignment(textLine.getAlignment().getValue());
        return newBuilder.build();
    }
}
