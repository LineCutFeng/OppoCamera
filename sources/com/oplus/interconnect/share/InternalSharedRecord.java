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
public final class InternalSharedRecord extends GeneratedMessageLite<InternalSharedRecord, Builder> implements InternalSharedRecordOrBuilder {
    public static final int CONTENT_FIELD_NUMBER = 2;
    private static final InternalSharedRecord DEFAULT_INSTANCE;
    public static final int EXTRAS_FIELD_NUMBER = 4;
    private static volatile Parser<InternalSharedRecord> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int URI_FIELD_NUMBER = 3;
    private String type_ = "";
    private String content_ = "";
    private String uri_ = "";
    private ByteString extras_ = ByteString.EMPTY;

    /* renamed from: com.oplus.interconnect.share.InternalSharedRecord$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalSharedRecord, Builder> implements InternalSharedRecordOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearContent() {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).clearContent();
            return this;
        }

        public Builder clearExtras() {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).clearExtras();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).clearType();
            return this;
        }

        public Builder clearUri() {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).clearUri();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
        public String getContent() {
            return ((InternalSharedRecord) this.instance).getContent();
        }

        @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
        public ByteString getContentBytes() {
            return ((InternalSharedRecord) this.instance).getContentBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
        public ByteString getExtras() {
            return ((InternalSharedRecord) this.instance).getExtras();
        }

        @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
        public String getType() {
            return ((InternalSharedRecord) this.instance).getType();
        }

        @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
        public ByteString getTypeBytes() {
            return ((InternalSharedRecord) this.instance).getTypeBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
        public String getUri() {
            return ((InternalSharedRecord) this.instance).getUri();
        }

        @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
        public ByteString getUriBytes() {
            return ((InternalSharedRecord) this.instance).getUriBytes();
        }

        public Builder setContent(String str) {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).setContent(str);
            return this;
        }

        public Builder setContentBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).setContentBytes(byteString);
            return this;
        }

        public Builder setExtras(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).setExtras(byteString);
            return this;
        }

        public Builder setType(String str) {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).setType(str);
            return this;
        }

        public Builder setTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).setTypeBytes(byteString);
            return this;
        }

        public Builder setUri(String str) {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).setUri(str);
            return this;
        }

        public Builder setUriBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedRecord) this.instance).setUriBytes(byteString);
            return this;
        }

        private Builder() {
            super(InternalSharedRecord.DEFAULT_INSTANCE);
        }
    }

    static {
        InternalSharedRecord internalSharedRecord = new InternalSharedRecord();
        DEFAULT_INSTANCE = internalSharedRecord;
        GeneratedMessageLite.registerDefaultInstance(InternalSharedRecord.class, internalSharedRecord);
    }

    private InternalSharedRecord() {
    }

    /* access modifiers changed from: private */
    public void clearContent() {
        this.content_ = getDefaultInstance().getContent();
    }

    /* access modifiers changed from: private */
    public void clearExtras() {
        this.extras_ = getDefaultInstance().getExtras();
    }

    /* access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    /* access modifiers changed from: private */
    public void clearUri() {
        this.uri_ = getDefaultInstance().getUri();
    }

    public static InternalSharedRecord getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalSharedRecord parseDelimitedFrom(InputStream inputStream) {
        return (InternalSharedRecord) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedRecord parseFrom(ByteBuffer byteBuffer) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalSharedRecord> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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
    public void setExtras(ByteString byteString) {
        byteString.getClass();
        this.extras_ = byteString;
    }

    /* access modifiers changed from: private */
    public void setType(String str) {
        str.getClass();
        this.type_ = str;
    }

    /* access modifiers changed from: private */
    public void setTypeBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.type_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setUri(String str) {
        str.getClass();
        this.uri_ = str;
    }

    /* access modifiers changed from: private */
    public void setUriBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.uri_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalSharedRecord();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\n", new Object[]{"type_", "content_", "uri_", "extras_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalSharedRecord> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalSharedRecord.class) {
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

    @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
    public String getContent() {
        return this.content_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
    public ByteString getContentBytes() {
        return ByteString.copyFromUtf8(this.content_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
    public ByteString getExtras() {
        return this.extras_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
    public String getType() {
        return this.type_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
    public ByteString getTypeBytes() {
        return ByteString.copyFromUtf8(this.type_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
    public String getUri() {
        return this.uri_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedRecordOrBuilder
    public ByteString getUriBytes() {
        return ByteString.copyFromUtf8(this.uri_);
    }

    public static Builder newBuilder(InternalSharedRecord internalSharedRecord) {
        return DEFAULT_INSTANCE.createBuilder(internalSharedRecord);
    }

    public static InternalSharedRecord parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedRecord) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedRecord parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalSharedRecord parseFrom(ByteString byteString) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalSharedRecord parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalSharedRecord parseFrom(byte[] bArr) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalSharedRecord parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalSharedRecord parseFrom(InputStream inputStream) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedRecord parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedRecord parseFrom(CodedInputStream codedInputStream) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalSharedRecord parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedRecord) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
