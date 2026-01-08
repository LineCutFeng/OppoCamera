package com.oplus.interconnect.share;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface InternalSharedThumbnailParamsOrBuilder extends MessageLiteOrBuilder {
    InternalThumbnailParams getThumbnailList(int i);

    int getThumbnailListCount();

    List<InternalThumbnailParams> getThumbnailListList();
}
