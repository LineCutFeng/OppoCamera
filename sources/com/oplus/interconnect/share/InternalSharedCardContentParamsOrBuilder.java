package com.oplus.interconnect.share;

import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface InternalSharedCardContentParamsOrBuilder extends MessageLiteOrBuilder {
    InternalSharedTextLineParams getTextLine(int i);

    int getTextLineCount();

    List<InternalSharedTextLineParams> getTextLineList();
}
