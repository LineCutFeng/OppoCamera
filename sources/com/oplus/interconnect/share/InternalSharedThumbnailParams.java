package com.oplus.interconnect.share;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.oplus.interconnect.share.InternalThumbnailParams;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class InternalSharedThumbnailParams extends GeneratedMessageLite<InternalSharedThumbnailParams, Builder> implements InternalSharedThumbnailParamsOrBuilder {
    private static final InternalSharedThumbnailParams DEFAULT_INSTANCE;
    private static volatile Parser<InternalSharedThumbnailParams> PARSER = null;
    public static final int THUMBNAILLIST_FIELD_NUMBER = 1;
    private Internal.ProtobufList<InternalThumbnailParams> thumbnailList_ = GeneratedMessageLite.emptyProtobufList();

    /* renamed from: com.oplus.interconnect.share.InternalSharedThumbnailParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalSharedThumbnailParams, Builder> implements InternalSharedThumbnailParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder addAllThumbnailList(Iterable<? extends InternalThumbnailParams> iterable) {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).addAllThumbnailList(iterable);
            return this;
        }

        public Builder addThumbnailList(InternalThumbnailParams internalThumbnailParams) {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).addThumbnailList(internalThumbnailParams);
            return this;
        }

        public Builder clearThumbnailList() {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).clearThumbnailList();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalSharedThumbnailParamsOrBuilder
        public InternalThumbnailParams getThumbnailList(int i) {
            return ((InternalSharedThumbnailParams) this.instance).getThumbnailList(i);
        }

        @Override // com.oplus.interconnect.share.InternalSharedThumbnailParamsOrBuilder
        public int getThumbnailListCount() {
            return ((InternalSharedThumbnailParams) this.instance).getThumbnailListCount();
        }

        @Override // com.oplus.interconnect.share.InternalSharedThumbnailParamsOrBuilder
        public List<InternalThumbnailParams> getThumbnailListList() {
            return Collections.unmodifiableList(((InternalSharedThumbnailParams) this.instance).getThumbnailListList());
        }

        public Builder removeThumbnailList(int i) {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).removeThumbnailList(i);
            return this;
        }

        public Builder setThumbnailList(int i, InternalThumbnailParams internalThumbnailParams) {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).setThumbnailList(i, internalThumbnailParams);
            return this;
        }

        private Builder() {
            super(InternalSharedThumbnailParams.DEFAULT_INSTANCE);
        }

        public Builder addThumbnailList(int i, InternalThumbnailParams internalThumbnailParams) {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).addThumbnailList(i, internalThumbnailParams);
            return this;
        }

        public Builder setThumbnailList(int i, InternalThumbnailParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).setThumbnailList(i, builder.build());
            return this;
        }

        public Builder addThumbnailList(InternalThumbnailParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).addThumbnailList(builder.build());
            return this;
        }

        public Builder addThumbnailList(int i, InternalThumbnailParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedThumbnailParams) this.instance).addThumbnailList(i, builder.build());
            return this;
        }
    }

    static {
        InternalSharedThumbnailParams internalSharedThumbnailParams = new InternalSharedThumbnailParams();
        DEFAULT_INSTANCE = internalSharedThumbnailParams;
        GeneratedMessageLite.registerDefaultInstance(InternalSharedThumbnailParams.class, internalSharedThumbnailParams);
    }

    private InternalSharedThumbnailParams() {
    }

    /* access modifiers changed from: private */
    public void addAllThumbnailList(Iterable<? extends InternalThumbnailParams> iterable) {
        ensureThumbnailListIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.thumbnailList_);
    }

    /* access modifiers changed from: private */
    public void addThumbnailList(InternalThumbnailParams internalThumbnailParams) {
        internalThumbnailParams.getClass();
        ensureThumbnailListIsMutable();
        this.thumbnailList_.add(internalThumbnailParams);
    }

    /* access modifiers changed from: private */
    public void clearThumbnailList() {
        this.thumbnailList_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureThumbnailListIsMutable() {
        Internal.ProtobufList<InternalThumbnailParams> protobufList = this.thumbnailList_;
        if (!protobufList.isModifiable()) {
            this.thumbnailList_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static InternalSharedThumbnailParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalSharedThumbnailParams parseDelimitedFrom(InputStream inputStream) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedThumbnailParams parseFrom(ByteBuffer byteBuffer) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalSharedThumbnailParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeThumbnailList(int i) {
        ensureThumbnailListIsMutable();
        this.thumbnailList_.remove(i);
    }

    /* access modifiers changed from: private */
    public void setThumbnailList(int i, InternalThumbnailParams internalThumbnailParams) {
        internalThumbnailParams.getClass();
        ensureThumbnailListIsMutable();
        this.thumbnailList_.set(i, internalThumbnailParams);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalSharedThumbnailParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"thumbnailList_", InternalThumbnailParams.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalSharedThumbnailParams> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalSharedThumbnailParams.class) {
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

    @Override // com.oplus.interconnect.share.InternalSharedThumbnailParamsOrBuilder
    public InternalThumbnailParams getThumbnailList(int i) {
        return this.thumbnailList_.get(i);
    }

    @Override // com.oplus.interconnect.share.InternalSharedThumbnailParamsOrBuilder
    public int getThumbnailListCount() {
        return this.thumbnailList_.size();
    }

    @Override // com.oplus.interconnect.share.InternalSharedThumbnailParamsOrBuilder
    public List<InternalThumbnailParams> getThumbnailListList() {
        return this.thumbnailList_;
    }

    public InternalThumbnailParamsOrBuilder getThumbnailListOrBuilder(int i) {
        return this.thumbnailList_.get(i);
    }

    public List<? extends InternalThumbnailParamsOrBuilder> getThumbnailListOrBuilderList() {
        return this.thumbnailList_;
    }

    public static Builder newBuilder(InternalSharedThumbnailParams internalSharedThumbnailParams) {
        return DEFAULT_INSTANCE.createBuilder(internalSharedThumbnailParams);
    }

    public static InternalSharedThumbnailParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedThumbnailParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalSharedThumbnailParams parseFrom(ByteString byteString) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addThumbnailList(int i, InternalThumbnailParams internalThumbnailParams) {
        internalThumbnailParams.getClass();
        ensureThumbnailListIsMutable();
        this.thumbnailList_.add(i, internalThumbnailParams);
    }

    public static InternalSharedThumbnailParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalSharedThumbnailParams parseFrom(byte[] bArr) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalSharedThumbnailParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalSharedThumbnailParams parseFrom(InputStream inputStream) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedThumbnailParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedThumbnailParams parseFrom(CodedInputStream codedInputStream) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalSharedThumbnailParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedThumbnailParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
