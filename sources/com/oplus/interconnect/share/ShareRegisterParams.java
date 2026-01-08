package com.oplus.interconnect.share;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.oplus.interconnect.share.InternalShareAgentClient;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class ShareRegisterParams extends GeneratedMessageLite<ShareRegisterParams, Builder> implements ShareRegisterParamsOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    private static final ShareRegisterParams DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 2;
    private static volatile Parser<ShareRegisterParams> PARSER;
    private int bitField0_;
    private InternalShareAgentClient client_;
    private String event_ = "";

    /* renamed from: com.oplus.interconnect.share.ShareRegisterParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<ShareRegisterParams, Builder> implements ShareRegisterParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearClient() {
            copyOnWrite();
            ((ShareRegisterParams) this.instance).clearClient();
            return this;
        }

        public Builder clearEvent() {
            copyOnWrite();
            ((ShareRegisterParams) this.instance).clearEvent();
            return this;
        }

        @Override // com.oplus.interconnect.share.ShareRegisterParamsOrBuilder
        public InternalShareAgentClient getClient() {
            return ((ShareRegisterParams) this.instance).getClient();
        }

        @Override // com.oplus.interconnect.share.ShareRegisterParamsOrBuilder
        public String getEvent() {
            return ((ShareRegisterParams) this.instance).getEvent();
        }

        @Override // com.oplus.interconnect.share.ShareRegisterParamsOrBuilder
        public ByteString getEventBytes() {
            return ((ShareRegisterParams) this.instance).getEventBytes();
        }

        @Override // com.oplus.interconnect.share.ShareRegisterParamsOrBuilder
        public boolean hasClient() {
            return ((ShareRegisterParams) this.instance).hasClient();
        }

        public Builder mergeClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((ShareRegisterParams) this.instance).mergeClient(internalShareAgentClient);
            return this;
        }

        public Builder setClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((ShareRegisterParams) this.instance).setClient(internalShareAgentClient);
            return this;
        }

        public Builder setEvent(String str) {
            copyOnWrite();
            ((ShareRegisterParams) this.instance).setEvent(str);
            return this;
        }

        public Builder setEventBytes(ByteString byteString) {
            copyOnWrite();
            ((ShareRegisterParams) this.instance).setEventBytes(byteString);
            return this;
        }

        private Builder() {
            super(ShareRegisterParams.DEFAULT_INSTANCE);
        }

        public Builder setClient(InternalShareAgentClient.Builder builder) {
            copyOnWrite();
            ((ShareRegisterParams) this.instance).setClient(builder.build());
            return this;
        }
    }

    static {
        ShareRegisterParams shareRegisterParams = new ShareRegisterParams();
        DEFAULT_INSTANCE = shareRegisterParams;
        GeneratedMessageLite.registerDefaultInstance(ShareRegisterParams.class, shareRegisterParams);
    }

    private ShareRegisterParams() {
    }

    /* access modifiers changed from: private */
    public void clearClient() {
        this.client_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void clearEvent() {
        this.event_ = getDefaultInstance().getEvent();
    }

    public static ShareRegisterParams getDefaultInstance() {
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

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static ShareRegisterParams parseDelimitedFrom(InputStream inputStream) {
        return (ShareRegisterParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ShareRegisterParams parseFrom(ByteBuffer byteBuffer) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ShareRegisterParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setClient(InternalShareAgentClient internalShareAgentClient) {
        internalShareAgentClient.getClass();
        this.client_ = internalShareAgentClient;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setEvent(String str) {
        str.getClass();
        this.event_ = str;
    }

    /* access modifiers changed from: private */
    public void setEventBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.event_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ShareRegisterParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ", new Object[]{"bitField0_", "client_", "event_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ShareRegisterParams> parser = PARSER;
                if (parser == null) {
                    synchronized (ShareRegisterParams.class) {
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

    @Override // com.oplus.interconnect.share.ShareRegisterParamsOrBuilder
    public InternalShareAgentClient getClient() {
        InternalShareAgentClient internalShareAgentClient = this.client_;
        if (internalShareAgentClient == null) {
            return InternalShareAgentClient.getDefaultInstance();
        }
        return internalShareAgentClient;
    }

    @Override // com.oplus.interconnect.share.ShareRegisterParamsOrBuilder
    public String getEvent() {
        return this.event_;
    }

    @Override // com.oplus.interconnect.share.ShareRegisterParamsOrBuilder
    public ByteString getEventBytes() {
        return ByteString.copyFromUtf8(this.event_);
    }

    @Override // com.oplus.interconnect.share.ShareRegisterParamsOrBuilder
    public boolean hasClient() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static Builder newBuilder(ShareRegisterParams shareRegisterParams) {
        return DEFAULT_INSTANCE.createBuilder(shareRegisterParams);
    }

    public static ShareRegisterParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareRegisterParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ShareRegisterParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ShareRegisterParams parseFrom(ByteString byteString) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ShareRegisterParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ShareRegisterParams parseFrom(byte[] bArr) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ShareRegisterParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ShareRegisterParams parseFrom(InputStream inputStream) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ShareRegisterParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ShareRegisterParams parseFrom(CodedInputStream codedInputStream) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ShareRegisterParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareRegisterParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
