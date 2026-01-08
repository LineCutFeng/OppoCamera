package com.oplus.tool.trackinglib;

import kotlin.Metadata;

/* compiled from: OpTracker.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/tool/trackinglib/MediaType;", "", "mediaType", "", "(Ljava/lang/String;II)V", "getMediaType", "()I", "MEDIA_TYPE_NONE", "MEDIA_TYPE_IMAGE", "MEDIA_TYPE_AUDIO", "MEDIA_TYPE_VIDEO", "trackinglib_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public enum MediaType {
    MEDIA_TYPE_NONE(0),
    MEDIA_TYPE_IMAGE(1),
    MEDIA_TYPE_AUDIO(2),
    MEDIA_TYPE_VIDEO(3);
    
    private final int mediaType;

    MediaType(int i) {
        this.mediaType = i;
    }

    public final int getMediaType() {
        return this.mediaType;
    }
}
