package com.oplus.interconnect.share;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.oplus.interconnect.share.InternalSharedTextLineParams;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class InternalSharedCardContentParams extends GeneratedMessageLite<InternalSharedCardContentParams, Builder> implements InternalSharedCardContentParamsOrBuilder {
    private static final InternalSharedCardContentParams DEFAULT_INSTANCE;
    private static volatile Parser<InternalSharedCardContentParams> PARSER = null;
    public static final int TEXTLINE_FIELD_NUMBER = 1;
    private Internal.ProtobufList<InternalSharedTextLineParams> textLine_ = GeneratedMessageLite.emptyProtobufList();

    /* renamed from: com.oplus.interconnect.share.InternalSharedCardContentParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalSharedCardContentParams, Builder> implements InternalSharedCardContentParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder addAllTextLine(Iterable<? extends InternalSharedTextLineParams> iterable) {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).addAllTextLine(iterable);
            return this;
        }

        public Builder addTextLine(InternalSharedTextLineParams internalSharedTextLineParams) {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).addTextLine(internalSharedTextLineParams);
            return this;
        }

        public Builder clearTextLine() {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).clearTextLine();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardContentParamsOrBuilder
        public InternalSharedTextLineParams getTextLine(int i) {
            return ((InternalSharedCardContentParams) this.instance).getTextLine(i);
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardContentParamsOrBuilder
        public int getTextLineCount() {
            return ((InternalSharedCardContentParams) this.instance).getTextLineCount();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardContentParamsOrBuilder
        public List<InternalSharedTextLineParams> getTextLineList() {
            return Collections.unmodifiableList(((InternalSharedCardContentParams) this.instance).getTextLineList());
        }

        public Builder removeTextLine(int i) {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).removeTextLine(i);
            return this;
        }

        public Builder setTextLine(int i, InternalSharedTextLineParams internalSharedTextLineParams) {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).setTextLine(i, internalSharedTextLineParams);
            return this;
        }

        private Builder() {
            super(InternalSharedCardContentParams.DEFAULT_INSTANCE);
        }

        public Builder addTextLine(int i, InternalSharedTextLineParams internalSharedTextLineParams) {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).addTextLine(i, internalSharedTextLineParams);
            return this;
        }

        public Builder setTextLine(int i, InternalSharedTextLineParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).setTextLine(i, builder.build());
            return this;
        }

        public Builder addTextLine(InternalSharedTextLineParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).addTextLine(builder.build());
            return this;
        }

        public Builder addTextLine(int i, InternalSharedTextLineParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedCardContentParams) this.instance).addTextLine(i, builder.build());
            return this;
        }
    }

    static {
        InternalSharedCardContentParams internalSharedCardContentParams = new InternalSharedCardContentParams();
        DEFAULT_INSTANCE = internalSharedCardContentParams;
        GeneratedMessageLite.registerDefaultInstance(InternalSharedCardContentParams.class, internalSharedCardContentParams);
    }

    private InternalSharedCardContentParams() {
    }

    /* access modifiers changed from: private */
    public void addAllTextLine(Iterable<? extends InternalSharedTextLineParams> iterable) {
        ensureTextLineIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.textLine_);
    }

    /* access modifiers changed from: private */
    public void addTextLine(InternalSharedTextLineParams internalSharedTextLineParams) {
        internalSharedTextLineParams.getClass();
        ensureTextLineIsMutable();
        this.textLine_.add(internalSharedTextLineParams);
    }

    /* access modifiers changed from: private */
    public void clearTextLine() {
        this.textLine_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureTextLineIsMutable() {
        Internal.ProtobufList<InternalSharedTextLineParams> protobufList = this.textLine_;
        if (!protobufList.isModifiable()) {
            this.textLine_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static InternalSharedCardContentParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalSharedCardContentParams parseDelimitedFrom(InputStream inputStream) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedCardContentParams parseFrom(ByteBuffer byteBuffer) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalSharedCardContentParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeTextLine(int i) {
        ensureTextLineIsMutable();
        this.textLine_.remove(i);
    }

    /* access modifiers changed from: private */
    public void setTextLine(int i, InternalSharedTextLineParams internalSharedTextLineParams) {
        internalSharedTextLineParams.getClass();
        ensureTextLineIsMutable();
        this.textLine_.set(i, internalSharedTextLineParams);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalSharedCardContentParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"textLine_", InternalSharedTextLineParams.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalSharedCardContentParams> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalSharedCardContentParams.class) {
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

    @Override // com.oplus.interconnect.share.InternalSharedCardContentParamsOrBuilder
    public InternalSharedTextLineParams getTextLine(int i) {
        return this.textLine_.get(i);
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardContentParamsOrBuilder
    public int getTextLineCount() {
        return this.textLine_.size();
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardContentParamsOrBuilder
    public List<InternalSharedTextLineParams> getTextLineList() {
        return this.textLine_;
    }

    public InternalSharedTextLineParamsOrBuilder getTextLineOrBuilder(int i) {
        return this.textLine_.get(i);
    }

    public List<? extends InternalSharedTextLineParamsOrBuilder> getTextLineOrBuilderList() {
        return this.textLine_;
    }

    public static Builder newBuilder(InternalSharedCardContentParams internalSharedCardContentParams) {
        return DEFAULT_INSTANCE.createBuilder(internalSharedCardContentParams);
    }

    public static InternalSharedCardContentParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedCardContentParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalSharedCardContentParams parseFrom(ByteString byteString) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addTextLine(int i, InternalSharedTextLineParams internalSharedTextLineParams) {
        internalSharedTextLineParams.getClass();
        ensureTextLineIsMutable();
        this.textLine_.add(i, internalSharedTextLineParams);
    }

    public static InternalSharedCardContentParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalSharedCardContentParams parseFrom(byte[] bArr) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalSharedCardContentParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalSharedCardContentParams parseFrom(InputStream inputStream) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedCardContentParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedCardContentParams parseFrom(CodedInputStream codedInputStream) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalSharedCardContentParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardContentParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
