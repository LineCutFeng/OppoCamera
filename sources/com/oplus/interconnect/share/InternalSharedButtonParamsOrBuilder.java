package com.oplus.interconnect.share;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* loaded from: classes11.dex */
public interface InternalSharedButtonParamsOrBuilder extends MessageLiteOrBuilder {
    boolean containsButtonExtras(String str);

    @Deprecated
    Map<String, String> getButtonExtras();

    int getButtonExtrasCount();

    Map<String, String> getButtonExtrasMap();

    String getButtonExtrasOrDefault(String str, String str2);

    String getButtonExtrasOrThrow(String str);
}
