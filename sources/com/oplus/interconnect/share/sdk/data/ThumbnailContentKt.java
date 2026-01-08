package com.oplus.interconnect.share.sdk.data;

import com.oplus.interconnect.share.InternalSharedThumbnailParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbnailContent.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toInternalThumbnailParams", "Lcom/oplus/interconnect/share/InternalSharedThumbnailParams;", "Lcom/oplus/interconnect/share/sdk/data/ThumbnailContent;", "share-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThumbnailContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailContent.kt\ncom/oplus/interconnect/share/sdk/data/ThumbnailContentKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,32:1\n1549#2:33\n1620#2,3:34\n*S KotlinDebug\n*F\n+ 1 ThumbnailContent.kt\ncom/oplus/interconnect/share/sdk/data/ThumbnailContentKt\n*L\n28#1:33\n28#1:34,3\n*E\n"})
/* loaded from: classes11.dex */
public final class ThumbnailContentKt {
    public static final InternalSharedThumbnailParams toInternalThumbnailParams(ThumbnailContent thumbnailContent) {
        InternalSharedThumbnailParams.Builder newBuilder = InternalSharedThumbnailParams.newBuilder();
        List<Thumbnail> thumbnailList = thumbnailContent.getThumbnailList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(thumbnailList, 10));
        for (Thumbnail thumbnail : thumbnailList) {
            arrayList.add(ThumbnailKt.toInternalThumbnailParams(thumbnail));
        }
        newBuilder.addAllThumbnailList(arrayList);
        return (InternalSharedThumbnailParams) newBuilder.build();
    }
}
