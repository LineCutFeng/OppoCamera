package com.heytap.nearx.cloudconfig.bean;

import com.heytap.nearx.cloudconfig.stat.Const;
import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.WireField;
import com.oplus.aiunit.vision.p7i;
import com.oplus.aiunit.vision.q7i;
import com.oplus.aiunit.vision.qa3;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okio.ByteString;

/* compiled from: CheckUpdateConfigItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0002H\u0017J\b\u0010\u0017\u001a\u00020\u0004H\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", Const.CONFIG_CODE, "", "version", "", "unknownFields", "Lokio/ByteString;", "(Ljava/lang/String;Ljava/lang/Integer;Lokio/ByteString;)V", "getConfig_code", "()Ljava/lang/String;", "getVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "equals", "", "other", "", "hashCode", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class CheckUpdateConfigItem extends Message {
    @JvmField
    public static final ProtoAdapter<CheckUpdateConfigItem> ADAPTER;
    public static final Companion Companion;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 1)
    private final String config_code;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 2)
    private final Integer version;

    /* compiled from: CheckUpdateConfigItem.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem$Companion;", "", "()V", "ADAPTER", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        ADAPTER = new ProtoAdapter<CheckUpdateConfigItem>(FieldEncoding.LENGTH_DELIMITED, companion.getClass()) { // from class: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public CheckUpdateConfigItem decode(p7i p7i) {
                Intrinsics.checkParameterIsNotNull(p7i, "reader");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                return new CheckUpdateConfigItem((String) objectRef.element, (Integer) objectRef2.element, WireUtilKt.forEachTag(p7i, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002a: RETURN  
                      (wrap: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem : 0x0027: CONSTRUCTOR  (r0v2 com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem A[REMOVE]) = 
                      (wrap: java.lang.String : 0x0021: CHECK_CAST (r2v4 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x001f: IGET  (r2v3 T A[REMOVE]) = (r2v2 'objectRef' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Integer : 0x0025: CHECK_CAST (r1v2 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x0023: IGET  (r1v1 T A[REMOVE]) = (r1v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: okio.ByteString : 0x0019: INVOKE  (r3v1 okio.ByteString A[REMOVE]) = 
                      (r3v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (wrap: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1 : 0x0016: CONSTRUCTOR  (r0v1 com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1 A[REMOVE]) = 
                      (r2v2 'objectRef' kotlin.jvm.internal.Ref$ObjectRef)
                      (r3v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (r1v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef)
                     call: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1.<init>(kotlin.jvm.internal.Ref$ObjectRef, com.oplus.aiunit.vision.p7i, kotlin.jvm.internal.Ref$ObjectRef):void type: CONSTRUCTOR)
                     type: STATIC call: com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(com.oplus.aiunit.vision.p7i, kotlin.jvm.functions.Function1):okio.ByteString)
                     call: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem.<init>(java.lang.String, java.lang.Integer, okio.ByteString):void type: CONSTRUCTOR)
                     in method: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem, file: classes6.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:711)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:343)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    java.lang.String r2 = "reader"
                    kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r2)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
                    r2.<init>()
                    r0 = 0
                    r2.element = r0
                    kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                    r1.<init>()
                    r1.element = r0
                    com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1 r0 = new com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1
                    r0.<init>(r2, r3, r1)
                    okio.ByteString r3 = com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(r3, r0)
                    com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem r0 = new com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem
                    T r2 = r2.element
                    java.lang.String r2 = (java.lang.String) r2
                    T r1 = r1.element
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    r0.<init>(r2, r1, r3)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem");
            }

            public void encode(q7i q7i, CheckUpdateConfigItem checkUpdateConfigItem) {
                Intrinsics.checkParameterIsNotNull(q7i, "writer");
                Intrinsics.checkParameterIsNotNull(checkUpdateConfigItem, "value");
                ProtoAdapter.STRING.encodeWithTag(q7i, 1, checkUpdateConfigItem.getConfig_code());
                ProtoAdapter.INT32.encodeWithTag(q7i, 2, checkUpdateConfigItem.getVersion());
                q7i.c(checkUpdateConfigItem.unknownFields());
            }

            public int encodedSize(CheckUpdateConfigItem checkUpdateConfigItem) {
                Intrinsics.checkParameterIsNotNull(checkUpdateConfigItem, "value");
                int encodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(2, checkUpdateConfigItem.getVersion()) + ProtoAdapter.STRING.encodedSizeWithTag(1, checkUpdateConfigItem.getConfig_code());
                ByteString unknownFields = checkUpdateConfigItem.unknownFields();
                Intrinsics.checkExpressionValueIsNotNull(unknownFields, "value.unknownFields()");
                return Okio_api_250Kt.sizes(unknownFields) + encodedSizeWithTag;
            }

            public CheckUpdateConfigItem redact(CheckUpdateConfigItem checkUpdateConfigItem) {
                Intrinsics.checkParameterIsNotNull(checkUpdateConfigItem, "value");
                return CheckUpdateConfigItem.copy$default(checkUpdateConfigItem, null, null, ByteString.EMPTY, 3, null);
            }
        };
    }

    public CheckUpdateConfigItem() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CheckUpdateConfigItem copy$default(CheckUpdateConfigItem checkUpdateConfigItem, String str, Integer num, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkUpdateConfigItem.config_code;
        }
        if ((i & 2) != 0) {
            num = checkUpdateConfigItem.version;
        }
        if ((i & 4) != 0) {
            byteString = checkUpdateConfigItem.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "this.unknownFields()");
        }
        return checkUpdateConfigItem.copy(str, num, byteString);
    }

    public final CheckUpdateConfigItem copy(String str, Integer num, ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        return new CheckUpdateConfigItem(str, num, byteString);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckUpdateConfigItem)) {
            return false;
        }
        CheckUpdateConfigItem checkUpdateConfigItem = (CheckUpdateConfigItem) obj;
        if (!Intrinsics.areEqual(unknownFields(), checkUpdateConfigItem.unknownFields()) || !Intrinsics.areEqual(this.config_code, checkUpdateConfigItem.config_code) || !Intrinsics.areEqual(this.version, checkUpdateConfigItem.version)) {
            return false;
        }
        return true;
    }

    public final String getConfig_code() {
        return this.config_code;
    }

    public final Integer getVersion() {
        return this.version;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        String str = this.config_code;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 37;
        Integer num = this.version;
        if (num != null) {
            i3 = num.hashCode();
        }
        int i5 = i4 + i3;
        this.hashCode = i5;
        return i5;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message, java.lang.Object
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.config_code != null) {
            qa3.a(new StringBuilder("config_code="), this.config_code, arrayList);
        }
        if (this.version != null) {
            arrayList.add("version=" + this.version);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "CheckUpdateConfigItem{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ CheckUpdateConfigItem(String str, Integer num, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CheckUpdateConfigItem(String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        this.config_code = str;
        this.version = num;
    }
}
