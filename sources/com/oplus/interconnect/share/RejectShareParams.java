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
public final class RejectShareParams extends GeneratedMessageLite<RejectShareParams, Builder> implements RejectShareParamsOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    public static final int CODE_FIELD_NUMBER = 3;
    private static final RejectShareParams DEFAULT_INSTANCE;
    private static volatile Parser<RejectShareParams> PARSER = null;
    public static final int REASON_FIELD_NUMBER = 2;
    private int bitField0_;
    private InternalShareAgentClient client_;
    private int code_;
    private String reason_ = "";

    /* renamed from: com.oplus.interconnect.share.RejectShareParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<RejectShareParams, Builder> implements RejectShareParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearClient() {
            copyOnWrite();
            ((RejectShareParams) this.instance).clearClient();
            return this;
        }

        public Builder clearCode() {
            copyOnWrite();
            ((RejectShareParams) this.instance).clearCode();
            return this;
        }

        public Builder clearReason() {
            copyOnWrite();
            ((RejectShareParams) this.instance).clearReason();
            return this;
        }

        @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
        public InternalShareAgentClient getClient() {
            return ((RejectShareParams) this.instance).getClient();
        }

        @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
        public int getCode() {
            return ((RejectShareParams) this.instance).getCode();
        }

        @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
        public String getReason() {
            return ((RejectShareParams) this.instance).getReason();
        }

        @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
        public ByteString getReasonBytes() {
            return ((RejectShareParams) this.instance).getReasonBytes();
        }

        @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
        public boolean hasClient() {
            return ((RejectShareParams) this.instance).hasClient();
        }

        public Builder mergeClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((RejectShareParams) this.instance).mergeClient(internalShareAgentClient);
            return this;
        }

        public Builder setClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((RejectShareParams) this.instance).setClient(internalShareAgentClient);
            return this;
        }

        public Builder setCode(int i) {
            copyOnWrite();
            ((RejectShareParams) this.instance).setCode(i);
            return this;
        }

        public Builder setReason(String str) {
            copyOnWrite();
            ((RejectShareParams) this.instance).setReason(str);
            return this;
        }

        public Builder setReasonBytes(ByteString byteString) {
            copyOnWrite();
            ((RejectShareParams) this.instance).setReasonBytes(byteString);
            return this;
        }

        private Builder() {
            super(RejectShareParams.DEFAULT_INSTANCE);
        }

        public Builder setClient(InternalShareAgentClient.Builder builder) {
            copyOnWrite();
            ((RejectShareParams) this.instance).setClient(builder.build());
            return this;
        }
    }

    static {
        RejectShareParams rejectShareParams = new RejectShareParams();
        DEFAULT_INSTANCE = rejectShareParams;
        GeneratedMessageLite.registerDefaultInstance(RejectShareParams.class, rejectShareParams);
    }

    private RejectShareParams() {
    }

    /* access modifiers changed from: private */
    public void clearClient() {
        this.client_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearReason() {
        this.reason_ = getDefaultInstance().getReason();
    }

    public static RejectShareParams getDefaultInstance() {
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

    public static RejectShareParams parseDelimitedFrom(InputStream inputStream) {
        return (RejectShareParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RejectShareParams parseFrom(ByteBuffer byteBuffer) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<RejectShareParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setClient(InternalShareAgentClient internalShareAgentClient) {
        internalShareAgentClient.getClass();
        this.client_ = internalShareAgentClient;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* access modifiers changed from: private */
    public void setReason(String str) {
        str.getClass();
        this.reason_ = str;
    }

    /* access modifiers changed from: private */
    public void setReasonBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.reason_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new RejectShareParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\u0004", new Object[]{"bitField0_", "client_", "reason_", "code_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<RejectShareParams> parser = PARSER;
                if (parser == null) {
                    synchronized (RejectShareParams.class) {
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

    @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
    public InternalShareAgentClient getClient() {
        InternalShareAgentClient internalShareAgentClient = this.client_;
        if (internalShareAgentClient == null) {
            return InternalShareAgentClient.getDefaultInstance();
        }
        return internalShareAgentClient;
    }

    @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
    public String getReason() {
        return this.reason_;
    }

    @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
    public ByteString getReasonBytes() {
        return ByteString.copyFromUtf8(this.reason_);
    }

    @Override // com.oplus.interconnect.share.RejectShareParamsOrBuilder
    public boolean hasClient() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static Builder newBuilder(RejectShareParams rejectShareParams) {
        return DEFAULT_INSTANCE.createBuilder(rejectShareParams);
    }

    public static RejectShareParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (RejectShareParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RejectShareParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static RejectShareParams parseFrom(ByteString byteString) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static RejectShareParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static RejectShareParams parseFrom(byte[] bArr) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static RejectShareParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static RejectShareParams parseFrom(InputStream inputStream) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RejectShareParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RejectShareParams parseFrom(CodedInputStream codedInputStream) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static RejectShareParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (RejectShareParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
