package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.oplus.interconnect.share.InternalShareAgentClient;
import com.oplus.interconnect.share.InternalSharedCardParams;
import com.oplus.interconnect.share.InternalSharedData;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class ShareParams extends GeneratedMessageLite<ShareParams, Builder> implements ShareParamsOrBuilder {
    public static final int CARD_FIELD_NUMBER = 3;
    public static final int CLIENT_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 2;
    private static final ShareParams DEFAULT_INSTANCE;
    public static final int ISRESHARE_FIELD_NUMBER = 4;
    private static volatile Parser<ShareParams> PARSER;
    private int bitField0_;
    private InternalSharedCardParams card_;
    private InternalShareAgentClient client_;
    private InternalSharedData data_;
    private boolean isReShare_;

    /* renamed from: com.oplus.interconnect.share.ShareParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<ShareParams, Builder> implements ShareParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearCard() {
            copyOnWrite();
            ((ShareParams) this.instance).clearCard();
            return this;
        }

        public Builder clearClient() {
            copyOnWrite();
            ((ShareParams) this.instance).clearClient();
            return this;
        }

        public Builder clearData() {
            copyOnWrite();
            ((ShareParams) this.instance).clearData();
            return this;
        }

        public Builder clearIsReShare() {
            copyOnWrite();
            ((ShareParams) this.instance).clearIsReShare();
            return this;
        }

        @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
        public InternalSharedCardParams getCard() {
            return ((ShareParams) this.instance).getCard();
        }

        @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
        public InternalShareAgentClient getClient() {
            return ((ShareParams) this.instance).getClient();
        }

        @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
        public InternalSharedData getData() {
            return ((ShareParams) this.instance).getData();
        }

        @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
        public boolean getIsReShare() {
            return ((ShareParams) this.instance).getIsReShare();
        }

        @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
        public boolean hasCard() {
            return ((ShareParams) this.instance).hasCard();
        }

        @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
        public boolean hasClient() {
            return ((ShareParams) this.instance).hasClient();
        }

        @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
        public boolean hasData() {
            return ((ShareParams) this.instance).hasData();
        }

        public Builder mergeCard(InternalSharedCardParams internalSharedCardParams) {
            copyOnWrite();
            ((ShareParams) this.instance).mergeCard(internalSharedCardParams);
            return this;
        }

        public Builder mergeClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((ShareParams) this.instance).mergeClient(internalShareAgentClient);
            return this;
        }

        public Builder mergeData(InternalSharedData internalSharedData) {
            copyOnWrite();
            ((ShareParams) this.instance).mergeData(internalSharedData);
            return this;
        }

        public Builder setCard(InternalSharedCardParams internalSharedCardParams) {
            copyOnWrite();
            ((ShareParams) this.instance).setCard(internalSharedCardParams);
            return this;
        }

        public Builder setClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((ShareParams) this.instance).setClient(internalShareAgentClient);
            return this;
        }

        public Builder setData(InternalSharedData internalSharedData) {
            copyOnWrite();
            ((ShareParams) this.instance).setData(internalSharedData);
            return this;
        }

        public Builder setIsReShare(boolean z) {
            copyOnWrite();
            ((ShareParams) this.instance).setIsReShare(z);
            return this;
        }

        private Builder() {
            super(ShareParams.DEFAULT_INSTANCE);
        }

        public Builder setCard(InternalSharedCardParams.Builder builder) {
            copyOnWrite();
            ((ShareParams) this.instance).setCard(builder.build());
            return this;
        }

        public Builder setClient(InternalShareAgentClient.Builder builder) {
            copyOnWrite();
            ((ShareParams) this.instance).setClient(builder.build());
            return this;
        }

        public Builder setData(InternalSharedData.Builder builder) {
            copyOnWrite();
            ((ShareParams) this.instance).setData(builder.build());
            return this;
        }
    }

    static {
        ShareParams shareParams = new ShareParams();
        DEFAULT_INSTANCE = shareParams;
        GeneratedMessageLite.registerDefaultInstance(ShareParams.class, shareParams);
    }

    private ShareParams() {
    }

    /* access modifiers changed from: private */
    public void clearCard() {
        this.card_ = null;
        this.bitField0_ &= -5;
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

    /* access modifiers changed from: private */
    public void clearIsReShare() {
        this.isReShare_ = false;
    }

    public static ShareParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeCard(InternalSharedCardParams internalSharedCardParams) {
        internalSharedCardParams.getClass();
        InternalSharedCardParams internalSharedCardParams2 = this.card_;
        if (internalSharedCardParams2 == null || internalSharedCardParams2 == InternalSharedCardParams.getDefaultInstance()) {
            this.card_ = internalSharedCardParams;
        } else {
            this.card_ = InternalSharedCardParams.newBuilder(this.card_).mergeFrom((InternalSharedCardParams.Builder) internalSharedCardParams).buildPartial();
        }
        this.bitField0_ |= 4;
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

    public static ShareParams parseDelimitedFrom(InputStream inputStream) {
        return (ShareParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ShareParams parseFrom(ByteBuffer byteBuffer) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ShareParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setCard(InternalSharedCardParams internalSharedCardParams) {
        internalSharedCardParams.getClass();
        this.card_ = internalSharedCardParams;
        this.bitField0_ |= 4;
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

    /* access modifiers changed from: private */
    public void setIsReShare(boolean z) {
        this.isReShare_ = z;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ShareParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004\u0007", new Object[]{"bitField0_", "client_", "data_", "card_", "isReShare_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ShareParams> parser = PARSER;
                if (parser == null) {
                    synchronized (ShareParams.class) {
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

    @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
    public InternalSharedCardParams getCard() {
        InternalSharedCardParams internalSharedCardParams = this.card_;
        if (internalSharedCardParams == null) {
            return InternalSharedCardParams.getDefaultInstance();
        }
        return internalSharedCardParams;
    }

    @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
    public InternalShareAgentClient getClient() {
        InternalShareAgentClient internalShareAgentClient = this.client_;
        if (internalShareAgentClient == null) {
            return InternalShareAgentClient.getDefaultInstance();
        }
        return internalShareAgentClient;
    }

    @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
    public InternalSharedData getData() {
        InternalSharedData internalSharedData = this.data_;
        if (internalSharedData == null) {
            return InternalSharedData.getDefaultInstance();
        }
        return internalSharedData;
    }

    @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
    public boolean getIsReShare() {
        return this.isReShare_;
    }

    @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
    public boolean hasCard() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
    public boolean hasClient() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.interconnect.share.ShareParamsOrBuilder
    public boolean hasData() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public static Builder newBuilder(ShareParams shareParams) {
        return DEFAULT_INSTANCE.createBuilder(shareParams);
    }

    public static ShareParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ShareParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ShareParams parseFrom(ByteString byteString) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ShareParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ShareParams parseFrom(byte[] bArr) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ShareParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ShareParams parseFrom(InputStream inputStream) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ShareParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ShareParams parseFrom(CodedInputStream codedInputStream) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ShareParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
