package com.oplus.interconnect.share;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.oplus.interconnect.share.InternalSharedRecord;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class InternalSharedData extends GeneratedMessageLite<InternalSharedData, Builder> implements InternalSharedDataOrBuilder {
    private static final InternalSharedData DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int PACKAGENAMES_FIELD_NUMBER = 3;
    private static volatile Parser<InternalSharedData> PARSER = null;
    public static final int RECORDS_FIELD_NUMBER = 2;
    private String name_ = "";
    private Internal.ProtobufList<InternalSharedRecord> records_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<String> packageNames_ = GeneratedMessageLite.emptyProtobufList();

    /* renamed from: com.oplus.interconnect.share.InternalSharedData$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<InternalSharedData, Builder> implements InternalSharedDataOrBuilder {
        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public Builder addAllPackageNames(Iterable<String> iterable) {
            copyOnWrite();
            ((InternalSharedData) this.instance).addAllPackageNames(iterable);
            return this;
        }

        public Builder addAllRecords(Iterable<? extends InternalSharedRecord> iterable) {
            copyOnWrite();
            ((InternalSharedData) this.instance).addAllRecords(iterable);
            return this;
        }

        public Builder addPackageNames(String str) {
            copyOnWrite();
            ((InternalSharedData) this.instance).addPackageNames(str);
            return this;
        }

        public Builder addPackageNamesBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedData) this.instance).addPackageNamesBytes(byteString);
            return this;
        }

        public Builder addRecords(InternalSharedRecord internalSharedRecord) {
            copyOnWrite();
            ((InternalSharedData) this.instance).addRecords(internalSharedRecord);
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((InternalSharedData) this.instance).clearName();
            return this;
        }

        public Builder clearPackageNames() {
            copyOnWrite();
            ((InternalSharedData) this.instance).clearPackageNames();
            return this;
        }

        public Builder clearRecords() {
            copyOnWrite();
            ((InternalSharedData) this.instance).clearRecords();
            return this;
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public String getName() {
            return ((InternalSharedData) this.instance).getName();
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public ByteString getNameBytes() {
            return ((InternalSharedData) this.instance).getNameBytes();
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public String getPackageNames(int i) {
            return ((InternalSharedData) this.instance).getPackageNames(i);
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public ByteString getPackageNamesBytes(int i) {
            return ((InternalSharedData) this.instance).getPackageNamesBytes(i);
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public int getPackageNamesCount() {
            return ((InternalSharedData) this.instance).getPackageNamesCount();
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public List<String> getPackageNamesList() {
            return Collections.unmodifiableList(((InternalSharedData) this.instance).getPackageNamesList());
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public InternalSharedRecord getRecords(int i) {
            return ((InternalSharedData) this.instance).getRecords(i);
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public int getRecordsCount() {
            return ((InternalSharedData) this.instance).getRecordsCount();
        }

        @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
        public List<InternalSharedRecord> getRecordsList() {
            return Collections.unmodifiableList(((InternalSharedData) this.instance).getRecordsList());
        }

        public Builder removeRecords(int i) {
            copyOnWrite();
            ((InternalSharedData) this.instance).removeRecords(i);
            return this;
        }

        public Builder setName(String str) {
            copyOnWrite();
            ((InternalSharedData) this.instance).setName(str);
            return this;
        }

        public Builder setNameBytes(ByteString byteString) {
            copyOnWrite();
            ((InternalSharedData) this.instance).setNameBytes(byteString);
            return this;
        }

        public Builder setPackageNames(int i, String str) {
            copyOnWrite();
            ((InternalSharedData) this.instance).setPackageNames(i, str);
            return this;
        }

        public Builder setRecords(int i, InternalSharedRecord internalSharedRecord) {
            copyOnWrite();
            ((InternalSharedData) this.instance).setRecords(i, internalSharedRecord);
            return this;
        }

        private Builder() {
            super(InternalSharedData.DEFAULT_INSTANCE);
        }

        public Builder addRecords(int i, InternalSharedRecord internalSharedRecord) {
            copyOnWrite();
            ((InternalSharedData) this.instance).addRecords(i, internalSharedRecord);
            return this;
        }

        public Builder setRecords(int i, InternalSharedRecord.Builder builder) {
            copyOnWrite();
            ((InternalSharedData) this.instance).setRecords(i, builder.build());
            return this;
        }

        public Builder addRecords(InternalSharedRecord.Builder builder) {
            copyOnWrite();
            ((InternalSharedData) this.instance).addRecords(builder.build());
            return this;
        }

        public Builder addRecords(int i, InternalSharedRecord.Builder builder) {
            copyOnWrite();
            ((InternalSharedData) this.instance).addRecords(i, builder.build());
            return this;
        }
    }

    static {
        InternalSharedData internalSharedData = new InternalSharedData();
        DEFAULT_INSTANCE = internalSharedData;
        GeneratedMessageLite.registerDefaultInstance(InternalSharedData.class, internalSharedData);
    }

    private InternalSharedData() {
    }

    /* access modifiers changed from: private */
    public void addAllPackageNames(Iterable<String> iterable) {
        ensurePackageNamesIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.packageNames_);
    }

    /* access modifiers changed from: private */
    public void addAllRecords(Iterable<? extends InternalSharedRecord> iterable) {
        ensureRecordsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.records_);
    }

    /* access modifiers changed from: private */
    public void addPackageNames(String str) {
        str.getClass();
        ensurePackageNamesIsMutable();
        this.packageNames_.add(str);
    }

    /* access modifiers changed from: private */
    public void addPackageNamesBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensurePackageNamesIsMutable();
        this.packageNames_.add(byteString.toStringUtf8());
    }

    /* access modifiers changed from: private */
    public void addRecords(InternalSharedRecord internalSharedRecord) {
        internalSharedRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.add(internalSharedRecord);
    }

    /* access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* access modifiers changed from: private */
    public void clearPackageNames() {
        this.packageNames_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* access modifiers changed from: private */
    public void clearRecords() {
        this.records_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensurePackageNamesIsMutable() {
        Internal.ProtobufList<String> protobufList = this.packageNames_;
        if (!protobufList.isModifiable()) {
            this.packageNames_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    private void ensureRecordsIsMutable() {
        Internal.ProtobufList<InternalSharedRecord> protobufList = this.records_;
        if (!protobufList.isModifiable()) {
            this.records_ = GeneratedMessageLite.mutableCopy(protobufList);
        }
    }

    public static InternalSharedData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InternalSharedData parseDelimitedFrom(InputStream inputStream) {
        return (InternalSharedData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedData parseFrom(ByteBuffer byteBuffer) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<InternalSharedData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* access modifiers changed from: private */
    public void removeRecords(int i) {
        ensureRecordsIsMutable();
        this.records_.remove(i);
    }

    /* access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* access modifiers changed from: private */
    public void setNameBytes(ByteString byteString) {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.name_ = byteString.toStringUtf8();
    }

    /* access modifiers changed from: private */
    public void setPackageNames(int i, String str) {
        str.getClass();
        ensurePackageNamesIsMutable();
        this.packageNames_.set(i, str);
    }

    /* access modifiers changed from: private */
    public void setRecords(int i, InternalSharedRecord internalSharedRecord) {
        internalSharedRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.set(i, internalSharedRecord);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new InternalSharedData();
            case 2:
                return new Builder(null);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003Ț", new Object[]{"name_", "records_", InternalSharedRecord.class, "packageNames_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<InternalSharedData> parser = PARSER;
                if (parser == null) {
                    synchronized (InternalSharedData.class) {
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

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public String getName() {
        return this.name_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public ByteString getNameBytes() {
        return ByteString.copyFromUtf8(this.name_);
    }

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public String getPackageNames(int i) {
        return this.packageNames_.get(i);
    }

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public ByteString getPackageNamesBytes(int i) {
        return ByteString.copyFromUtf8(this.packageNames_.get(i));
    }

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public int getPackageNamesCount() {
        return this.packageNames_.size();
    }

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public List<String> getPackageNamesList() {
        return this.packageNames_;
    }

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public InternalSharedRecord getRecords(int i) {
        return this.records_.get(i);
    }

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public int getRecordsCount() {
        return this.records_.size();
    }

    @Override // com.oplus.interconnect.share.InternalSharedDataOrBuilder
    public List<InternalSharedRecord> getRecordsList() {
        return this.records_;
    }

    public InternalSharedRecordOrBuilder getRecordsOrBuilder(int i) {
        return this.records_.get(i);
    }

    public List<? extends InternalSharedRecordOrBuilder> getRecordsOrBuilderList() {
        return this.records_;
    }

    public static Builder newBuilder(InternalSharedData internalSharedData) {
        return DEFAULT_INSTANCE.createBuilder(internalSharedData);
    }

    public static InternalSharedData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static InternalSharedData parseFrom(ByteString byteString) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* access modifiers changed from: private */
    public void addRecords(int i, InternalSharedRecord internalSharedRecord) {
        internalSharedRecord.getClass();
        ensureRecordsIsMutable();
        this.records_.add(i, internalSharedRecord);
    }

    public static InternalSharedData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static InternalSharedData parseFrom(byte[] bArr) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static InternalSharedData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static InternalSharedData parseFrom(InputStream inputStream) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static InternalSharedData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static InternalSharedData parseFrom(CodedInputStream codedInputStream) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static InternalSharedData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
        return (InternalSharedData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
