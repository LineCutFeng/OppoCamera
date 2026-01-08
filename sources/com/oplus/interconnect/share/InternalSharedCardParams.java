package com.oplus.interconnect.share;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import com.oplus.interconnect.share.InternalSharedButtonParams;
import com.oplus.interconnect.share.InternalSharedCardContentParams;
import com.oplus.interconnect.share.InternalSharedThumbnailParams;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes11.dex */
public final class InternalSharedCardParams extends GeneratedMessageLite<InternalSharedCardParams, Builder> implements InternalSharedCardParamsOrBuilder {
    public static final int BUTTONPARAMS_FIELD_NUMBER = 7;
    public static final int CARDCONTENTPARAMS_FIELD_NUMBER = 9;
    private static final InternalSharedCardParams DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 5;
    public static final int EXTRAS_FIELD_NUMBER = 6;
    private static volatile Parser<InternalSharedCardParams> PARSER = null;
    public static final int THUMBNAILCONTENTPARAMS_FIELD_NUMBER = 8;
    public static final int TITLEALIGNMENT_FIELD_NUMBER = 10;
    public static final int TITLE_FIELD_NUMBER = 4;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private InternalSharedButtonParams buttonParams_;
    private InternalSharedCardContentParams cardContentParams_;
    private InternalSharedThumbnailParams thumbnailContentParams_;
    private MapFieldLite<String, String> extras_ = MapFieldLite.emptyMapField();
    private String type_ = "";
    private String title_ = "";
    private String description_ = "";
    private String titleAlignment_ = "";

