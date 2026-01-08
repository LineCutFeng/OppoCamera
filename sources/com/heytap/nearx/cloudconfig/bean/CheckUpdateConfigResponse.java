package com.heytap.nearx.cloudconfig.bean;

import com.baidu.mapapi.SDKInitializer;
import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.WireField;
import com.oplus.aiunit.vision.p7i;
import com.oplus.aiunit.vision.q7i;
import com.oplus.aiunit.vision.qa3;
import com.oplus.aiunit.vision.ra3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okio.ByteString;

/* compiled from: CheckUpdateConfigResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fBC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJI\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\b\u0010\u001d\u001a\u00020\u0002H\u0017J\b\u0010\u001e\u001a\u00020\tH\u0016R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000f¨\u0006 "}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, "", "item_list", "", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "product_id", "", "product_max_version", "unknownFields", "Lokio/ByteString;", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lokio/ByteString;)V", "getError_code", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItem_list", "()Ljava/util/List;", "getProduct_id", "()Ljava/lang/String;", "getProduct_max_version", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "equals", "", "other", "", "hashCode", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class CheckUpdateConfigResponse extends Message {
    @JvmField
    public static final ProtoAdapter<CheckUpdateConfigResponse> ADAPTER;
    public static final Companion Companion;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 1)
    private final Integer error_code;
    @WireField(adapter = "com.heytap.nearx.cloudconfig.bean.UpdateConfigItem#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    private final List<UpdateConfigItem> item_list;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 3)
    private final String product_id;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 4)
    private final Integer product_max_version;

    /* compiled from: CheckUpdateConfigResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse$Companion;", "", "()V", "ADAPTER", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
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
        ADAPTER = new ProtoAdapter<CheckUpdateConfigResponse>(FieldEncoding.LENGTH_DELIMITED, companion.getClass()) { // from class: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public CheckUpdateConfigResponse decode(p7i p7i) {
                Intrinsics.checkParameterIsNotNull(p7i, "reader");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                ArrayList arrayList = new ArrayList();
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = null;
                return new CheckUpdateConfigResponse((Integer) objectRef.element, arrayList, (String) objectRef2.element, (Integer) objectRef3.element, WireUtilKt.forEachTag(p7i, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0045: RETURN  
                      (wrap: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse : 0x0042: CONSTRUCTOR  (r0v2 com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse A[REMOVE]) = 
                      (wrap: java.lang.Integer : 0x0034: CHECK_CAST (r2v2 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x0031: IGET  (r10v3 T A[REMOVE]) = (r10v2 'objectRef' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (r6v0 'arrayList' java.util.ArrayList)
                      (wrap: java.lang.String : 0x0039: CHECK_CAST (r4v2 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0036: IGET  (r10v4 T A[REMOVE]) = (r7v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Integer : 0x003e: CHECK_CAST (r5v2 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x003b: IGET  (r10v5 T A[REMOVE]) = (r8v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: okio.ByteString : 0x002b: INVOKE  (r11v1 okio.ByteString A[REMOVE]) = 
                      (r11v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (wrap: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1$decode$unknownFields$1 : 0x0028: CONSTRUCTOR  (r9v0 com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1$decode$unknownFields$1 A[REMOVE]) = 
                      (r10v2 'objectRef' kotlin.jvm.internal.Ref$ObjectRef)
                      (r11v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (r6v0 'arrayList' java.util.ArrayList)
                      (r7v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef)
                      (r8v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef)
                     call: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1$decode$unknownFields$1.<init>(kotlin.jvm.internal.Ref$ObjectRef, com.oplus.aiunit.vision.p7i, java.util.List, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef):void type: CONSTRUCTOR)
                     type: STATIC call: com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(com.oplus.aiunit.vision.p7i, kotlin.jvm.functions.Function1):okio.ByteString)
                     call: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse.<init>(java.lang.Integer, java.util.List, java.lang.String, java.lang.Integer, okio.ByteString):void type: CONSTRUCTOR)
                     in method: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse, file: classes6.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1$decode$unknownFields$1, state: NOT_LOADED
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
                    java.lang.String r10 = "reader"
                    kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r11, r10)
                    kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
                    r10.<init>()
                    r0 = 0
                    r10.element = r0
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r6.<init>()
                    kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
                    r7.<init>()
                    r7.element = r0
                    kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
                    r8.<init>()
                    r8.element = r0
                    com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1$decode$unknownFields$1 r9 = new com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1$decode$unknownFields$1
                    r0 = r9
                    r1 = r10
                    r2 = r11
                    r3 = r6
                    r4 = r7
                    r5 = r8
                    r0.<init>(r1, r2, r3, r4, r5)
                    okio.ByteString r11 = com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(r11, r9)
                    com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse r0 = new com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse
                    T r10 = r10.element
                    r2 = r10
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    T r10 = r7.element
                    r4 = r10
                    java.lang.String r4 = (java.lang.String) r4
                    T r10 = r8.element
                    r5 = r10
                    java.lang.Integer r5 = (java.lang.Integer) r5
                    r1 = r0
                    r6 = r11
                    r1.<init>(r2, r3, r4, r5, r6)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse");
            }

            public void encode(q7i q7i, CheckUpdateConfigResponse checkUpdateConfigResponse) {
                Intrinsics.checkParameterIsNotNull(q7i, "writer");
                Intrinsics.checkParameterIsNotNull(checkUpdateConfigResponse, "value");
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
                protoAdapter.encodeWithTag(q7i, 1, checkUpdateConfigResponse.getError_code());
                UpdateConfigItem.ADAPTER.asRepeated().encodeWithTag(q7i, 2, checkUpdateConfigResponse.getItem_list());
                ProtoAdapter.STRING.encodeWithTag(q7i, 3, checkUpdateConfigResponse.getProduct_id());
                protoAdapter.encodeWithTag(q7i, 4, checkUpdateConfigResponse.getProduct_max_version());
                q7i.c(checkUpdateConfigResponse.unknownFields());
            }

            public int encodedSize(CheckUpdateConfigResponse checkUpdateConfigResponse) {
                Intrinsics.checkParameterIsNotNull(checkUpdateConfigResponse, "value");
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
                int encodedSizeWithTag = UpdateConfigItem.ADAPTER.asRepeated().encodedSizeWithTag(2, checkUpdateConfigResponse.getItem_list()) + protoAdapter.encodedSizeWithTag(1, checkUpdateConfigResponse.getError_code());
                int encodedSizeWithTag2 = protoAdapter.encodedSizeWithTag(4, checkUpdateConfigResponse.getProduct_max_version());
                ByteString unknownFields = checkUpdateConfigResponse.unknownFields();
                Intrinsics.checkExpressionValueIsNotNull(unknownFields, "value.unknownFields()");
                return Okio_api_250Kt.sizes(unknownFields) + encodedSizeWithTag2 + ProtoAdapter.STRING.encodedSizeWithTag(3, checkUpdateConfigResponse.getProduct_id()) + encodedSizeWithTag;
            }

            public CheckUpdateConfigResponse redact(CheckUpdateConfigResponse checkUpdateConfigResponse) {
                Intrinsics.checkParameterIsNotNull(checkUpdateConfigResponse, "value");
                return CheckUpdateConfigResponse.copy$default(checkUpdateConfigResponse, null, WireUtilKt.redactElements(checkUpdateConfigResponse.getItem_list(), UpdateConfigItem.ADAPTER), null, null, ByteString.EMPTY, 13, null);
            }
        };
    }

    public CheckUpdateConfigResponse() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckUpdateConfigResponse copy$default(CheckUpdateConfigResponse checkUpdateConfigResponse, Integer num, List list, String str, Integer num2, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            num = checkUpdateConfigResponse.error_code;
        }
        if ((i & 2) != 0) {
            list = checkUpdateConfigResponse.item_list;
        }
        if ((i & 4) != 0) {
            str = checkUpdateConfigResponse.product_id;
        }
        if ((i & 8) != 0) {
            num2 = checkUpdateConfigResponse.product_max_version;
        }
        if ((i & 16) != 0) {
            byteString = checkUpdateConfigResponse.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "this.unknownFields()");
        }
        return checkUpdateConfigResponse.copy(num, list, str, num2, byteString);
    }

    public final CheckUpdateConfigResponse copy(Integer num, List<UpdateConfigItem> list, String str, Integer num2, ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(list, "item_list");
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        return new CheckUpdateConfigResponse(num, list, str, num2, byteString);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckUpdateConfigResponse)) {
            return false;
        }
        CheckUpdateConfigResponse checkUpdateConfigResponse = (CheckUpdateConfigResponse) obj;
        if (!Intrinsics.areEqual(unknownFields(), checkUpdateConfigResponse.unknownFields()) || !Intrinsics.areEqual(this.error_code, checkUpdateConfigResponse.error_code) || !Intrinsics.areEqual(this.item_list, checkUpdateConfigResponse.item_list) || !Intrinsics.areEqual(this.product_id, checkUpdateConfigResponse.product_id) || !Intrinsics.areEqual(this.product_max_version, checkUpdateConfigResponse.product_max_version)) {
            return false;
        }
        return true;
    }

    public final Integer getError_code() {
        return this.error_code;
    }

    public final List<UpdateConfigItem> getItem_list() {
        return this.item_list;
    }

    public final String getProduct_id() {
        return this.product_id;
    }

    public final Integer getProduct_max_version() {
        return this.product_max_version;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3 = this.hashCode;
        if (i3 != 0) {
            return i3;
        }
        Integer num = this.error_code;
        int i4 = 0;
        if (num != null) {
            i = num.hashCode();
        } else {
            i = 0;
        }
        int a2 = ra3.a(this.item_list, i * 37, 37);
        String str = this.product_id;
        if (str != null) {
            i2 = str.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (a2 + i2) * 37;
        Integer num2 = this.product_max_version;
        if (num2 != null) {
            i4 = num2.hashCode();
        }
        int i6 = i5 + i4;
        this.hashCode = i6;
        return i6;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message, java.lang.Object
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.error_code != null) {
            arrayList.add("error_code=" + this.error_code);
        }
        if (!this.item_list.isEmpty()) {
            arrayList.add("item_list=" + this.item_list);
        }
        if (this.product_id != null) {
            qa3.a(new StringBuilder("product_id="), this.product_id, arrayList);
        }
        if (this.product_max_version != null) {
            arrayList.add("product_max_version=" + this.product_max_version);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "CheckUpdateConfigResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ CheckUpdateConfigResponse(Integer num, List list, String str, Integer num2, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CheckUpdateConfigResponse(Integer num, List<UpdateConfigItem> list, String str, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        Intrinsics.checkParameterIsNotNull(list, "item_list");
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        this.error_code = num;
        this.item_list = list;
        this.product_id = str;
        this.product_max_version = num2;
    }
}
