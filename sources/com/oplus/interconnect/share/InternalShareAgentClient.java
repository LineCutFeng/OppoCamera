package com.oplus.interconnect.share;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class InternalShareAgentClient extends GeneratedMessageLite<InternalShareAgentClient, Builder> implements InternalShareAgentClientOrBuilder {
    public static final int AGENTID_FIELD_NUMBER = 1;
    public static final int APPNAME_FIELD_NUMBER = 4;
    private static final InternalShareAgentClient DEFAULT_INSTANCE;
    private static volatile Parser<InternalShareAgentClient> PARSER = null;
    public static final int PID_FIELD_NUMBER = 3;
    public static final int PKG_FIELD_NUMBER = 2;
    private int pid_;
    private String agentId_ = "";
    private String pkg_ = "";
    private String appName_ = "";

    /* renamed from: com.oplus.interconnect.share.InternalShareAgentClient$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalShareAgentClient, Builder> implements InternalShareAgentClientOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearAgentId() {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).clearAgentId();
            return this;
        }

        public Builder clearAppName() {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).clearAppName();
            return this;
        }

        public Builder clearPid() {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).clearPid();
            return this;
        }

        public Builder clearPkg() {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).clearPkg();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
        public String getAgentId() {
            return ((InternalShareAgentClient) this.instance).getAgentId();
        }

        @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
        public ByteString getAgentIdBytes() {
            return ((InternalShareAgentClient) this.instance).getAgentIdBytes();
        }

        @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
        public String getAppName() {
            return ((InternalShareAgentClient) this.instance).getAppName();
        }

        @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
        public ByteString getAppNameBytes() {
            return ((InternalShareAgentClient) this.instance).getAppNameBytes();
        }

        @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
        public int getPid() {
            return ((InternalShareAgentClient) this.instance).getPid();
        }

        @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
        public String getPkg() {
            return ((InternalShareAgentClient) this.instance).getPkg();
        }

        @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
        public ByteString getPkgBytes() {
            return ((InternalShareAgentClient) this.instance).getPkgBytes();
        }

        public Builder setAgentId(String str) {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).setAgentId(str);
            return this;
        }

        public Builder setAgentIdBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).setAgentIdBytes(byteString);
            return this;
        }

        public Builder setAppName(String str) {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).setAppName(str);
            return this;
        }

        public Builder setAppNameBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).setAppNameBytes(byteString);
            return this;
        }

        public Builder setPid(int i) {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).setPid(i);
            return this;
        }

        public Builder setPkg(String str) {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).setPkg(str);
            return this;
        }

        public Builder setPkgBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalShareAgentClient) this.instance).setPkgBytes(byteString);
            return this;
        }

        private Builder() {
            super(InternalShareAgentClient.DEFAULT_INSTANCE);
        }
    }

    static {
        InternalShareAgentClient internalShareAgentClient = new InternalShareAgentClient();
        DEFAULT_INSTANCE = internalShareAgentClient;
        GeneratedMessageLite.registerDefaultInstance(InternalShareAgentClient.class, internalShareAgentClient);
    }

    private InternalShareAgentClient() {
    }

    /* access modifiers changed from: private */
    public void clearAgentId() {
        this.agentId_ = getDefaultInstance().getAgentId();
    }

    /* access modifiers changed from: private */
    public void clearAppName() {
        this.appName_ = getDefaultInstance().getAppName();
    }

    /* access modifiers changed from: private */
    public void clearPid() {
        this.pid_ = 0;
    }

    /* access modifiers changed from: private */
    public void clearPkg() {
        this.pkg_ = getDefaultInstance().getPkg();
    }

    public static InternalShareAgentClient getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalShareAgentClient parseDelimitedFrom(InputStream inputStream) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalShareAgentClient parseFrom(ByteBuffer byteBuffer) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalShareAgentClient> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAgentId(String str) {
        str.getClass();
        this.agentId_ = str;
    }

    /* access modifiers changed from: private */
    public void setAgentIdBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.agentId_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setAppName(String str) {
        str.getClass();
        this.appName_ = str;
    }

    /* access modifiers changed from: private */
    public void setAppNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.appName_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setPid(int i) {
        this.pid_ = i;
    }

    /* access modifiers changed from: private */
    public void setPkg(String str) {
        str.getClass();
        this.pkg_ = str;
    }

    /* access modifiers changed from: private */
    public void setPkgBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.pkg_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalShareAgentClient();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004Ȉ", new Object[]{"agentId_", "pkg_", "pid_", "appName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalShareAgentClient> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalShareAgentClient.class) {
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

    @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
    public String getAgentId() {
        return this.agentId_;
    }

    @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
    public ByteString getAgentIdBytes() {
        return ByteString.copyFromUtf8(this.agentId_);
    }

    @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
    public String getAppName() {
        return this.appName_;
    }

    @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
    public ByteString getAppNameBytes() {
        return ByteString.copyFromUtf8(this.appName_);
    }

    @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
    public int getPid() {
        return this.pid_;
    }

    @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
    public String getPkg() {
        return this.pkg_;
    }

    @Override // com.oplus.interconnect.share.InternalShareAgentClientOrBuilder
    public ByteString getPkgBytes() {
        return ByteString.copyFromUtf8(this.pkg_);
    }

    public static Builder newBuilder(InternalShareAgentClient internalShareAgentClient) {
        return DEFAULT_INSTANCE.createBuilder(internalShareAgentClient);
    }

    public static InternalShareAgentClient parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalShareAgentClient parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalShareAgentClient parseFrom(ByteString byteString) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalShareAgentClient parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalShareAgentClient parseFrom(byte[] bArr) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalShareAgentClient parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalShareAgentClient parseFrom(InputStream inputStream) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalShareAgentClient parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalShareAgentClient parseFrom(CodedInputStream codedInputStream) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalShareAgentClient parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalShareAgentClient) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