    /* renamed from: com.oplus.interconnect.share.InternalSharedCardParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalSharedCardParams, Builder> implements InternalSharedCardParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearButtonParams() {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).clearButtonParams();
            return this;
        }

        public Builder clearCardContentParams() {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).clearCardContentParams();
            return this;
        }

        public Builder clearDescription() {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).clearDescription();
            return this;
        }

        public Builder clearExtras() {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).getMutableExtrasMap().clear();
            return this;
        }

        public Builder clearThumbnailContentParams() {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).clearThumbnailContentParams();
            return this;
        }

        public Builder clearTitle() {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).clearTitle();
            return this;
        }

        public Builder clearTitleAlignment() {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).clearTitleAlignment();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).clearType();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public boolean containsExtras(String str) {
            str.getClass();
            return ((InternalSharedCardParams) this.instance).getExtrasMap().containsKey(str);
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public InternalSharedButtonParams getButtonParams() {
            return ((InternalSharedCardParams) this.instance).getButtonParams();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public InternalSharedCardContentParams getCardContentParams() {
            return ((InternalSharedCardParams) this.instance).getCardContentParams();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public String getDescription() {
            return ((InternalSharedCardParams) this.instance).getDescription();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public ByteString getDescriptionBytes() {
            return ((InternalSharedCardParams) this.instance).getDescriptionBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        @Deprecated
        public Map<String, String> getExtras() {
            return getExtrasMap();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public int getExtrasCount() {
            return ((InternalSharedCardParams) this.instance).getExtrasMap().size();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public Map<String, String> getExtrasMap() {
            return Collections.unmodifiableMap(((InternalSharedCardParams) this.instance).getExtrasMap());
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public String getExtrasOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> extrasMap = ((InternalSharedCardParams) this.instance).getExtrasMap();
            if (extrasMap.containsKey(str)) {
                return extrasMap.get(str);
            }
            return str2;
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public String getExtrasOrThrow(String str) {
            str.getClass();
            Map<String, String> extrasMap = ((InternalSharedCardParams) this.instance).getExtrasMap();
            if (extrasMap.containsKey(str)) {
                return extrasMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public InternalSharedThumbnailParams getThumbnailContentParams() {
            return ((InternalSharedCardParams) this.instance).getThumbnailContentParams();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public String getTitle() {
            return ((InternalSharedCardParams) this.instance).getTitle();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public String getTitleAlignment() {
            return ((InternalSharedCardParams) this.instance).getTitleAlignment();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public ByteString getTitleAlignmentBytes() {
            return ((InternalSharedCardParams) this.instance).getTitleAlignmentBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public ByteString getTitleBytes() {
            return ((InternalSharedCardParams) this.instance).getTitleBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public String getType() {
            return ((InternalSharedCardParams) this.instance).getType();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public ByteString getTypeBytes() {
            return ((InternalSharedCardParams) this.instance).getTypeBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public boolean hasButtonParams() {
            return ((InternalSharedCardParams) this.instance).hasButtonParams();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public boolean hasCardContentParams() {
            return ((InternalSharedCardParams) this.instance).hasCardContentParams();
        }

        @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
        public boolean hasThumbnailContentParams() {
            return ((InternalSharedCardParams) this.instance).hasThumbnailContentParams();
        }

        public Builder mergeButtonParams(InternalSharedButtonParams internalSharedButtonParams) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).mergeButtonParams(internalSharedButtonParams);
            return this;
        }

        public Builder mergeCardContentParams(InternalSharedCardContentParams internalSharedCardContentParams) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).mergeCardContentParams(internalSharedCardContentParams);
            return this;
        }

        public Builder mergeThumbnailContentParams(InternalSharedThumbnailParams internalSharedThumbnailParams) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).mergeThumbnailContentParams(internalSharedThumbnailParams);
            return this;
        }

        public Builder putAllExtras(Map<String, String> map) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).getMutableExtrasMap().putAll(map);
            return this;
        }

        public Builder putExtras(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).getMutableExtrasMap().put(str, str2);
            return this;
        }

        public Builder removeExtras(String str) {
            str.getClass();
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).getMutableExtrasMap().remove(str);
            return this;
        }

        public Builder setButtonParams(InternalSharedButtonParams internalSharedButtonParams) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setButtonParams(internalSharedButtonParams);
            return this;
        }

        public Builder setCardContentParams(InternalSharedCardContentParams internalSharedCardContentParams) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setCardContentParams(internalSharedCardContentParams);
            return this;
        }

        public Builder setDescription(String str) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setDescription(str);
            return this;
        }

        public Builder setDescriptionBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setDescriptionBytes(byteString);
            return this;
        }

        public Builder setThumbnailContentParams(InternalSharedThumbnailParams internalSharedThumbnailParams) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setThumbnailContentParams(internalSharedThumbnailParams);
            return this;
        }

        public Builder setTitle(String str) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setTitle(str);
            return this;
        }

        public Builder setTitleAlignment(String str) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setTitleAlignment(str);
            return this;
        }

        public Builder setTitleAlignmentBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setTitleAlignmentBytes(byteString);
            return this;
        }

        public Builder setTitleBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setTitleBytes(byteString);
            return this;
        }

        public Builder setType(String str) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setType(str);
            return this;
        }

        public Builder setTypeBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setTypeBytes(byteString);
            return this;
        }

        private Builder() {
            super(InternalSharedCardParams.DEFAULT_INSTANCE);
        }

        public Builder setButtonParams(InternalSharedButtonParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setButtonParams(builder.build());
            return this;
        }

        public Builder setCardContentParams(InternalSharedCardContentParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setCardContentParams(builder.build());
            return this;
        }

        public Builder setThumbnailContentParams(InternalSharedThumbnailParams.Builder builder) {
            copyOnWrite();
            ((InternalSharedCardParams) this.instance).setThumbnailContentParams(builder.build());
            return this;
        }
    }

    /* loaded from: classes11.dex */
    public static final class ExtrasDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            defaultEntry = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
        }

        private ExtrasDefaultEntryHolder() {
        }
    }

    static {
        InternalSharedCardParams internalSharedCardParams = new InternalSharedCardParams();
        DEFAULT_INSTANCE = internalSharedCardParams;
        GeneratedMessageLite.registerDefaultInstance(InternalSharedCardParams.class, internalSharedCardParams);
    }

    private InternalSharedCardParams() {
    }

    /* access modifiers changed from: private */
    public void clearButtonParams() {
        this.buttonParams_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void clearCardContentParams() {
        this.cardContentParams_ = null;
        this.bitField0_ &= -5;
    }

    /* access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    /* access modifiers changed from: private */
    public void clearThumbnailContentParams() {
        this.thumbnailContentParams_ = null;
        this.bitField0_ &= -3;
    }

    /* access modifiers changed from: private */
    public void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    /* access modifiers changed from: private */
    public void clearTitleAlignment() {
        this.titleAlignment_ = getDefaultInstance().getTitleAlignment();
    }

    /* access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    public static InternalSharedCardParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public Map<String, String> getMutableExtrasMap() {
        return internalGetMutableExtras();
    }

    private MapFieldLite<String, String> internalGetExtras() {
        return this.extras_;
    }

    private MapFieldLite<String, String> internalGetMutableExtras() {
        if (!this.extras_.isMutable()) {
            this.extras_ = this.extras_.mutableCopy();
        }
        return this.extras_;
    }

    /* access modifiers changed from: private */
    public void mergeButtonParams(InternalSharedButtonParams internalSharedButtonParams) {
        internalSharedButtonParams.getClass();
        InternalSharedButtonParams internalSharedButtonParams2 = this.buttonParams_;
        if (internalSharedButtonParams2 == null || internalSharedButtonParams2 == InternalSharedButtonParams.getDefaultInstance()) {
            this.buttonParams_ = internalSharedButtonParams;
        } else {
            this.buttonParams_ = InternalSharedButtonParams.newBuilder(this.buttonParams_).mergeFrom((InternalSharedButtonParams.Builder) internalSharedButtonParams).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void mergeCardContentParams(InternalSharedCardContentParams internalSharedCardContentParams) {
        internalSharedCardContentParams.getClass();
        InternalSharedCardContentParams internalSharedCardContentParams2 = this.cardContentParams_;
        if (internalSharedCardContentParams2 == null || internalSharedCardContentParams2 == InternalSharedCardContentParams.getDefaultInstance()) {
            this.cardContentParams_ = internalSharedCardContentParams;
        } else {
            this.cardContentParams_ = InternalSharedCardContentParams.newBuilder(this.cardContentParams_).mergeFrom((InternalSharedCardContentParams.Builder) internalSharedCardContentParams).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void mergeThumbnailContentParams(InternalSharedThumbnailParams internalSharedThumbnailParams) {
        internalSharedThumbnailParams.getClass();
        InternalSharedThumbnailParams internalSharedThumbnailParams2 = this.thumbnailContentParams_;
        if (internalSharedThumbnailParams2 == null || internalSharedThumbnailParams2 == InternalSharedThumbnailParams.getDefaultInstance()) {
            this.thumbnailContentParams_ = internalSharedThumbnailParams;
        } else {
            this.thumbnailContentParams_ = InternalSharedThumbnailParams.newBuilder(this.thumbnailContentParams_).mergeFrom((InternalSharedThumbnailParams.Builder) internalSharedThumbnailParams).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalSharedCardParams parseDelimitedFrom(InputStream inputStream) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedCardParams parseFrom(ByteBuffer byteBuffer) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalSharedCardParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setButtonParams(InternalSharedButtonParams internalSharedButtonParams) {
        internalSharedButtonParams.getClass();
        this.buttonParams_ = internalSharedButtonParams;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setCardContentParams(InternalSharedCardContentParams internalSharedCardContentParams) {
        internalSharedCardContentParams.getClass();
        this.cardContentParams_ = internalSharedCardContentParams;
        this.bitField0_ |= 4;
    }

    /* access modifiers changed from: private */
    public void setDescription(String str) {
        str.getClass();
        this.description_ = str;
    }

    /* access modifiers changed from: private */
    public void setDescriptionBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.description_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setThumbnailContentParams(InternalSharedThumbnailParams internalSharedThumbnailParams) {
        internalSharedThumbnailParams.getClass();
        this.thumbnailContentParams_ = internalSharedThumbnailParams;
        this.bitField0_ |= 2;
    }

    /* access modifiers changed from: private */
    public void setTitle(String str) {
        str.getClass();
        this.title_ = str;
    }

    /* access modifiers changed from: private */
    public void setTitleAlignment(String str) {
        str.getClass();
        this.titleAlignment_ = str;
    }

    /* access modifiers changed from: private */
    public void setTitleAlignmentBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.titleAlignment_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setTitleBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.title_ = byteString.toStringUtf8();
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

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public boolean containsExtras(String str) {
        str.getClass();
        return internalGetExtras().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalSharedCardParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\n\b\u0001\u0000\u0000\u0001Ȉ\u0004Ȉ\u0005Ȉ\u00062\u0007ဉ\u0000\bဉ\u0001\tဉ\u0002\nȈ", new Object[]{"bitField0_", "type_", "title_", "description_", "extras_", ExtrasDefaultEntryHolder.defaultEntry, "buttonParams_", "thumbnailContentParams_", "cardContentParams_", "titleAlignment_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalSharedCardParams> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalSharedCardParams.class) {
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

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public InternalSharedButtonParams getButtonParams() {
        InternalSharedButtonParams internalSharedButtonParams = this.buttonParams_;
        if (internalSharedButtonParams == null) {
            return InternalSharedButtonParams.getDefaultInstance();
        }
        return internalSharedButtonParams;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public InternalSharedCardContentParams getCardContentParams() {
        InternalSharedCardContentParams internalSharedCardContentParams = this.cardContentParams_;
        if (internalSharedCardContentParams == null) {
            return InternalSharedCardContentParams.getDefaultInstance();
        }
        return internalSharedCardContentParams;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public String getDescription() {
        return this.description_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public ByteString getDescriptionBytes() {
        return ByteString.copyFromUtf8(this.description_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    @Deprecated
    public Map<String, String> getExtras() {
        return getExtrasMap();
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public int getExtrasCount() {
        return internalGetExtras().size();
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public Map<String, String> getExtrasMap() {
        return Collections.unmodifiableMap(internalGetExtras());
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public String getExtrasOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> internalGetExtras = internalGetExtras();
        if (internalGetExtras.containsKey(str)) {
            return internalGetExtras.get(str);
        }
        return str2;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public String getExtrasOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> internalGetExtras = internalGetExtras();
        if (internalGetExtras.containsKey(str)) {
            return internalGetExtras.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public InternalSharedThumbnailParams getThumbnailContentParams() {
        InternalSharedThumbnailParams internalSharedThumbnailParams = this.thumbnailContentParams_;
        if (internalSharedThumbnailParams == null) {
            return InternalSharedThumbnailParams.getDefaultInstance();
        }
        return internalSharedThumbnailParams;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public String getTitle() {
        return this.title_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public String getTitleAlignment() {
        return this.titleAlignment_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public ByteString getTitleAlignmentBytes() {
        return ByteString.copyFromUtf8(this.titleAlignment_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public ByteString getTitleBytes() {
        return ByteString.copyFromUtf8(this.title_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public String getType() {
        return this.type_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public ByteString getTypeBytes() {
        return ByteString.copyFromUtf8(this.type_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public boolean hasButtonParams() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public boolean hasCardContentParams() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.interconnect.share.InternalSharedCardParamsOrBuilder
    public boolean hasThumbnailContentParams() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public static Builder newBuilder(InternalSharedCardParams internalSharedCardParams) {
        return DEFAULT_INSTANCE.createBuilder(internalSharedCardParams);
    }

    public static InternalSharedCardParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedCardParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalSharedCardParams parseFrom(ByteString byteString) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalSharedCardParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalSharedCardParams parseFrom(byte[] bArr) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalSharedCardParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalSharedCardParams parseFrom(InputStream inputStream) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedCardParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedCardParams parseFrom(CodedInputStream codedInputStream) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalSharedCardParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedCardParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
