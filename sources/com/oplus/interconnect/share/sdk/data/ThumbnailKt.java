package com.oplus.interconnect.share.sdk.data;

import com.google.protobuf.ByteString;
import com.oplus.interconnect.share.InternalThumbnailParams;
import kotlin.Metadata;

/* compiled from: Thumbnail.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toInternalThumbnailParams", "Lcom/oplus/interconnect/share/InternalThumbnailParams;", "Lcom/oplus/interconnect/share/sdk/data/Thumbnail;", "share-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ThumbnailKt {
    public static final InternalThumbnailParams toInternalThumbnailParams(Thumbnail thumbnail) {
        String str;
        InternalThumbnailParams.Builder newBuilder = InternalThumbnailParams.newBuilder();
        byte[] byteArray = thumbnail.getByteArray();
        if (byteArray == null) {
            byteArray = new byte[0];
        }
        newBuilder.setBytesIcon(ByteString.copyFrom(byteArray));
        String uri = thumbnail.getUri();
        if (uri == null) {
            uri = "";
        }
        newBuilder.setUriIcon(uri);
        ThumbnailTemplate template = thumbnail.getTemplate();
        if (template == null || (str = template.getValue()) == null) {
            str = ThumbnailTemplate.THUMBNAIL_FULL_IMG.getValue();
        }
        newBuilder.setTemplate(str);
        return newBuilder.build();
    }
}
