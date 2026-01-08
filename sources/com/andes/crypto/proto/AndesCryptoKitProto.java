package com.andes.crypto.proto;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class AndesCryptoKitProto {

    /* renamed from: a  reason: collision with root package name */
    public static final Descriptors.Descriptor f478a;
    public static final GeneratedMessageV3.FieldAccessorTable b;

    /* loaded from: classes.dex */
    public static final class CipherMaterial extends GeneratedMessageV3 implements MessageOrBuilder {
        public static final int HMAC_FIELD_NUMBER = 7;
        public static final int IV_FIELD_NUMBER = 2;
        public static final int KMSCIPHERDEK_FIELD_NUMBER = 4;
        public static final int PUBLICKKEYCIPHERDEK_FIELD_NUMBER = 1;
        public static final int SECIPHERDEK_FIELD_NUMBER = 5;
        public static final int SHA256DEK_FIELD_NUMBER = 6;
        public static final int TEECIPHERDEK_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int hmac_;
        private ByteString iV_;
        private ByteString kMSCipherDEK_;
        private byte memoizedIsInitialized;
        private ByteString publickKeyCipherDEK_;
        private ByteString sECipherDEK_;
        private ByteString sha256DEK_;
        private ByteString tEECipherDEK_;
        private static final CipherMaterial DEFAULT_INSTANCE = new CipherMaterial();
        private static final Parser<CipherMaterial> PARSER = new a();

        /* loaded from: classes.dex */
        public class a extends AbstractParser<CipherMaterial> {
            @Override // com.google.protobuf.Parser
            public final Object parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                b newBuilder = CipherMaterial.newBuilder();
                try {
                    newBuilder.f(codedInputStream, extensionRegistryLite);
                    return newBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(newBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(newBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(newBuilder.buildPartial());
                }
            }
        }

        /* loaded from: classes.dex */
        public static final class b extends GeneratedMessageV3.Builder<b> implements MessageOrBuilder {

            /* renamed from: a  reason: collision with root package name */
            public int f479a;
            public ByteString b;
            public ByteString c;
            public ByteString d;
            public ByteString e;
            public ByteString f;
            public ByteString g;
            public int h;

            public b() {
                ByteString byteString = ByteString.EMPTY;
                this.b = byteString;
                this.c = byteString;
                this.d = byteString;
                this.e = byteString;
                this.f = byteString;
                this.g = byteString;
            }

            /* renamed from: a */
            public final CipherMaterial build() {
                CipherMaterial b = buildPartial();
                if (b.isInitialized()) {
                    return b;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) b);
            }

            /* renamed from: b */
            public final CipherMaterial buildPartial() {
                CipherMaterial cipherMaterial = new CipherMaterial(this, 0);
                int i = this.f479a;
                if (i != 0) {
                    if ((i & 1) != 0) {
                        cipherMaterial.publickKeyCipherDEK_ = this.b;
                    }
                    if ((i & 2) != 0) {
                        cipherMaterial.iV_ = this.c;
                    }
                    if ((i & 4) != 0) {
                        cipherMaterial.tEECipherDEK_ = this.d;
                    }
                    if ((i & 8) != 0) {
                        cipherMaterial.kMSCipherDEK_ = this.e;
                    }
                    if ((i & 16) != 0) {
                        cipherMaterial.sECipherDEK_ = this.f;
                    }
                    if ((i & 32) != 0) {
                        cipherMaterial.sha256DEK_ = this.g;
                    }
                    if ((i & 64) != 0) {
                        cipherMaterial.hmac_ = this.h;
                    }
                }
                onBuilt();
                return cipherMaterial;
            }

            public final void d() {
                super.clear();
                this.f479a = 0;
                ByteString byteString = ByteString.EMPTY;
                this.b = byteString;
                this.c = byteString;
                this.d = byteString;
                this.e = byteString;
                this.f = byteString;
                this.g = byteString;
                this.h = 0;
            }

            public final void e(CipherMaterial cipherMaterial) {
                if (cipherMaterial != CipherMaterial.getDefaultInstance()) {
                    ByteString publickKeyCipherDEK = cipherMaterial.getPublickKeyCipherDEK();
                    ByteString byteString = ByteString.EMPTY;
                    if (publickKeyCipherDEK != byteString) {
                        i(cipherMaterial.getPublickKeyCipherDEK());
                    }
                    if (cipherMaterial.getIV() != byteString) {
                        h(cipherMaterial.getIV());
                    }
                    if (cipherMaterial.getTEECipherDEK() != byteString) {
                        j(cipherMaterial.getTEECipherDEK());
                    }
                    if (cipherMaterial.getKMSCipherDEK() != byteString) {
                        ByteString kMSCipherDEK = cipherMaterial.getKMSCipherDEK();
                        kMSCipherDEK.getClass();
                        this.e = kMSCipherDEK;
                        this.f479a |= 8;
                        onChanged();
                    }
                    if (cipherMaterial.getSECipherDEK() != byteString) {
                        ByteString sECipherDEK = cipherMaterial.getSECipherDEK();
                        sECipherDEK.getClass();
                        this.f = sECipherDEK;
                        this.f479a |= 16;
                        onChanged();
                    }
                    if (cipherMaterial.getSha256DEK() != byteString) {
                        ByteString sha256DEK = cipherMaterial.getSha256DEK();
                        sha256DEK.getClass();
                        this.g = sha256DEK;
                        this.f479a |= 32;
                        onChanged();
                    }
                    if (cipherMaterial.getHmac() != 0) {
                        g(cipherMaterial.getHmac());
                    }
                    b bVar = (b) super.mo42mergeUnknownFields(cipherMaterial.getUnknownFields());
                    onChanged();
                }
            }

            public final void f(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int readTag = codedInputStream.readTag();
                            if (readTag != 0) {
                                if (readTag == 10) {
                                    this.b = codedInputStream.readBytes();
                                    this.f479a |= 1;
                                } else if (readTag == 18) {
                                    this.c = codedInputStream.readBytes();
                                    this.f479a |= 2;
                                } else if (readTag == 26) {
                                    this.d = codedInputStream.readBytes();
                                    this.f479a |= 4;
                                } else if (readTag == 34) {
                                    this.e = codedInputStream.readBytes();
                                    this.f479a |= 8;
                                } else if (readTag == 42) {
                                    this.f = codedInputStream.readBytes();
                                    this.f479a |= 16;
                                } else if (readTag == 50) {
                                    this.g = codedInputStream.readBytes();
                                    this.f479a |= 32;
                                } else if (readTag == 56) {
                                    this.h = codedInputStream.readUInt32();
                                    this.f479a |= 64;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, readTag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } finally {
                        onChanged();
                    }
                }
            }

            public final void g(int i) {
                this.h = i;
                this.f479a |= 64;
                onChanged();
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            /* renamed from: getDefaultInstanceForType */
            public final Message mo40getDefaultInstanceForType() {
                return CipherMaterial.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
            public final Descriptors.Descriptor getDescriptorForType() {
                return AndesCryptoKitProto.f478a;
            }

            public final void h(ByteString byteString) {
                byteString.getClass();
                this.c = byteString;
                this.f479a |= 2;
                onChanged();
            }

            public final void i(ByteString byteString) {
                byteString.getClass();
                this.b = byteString;
                this.f479a |= 1;
                onChanged();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            public final GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AndesCryptoKitProto.b.ensureFieldAccessorsInitialized(CipherMaterial.class, b.class);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public final void j(ByteString byteString) {
                byteString.getClass();
                this.d = byteString;
                this.f479a |= 4;
                onChanged();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* renamed from: mergeUnknownFields */
            public final AbstractMessage.Builder mo42mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mo42mergeUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* renamed from: setUnknownFields */
            public final GeneratedMessageV3.Builder mo43setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mo43setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
            /* renamed from: getDefaultInstanceForType  reason: collision with other method in class */
            public final MessageLite mo40getDefaultInstanceForType() {
                return CipherMaterial.getDefaultInstance();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* renamed from: mergeUnknownFields  reason: collision with other method in class */
            public final GeneratedMessageV3.Builder mo42mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mo42mergeUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            /* renamed from: setUnknownFields  reason: collision with other method in class */
            public final Message.Builder mo43setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mo43setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* renamed from: mergeUnknownFields */
            public final Message.Builder mo42mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (b) super.mo42mergeUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* renamed from: mergeFrom */
            public final AbstractMessage.Builder mo41mergeFrom(Message message) {
                if (message instanceof CipherMaterial) {
                    e((CipherMaterial) message);
                } else {
                    super.mo41mergeFrom(message);
                }
                return this;
            }

            public b(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                ByteString byteString = ByteString.EMPTY;
                this.b = byteString;
                this.c = byteString;
                this.d = byteString;
                this.e = byteString;
                this.f = byteString;
                this.g = byteString;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            /* renamed from: mergeFrom  reason: collision with other method in class */
            public final Message.Builder mo41mergeFrom(Message message) {
                if (message instanceof CipherMaterial) {
                    e((CipherMaterial) message);
                } else {
                    super.mo41mergeFrom(message);
                }
                return this;
            }
        }

        public /* synthetic */ CipherMaterial(GeneratedMessageV3.Builder builder, int i) {
            this(builder);
        }

        public static CipherMaterial getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AndesCryptoKitProto.f478a;
        }

        public static b newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static CipherMaterial parseDelimitedFrom(InputStream inputStream) {
            return (CipherMaterial) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CipherMaterial parseFrom(ByteBuffer byteBuffer) {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Parser<CipherMaterial> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message, java.lang.Object
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CipherMaterial)) {
                return super.equals(obj);
            }
            CipherMaterial cipherMaterial = (CipherMaterial) obj;
            if (getPublickKeyCipherDEK().equals(cipherMaterial.getPublickKeyCipherDEK()) && getIV().equals(cipherMaterial.getIV()) && getTEECipherDEK().equals(cipherMaterial.getTEECipherDEK()) && getKMSCipherDEK().equals(cipherMaterial.getKMSCipherDEK()) && getSECipherDEK().equals(cipherMaterial.getSECipherDEK()) && getSha256DEK().equals(cipherMaterial.getSha256DEK()) && getHmac() == cipherMaterial.getHmac() && getUnknownFields().equals(cipherMaterial.getUnknownFields())) {
                return true;
            }
            return false;
        }

        public int getHmac() {
            return this.hmac_;
        }

        public ByteString getIV() {
            return this.iV_;
        }

        public ByteString getKMSCipherDEK() {
            return this.kMSCipherDEK_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Parser<CipherMaterial> getParserForType() {
            return PARSER;
        }

        public ByteString getPublickKeyCipherDEK() {
            return this.publickKeyCipherDEK_;
        }

        public ByteString getSECipherDEK() {
            return this.sECipherDEK_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            if (!this.publickKeyCipherDEK_.isEmpty()) {
                i2 = 0 + CodedOutputStream.computeBytesSize(1, this.publickKeyCipherDEK_);
            }
            if (!this.iV_.isEmpty()) {
                i2 += CodedOutputStream.computeBytesSize(2, this.iV_);
            }
            if (!this.tEECipherDEK_.isEmpty()) {
                i2 += CodedOutputStream.computeBytesSize(3, this.tEECipherDEK_);
            }
            if (!this.kMSCipherDEK_.isEmpty()) {
                i2 += CodedOutputStream.computeBytesSize(4, this.kMSCipherDEK_);
            }
            if (!this.sECipherDEK_.isEmpty()) {
                i2 += CodedOutputStream.computeBytesSize(5, this.sECipherDEK_);
            }
            if (!this.sha256DEK_.isEmpty()) {
                i2 += CodedOutputStream.computeBytesSize(6, this.sha256DEK_);
            }
            int i3 = this.hmac_;
            if (i3 != 0) {
                i2 += CodedOutputStream.computeUInt32Size(7, i3);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + i2;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public ByteString getSha256DEK() {
            return this.sha256DEK_;
        }

        public ByteString getTEECipherDEK() {
            return this.tEECipherDEK_;
        }

        @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message, java.lang.Object
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int hashCode = getPublickKeyCipherDEK().hashCode();
            int hashCode2 = getIV().hashCode();
            int hashCode3 = getTEECipherDEK().hashCode();
            int hashCode4 = getKMSCipherDEK().hashCode();
            int hashCode5 = getSECipherDEK().hashCode();
            int hashCode6 = getSha256DEK().hashCode();
            int hmac = getHmac();
            int hashCode7 = getUnknownFields().hashCode() + ((hmac + ((((hashCode6 + ((((hashCode5 + ((((hashCode4 + ((((hashCode3 + ((((hashCode2 + ((((hashCode + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 29);
            this.memoizedHashCode = hashCode7;
            return hashCode7;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AndesCryptoKitProto.b.ensureFieldAccessorsInitialized(CipherMaterial.class, b.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.memoizedIsInitialized;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.memoizedIsInitialized = 1;
            return true;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CipherMaterial();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) {
            if (!this.publickKeyCipherDEK_.isEmpty()) {
                codedOutputStream.writeBytes(1, this.publickKeyCipherDEK_);
            }
            if (!this.iV_.isEmpty()) {
                codedOutputStream.writeBytes(2, this.iV_);
            }
            if (!this.tEECipherDEK_.isEmpty()) {
                codedOutputStream.writeBytes(3, this.tEECipherDEK_);
            }
            if (!this.kMSCipherDEK_.isEmpty()) {
                codedOutputStream.writeBytes(4, this.kMSCipherDEK_);
            }
            if (!this.sECipherDEK_.isEmpty()) {
                codedOutputStream.writeBytes(5, this.sECipherDEK_);
            }
            if (!this.sha256DEK_.isEmpty()) {
                codedOutputStream.writeBytes(6, this.sha256DEK_);
            }
            int i = this.hmac_;
            if (i != 0) {
                codedOutputStream.writeUInt32(7, i);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        private CipherMaterial(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            ByteString byteString = ByteString.EMPTY;
            this.publickKeyCipherDEK_ = byteString;
            this.iV_ = byteString;
            this.tEECipherDEK_ = byteString;
            this.kMSCipherDEK_ = byteString;
            this.sECipherDEK_ = byteString;
            this.sha256DEK_ = byteString;
            this.hmac_ = 0;
            this.memoizedIsInitialized = -1;
        }

        public static b newBuilder(CipherMaterial cipherMaterial) {
            b builder = DEFAULT_INSTANCE.toBuilder();
            builder.e(cipherMaterial);
            return builder;
        }

        public static CipherMaterial parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CipherMaterial parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CipherMaterial) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CipherMaterial parseFrom(ByteString byteString) {
            return PARSER.parseFrom(byteString);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        /* renamed from: getDefaultInstanceForType */
        public CipherMaterial mo40getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public b toBuilder() {
            if (this == DEFAULT_INSTANCE) {
                return new b();
            }
            b bVar = new b();
            bVar.e(this);
            return bVar;
        }

        public static CipherMaterial parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public b newBuilderForType() {
            return newBuilder();
        }

        public static CipherMaterial parseFrom(byte[] bArr) {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        public b newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new b(builderParent);
        }

        public static CipherMaterial parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CipherMaterial parseFrom(InputStream inputStream) {
            return (CipherMaterial) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CipherMaterial parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CipherMaterial) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        private CipherMaterial() {
            ByteString byteString = ByteString.EMPTY;
            this.hmac_ = 0;
            this.memoizedIsInitialized = -1;
            this.publickKeyCipherDEK_ = byteString;
            this.iV_ = byteString;
            this.tEECipherDEK_ = byteString;
            this.kMSCipherDEK_ = byteString;
            this.sECipherDEK_ = byteString;
            this.sha256DEK_ = byteString;
        }

        public static CipherMaterial parseFrom(CodedInputStream codedInputStream) {
            return (CipherMaterial) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CipherMaterial parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CipherMaterial) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }
    }

    static {
        Descriptors.Descriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0014AndesCryptoKit.proto\"\u0001\n\u000eCipherMaterial\u0012\u001b\n\u0013PublickKeyCipherDEK\u0018\u0001 \u0001(\f\u0012\n\n\u0002IV\u0018\u0002 \u0001(\f\u0012\u0014\n\fTEECipherDEK\u0018\u0003 \u0001(\f\u0012\u0014\n\fKMSCipherDEK\u0018\u0004 \u0001(\f\u0012\u0013\n\u000bSECipherDEK\u0018\u0005 \u0001(\f\u0012\u0011\n\tSha256DEK\u0018\u0006 \u0001(\f\u0012\f\n\u0004Hmac\u0018\u0007 \u0001(\rB-\n\u0016com.andes.crypto.protoB\u0013AndesCryptoKitProtob\u0006proto3"}, new Descriptors.FileDescriptor[0]).getMessageTypes().get(0);
        f478a = descriptor;
        b = new GeneratedMessageV3.FieldAccessorTable(descriptor, new String[]{"PublickKeyCipherDEK", "IV", "TEECipherDEK", "KMSCipherDEK", "SECipherDEK", "Sha256DEK", "Hmac"});
    }
}
