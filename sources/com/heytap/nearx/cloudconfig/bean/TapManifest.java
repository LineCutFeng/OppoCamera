package com.heytap.nearx.cloudconfig.bean;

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

/* compiled from: TapManifest.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010Ja\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\u0002H\u0017J\b\u0010#\u001a\u00020\u0004H\u0016R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u000b\u0010\u0018R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006%"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "artifactId", "", "artifactVersion", "", "pluginList", "", "Lcom/heytap/nearx/cloudconfig/bean/PluginInfo;", "extInfo", "isEnable", "", "exceptionStateCode", "unknownFields", "Lokio/ByteString;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Lokio/ByteString;)V", "getArtifactId", "()Ljava/lang/String;", "getArtifactVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExceptionStateCode", "getExtInfo", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPluginList", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "equals", "other", "", "hashCode", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class TapManifest extends Message {
    @JvmField
    public static final ProtoAdapter<TapManifest> ADAPTER;
    public static final Companion Companion;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 1)
    private final String artifactId;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 2)
    private final Integer artifactVersion;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 6)
    private final Integer exceptionStateCode;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 4)
    private final String extInfo;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#BOOL", tag = 5)
    private final Boolean isEnable;
    @WireField(adapter = "com.heytap.nearx.cloudconfig.bean.PluginInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    private final List<PluginInfo> pluginList;

    /* compiled from: TapManifest.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/TapManifest$Companion;", "", "()V", "ADAPTER", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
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
        ADAPTER = new ProtoAdapter<TapManifest>(FieldEncoding.LENGTH_DELIMITED, companion.getClass()) { // from class: com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public TapManifest decode(p7i p7i) {
                Intrinsics.checkParameterIsNotNull(p7i, "reader");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                ArrayList arrayList = new ArrayList();
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = null;
                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                objectRef4.element = null;
                Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                objectRef5.element = null;
                return new TapManifest((String) objectRef.element, (Integer) objectRef2.element, arrayList, (String) objectRef3.element, (Boolean) objectRef4.element, (Integer) objectRef5.element, WireUtilKt.forEachTag(p7i, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0061: RETURN  
                      (wrap: com.heytap.nearx.cloudconfig.bean.TapManifest : 0x005e: CONSTRUCTOR  (r0v3 com.heytap.nearx.cloudconfig.bean.TapManifest A[REMOVE]) = 
                      (wrap: java.lang.String : 0x0047: CHECK_CAST (r2v2 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0044: IGET  (r1v1 T A[REMOVE]) = (r9v0 'objectRef' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Integer : 0x004c: CHECK_CAST (r3v2 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x0049: IGET  (r1v2 T A[REMOVE]) = (r10v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (r11v0 'arrayList' java.util.ArrayList)
                      (wrap: java.lang.String : 0x0051: CHECK_CAST (r5v2 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x004e: IGET  (r1v3 T A[REMOVE]) = (r12v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Boolean : 0x0056: CHECK_CAST (r6v2 java.lang.Boolean A[REMOVE]) = (java.lang.Boolean) (wrap: T : 0x0053: IGET  (r1v4 T A[REMOVE]) = (r13v0 'objectRef4' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Integer : 0x005b: CHECK_CAST (r7v2 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x0058: IGET  (r1v5 T A[REMOVE]) = (r14v0 'objectRef5' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: okio.ByteString : 0x003e: INVOKE  (r8v1 okio.ByteString A[REMOVE]) = 
                      (r17v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (wrap: com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1 : 0x003b: CONSTRUCTOR  (r15v0 com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1 A[REMOVE]) = 
                      (r9v0 'objectRef' kotlin.jvm.internal.Ref$ObjectRef)
                      (r17v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (r10v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef)
                      (r11v0 'arrayList' java.util.ArrayList)
                      (r12v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef)
                      (r13v0 'objectRef4' kotlin.jvm.internal.Ref$ObjectRef)
                      (r14v0 'objectRef5' kotlin.jvm.internal.Ref$ObjectRef)
                     call: com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1.<init>(kotlin.jvm.internal.Ref$ObjectRef, com.oplus.aiunit.vision.p7i, kotlin.jvm.internal.Ref$ObjectRef, java.util.List, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef):void type: CONSTRUCTOR)
                     type: STATIC call: com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(com.oplus.aiunit.vision.p7i, kotlin.jvm.functions.Function1):okio.ByteString)
                     call: com.heytap.nearx.cloudconfig.bean.TapManifest.<init>(java.lang.String, java.lang.Integer, java.util.List, java.lang.String, java.lang.Boolean, java.lang.Integer, okio.ByteString):void type: CONSTRUCTOR)
                     in method: com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.TapManifest, file: classes6.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1, state: NOT_LOADED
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
                    r8 = r17
                    java.lang.String r0 = "reader"
                    kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r0)
                    kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
                    r9.<init>()
                    r0 = 0
                    r9.element = r0
                    kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
                    r10.<init>()
                    r10.element = r0
                    java.util.ArrayList r11 = new java.util.ArrayList
                    r11.<init>()
                    kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
                    r12.<init>()
                    r12.element = r0
                    kotlin.jvm.internal.Ref$ObjectRef r13 = new kotlin.jvm.internal.Ref$ObjectRef
                    r13.<init>()
                    r13.element = r0
                    kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef
                    r14.<init>()
                    r14.element = r0
                    com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1 r15 = new com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1
                    r0 = r15
                    r1 = r9
                    r2 = r17
                    r3 = r10
                    r4 = r11
                    r5 = r12
                    r6 = r13
                    r7 = r14
                    r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                    okio.ByteString r8 = com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(r8, r15)
                    com.heytap.nearx.cloudconfig.bean.TapManifest r0 = new com.heytap.nearx.cloudconfig.bean.TapManifest
                    T r1 = r9.element
                    r2 = r1
                    java.lang.String r2 = (java.lang.String) r2
                    T r1 = r10.element
                    r3 = r1
                    java.lang.Integer r3 = (java.lang.Integer) r3
                    T r1 = r12.element
                    r5 = r1
                    java.lang.String r5 = (java.lang.String) r5
                    T r1 = r13.element
                    r6 = r1
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    T r1 = r14.element
                    r7 = r1
                    java.lang.Integer r7 = (java.lang.Integer) r7
                    r1 = r0
                    r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.TapManifest");
            }

            public void encode(q7i q7i, TapManifest tapManifest) {
                Intrinsics.checkParameterIsNotNull(q7i, "writer");
                Intrinsics.checkParameterIsNotNull(tapManifest, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                protoAdapter.encodeWithTag(q7i, 1, tapManifest.getArtifactId());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
                protoAdapter2.encodeWithTag(q7i, 2, tapManifest.getArtifactVersion());
                PluginInfo.ADAPTER.asRepeated().encodeWithTag(q7i, 3, tapManifest.getPluginList());
                protoAdapter.encodeWithTag(q7i, 4, tapManifest.getExtInfo());
                ProtoAdapter.BOOL.encodeWithTag(q7i, 5, tapManifest.isEnable());
                protoAdapter2.encodeWithTag(q7i, 6, tapManifest.getExceptionStateCode());
                q7i.c(tapManifest.unknownFields());
            }

            public int encodedSize(TapManifest tapManifest) {
                Intrinsics.checkParameterIsNotNull(tapManifest, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, tapManifest.getArtifactId());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
                int encodedSizeWithTag2 = protoAdapter2.encodedSizeWithTag(2, tapManifest.getArtifactVersion()) + encodedSizeWithTag;
                int encodedSizeWithTag3 = ProtoAdapter.BOOL.encodedSizeWithTag(5, tapManifest.isEnable()) + protoAdapter.encodedSizeWithTag(4, tapManifest.getExtInfo()) + PluginInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, tapManifest.getPluginList()) + encodedSizeWithTag2;
                ByteString unknownFields = tapManifest.unknownFields();
                Intrinsics.checkExpressionValueIsNotNull(unknownFields, "value.unknownFields()");
                return Okio_api_250Kt.sizes(unknownFields) + protoAdapter2.encodedSizeWithTag(6, tapManifest.getExceptionStateCode()) + encodedSizeWithTag3;
            }

            public TapManifest redact(TapManifest tapManifest) {
                Intrinsics.checkParameterIsNotNull(tapManifest, "value");
                return TapManifest.copy$default(tapManifest, null, null, WireUtilKt.redactElements(tapManifest.getPluginList(), PluginInfo.ADAPTER), null, null, null, ByteString.EMPTY, 59, null);
            }
        };
    }

    public TapManifest() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.heytap.nearx.cloudconfig.bean.TapManifest */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TapManifest copy$default(TapManifest tapManifest, String str, Integer num, List list, String str2, Boolean bool, Integer num2, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tapManifest.artifactId;
        }
        if ((i & 2) != 0) {
            num = tapManifest.artifactVersion;
        }
        if ((i & 4) != 0) {
            list = tapManifest.pluginList;
        }
        if ((i & 8) != 0) {
            str2 = tapManifest.extInfo;
        }
        if ((i & 16) != 0) {
            bool = tapManifest.isEnable;
        }
        if ((i & 32) != 0) {
            num2 = tapManifest.exceptionStateCode;
        }
        if ((i & 64) != 0) {
            byteString = tapManifest.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "this.unknownFields()");
        }
        return tapManifest.copy(str, num, list, str2, bool, num2, byteString);
    }

    public final TapManifest copy(String str, Integer num, List<PluginInfo> list, String str2, Boolean bool, Integer num2, ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(list, "pluginList");
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        return new TapManifest(str, num, list, str2, bool, num2, byteString);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TapManifest)) {
            return false;
        }
        TapManifest tapManifest = (TapManifest) obj;
        if (!Intrinsics.areEqual(unknownFields(), tapManifest.unknownFields()) || !Intrinsics.areEqual(this.artifactId, tapManifest.artifactId) || !Intrinsics.areEqual(this.artifactVersion, tapManifest.artifactVersion) || !Intrinsics.areEqual(this.pluginList, tapManifest.pluginList) || !Intrinsics.areEqual(this.extInfo, tapManifest.extInfo) || !Intrinsics.areEqual(this.isEnable, tapManifest.isEnable) || !Intrinsics.areEqual(this.exceptionStateCode, tapManifest.exceptionStateCode)) {
            return false;
        }
        return true;
    }

    public final String getArtifactId() {
        return this.artifactId;
    }

    public final Integer getArtifactVersion() {
        return this.artifactVersion;
    }

    public final Integer getExceptionStateCode() {
        return this.exceptionStateCode;
    }

    public final String getExtInfo() {
        return this.extInfo;
    }

    public final List<PluginInfo> getPluginList() {
        return this.pluginList;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.hashCode;
        if (i5 != 0) {
            return i5;
        }
        String str = this.artifactId;
        int i6 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i7 = i * 37;
        Integer num = this.artifactVersion;
        if (num != null) {
            i2 = num.hashCode();
        } else {
            i2 = 0;
        }
        int a2 = ra3.a(this.pluginList, (i7 + i2) * 37, 37);
        String str2 = this.extInfo;
        if (str2 != null) {
            i3 = str2.hashCode();
        } else {
            i3 = 0;
        }
        int i8 = (a2 + i3) * 37;
        Boolean bool = this.isEnable;
        if (bool != null) {
            i4 = bool.hashCode();
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 37;
        Integer num2 = this.exceptionStateCode;
        if (num2 != null) {
            i6 = num2.hashCode();
        }
        int i10 = i9 + i6;
        this.hashCode = i10;
        return i10;
    }

    public final Boolean isEnable() {
        return this.isEnable;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message, java.lang.Object
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.artifactId != null) {
            qa3.a(new StringBuilder("artifactId="), this.artifactId, arrayList);
        }
        if (this.artifactVersion != null) {
            arrayList.add("artifactVersion=" + this.artifactVersion);
        }
        if (!this.pluginList.isEmpty()) {
            arrayList.add("pluginList=" + this.pluginList);
        }
        if (this.extInfo != null) {
            qa3.a(new StringBuilder("extInfo="), this.extInfo, arrayList);
        }
        if (this.isEnable != null) {
            arrayList.add("isEnable=" + this.isEnable);
        }
        if (this.exceptionStateCode != null) {
            arrayList.add("exceptionStateCode=" + this.exceptionStateCode);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "TapManifest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ TapManifest(String str, Integer num, List list, String str2, Boolean bool, Integer num2, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TapManifest(String str, Integer num, List<PluginInfo> list, String str2, Boolean bool, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        Intrinsics.checkParameterIsNotNull(list, "pluginList");
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        this.artifactId = str;
        this.artifactVersion = num;
        this.pluginList = list;
        this.extInfo = str2;
        this.isEnable = bool;
        this.exceptionStateCode = num2;
    }
}
