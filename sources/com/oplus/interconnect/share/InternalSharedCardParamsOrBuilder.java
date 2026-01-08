package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* loaded from: classes11.dex */
public interface InternalSharedCardParamsOrBuilder extends MessageLiteOrBuilder {
    boolean containsExtras(String str);

    InternalSharedButtonParams getButtonParams();

    InternalSharedCardContentParams getCardContentParams();

    String getDescription();

    ByteString getDescriptionBytes();

    @Deprecated
    Map<String, String> getExtras();

    int getExtrasCount();

    Map<String, String> getExtrasMap();

    String getExtrasOrDefault(String str, String str2);

    String getExtrasOrThrow(String str);

    InternalSharedThumbnailParams getThumbnailContentParams();

    String getTitle();

    String getTitleAlignment();

    ByteString getTitleAlignmentBytes();

    ByteString getTitleBytes();

    String getType();

    ByteString getTypeBytes();

    boolean hasButtonParams();

    boolean hasCardContentParams();

    boolean hasThumbnailContentParams();
}
