package com.oplus.cardwidget.proto;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.WireFormat;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.xr4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes7.dex */
public final class CardActionProto extends GeneratedMessageV3 implements CardActionProtoOrBuilder {
    public static final int ACTION_FIELD_NUMBER = 4;
    public static final int CARDID_FIELD_NUMBER = 2;
    public static final int CARDTYPE_FIELD_NUMBER = 1;
    public static final int HOSTID_FIELD_NUMBER = 3;
    public static final int PARAM_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int action_;
    private int bitField0_;
    private int cardId_;
    private int cardType_;
    private int hostId_;
    private byte memoizedIsInitialized;
    private MapField<String, String> param_;
    private static final CardActionProto DEFAULT_INSTANCE = new CardActionProto();
    @Deprecated
    public static final Parser<CardActionProto> PARSER = new AbstractParser<CardActionProto>() { // from class: com.oplus.cardwidget.proto.CardActionProto.1
        @Override // com.google.protobuf.Parser
        public CardActionProto parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return new CardActionProto(codedInputStream, extensionRegistryLite);
        }
    };

    /* loaded from: classes7.dex */
    public enum ACTION implements ProtocolMessageEnum {
        CLICK(1),
        LIFE_CIRCLE(2),
        EXPOSED_STATE(3),
        INVALIDATE(4);
        
        public static final int CLICK_VALUE = 1;
        public static final int EXPOSED_STATE_VALUE = 3;
        public static final int INVALIDATE_VALUE = 4;
        public static final int LIFE_CIRCLE_VALUE = 2;
        private final int value;
        private static final Internal.EnumLiteMap<ACTION> internalValueMap = new Internal.EnumLiteMap<ACTION>() { // from class: com.oplus.cardwidget.proto.CardActionProto.ACTION.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ACTION findValueByNumber(int i) {
                return ACTION.forNumber(i);
            }
        };
        private static final ACTION[] VALUES = values();

        ACTION(int i) {
            this.value = i;
        }

        public static ACTION forNumber(int i) {
            if (i == 1) {
                return CLICK;
            }
            if (i == 2) {
                return LIFE_CIRCLE;
            }
            if (i == 3) {
                return EXPOSED_STATE;
            }
            if (i != 4) {
                return null;
            }
            return INVALIDATE;
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return CardActionProto.getDescriptor().getEnumTypes().get(0);
        }

        public static Internal.EnumLiteMap<ACTION> internalGetValueMap() {
            return internalValueMap;
        }

        @Deprecated
        public static ACTION valueOf(int i) {
            return forNumber(i);
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.ProtocolMessageEnum, com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        @Override // com.google.protobuf.ProtocolMessageEnum
        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            return getDescriptor().getValues().get(ordinal());
        }

        public static ACTION valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() == getDescriptor()) {
                return VALUES[enumValueDescriptor.getIndex()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    /* loaded from: classes7.dex */
    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CardActionProtoOrBuilder {
        private int action_;
        private int bitField0_;
        private int cardId_;
        private int cardType_;
        private int hostId_;
        private MapField<String, String> param_;

        private Builder() {
            maybeForceBuilderInitialization();
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CardAction.internal_static_com_oplus_cardwidget_proto_CardActionProto_descriptor;
        }

        private MapField<String, String> internalGetMutableParam() {
            onChanged();
            if (this.param_ == null) {
                this.param_ = MapField.newMapField(ParamDefaultEntryHolder.defaultEntry);
            }
            if (!this.param_.isMutable()) {
                this.param_ = this.param_.copy();
            }
            return this.param_;
        }

        private MapField<String, String> internalGetParam() {
            MapField<String, String> mapField = this.param_;
            if (mapField == null) {
                return MapField.emptyMapField(ParamDefaultEntryHolder.defaultEntry);
            }
            return mapField;
        }

        private void maybeForceBuilderInitialization() {
            boolean unused = GeneratedMessageV3.alwaysUseFieldBuilders;
        }

        public Builder clearAction() {
            this.bitField0_ &= -9;
            this.action_ = 0;
            onChanged();
            return this;
        }

        public Builder clearCardId() {
            this.bitField0_ &= -3;
            this.cardId_ = 0;
            onChanged();
            return this;
        }

        public Builder clearCardType() {
            this.bitField0_ &= -2;
            this.cardType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearHostId() {
            this.bitField0_ &= -5;
            this.hostId_ = 0;
            onChanged();
            return this;
        }

        public Builder clearParam() {
            internalGetMutableParam().getMutableMap().clear();
            return this;
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public boolean containsParam(String str) {
            str.getClass();
            return internalGetParam().getMap().containsKey(str);
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public int getAction() {
            return this.action_;
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public int getCardId() {
            return this.cardId_;
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public int getCardType() {
            return this.cardType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CardAction.internal_static_com_oplus_cardwidget_proto_CardActionProto_descriptor;
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public int getHostId() {
            return this.hostId_;
        }

        @Deprecated
        public Map<String, String> getMutableParam() {
            return internalGetMutableParam().getMutableMap();
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        @Deprecated
        public Map<String, String> getParam() {
            return getParamMap();
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public int getParamCount() {
            return internalGetParam().getMap().size();
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public Map<String, String> getParamMap() {
            return internalGetParam().getMap();
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public String getParamOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> map = internalGetParam().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            return str2;
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public String getParamOrThrow(String str) {
            str.getClass();
            Map<String, String> map = internalGetParam().getMap();
            if (map.containsKey(str)) {
                return map.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public boolean hasAction() {
            if ((this.bitField0_ & 8) != 0) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public boolean hasCardId() {
            if ((this.bitField0_ & 2) != 0) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public boolean hasCardType() {
            if ((this.bitField0_ & 1) != 0) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
        public boolean hasHostId() {
            if ((this.bitField0_ & 4) != 0) {
                return true;
            }
            return false;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CardAction.internal_static_com_oplus_cardwidget_proto_CardActionProto_fieldAccessorTable.ensureFieldAccessorsInitialized(CardActionProto.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public MapField internalGetMapField(int i) {
            if (i == 5) {
                return internalGetParam();
            }
            throw new RuntimeException(bic.a("Invalid map field number: ", i));
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public MapField internalGetMutableMapField(int i) {
            if (i == 5) {
                return internalGetMutableParam();
            }
            throw new RuntimeException(bic.a("Invalid map field number: ", i));
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            if (hasCardType() && hasCardId() && hasHostId() && hasAction()) {
                return true;
            }
            return false;
        }

        public Builder putAllParam(Map<String, String> map) {
            internalGetMutableParam().getMutableMap().putAll(map);
            return this;
        }

        public Builder putParam(String str, String str2) {
            str.getClass();
            str2.getClass();
            internalGetMutableParam().getMutableMap().put(str, str2);
            return this;
        }

        public Builder removeParam(String str) {
            str.getClass();
            internalGetMutableParam().getMutableMap().remove(str);
            return this;
        }

        public Builder setAction(int i) {
            this.bitField0_ |= 8;
            this.action_ = i;
            onChanged();
            return this;
        }

        public Builder setCardId(int i) {
            this.bitField0_ |= 2;
            this.cardId_ = i;
            onChanged();
            return this;
        }

        public Builder setCardType(int i) {
            this.bitField0_ |= 1;
            this.cardType_ = i;
            onChanged();
            return this;
        }

        public Builder setHostId(int i) {
            this.bitField0_ |= 4;
            this.hostId_ = i;
            onChanged();
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.addRepeatedField(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CardActionProto build() {
            CardActionProto buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) buildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CardActionProto buildPartial() {
            int i;
            CardActionProto cardActionProto = new CardActionProto(this);
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                cardActionProto.cardType_ = this.cardType_;
                i = 1;
            } else {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                cardActionProto.cardId_ = this.cardId_;
                i |= 2;
            }
            if ((i2 & 4) != 0) {
                cardActionProto.hostId_ = this.hostId_;
                i |= 4;
            }
            if ((i2 & 8) != 0) {
                cardActionProto.action_ = this.action_;
                i |= 8;
            }
            cardActionProto.param_ = internalGetParam();
            cardActionProto.param_.makeImmutable();
            cardActionProto.bitField0_ = i;
            onBuilt();
            return cardActionProto;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
            return (Builder) super.clearField(fieldDescriptor);
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        /* renamed from: getDefaultInstanceForType */
        public CardActionProto mo40getDefaultInstanceForType() {
            return CardActionProto.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
            return (Builder) super.setField(fieldDescriptor, obj);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public Builder setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
            return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        /* renamed from: setUnknownFields */
        public final Builder mo43setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mo43setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
            return (Builder) super.clearOneof(oneofDescriptor);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        /* renamed from: mergeUnknownFields */
        public final Builder mo42mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mo42mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.cardType_ = 0;
            this.cardId_ = 0;
            this.hostId_ = 0;
            this.action_ = 0;
            this.bitField0_ = this.bitField0_ & -2 & -3 & -5 & -9;
            internalGetMutableParam().clear();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, java.lang.Object, com.google.protobuf.Message.Builder
        public Builder clone() {
            return (Builder) super.clone();
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0021  */
        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.oplus.cardwidget.proto.CardActionProto.Builder mergeFrom(com.google.protobuf.CodedInputStream r3, com.google.protobuf.ExtensionRegistryLite r4) {
            /*
                r2 = this;
                r0 = 0
                com.google.protobuf.Parser<com.oplus.cardwidget.proto.CardActionProto> r1 = com.oplus.cardwidget.proto.CardActionProto.PARSER     // Catch: InvalidProtocolBufferException -> 0x0011, all -> 0x000f
                java.lang.Object r3 = r1.parsePartialFrom(r3, r4)     // Catch: InvalidProtocolBufferException -> 0x0011, all -> 0x000f
                com.oplus.cardwidget.proto.CardActionProto r3 = (com.oplus.cardwidget.proto.CardActionProto) r3     // Catch: InvalidProtocolBufferException -> 0x0011, all -> 0x000f
                if (r3 == 0) goto L_0x000e
                r2.mergeFrom(r3)
            L_0x000e:
                return r2
            L_0x000f:
                r3 = move-exception
                goto L_0x001f
            L_0x0011:
                r3 = move-exception
                com.google.protobuf.MessageLite r4 = r3.getUnfinishedMessage()     // Catch: all -> 0x000f
                com.oplus.cardwidget.proto.CardActionProto r4 = (com.oplus.cardwidget.proto.CardActionProto) r4     // Catch: all -> 0x000f
                java.io.IOException r3 = r3.unwrapIOException()     // Catch: all -> 0x001d
                throw r3     // Catch: all -> 0x001d
            L_0x001d:
                r3 = move-exception
                r0 = r4
            L_0x001f:
                if (r0 == 0) goto L_0x0024
                r2.mergeFrom(r0)
            L_0x0024:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.cardwidget.proto.CardActionProto.Builder.mergeFrom(com.google.protobuf.CodedInputStream, com.google.protobuf.ExtensionRegistryLite):com.oplus.cardwidget.proto.CardActionProto$Builder");
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        /* renamed from: mergeFrom */
        public Builder mo41mergeFrom(Message message) {
            if (message instanceof CardActionProto) {
                return mergeFrom((CardActionProto) message);
            }
            super.mo41mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CardActionProto cardActionProto) {
            if (cardActionProto == CardActionProto.getDefaultInstance()) {
                return this;
            }
            if (cardActionProto.hasCardType()) {
                setCardType(cardActionProto.getCardType());
            }
            if (cardActionProto.hasCardId()) {
                setCardId(cardActionProto.getCardId());
            }
            if (cardActionProto.hasHostId()) {
                setHostId(cardActionProto.getHostId());
            }
            if (cardActionProto.hasAction()) {
                setAction(cardActionProto.getAction());
            }
            internalGetMutableParam().mergeFrom(cardActionProto.internalGetParam());
            mo42mergeUnknownFields(((GeneratedMessageV3) cardActionProto).unknownFields);
            onChanged();
            return this;
        }
    }

    /* loaded from: classes7.dex */
    public static final class ParamDefaultEntryHolder {
        static final MapEntry<String, String> defaultEntry;

        static {
            Descriptors.Descriptor descriptor = CardAction.internal_static_com_oplus_cardwidget_proto_CardActionProto_ParamEntry_descriptor;
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            defaultEntry = MapEntry.newDefaultInstance(descriptor, fieldType, "", fieldType, "");
        }

        private ParamDefaultEntryHolder() {
        }
    }

    private CardActionProto() {
        this.memoizedIsInitialized = -1;
    }

    public static CardActionProto getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CardAction.internal_static_com_oplus_cardwidget_proto_CardActionProto_descriptor;
    }

    /* access modifiers changed from: private */
    public MapField<String, String> internalGetParam() {
        MapField<String, String> mapField = this.param_;
        if (mapField == null) {
            return MapField.emptyMapField(ParamDefaultEntryHolder.defaultEntry);
        }
        return mapField;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CardActionProto parseDelimitedFrom(InputStream inputStream) {
        return (CardActionProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CardActionProto parseFrom(ByteString byteString) {
        return PARSER.parseFrom(byteString);
    }

    public static Parser<CardActionProto> parser() {
        return PARSER;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public boolean containsParam(String str) {
        str.getClass();
        return internalGetParam().getMap().containsKey(str);
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message, java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CardActionProto)) {
            return super.equals(obj);
        }
        CardActionProto cardActionProto = (CardActionProto) obj;
        if (hasCardType() != cardActionProto.hasCardType()) {
            return false;
        }
        if ((hasCardType() && getCardType() != cardActionProto.getCardType()) || hasCardId() != cardActionProto.hasCardId()) {
            return false;
        }
        if ((hasCardId() && getCardId() != cardActionProto.getCardId()) || hasHostId() != cardActionProto.hasHostId()) {
            return false;
        }
        if ((hasHostId() && getHostId() != cardActionProto.getHostId()) || hasAction() != cardActionProto.hasAction()) {
            return false;
        }
        if ((!hasAction() || getAction() == cardActionProto.getAction()) && internalGetParam().equals(cardActionProto.internalGetParam()) && this.unknownFields.equals(cardActionProto.unknownFields)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public int getAction() {
        return this.action_;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public int getCardId() {
        return this.cardId_;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public int getCardType() {
        return this.cardType_;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public int getHostId() {
        return this.hostId_;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    @Deprecated
    public Map<String, String> getParam() {
        return getParamMap();
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public int getParamCount() {
        return internalGetParam().getMap().size();
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public Map<String, String> getParamMap() {
        return internalGetParam().getMap();
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public String getParamOrDefault(String str, String str2) {
        str.getClass();
        Map<String, String> map = internalGetParam().getMap();
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return str2;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public String getParamOrThrow(String str) {
        str.getClass();
        Map<String, String> map = internalGetParam().getMap();
        if (map.containsKey(str)) {
            return map.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<CardActionProto> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        if ((this.bitField0_ & 1) != 0) {
            i2 = 0 + CodedOutputStream.computeInt32Size(1, this.cardType_);
        }
        if ((this.bitField0_ & 2) != 0) {
            i2 += CodedOutputStream.computeInt32Size(2, this.cardId_);
        }
        if ((this.bitField0_ & 4) != 0) {
            i2 += CodedOutputStream.computeInt32Size(3, this.hostId_);
        }
        if ((this.bitField0_ & 8) != 0) {
            i2 += CodedOutputStream.computeInt32Size(4, this.action_);
        }
        for (Map.Entry<String, String> entry : internalGetParam().getMap().entrySet()) {
            i2 += CodedOutputStream.computeMessageSize(5, ParamDefaultEntryHolder.defaultEntry.newBuilderForType().setKey(entry.getKey()).setValue(entry.getValue()).build());
        }
        int serializedSize = this.unknownFields.getSerializedSize() + i2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder
    public final UnknownFieldSet getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public boolean hasAction() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public boolean hasCardId() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public boolean hasCardType() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.cardwidget.proto.CardActionProtoOrBuilder
    public boolean hasHostId() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message, java.lang.Object
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = getDescriptor().hashCode() + 779;
        if (hasCardType()) {
            hashCode = xr4.a(hashCode, 37, 1, 53) + getCardType();
        }
        if (hasCardId()) {
            hashCode = xr4.a(hashCode, 37, 2, 53) + getCardId();
        }
        if (hasHostId()) {
            hashCode = xr4.a(hashCode, 37, 3, 53) + getHostId();
        }
        if (hasAction()) {
            hashCode = xr4.a(hashCode, 37, 4, 53) + getAction();
        }
        if (!internalGetParam().getMap().isEmpty()) {
            hashCode = xr4.a(hashCode, 37, 5, 53) + internalGetParam().hashCode();
        }
        int hashCode2 = this.unknownFields.hashCode() + (hashCode * 29);
        this.memoizedHashCode = hashCode2;
        return hashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CardAction.internal_static_com_oplus_cardwidget_proto_CardActionProto_fieldAccessorTable.ensureFieldAccessorsInitialized(CardActionProto.class, Builder.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public MapField internalGetMapField(int i) {
        if (i == 5) {
            return internalGetParam();
        }
        throw new RuntimeException(bic.a("Invalid map field number: ", i));
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        if (!hasCardType()) {
            this.memoizedIsInitialized = 0;
            return false;
        } else if (!hasCardId()) {
            this.memoizedIsInitialized = 0;
            return false;
        } else if (!hasHostId()) {
            this.memoizedIsInitialized = 0;
            return false;
        } else if (!hasAction()) {
            this.memoizedIsInitialized = 0;
            return false;
        } else {
            this.memoizedIsInitialized = 1;
            return true;
        }
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new CardActionProto();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) {
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeInt32(1, this.cardType_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeInt32(2, this.cardId_);
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeInt32(3, this.hostId_);
        }
        if ((this.bitField0_ & 8) != 0) {
            codedOutputStream.writeInt32(4, this.action_);
        }
        GeneratedMessageV3.serializeStringMapTo(codedOutputStream, internalGetParam(), ParamDefaultEntryHolder.defaultEntry, 5);
        this.unknownFields.writeTo(codedOutputStream);
    }

    private CardActionProto(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        this();
        extensionRegistryLite.getClass();
        UnknownFieldSet.Builder newBuilder = UnknownFieldSet.newBuilder();
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            try {
                try {
                    int readTag = codedInputStream.readTag();
                    if (readTag != 0) {
                        if (readTag == 8) {
                            this.bitField0_ |= 1;
                            this.cardType_ = codedInputStream.readInt32();
                        } else if (readTag == 16) {
                            this.bitField0_ |= 2;
                            this.cardId_ = codedInputStream.readInt32();
                        } else if (readTag == 24) {
                            this.bitField0_ |= 4;
                            this.hostId_ = codedInputStream.readInt32();
                        } else if (readTag == 32) {
                            this.bitField0_ |= 8;
                            this.action_ = codedInputStream.readInt32();
                        } else if (readTag == 42) {
                            if (!z2 || !true) {
                                this.param_ = MapField.newMapField(ParamDefaultEntryHolder.defaultEntry);
                                z2 |= true;
                            }
                            MapEntry mapEntry = (MapEntry) codedInputStream.readMessage(ParamDefaultEntryHolder.defaultEntry.getParserForType(), extensionRegistryLite);
                            this.param_.getMutableMap().put((String) mapEntry.getKey(), (String) mapEntry.getValue());
                        } else if (!parseUnknownField(codedInputStream, newBuilder, extensionRegistryLite, readTag)) {
                        }
                    }
                    z = true;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(this);
                } catch (IOException e2) {
                    throw new InvalidProtocolBufferException(e2).setUnfinishedMessage(this);
                }
            } finally {
                this.unknownFields = newBuilder.build();
                makeExtensionsImmutable();
            }
        }
    }

    public static Builder newBuilder(CardActionProto cardActionProto) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(cardActionProto);
    }

    public static CardActionProto parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardActionProto) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CardActionProto parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    public static CardActionProto parseFrom(CodedInputStream codedInputStream) {
        return (CardActionProto) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    /* renamed from: getDefaultInstanceForType */
    public CardActionProto mo40getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    private CardActionProto(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = -1;
    }

    public static CardActionProto parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardActionProto) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CardActionProto parseFrom(InputStream inputStream) {
        return (CardActionProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static CardActionProto parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (CardActionProto) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CardActionProto parseFrom(ByteBuffer byteBuffer) {
        return PARSER.parseFrom(byteBuffer);
    }

    public static CardActionProto parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CardActionProto parseFrom(byte[] bArr) {
        return PARSER.parseFrom(bArr);
    }

    public static CardActionProto parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }
}
