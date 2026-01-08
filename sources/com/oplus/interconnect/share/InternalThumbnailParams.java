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
public final class InternalThumbnailParams extends GeneratedMessageLite<InternalThumbnailParams, Builder> implements InternalThumbnailParamsOrBuilder {
    public static final int BYTESICON_FIELD_NUMBER = 1;
    private static final InternalThumbnailParams DEFAULT_INSTANCE;
    private static volatile Parser<InternalThumbnailParams> PARSER = null;
    public static final int TEMPLATE_FIELD_NUMBER = 3;
    public static final int URIICON_FIELD_NUMBER = 2;
    private ByteString bytesIcon_ = ByteString.EMPTY;
    private String uriIcon_ = "";
    private String template_ = "";

    /* renamed from: com.oplus.interconnect.share.InternalThumbnailParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalThumbnailParams, Builder> implements InternalThumbnailParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearBytesIcon() {
            copyOnWrite();
            ((InternalThumbnailParams) this.instance).clearBytesIcon();
            return this;
        }

        public Builder clearTemplate() {
            copyOnWrite();
            ((InternalThumbnailParams) this.instance).clearTemplate();
            return this;
        }

        public Builder clearUriIcon() {
            copyOnWrite();
            ((InternalThumbnailParams) this.instance).clearUriIcon();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
        public ByteString getBytesIcon() {
            return ((InternalThumbnailParams) this.instance).getBytesIcon();
        }

        @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
        public String getTemplate() {
            return ((InternalThumbnailParams) this.instance).getTemplate();
        }

        @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
        public ByteString getTemplateBytes() {
            return ((InternalThumbnailParams) this.instance).getTemplateBytes();
        }

        @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
        public String getUriIcon() {
            return ((InternalThumbnailParams) this.instance).getUriIcon();
        }

        @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
        public ByteString getUriIconBytes() {
            return ((InternalThumbnailParams) this.instance).getUriIconBytes();
        }

        public Builder setBytesIcon(ByteString byteString) {
            copyOnWrite();
            ((InternalThumbnailParams) this.instance).setBytesIcon(byteString);
            return this;
        }

        public Builder setTemplate(String str) {
            copyOnWrite();
            ((InternalThumbnailParams) this.instance).setTemplate(str);
            return this;
        }

        public Builder setTemplateBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalThumbnailParams) this.instance).setTemplateBytes(byteString);
            return this;
        }

        public Builder setUriIcon(String str) {
            copyOnWrite();
            ((InternalThumbnailParams) this.instance).setUriIcon(str);
            return this;
        }

        public Builder setUriIconBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalThumbnailParams) this.instance).setUriIconBytes(byteString);
            return this;
        }

        private Builder() {
            super(InternalThumbnailParams.DEFAULT_INSTANCE);
        }
    }

    static {
        InternalThumbnailParams internalThumbnailParams = new InternalThumbnailParams();
        DEFAULT_INSTANCE = internalThumbnailParams;
        GeneratedMessageLite.registerDefaultInstance(InternalThumbnailParams.class, internalThumbnailParams);
    }

    private InternalThumbnailParams() {
    }

    /* access modifiers changed from: private */
    public void clearBytesIcon() {
        this.bytesIcon_ = getDefaultInstance().getBytesIcon();
    }

    /* access modifiers changed from: private */
    public void clearTemplate() {
        this.template_ = getDefaultInstance().getTemplate();
    }

    /* access modifiers changed from: private */
    public void clearUriIcon() {
        this.uriIcon_ = getDefaultInstance().getUriIcon();
    }

    public static InternalThumbnailParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalThumbnailParams parseDelimitedFrom(InputStream inputStream) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalThumbnailParams parseFrom(ByteBuffer byteBuffer) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalThumbnailParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setBytesIcon(ByteString byteString) {
        byteString.getClass();
        this.bytesIcon_ = byteString;
    }

    /* access modifiers changed from: private */
    public void setTemplate(String str) {
        str.getClass();
        this.template_ = str;
    }

    /* access modifiers changed from: private */
    public void setTemplateBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.template_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setUriIcon(String str) {
        str.getClass();
        this.uriIcon_ = str;
    }

    /* access modifiers changed from: private */
    public void setUriIconBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.uriIcon_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalThumbnailParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002Ȉ\u0003Ȉ", new Object[]{"bytesIcon_", "uriIcon_", "template_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalThumbnailParams> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalThumbnailParams.class) {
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

    @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
    public ByteString getBytesIcon() {
        return this.bytesIcon_;
    }

    @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
    public String getTemplate() {
        return this.template_;
    }

    @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
    public ByteString getTemplateBytes() {
        return ByteString.copyFromUtf8(this.template_);
    }

    @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
    public String getUriIcon() {
        return this.uriIcon_;
    }

    @Override // com.oplus.interconnect.share.InternalThumbnailParamsOrBuilder
    public ByteString getUriIconBytes() {
        return ByteString.copyFromUtf8(this.uriIcon_);
    }

    public static Builder newBuilder(InternalThumbnailParams internalThumbnailParams) {
        return DEFAULT_INSTANCE.createBuilder(internalThumbnailParams);
    }

    public static InternalThumbnailParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalThumbnailParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalThumbnailParams parseFrom(ByteString byteString) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalThumbnailParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalThumbnailParams parseFrom(byte[] bArr) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalThumbnailParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalThumbnailParams parseFrom(InputStream inputStream) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalThumbnailParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalThumbnailParams parseFrom(CodedInputStream codedInputStream) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalThumbnailParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
