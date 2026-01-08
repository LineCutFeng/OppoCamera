package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.oplus.interconnect.share.InternalShareAgentClient;
import com.oplus.interconnect.share.InternalSharedData;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class ResumeShareParams extends GeneratedMessageLite<ResumeShareParams, Builder> implements ResumeShareParamsOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 2;
    private static final ResumeShareParams DEFAULT_INSTANCE;
    private static volatile Parser<ResumeShareParams> PARSER;
    private int bitField0_;
    private InternalShareAgentClient client_;
    private InternalSharedData data_;

    /* renamed from: com.oplus.interconnect.share.ResumeShareParams$1  reason: invalid class name */
    /* loaded from: classes11.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes11.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<ResumeShareParams, Builder> implements ResumeShareParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearClient() {
            copyOnWrite();
            ((ResumeShareParams) this.instance).clearClient();
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((ResumeShareParams) this.instance).clearData();
            return this;
        }

        @Override // com.oplus.interconnect.share.ResumeShareParamsOrBuilder
        public InternalShareAgentClient getClient() {
            return ((ResumeShareParams) this.instance).getClient();
        }

        @Override // com.oplus.interconnect.share.ResumeShareParamsOrBuilder
        public InternalSharedData getData() {
            return ((ResumeShareParams) this.instance).getData();
        }

        @Override // com.oplus.interconnect.share.ResumeShareParamsOrBuilder
        public boolean hasClient() {
            return ((ResumeShareParams) this.instance).hasClient();
        }

        @Override // com.oplus.interconnect.share.ResumeShareParamsOrBuilder
        public boolean hasData() {
            return ((ResumeShareParams) this.instance).hasData();
        }

        public Builder mergeClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((ResumeShareParams) this.instance).mergeClient(internalShareAgentClient);
            return this;
        }

        public Builder mergeData(InternalSharedData internalSharedData) {
            copyOnWrite();
            ((ResumeShareParams) this.instance).mergeData(internalSharedData);
            return this;
        }

        public Builder setClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((ResumeShareParams) this.instance).setClient(internalShareAgentClient);
            return this;
        }

        public Builder setData(InternalSharedData internalSharedData) {
            copyOnWrite();
            ((ResumeShareParams) this.instance).setData(internalSharedData);
            return this;
        }

        private Builder() {
            super(ResumeShareParams.DEFAULT_INSTANCE);
        }

        public Builder setClient(InternalShareAgentClient.Builder builder) {
            copyOnWrite();
            ((ResumeShareParams) this.instance).setClient(builder.build());
            return this;
        }

        public Builder setData(InternalSharedData.Builder builder) {
            copyOnWrite();
            ((ResumeShareParams) this.instance).setData(builder.build());
            return this;
        }
    }

    static {
        ResumeShareParams resumeShareParams = new ResumeShareParams();
        DEFAULT_INSTANCE = resumeShareParams;
        GeneratedMessageLite.registerDefaultInstance(ResumeShareParams.class, resumeShareParams);
    }

    private ResumeShareParams() {
    }

    /* access modifiers changed from: private */
    public void clearClient() {
        this.client_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void clearData() {
        this.data_ = null;
        this.bitField0_ &= -3;
    }

    public static ResumeShareParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeClient(InternalShareAgentClient internalShareAgentClient) {
        internalShareAgentClient.getClass();
        InternalShareAgentClient internalShareAgentClient2 = this.client_;
        if (internalShareAgentClient2 == null || internalShareAgentClient2 == InternalShareAgentClient.getDefaultInstance()) {
            this.client_ = internalShareAgentClient;
        } else {
            this.client_ = InternalShareAgentClient.newBuilder(this.client_).mergeFrom((InternalShareAgentClient.Builder) internalShareAgentClient).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void mergeData(InternalSharedData internalSharedData) {
        internalSharedData.getClass();
        InternalSharedData internalSharedData2 = this.data_;
        if (internalSharedData2 == null || internalSharedData2 == InternalSharedData.getDefaultInstance()) {
            this.data_ = internalSharedData;
        } else {
            this.data_ = InternalSharedData.newBuilder(this.data_).mergeFrom((InternalSharedData.Builder) internalSharedData).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ResumeShareParams parseDelimitedFrom(InputStream inputStream) {
        return (ResumeShareParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ResumeShareParams parseFrom(ByteBuffer byteBuffer) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ResumeShareParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setClient(InternalShareAgentClient internalShareAgentClient) {
        internalShareAgentClient.getClass();
        this.client_ = internalShareAgentClient;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setData(InternalSharedData internalSharedData) {
        internalSharedData.getClass();
        this.data_ = internalSharedData;
        this.bitField0_ |= 2;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ResumeShareParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "client_", "data_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ResumeShareParams> parser = PARSER;
                if (parser == null) {
                    synchronized (ResumeShareParams.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            default:
                throw null;
        }
    }

    @Override // com.oplus.interconnect.share.ResumeShareParamsOrBuilder
    public InternalShareAgentClient getClient() {
        InternalShareAgentClient internalShareAgentClient = this.client_;
        if (internalShareAgentClient == null) {
            return InternalShareAgentClient.getDefaultInstance();
        }
        return internalShareAgentClient;
    }

    @Override // com.oplus.interconnect.share.ResumeShareParamsOrBuilder
    public InternalSharedData getData() {
        InternalSharedData internalSharedData = this.data_;
        if (internalSharedData == null) {
            return InternalSharedData.getDefaultInstance();
        }
        return internalSharedData;
    }

    @Override // com.oplus.interconnect.share.ResumeShareParamsOrBuilder
    public boolean hasClient() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.interconnect.share.ResumeShareParamsOrBuilder
    public boolean hasData() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public static Builder newBuilder(ResumeShareParams resumeShareParams) {
        return DEFAULT_INSTANCE.createBuilder(resumeShareParams);
    }

    public static ResumeShareParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ResumeShareParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ResumeShareParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ResumeShareParams parseFrom(ByteString byteString) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ResumeShareParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ResumeShareParams parseFrom(byte[] bArr) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ResumeShareParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ResumeShareParams parseFrom(InputStream inputStream) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ResumeShareParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ResumeShareParams parseFrom(CodedInputStream codedInputStream) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ResumeShareParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ResumeShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
