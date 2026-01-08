package com.heytap.nearx.cloudconfig.bean;

import com.baidu.platform.comapi.map.MapBundleKey;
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

/* compiled from: UpdateConfigItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"Bc\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJi\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\b\u0010 \u001a\u00020\u0002H\u0017J\b\u0010!\u001a\u00020\u0004H\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0018\u0010\u0012¨\u0006#"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", Const.CONFIG_CODE, "", "version", "", MapBundleKey.MapObjKey.OBJ_URL, "pub_key", "interval_time", "type", "download_under_wifi", "unknownFields", "Lokio/ByteString;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)V", "getConfig_code", "()Ljava/lang/String;", "getDownload_under_wifi", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getInterval_time", "getPub_key", "getType", "getUrl", "getVersion", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "equals", "", "other", "", "hashCode", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class UpdateConfigItem extends Message {
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 1)
    private final String config_code;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 7)
    private final Integer download_under_wifi;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 5)
    private final Integer interval_time;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 4)
    private final String pub_key;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 6)
    private final Integer type;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 3)
    private final String url;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 2)
    private final Integer version;
    public static final Companion Companion = new Companion(null);
    @JvmField
    public static final ProtoAdapter<UpdateConfigItem> ADAPTER = new ProtoAdapter<UpdateConfigItem>(FieldEncoding.LENGTH_DELIMITED, UpdateConfigItem.class) { // from class: com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1
        @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
        public UpdateConfigItem decode(p7i p7i) {
            Intrinsics.checkParameterIsNotNull(p7i, "reader");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = null;
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.element = null;
            Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
            objectRef4.element = null;
            Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
            objectRef5.element = null;
            Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
            objectRef6.element = null;
            Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
            objectRef7.element = null;
            return new UpdateConfigItem((String) objectRef.element, (Integer) objectRef2.element, (String) objectRef3.element, (String) objectRef4.element, (Integer) objectRef5.element, (Integer) objectRef6.element, (Integer) objectRef7.element, WireUtilKt.forEachTag(p7i, 
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0085: RETURN  
                  (wrap: com.heytap.nearx.cloudconfig.bean.UpdateConfigItem : 0x0082: CONSTRUCTOR  (r0v3 com.heytap.nearx.cloudconfig.bean.UpdateConfigItem A[REMOVE]) = 
                  (wrap: java.lang.String : 0x0056: CHECK_CAST (r18v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0052: IGET  (r1v1 T A[REMOVE]) = (r10v0 'objectRef' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                  (wrap: java.lang.Integer : 0x005c: CHECK_CAST (r19v1 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x0058: IGET  (r1v2 T A[REMOVE]) = (r11v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                  (wrap: java.lang.String : 0x0062: CHECK_CAST (r20v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x005e: IGET  (r1v3 T A[REMOVE]) = (r12v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                  (wrap: java.lang.String : 0x0068: CHECK_CAST (r21v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0064: IGET  (r1v4 T A[REMOVE]) = (r13v0 'objectRef4' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                  (wrap: java.lang.Integer : 0x0070: CHECK_CAST (r22v1 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x006c: IGET  (r1v6 T A[REMOVE]) = (r14v0 'objectRef5' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                  (wrap: java.lang.Integer : 0x0076: CHECK_CAST (r23v1 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x0072: IGET  (r1v7 T A[REMOVE]) = (r15v0 'objectRef6' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                  (wrap: java.lang.Integer : 0x007e: CHECK_CAST (r24v1 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x007a: IGET  (r1v9 T A[REMOVE]) = (r8v0 'objectRef7' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                  (wrap: okio.ByteString : 0x004c: INVOKE  (r25v0 okio.ByteString A[REMOVE]) = 
                  (r27v0 'p7i' com.oplus.aiunit.vision.p7i)
                  (wrap: com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1 : 0x0049: CONSTRUCTOR  (r7v0 com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1 A[REMOVE]) = 
                  (r10v0 'objectRef' kotlin.jvm.internal.Ref$ObjectRef)
                  (r27v0 'p7i' com.oplus.aiunit.vision.p7i)
                  (r11v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef)
                  (r12v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef)
                  (r13v0 'objectRef4' kotlin.jvm.internal.Ref$ObjectRef)
                  (r14v0 'objectRef5' kotlin.jvm.internal.Ref$ObjectRef)
                  (r15v0 'objectRef6' kotlin.jvm.internal.Ref$ObjectRef)
                  (r8v0 'objectRef7' kotlin.jvm.internal.Ref$ObjectRef)
                 call: com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1.<init>(kotlin.jvm.internal.Ref$ObjectRef, com.oplus.aiunit.vision.p7i, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef):void type: CONSTRUCTOR)
                 type: STATIC call: com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(com.oplus.aiunit.vision.p7i, kotlin.jvm.functions.Function1):okio.ByteString)
                 call: com.heytap.nearx.cloudconfig.bean.UpdateConfigItem.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Integer, okio.ByteString):void type: CONSTRUCTOR)
                 in method: com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.UpdateConfigItem, file: classes6.dex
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
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1, state: NOT_LOADED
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
                r9 = r27
                java.lang.String r0 = "reader"
                kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0)
                kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
                r10.<init>()
                r0 = 0
                r10.element = r0
                kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
                r11.<init>()
                r11.element = r0
                kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
                r12.<init>()
                r12.element = r0
                kotlin.jvm.internal.Ref$ObjectRef r13 = new kotlin.jvm.internal.Ref$ObjectRef
                r13.<init>()
                r13.element = r0
                kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef
                r14.<init>()
                r14.element = r0
                kotlin.jvm.internal.Ref$ObjectRef r15 = new kotlin.jvm.internal.Ref$ObjectRef
                r15.<init>()
                r15.element = r0
                kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
                r8.<init>()
                r8.element = r0
                com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1 r7 = new com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1$decode$unknownFields$1
                r0 = r7
                r1 = r10
                r2 = r27
                r3 = r11
                r4 = r12
                r5 = r13
                r6 = r14
                r26 = r14
                r14 = r7
                r7 = r15
                r16 = r8
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                okio.ByteString r25 = com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(r9, r14)
                com.heytap.nearx.cloudconfig.bean.UpdateConfigItem r0 = new com.heytap.nearx.cloudconfig.bean.UpdateConfigItem
                T r1 = r10.element
                r18 = r1
                java.lang.String r18 = (java.lang.String) r18
                T r1 = r11.element
                r19 = r1
                java.lang.Integer r19 = (java.lang.Integer) r19
                T r1 = r12.element
                r20 = r1
                java.lang.String r20 = (java.lang.String) r20
                T r1 = r13.element
                r21 = r1
                java.lang.String r21 = (java.lang.String) r21
                r1 = r26
                T r1 = r1.element
                r22 = r1
                java.lang.Integer r22 = (java.lang.Integer) r22
                T r1 = r15.element
                r23 = r1
                java.lang.Integer r23 = (java.lang.Integer) r23
                r1 = r16
                T r1 = r1.element
                r24 = r1
                java.lang.Integer r24 = (java.lang.Integer) r24
                r17 = r0
                r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.bean.UpdateConfigItem$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.UpdateConfigItem");
        }

        public void encode(q7i q7i, UpdateConfigItem updateConfigItem) {
            Intrinsics.checkParameterIsNotNull(q7i, "writer");
            Intrinsics.checkParameterIsNotNull(updateConfigItem, "value");
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(q7i, 1, updateConfigItem.getConfig_code());
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(q7i, 2, updateConfigItem.getVersion());
            protoAdapter.encodeWithTag(q7i, 3, updateConfigItem.getUrl());
            protoAdapter.encodeWithTag(q7i, 4, updateConfigItem.getPub_key());
            protoAdapter2.encodeWithTag(q7i, 5, updateConfigItem.getInterval_time());
            protoAdapter2.encodeWithTag(q7i, 6, updateConfigItem.getType());
            protoAdapter2.encodeWithTag(q7i, 7, updateConfigItem.getDownload_under_wifi());
            q7i.c(updateConfigItem.unknownFields());
        }

        public int encodedSize(UpdateConfigItem updateConfigItem) {
            Intrinsics.checkParameterIsNotNull(updateConfigItem, "value");
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, updateConfigItem.getConfig_code());
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int encodedSizeWithTag2 = protoAdapter2.encodedSizeWithTag(2, updateConfigItem.getVersion()) + encodedSizeWithTag;
            int encodedSizeWithTag3 = protoAdapter2.encodedSizeWithTag(7, updateConfigItem.getDownload_under_wifi()) + protoAdapter2.encodedSizeWithTag(6, updateConfigItem.getType()) + protoAdapter2.encodedSizeWithTag(5, updateConfigItem.getInterval_time()) + protoAdapter.encodedSizeWithTag(4, updateConfigItem.getPub_key()) + protoAdapter.encodedSizeWithTag(3, updateConfigItem.getUrl()) + encodedSizeWithTag2;
            ByteString unknownFields = updateConfigItem.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(unknownFields, "value.unknownFields()");
            return Okio_api_250Kt.sizes(unknownFields) + encodedSizeWithTag3;
        }

        public UpdateConfigItem redact(UpdateConfigItem updateConfigItem) {
            Intrinsics.checkParameterIsNotNull(updateConfigItem, "value");
            return UpdateConfigItem.copy$default(updateConfigItem, null, null, null, null, null, null, null, ByteString.EMPTY, 127, null);
        }
    };

    /* compiled from: UpdateConfigItem.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem$Companion;", "", "()V", "ADAPTER", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UpdateConfigItem() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ UpdateConfigItem copy$default(UpdateConfigItem updateConfigItem, String str, Integer num, String str2, String str3, Integer num2, Integer num3, Integer num4, ByteString byteString, int i, Object obj) {
        String str4;
        Integer num5;
        String str5;
        String str6;
        Integer num6;
        Integer num7;
        Integer num8;
        ByteString byteString2;
        if ((i & 1) != 0) {
            str4 = updateConfigItem.config_code;
        } else {
            str4 = str;
        }
        if ((i & 2) != 0) {
            num5 = updateConfigItem.version;
        } else {
            num5 = num;
        }
        if ((i & 4) != 0) {
            str5 = updateConfigItem.url;
        } else {
            str5 = str2;
        }
        if ((i & 8) != 0) {
            str6 = updateConfigItem.pub_key;
        } else {
            str6 = str3;
        }
        if ((i & 16) != 0) {
            num6 = updateConfigItem.interval_time;
        } else {
            num6 = num2;
        }
        if ((i & 32) != 0) {
            num7 = updateConfigItem.type;
        } else {
            num7 = num3;
        }
        if ((i & 64) != 0) {
            num8 = updateConfigItem.download_under_wifi;
        } else {
            num8 = num4;
        }
        if ((i & 128) != 0) {
            byteString2 = updateConfigItem.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString2, "this.unknownFields()");
        } else {
            byteString2 = byteString;
        }
        return updateConfigItem.copy(str4, num5, str5, str6, num6, num7, num8, byteString2);
    }

    public final UpdateConfigItem copy(String str, Integer num, String str2, String str3, Integer num2, Integer num3, Integer num4, ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        return new UpdateConfigItem(str, num, str2, str3, num2, num3, num4, byteString);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateConfigItem)) {
            return false;
        }
        UpdateConfigItem updateConfigItem = (UpdateConfigItem) obj;
        if (!Intrinsics.areEqual(unknownFields(), updateConfigItem.unknownFields()) || !Intrinsics.areEqual(this.config_code, updateConfigItem.config_code) || !Intrinsics.areEqual(this.version, updateConfigItem.version) || !Intrinsics.areEqual(this.url, updateConfigItem.url) || !Intrinsics.areEqual(this.pub_key, updateConfigItem.pub_key) || !Intrinsics.areEqual(this.interval_time, updateConfigItem.interval_time) || !Intrinsics.areEqual(this.type, updateConfigItem.type) || !Intrinsics.areEqual(this.download_under_wifi, updateConfigItem.download_under_wifi)) {
            return false;
        }
        return true;
    }

    public final String getConfig_code() {
        return this.config_code;
    }

    public final Integer getDownload_under_wifi() {
        return this.download_under_wifi;
    }

    public final Integer getInterval_time() {
        return this.interval_time;
    }

    public final String getPub_key() {
        return this.pub_key;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getVersion() {
        return this.version;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = this.hashCode;
        if (i7 != 0) {
            return i7;
        }
        String str = this.config_code;
        int i8 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i9 = i * 37;
        Integer num = this.version;
        if (num != null) {
            i2 = num.hashCode();
        } else {
            i2 = 0;
        }
        int i10 = (i9 + i2) * 37;
        String str2 = this.url;
        if (str2 != null) {
            i3 = str2.hashCode();
        } else {
            i3 = 0;
        }
        int i11 = (i10 + i3) * 37;
        String str3 = this.pub_key;
        if (str3 != null) {
            i4 = str3.hashCode();
        } else {
            i4 = 0;
        }
        int i12 = (i11 + i4) * 37;
        Integer num2 = this.interval_time;
        if (num2 != null) {
            i5 = num2.hashCode();
        } else {
            i5 = 0;
        }
        int i13 = (i12 + i5) * 37;
        Integer num3 = this.type;
        if (num3 != null) {
            i6 = num3.hashCode();
        } else {
            i6 = 0;
        }
        int i14 = (i13 + i6) * 37;
        Integer num4 = this.download_under_wifi;
        if (num4 != null) {
            i8 = num4.hashCode();
        }
        int i15 = i14 + i8;
        this.hashCode = i15;
        return i15;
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
        if (this.url != null) {
            qa3.a(new StringBuilder("url="), this.url, arrayList);
        }
        if (this.pub_key != null) {
            qa3.a(new StringBuilder("pub_key="), this.pub_key, arrayList);
        }
        if (this.interval_time != null) {
            arrayList.add("interval_time=" + this.interval_time);
        }
        if (this.type != null) {
            arrayList.add("type=" + this.type);
        }
        if (this.download_under_wifi != null) {
            arrayList.add("download_under_wifi =" + this.download_under_wifi + ' ');
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "UpdateConfigItem{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ UpdateConfigItem(String str, Integer num, String str2, String str3, Integer num2, Integer num3, Integer num4, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateConfigItem(String str, Integer num, String str2, String str3, Integer num2, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        this.config_code = str;
        this.version = num;
        this.url = str2;
        this.pub_key = str3;
        this.interval_time = num2;
        this.type = num3;
        this.download_under_wifi = num4;
    }
}
