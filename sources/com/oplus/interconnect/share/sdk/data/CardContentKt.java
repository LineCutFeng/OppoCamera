package com.oplus.interconnect.share.sdk.data;

import com.oplus.interconnect.share.InternalSharedCardContentParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CardContent.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toInternalCardContentParams", "Lcom/oplus/interconnect/share/InternalSharedCardContentParams;", "Lcom/oplus/interconnect/share/sdk/data/CardContent;", "share-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardContent.kt\ncom/oplus/interconnect/share/sdk/data/CardContentKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,31:1\n1549#2:32\n1620#2,3:33\n*S KotlinDebug\n*F\n+ 1 CardContent.kt\ncom/oplus/interconnect/share/sdk/data/CardContentKt\n*L\n28#1:32\n28#1:33,3\n*E\n"})
/* loaded from: classes11.dex */
public final class CardContentKt {
    public static final InternalSharedCardContentParams toInternalCardContentParams(CardContent cardContent) {
        InternalSharedCardContentParams.Builder newBuilder = InternalSharedCardContentParams.newBuilder();
        List<TextLine> textLines = cardContent.getTextLines();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textLines, 10));
        for (TextLine textLine : textLines) {
            arrayList.add(TextLineKt.toInternalTextLineParams(textLine));
        }
        newBuilder.addAllTextLine(arrayList);
        return (InternalSharedCardContentParams) newBuilder.build();
    }
}
