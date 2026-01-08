package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* loaded from: classes11.dex */
public interface InternalSharedDataOrBuilder extends MessageLiteOrBuilder {
    String getName();

    ByteString getNameBytes();

    String getPackageNames(int i);

    ByteString getPackageNamesBytes(int i);

    int getPackageNamesCount();

    List<String> getPackageNamesList();

    InternalSharedRecord getRecords(int i);

    int getRecordsCount();

    List<InternalSharedRecord> getRecordsList();
}
