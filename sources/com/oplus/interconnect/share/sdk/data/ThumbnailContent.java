package com.oplus.interconnect.share.sdk.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ThumbnailContent.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/ThumbnailContent;", "", "thumbnailList", "", "Lcom/oplus/interconnect/share/sdk/data/Thumbnail;", "(Ljava/util/List;)V", "getThumbnailList", "()Ljava/util/List;", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ThumbnailContent {
    private final List<Thumbnail> thumbnailList;

    public ThumbnailContent() {
        this(null, 1, null);
    }

    public final List<Thumbnail> getThumbnailList() {
        return this.thumbnailList;
    }

    public ThumbnailContent(List<Thumbnail> list) {
        this.thumbnailList = list;
    }

    public /* synthetic */ ThumbnailContent(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
