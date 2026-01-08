package com.oplus.interconnect.share.sdk.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Thumbnail.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/Thumbnail;", "", "byteArray", "", "uri", "", "template", "Lcom/oplus/interconnect/share/sdk/data/ThumbnailTemplate;", "([BLjava/lang/String;Lcom/oplus/interconnect/share/sdk/data/ThumbnailTemplate;)V", "getByteArray", "()[B", "getTemplate", "()Lcom/oplus/interconnect/share/sdk/data/ThumbnailTemplate;", "getUri", "()Ljava/lang/String;", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class Thumbnail {
    private final byte[] byteArray;
    private final ThumbnailTemplate template;
    private final String uri;

    public Thumbnail() {
        this(null, null, null, 7, null);
    }

    public final byte[] getByteArray() {
        return this.byteArray;
    }

    public final ThumbnailTemplate getTemplate() {
        return this.template;
    }

    public final String getUri() {
        return this.uri;
    }

    public Thumbnail(byte[] bArr, String str, ThumbnailTemplate thumbnailTemplate) {
        this.byteArray = bArr;
        this.uri = str;
        this.template = thumbnailTemplate;
    }

    public /* synthetic */ Thumbnail(byte[] bArr, String str, ThumbnailTemplate thumbnailTemplate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new byte[0] : bArr, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? ThumbnailTemplate.THUMBNAIL_FULL_IMG : thumbnailTemplate);
    }
}
