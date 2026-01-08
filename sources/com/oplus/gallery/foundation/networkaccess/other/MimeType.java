package com.oplus.gallery.foundation.networkaccess.other;

import com.oplus.aiunit.aikit.base.http.HttpConstant.HttpConstant;
import okhttp3.MediaType;

/* loaded from: classes9.dex */
public enum MimeType {
    JSON(MediaType.parse(HttpConstant.JSON_MEDIA_TYPE)),
    TEXT(MediaType.parse("application/text; charset=utf-8")),
    FILE(MediaType.parse("application/octet-stream; charset=utf-8")),
    IMAGE(MediaType.parse("image/*; charset=utf-8"));
    
    private final MediaType mediaType;

    MimeType(MediaType mediaType) {
        this.mediaType = mediaType;
    }

    public MediaType getMediaType() {
        return this.mediaType;
    }
}
