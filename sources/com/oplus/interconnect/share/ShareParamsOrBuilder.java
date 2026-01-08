package com.oplus.interconnect.share;

import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface ShareParamsOrBuilder extends MessageLiteOrBuilder {
    InternalSharedCardParams getCard();

    InternalShareAgentClient getClient();

    InternalSharedData getData();

    boolean getIsReShare();

    boolean hasCard();

    boolean hasClient();

    boolean hasData();
}
