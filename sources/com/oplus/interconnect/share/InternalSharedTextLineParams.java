package com.oplus.interconnect.share;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.oplus.interconnect.share.InternalThumbnailParams;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class InternalSharedTextLineParams extends GeneratedMessageLite<InternalSharedTextLineParams, Builder> implements InternalSharedTextLineParamsOrBuilder {
    public static final int ALIGNMENT_FIELD_NUMBER = 4;
    public static final int CONTENT_FIELD_NUMBER = 2;
    private static final InternalSharedTextLineParams DEFAULT_INSTANCE;
    public static final int ICON_FIELD_NUMBER = 3;
    public static final int LINETYPE_FIELD_NUMBER = 1;
    private static volatile Parser<InternalSharedTextLineParams> PARSER;
    private int bitField0_;
    private InternalThumbnailParams icon_;
    private String lineType_ = "";
    private String content_ = "";
    private String alignment_ = "";

    /* renamed from: com.oplus.interconnect.share.InternalSharedTextLineParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalSharedTextLineParams, Builder> implements InternalSharedTextLineParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearAlignment() {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).clearAlignment();
            return this;
        }

        public Builder clearContent() {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).clearContent();
            return this;
        }

        public Builder clearIcon() {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).clearIcon();
            return this;
        }

        public Builder clearLineType() {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).clearLineType();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
        public String getAlignment() {
            return ((InternalSharedTextLineParams) this.instance).getAlignment();
        }

        @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
        public ByteString getAlignmentBytes() {
            return ((InternalSharedTextLineParams) this.instance).getAlignmentBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
        public String getContent() {
            return ((InternalSharedTextLineParams) this.instance).getContent();
        }

        @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
        public ByteString getContentBytes() {
            return ((InternalSharedTextLineParams) this.instance).getContentBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
        public InternalThumbnailParams getIcon() {
            return ((InternalSharedTextLineParams) this.instance).getIcon();
        }

        @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
        public String getLineType() {
            return ((InternalSharedTextLineParams) this.instance).getLineType();
        }

        @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
        public ByteString getLineTypeBytes() {
            return ((InternalSharedTextLineParams) this.instance).getLineTypeBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
        public boolean hasIcon() {
            return ((InternalSharedTextLineParams) this.instance).hasIcon();
        }

        public Builder mergeIcon(InternalThumbnailParams internalThumbnailParams) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).mergeIcon(internalThumbnailParams);
            return this;
        }

        public Builder setAlignment(String str) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).setAlignment(str);
            return this;
        }

        public Builder setAlignmentBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).setAlignmentBytes(byteString);
            return this;
        }

        public Builder setContent(String str) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).setContent(str);
            return this;
        }

        public Builder setContentBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).setContentBytes(byteString);
            return this;
        }

        public Builder setIcon(InternalThumbnailParams internalThumbnailParams) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).setIcon(internalThumbnailParams);
            return this;
        }

        public Builder setLineType(String str) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).setLineType(str);
            return this;
        }

        public Builder setLineTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).setLineTypeBytes(byteString);
            return this;
        }

        private Builder() {
            super(InternalSharedTextLineParams.DEFAULT_INSTANCE);
        }

        public Builder setIcon(InternalThumbnailParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedTextLineParams) this.instance).setIcon(builder.build());
            return this;
        }
    }

    static {
        InternalSharedTextLineParams internalSharedTextLineParams = new InternalSharedTextLineParams();
        DEFAULT_INSTANCE = internalSharedTextLineParams;
        GeneratedMessageLite.registerDefaultInstance(InternalSharedTextLineParams.class, internalSharedTextLineParams);
    }

    private InternalSharedTextLineParams() {
    }

    /* access modifiers changed from: private */
    public void clearAlignment() {
        this.alignment_ = getDefaultInstance().getAlignment();
    }

    /* access modifiers changed from: private */
    public void clearContent() {
        this.content_ = getDefaultInstance().getContent();
    }

    /* access modifiers changed from: private */
    public void clearIcon() {
        this.icon_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void clearLineType() {
        this.lineType_ = getDefaultInstance().getLineType();
    }

    public static InternalSharedTextLineParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public void mergeIcon(InternalThumbnailParams internalThumbnailParams) {
        internalThumbnailParams.getClass();
        InternalThumbnailParams internalThumbnailParams2 = this.icon_;
        if (internalThumbnailParams2 == null || internalThumbnailParams2 == InternalThumbnailParams.getDefaultInstance()) {
            this.icon_ = internalThumbnailParams;
        } else {
            this.icon_ = InternalThumbnailParams.newBuilder(this.icon_).mergeFrom((InternalThumbnailParams.Builder) internalThumbnailParams).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalSharedTextLineParams parseDelimitedFrom(InputStream inputStream) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedTextLineParams parseFrom(ByteBuffer byteBuffer) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalSharedTextLineParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setAlignment(String str) {
        str.getClass();
        this.alignment_ = str;
    }

    /* access modifiers changed from: private */
    public void setAlignmentBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.alignment_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setContent(String str) {
        str.getClass();
        this.content_ = str;
    }

    /* access modifiers changed from: private */
    public void setContentBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.content_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setIcon(InternalThumbnailParams internalThumbnailParams) {
        internalThumbnailParams.getClass();
        this.icon_ = internalThumbnailParams;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setLineType(String str) {
        str.getClass();
        this.lineType_ = str;
    }

    /* access modifiers changed from: private */
    public void setLineTypeBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.lineType_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalSharedTextLineParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000\u0004Ȉ", new Object[]{"bitField0_", "lineType_", "content_", "icon_", "alignment_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalSharedTextLineParams> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalSharedTextLineParams.class) {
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

    @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
    public String getAlignment() {
        return this.alignment_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
    public ByteString getAlignmentBytes() {
        return ByteString.copyFromUtf8(this.alignment_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
    public String getContent() {
        return this.content_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
    public ByteString getContentBytes() {
        return ByteString.copyFromUtf8(this.content_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
    public InternalThumbnailParams getIcon() {
        InternalThumbnailParams internalThumbnailParams = this.icon_;
        if (internalThumbnailParams == null) {
            return InternalThumbnailParams.getDefaultInstance();
        }
        return internalThumbnailParams;
    }

    @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
    public String getLineType() {
        return this.lineType_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
    public ByteString getLineTypeBytes() {
        return ByteString.copyFromUtf8(this.lineType_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedTextLineParamsOrBuilder
    public boolean hasIcon() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static Builder newBuilder(InternalSharedTextLineParams internalSharedTextLineParams) {
        return DEFAULT_INSTANCE.createBuilder(internalSharedTextLineParams);
    }

    public static InternalSharedTextLineParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedTextLineParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalSharedTextLineParams parseFrom(ByteString byteString) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalSharedTextLineParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalSharedTextLineParams parseFrom(byte[] bArr) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalSharedTextLineParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalSharedTextLineParams parseFrom(InputStream inputStream) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedTextLineParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedTextLineParams parseFrom(CodedInputStream codedInputStream) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalSharedTextLineParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedTextLineParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
