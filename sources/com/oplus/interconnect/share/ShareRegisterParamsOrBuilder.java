package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface ShareRegisterParamsOrBuilder extends MessageLiteOrBuilder {
    InternalShareAgentClient getClient();

    String getEvent();

    ByteString getEventBytes();

    boolean hasClient();
}
