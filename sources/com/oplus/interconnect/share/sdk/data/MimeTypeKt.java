package com.oplus.interconnect.share.sdk.data;

import androidx.webkit.internal.AssetHelper;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Metadata;

/* compiled from: MimeType.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toMimeType", "Lcom/oplus/interconnect/share/sdk/data/MimeType;", "", "share-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class MimeTypeKt {
    public static final MimeType toMimeType(String str) {
        switch (str.hashCode()) {
            case -1536232123:
                if (str.equals("parameters/*")) {
                    return MimeType.PARAMETERS;
                }
                break;
            case -1274508201:
                if (str.equals("file/*")) {
                    return MimeType.FILE;
                }
                break;
            case -1102667947:
                if (str.equals("link/*")) {
                    return MimeType.APP_LINK;
                }
                break;
            case -661257167:
                if (str.equals(VideoUtils.AUDIO_UNSPECIFIED)) {
                    return MimeType.AUDIO;
                }
                break;
            case 281987237:
                if (str.equals("exchange_info/*")) {
                    return MimeType.EXCHANGE_INFO;
                }
                break;
            case 452781974:
                if (str.equals(VideoUtils.VIDEO_UNSPECIFIED)) {
                    return MimeType.VIDEO;
                }
                break;
            case 817335912:
                if (str.equals(AssetHelper.DEFAULT_MIME_TYPE)) {
                    return MimeType.TEXT;
                }
                break;
            case 1911932022:
                if (str.equals(VideoUtils.IMAGE_UNSPECIFIED)) {
                    return MimeType.IMAGE;
                }
                break;
        }
        return MimeType.UNKNOWN;
    }
}
