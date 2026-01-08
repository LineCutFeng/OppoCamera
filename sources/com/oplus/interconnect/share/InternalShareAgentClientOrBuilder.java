package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;

/* loaded from: classes11.dex */
public interface InternalShareAgentClientOrBuilder extends MessageLiteOrBuilder {
    String getAgentId();

    ByteString getAgentIdBytes();

    String getAppName();

    ByteString getAppNameBytes();

    int getPid();

    String getPkg();

    ByteString getPkgBytes();
}
