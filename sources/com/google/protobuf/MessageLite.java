package com.google.protobuf;

import java.io.InputStream;
import java.io.OutputStream;

@CheckReturnValue
/* loaded from: classes6.dex */
public interface MessageLite extends MessageLiteOrBuilder {

    /* loaded from: classes6.dex */
    public interface Builder extends MessageLiteOrBuilder, Cloneable {
        @Override // com.google.protobuf.Message.Builder
        MessageLite build();

        @Override // com.google.protobuf.Message.Builder
        MessageLite buildPartial();

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder clear();

        @Override // java.lang.Object, com.google.protobuf.Message.Builder
        Builder clone();

        boolean mergeDelimitedFrom(InputStream inputStream);

        boolean mergeDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(ByteString byteString);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(CodedInputStream codedInputStream);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite);

        @CanIgnoreReturnValue
        Builder mergeFrom(MessageLite messageLite);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(InputStream inputStream);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(byte[] bArr);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(byte[] bArr, int i, int i2);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(byte[] bArr, int i, int i2, ExtensionRegistryLite extensionRegistryLite);

        @Override // com.google.protobuf.Message.Builder
        @CanIgnoreReturnValue
        Builder mergeFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite);
    }

    @Override // com.google.protobuf.Message
    Parser<? extends MessageLite> getParserForType();

    int getSerializedSize();

    @Override // com.google.protobuf.Message
    Builder newBuilderForType();

    @Override // com.google.protobuf.Message
    Builder toBuilder();

    byte[] toByteArray();

    ByteString toByteString();

    void writeDelimitedTo(OutputStream outputStream);

    void writeTo(CodedOutputStream codedOutputStream);

    void writeTo(OutputStream outputStream);
}
