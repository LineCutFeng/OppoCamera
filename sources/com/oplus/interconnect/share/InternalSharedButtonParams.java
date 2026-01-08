package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes11.dex */
public final class InternalSharedButtonParams extends GeneratedMessageLite<InternalSharedButtonParams, Builder> implements InternalSharedButtonParamsOrBuilder {
    public static final int BUTTONEXTRAS_FIELD_NUMBER = 1;
    private static final InternalSharedButtonParams DEFAULT_INSTANCE;
    private static volatile Parser<InternalSharedButtonParams> PARSER;
    private MapFieldLite<String, String> buttonExtras_ = MapFieldLite.emptyMapField();

    /* renamed from: com.oplus.interconnect.share.InternalSharedButtonParams$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalSharedButtonParams, Builder> implements InternalSharedButtonParamsOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearButtonExtras() {
            copyOnWrite();
            ((InternalSharedButtonParams) this.instance).getMutableButtonExtrasMap().clear();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
        public boolean containsButtonExtras(String str) {
            str.getClass();
            return ((InternalSharedButtonParams) this.instance).getButtonExtrasMap().containsKey(str);
        }

        @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
        @Deprecated
        public Map<String, String> getButtonExtras() {
            return getButtonExtrasMap();
        }

        @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
        public int getButtonExtrasCount() {
            return ((InternalSharedButtonParams) this.instance).getButtonExtrasMap().size();
        }

        @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
        public Map<String, String> getButtonExtrasMap() {
            return Collections.unmodifiableMap(((InternalSharedButtonParams) this.instance).getButtonExtrasMap());
        }

        @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
        public String getButtonExtrasOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> buttonExtrasMap = ((InternalSharedButtonParams) this.instance).getButtonExtrasMap();
            if (buttonExtrasMap.containsKey(str)) {
                return buttonExtrasMap.get(str);
            }
            return str2;
        }

        @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
        public String getButtonExtrasOrThrow(String str) {
            str.getClass();
            Map<String, String> buttonExtrasMap = ((InternalSharedButtonParams) this.instance).getButtonExtrasMap();
            if (buttonExtrasMap.containsKey(str)) {
                return buttonExtrasMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        public Builder putAllButtonExtras(Map<String, String> map) {
            copyOnWrite();
            ((InternalSharedButtonParams) this.instance).getMutableButtonExtrasMap().putAll(map);
            return this;
        }

        public Builder putButtonExtras(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((InternalSharedButtonParams) this.instance).getMutableButtonExtrasMap().put(str, str2);
            return this;
        }

        public Builder removeButtonExtras(String str) {
            str.getClass();
            copyOnWrite();
            ((InternalSharedButtonParams) this.instance).getMutableButtonExtrasMap().remove(str);
            return this;
        }

        private Builder() {
            super(InternalSharedButtonParams.DEFAULT_INSTANCE);
        }
    }

    /* loaded from: classes11.dex */
    public static final class ButtonExtrasDefaultEntryHolder {
        static final MapEntryLite<String, String> defaultEntry;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            defaultEntry = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
        }

        private ButtonExtrasDefaultEntryHolder() {
        }
    }

    static {
        InternalSharedButtonParams internalSharedButtonParams = new InternalSharedButtonParams();
        DEFAULT_INSTANCE = internalSharedButtonParams;
        GeneratedMessageLite.registerDefaultInstance(InternalSharedButtonParams.class, internalSharedButtonParams);
    }

    private InternalSharedButtonParams() {
    }

    public static InternalSharedButtonParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* access modifiers changed from: private */
    public Map<String, String> getMutableButtonExtrasMap() {
        return internalGetMutableButtonExtras();
    }

    private MapFieldLite<String, String> internalGetButtonExtras() {
        return this.buttonExtras_;
    }

    private MapFieldLite<String, String> internalGetMutableButtonExtras() {
        if (!this.buttonExtras_.isMutable()) {
            this.buttonExtras_ = this.buttonExtras_.mutableCopy();
        }
        return this.buttonExtras_;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalSharedButtonParams parseDelimitedFrom(InputStream inputStream) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedButtonParams parseFrom(ByteBuffer byteBuffer) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalSharedButtonParams> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
    public boolean containsButtonExtras(String str) {
        str.getClass();
        return internalGetButtonExtras().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalSharedButtonParams();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"buttonExtras_", ButtonExtrasDefaultEntryHolder.defaultEntry});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalSharedButtonParams> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalSharedButtonParams.class) {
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

    @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
    @Deprecated
    public Map<String, String> getButtonExtras() {
        return getButtonExtrasMap();
    }

    @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
    public int getButtonExtrasCount() {
        return internalGetButtonExtras().size();
    }

    @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
    public Map<String, String> getButtonExtrasMap() {
        return Collections.unmodifiableMap(internalGetButtonExtras());
    }

    @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
    public String getButtonExtrasOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> internalGetButtonExtras = internalGetButtonExtras();
        if (internalGetButtonExtras.containsKey(str)) {
            return internalGetButtonExtras.get(str);
        }
        return str2;
    }

    @Override // com.oplus.interconnect.share.InternalSharedButtonParamsOrBuilder
    public String getButtonExtrasOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> internalGetButtonExtras = internalGetButtonExtras();
        if (internalGetButtonExtras.containsKey(str)) {
            return internalGetButtonExtras.get(str);
        }
        throw new IllegalArgumentException();
    }

    public static Builder newBuilder(InternalSharedButtonParams internalSharedButtonParams) {
        return DEFAULT_INSTANCE.createBuilder(internalSharedButtonParams);
    }

    public static InternalSharedButtonParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedButtonParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalSharedButtonParams parseFrom(ByteString byteString) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static InternalSharedButtonParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalSharedButtonParams parseFrom(byte[] bArr) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalSharedButtonParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalSharedButtonParams parseFrom(InputStream inputStream) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedButtonParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedButtonParams parseFrom(CodedInputStream codedInputStream) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalSharedButtonParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedButtonParams) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
