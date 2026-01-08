package com.oplus.interconnect.share;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.oplus.interconnect.share.InternalShareAgentClient;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class ShareAgentEvent extends GeneratedMessageLite<ShareAgentEvent, Builder> implements ShareAgentEventOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 2;
    private static final ShareAgentEvent DEFAULT_INSTANCE;
    private static volatile Parser<ShareAgentEvent> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private InternalShareAgentClient client_;
    private int type_;

    /* renamed from: com.oplus.interconnect.share.ShareAgentEvent$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<ShareAgentEvent, Builder> implements ShareAgentEventOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder clearClient() {
            copyOnWrite();
            ((ShareAgentEvent) this.instance).clearClient();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((ShareAgentEvent) this.instance).clearType();
            return this;
        }

        @Override // com.oplus.interconnect.share.ShareAgentEventOrBuilder
        public InternalShareAgentClient getClient() {
            return ((ShareAgentEvent) this.instance).getClient();
        }

        @Override // com.oplus.interconnect.share.ShareAgentEventOrBuilder
        public EventType getType() {
            return ((ShareAgentEvent) this.instance).getType();
        }

        @Override // com.oplus.interconnect.share.ShareAgentEventOrBuilder
        public int getTypeValue() {
            return ((ShareAgentEvent) this.instance).getTypeValue();
        }

        @Override // com.oplus.interconnect.share.ShareAgentEventOrBuilder
        public boolean hasClient() {
            return ((ShareAgentEvent) this.instance).hasClient();
        }

        public Builder mergeClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((ShareAgentEvent) this.instance).mergeClient(internalShareAgentClient);
            return this;
        }

        public Builder setClient(InternalShareAgentClient internalShareAgentClient) {
            copyOnWrite();
            ((ShareAgentEvent) this.instance).setClient(internalShareAgentClient);
            return this;
        }

        public Builder setType(EventType eventType) {
            copyOnWrite();
            ((ShareAgentEvent) this.instance).setType(eventType);
            return this;
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((ShareAgentEvent) this.instance).setTypeValue(i);
            return this;
        }

        private Builder() {
            super(ShareAgentEvent.DEFAULT_INSTANCE);
        }

        public Builder setClient(InternalShareAgentClient.Builder builder) {
            copyOnWrite();
            ((ShareAgentEvent) this.instance).setClient(builder.build());
            return this;
        }
    }

    /* loaded from: classes11.dex */
    public enum EventType implements Internal.EnumLite {
        UNKNOWN(0),
        AGENT_FOUND(1),
        UNRECOGNIZED(-1);
        
        public static final int AGENT_FOUND_VALUE = 1;
        public static final int UNKNOWN_VALUE = 0;
        private static final Internal.EnumLiteMap<EventType> internalValueMap = new Internal.EnumLiteMap<EventType>() { // from class: com.oplus.interconnect.share.ShareAgentEvent.EventType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public EventType findValueByNumber(int i) {
                return EventType.forNumber(i);
            }
        };
        private final int value;

        /* loaded from: classes11.dex */
        public static final class EventTypeVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new EventTypeVerifier();

            private EventTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i) {
                if (EventType.forNumber(i) != null) {
                    return true;
                }
                return false;
            }
        }

        EventType(int i) {
            this.value = i;
        }

        public static EventType forNumber(int i) {
            if (i == 0) {
                return UNKNOWN;
            }
            if (i != 1) {
                return null;
            }
            return AGENT_FOUND;
        }

        public static Internal.EnumLiteMap<EventType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return EventTypeVerifier.INSTANCE;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static EventType valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        ShareAgentEvent shareAgentEvent = new ShareAgentEvent();
        DEFAULT_INSTANCE = shareAgentEvent;
        GeneratedMessageLite.registerDefaultInstance(ShareAgentEvent.class, shareAgentEvent);
    }

    private ShareAgentEvent() {
    }

    /* access modifiers changed from: private */
    public void clearClient() {
        this.client_ = null;
        this.bitField0_ &= -2;
    }

    /* access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    public static ShareAgentEvent getDefaultInstance() {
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

    public static ShareAgentEvent parseDelimitedFrom(InputStream inputStream) {
        return (ShareAgentEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ShareAgentEvent parseFrom(ByteBuffer byteBuffer) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<ShareAgentEvent> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void setClient(InternalShareAgentClient internalShareAgentClient) {
        internalShareAgentClient.getClass();
        this.client_ = internalShareAgentClient;
        this.bitField0_ |= 1;
    }

    /* access modifiers changed from: private */
    public void setType(EventType eventType) {
        this.type_ = eventType.getNumber();
    }

    /* access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ShareAgentEvent();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000", new Object[]{"bitField0_", "type_", "client_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ShareAgentEvent> parser = PARSER;
                if (parser == null) {
                    synchronized (ShareAgentEvent.class) {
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

    @Override // com.oplus.interconnect.share.ShareAgentEventOrBuilder
    public InternalShareAgentClient getClient() {
        InternalShareAgentClient internalShareAgentClient = this.client_;
        if (internalShareAgentClient == null) {
            return InternalShareAgentClient.getDefaultInstance();
        }
        return internalShareAgentClient;
    }

    @Override // com.oplus.interconnect.share.ShareAgentEventOrBuilder
    public EventType getType() {
        EventType forNumber = EventType.forNumber(this.type_);
        if (forNumber == null) {
            return EventType.UNRECOGNIZED;
        }
        return forNumber;
    }

    @Override // com.oplus.interconnect.share.ShareAgentEventOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.oplus.interconnect.share.ShareAgentEventOrBuilder
    public boolean hasClient() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    public static Builder newBuilder(ShareAgentEvent shareAgentEvent) {
        return DEFAULT_INSTANCE.createBuilder(shareAgentEvent);
    }

    public static ShareAgentEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareAgentEvent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ShareAgentEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static ShareAgentEvent parseFrom(ByteString byteString) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static ShareAgentEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static ShareAgentEvent parseFrom(byte[] bArr) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ShareAgentEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static ShareAgentEvent parseFrom(InputStream inputStream) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ShareAgentEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static ShareAgentEvent parseFrom(CodedInputStream codedInputStream) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static ShareAgentEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (ShareAgentEvent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
