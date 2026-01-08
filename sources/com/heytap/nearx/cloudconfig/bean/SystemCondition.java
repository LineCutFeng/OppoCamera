package com.heytap.nearx.cloudconfig.bean;

import com.customer.feedback.sdk.model.RequestData;
import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.WireField;
import com.oplus.aiunit.vision.p7i;
import com.oplus.aiunit.vision.q7i;
import com.oplus.aiunit.vision.qa3;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okio.ByteString;

/* compiled from: SystemCondition.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 *2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0001\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\b\u0010'\u001a\u00020\u0006H\u0016J\b\u0010(\u001a\u00020\u0002H\u0017J\b\u0010)\u001a\u00020\u0004H\u0016R\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001b\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001e\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b \u0010\u0014¨\u0006+"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/SystemCondition;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "package_name", "", "version_code", "", "build_number", "channel_id", "platform_brand", "platform_os_version", "platform_android_version", RequestData.TYPE_MODEL, "region_code", "adg_model", "preview", "unknownFields", "Lokio/ByteString;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)V", "getAdg_model", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBuild_number", "()Ljava/lang/String;", "getChannel_id", "getModel", "getPackage_name", "getPlatform_android_version", "getPlatform_brand", "getPlatform_os_version", "getPreview", "getRegion_code", "getVersion_code", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/SystemCondition;", "equals", "", "other", "", "hashCode", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class SystemCondition extends Message {
    @JvmField
    public static final ProtoAdapter<SystemCondition> ADAPTER;
    public static final Companion Companion;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 10)
    private final Integer adg_model;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 3)
    private final String build_number;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 4)
    private final String channel_id;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 8)
    private final String model;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 1)
    private final String package_name;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 7)
    private final Integer platform_android_version;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 5)
    private final String platform_brand;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 6)
    private final String platform_os_version;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 11)
    private final Integer preview;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 9)
    private final String region_code;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#INT32", tag = 2)
    private final Integer version_code;

    /* compiled from: SystemCondition.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/SystemCondition$Companion;", "", "()V", "ADAPTER", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/SystemCondition;", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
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
        ADAPTER = new ProtoAdapter<SystemCondition>(FieldEncoding.LENGTH_DELIMITED, companion.getClass()) { // from class: com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public SystemCondition decode(p7i p7i) {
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
                Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
                objectRef8.element = null;
                Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
                objectRef9.element = null;
                Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
                objectRef10.element = null;
                Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
                objectRef11.element = null;
                return new SystemCondition((String) objectRef.element, (Integer) objectRef2.element, (String) objectRef3.element, (String) objectRef4.element, (String) objectRef5.element, (String) objectRef6.element, (Integer) objectRef7.element, (String) objectRef8.element, (String) objectRef9.element, (Integer) objectRef10.element, (Integer) objectRef11.element, WireUtilKt.forEachTag(p7i, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00e1: RETURN  
                      (wrap: com.heytap.nearx.cloudconfig.bean.SystemCondition : 0x00de: CONSTRUCTOR  (r0v3 com.heytap.nearx.cloudconfig.bean.SystemCondition A[REMOVE]) = 
                      (wrap: java.lang.String : 0x008c: CHECK_CAST (r26v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0088: IGET  (r1v2 T A[REMOVE]) = (r14v0 'objectRef' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Integer : 0x0092: CHECK_CAST (r27v1 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x008e: IGET  (r1v3 T A[REMOVE]) = (r15v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.String : 0x009a: CHECK_CAST (r28v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0096: IGET  (r1v5 T A[REMOVE]) = (r12v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.String : 0x00a2: CHECK_CAST (r29v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x009e: IGET  (r1v7 T A[REMOVE]) = (r11v0 'objectRef4' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.String : 0x00aa: CHECK_CAST (r30v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x00a6: IGET  (r1v9 T A[REMOVE]) = (r10v0 'objectRef5' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.String : 0x00b2: CHECK_CAST (r31v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x00ae: IGET  (r1v11 T A[REMOVE]) = (r9v0 'objectRef6' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Integer : 0x00ba: CHECK_CAST (r32v1 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x00b6: IGET  (r1v13 T A[REMOVE]) = (r8v0 'objectRef7' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.String : 0x00c2: CHECK_CAST (r33v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x00be: IGET  (r1v15 T A[REMOVE]) = (r7v0 'objectRef8' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.String : 0x00ca: CHECK_CAST (r34v1 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x00c6: IGET  (r1v17 T A[REMOVE]) = (r6v0 'objectRef9' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Integer : 0x00d2: CHECK_CAST (r35v1 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x00ce: IGET  (r1v19 T A[REMOVE]) = (r5v0 'objectRef10' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Integer : 0x00da: CHECK_CAST (r36v1 java.lang.Integer A[REMOVE]) = (java.lang.Integer) (wrap: T : 0x00d6: IGET  (r1v21 T A[REMOVE]) = (r4v0 'objectRef11' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: okio.ByteString : 0x0080: INVOKE  (r37v0 okio.ByteString A[REMOVE]) = 
                      (r39v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (wrap: com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1$decode$unknownFields$1 : 0x007d: CONSTRUCTOR  (r3v0 com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1$decode$unknownFields$1 A[REMOVE]) = 
                      (r14v0 'objectRef' kotlin.jvm.internal.Ref$ObjectRef)
                      (r39v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (r15v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef)
                      (r12v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef)
                      (r11v0 'objectRef4' kotlin.jvm.internal.Ref$ObjectRef)
                      (r10v0 'objectRef5' kotlin.jvm.internal.Ref$ObjectRef)
                      (r9v0 'objectRef6' kotlin.jvm.internal.Ref$ObjectRef)
                      (r8v0 'objectRef7' kotlin.jvm.internal.Ref$ObjectRef)
                      (r7v0 'objectRef8' kotlin.jvm.internal.Ref$ObjectRef)
                      (r6v0 'objectRef9' kotlin.jvm.internal.Ref$ObjectRef)
                      (r5v0 'objectRef10' kotlin.jvm.internal.Ref$ObjectRef)
                      (r4v0 'objectRef11' kotlin.jvm.internal.Ref$ObjectRef)
                     call: com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1$decode$unknownFields$1.<init>(kotlin.jvm.internal.Ref$ObjectRef, com.oplus.aiunit.vision.p7i, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef):void type: CONSTRUCTOR)
                     type: STATIC call: com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(com.oplus.aiunit.vision.p7i, kotlin.jvm.functions.Function1):okio.ByteString)
                     call: com.heytap.nearx.cloudconfig.bean.SystemCondition.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, okio.ByteString):void type: CONSTRUCTOR)
                     in method: com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.SystemCondition, file: classes6.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1$decode$unknownFields$1, state: NOT_LOADED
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
                // Method dump skipped, instructions count: 226
                */
                throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.SystemCondition");
            }

            public void encode(q7i q7i, SystemCondition systemCondition) {
                Intrinsics.checkParameterIsNotNull(q7i, "writer");
                Intrinsics.checkParameterIsNotNull(systemCondition, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                protoAdapter.encodeWithTag(q7i, 1, systemCondition.getPackage_name());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
                protoAdapter2.encodeWithTag(q7i, 2, systemCondition.getVersion_code());
                protoAdapter.encodeWithTag(q7i, 3, systemCondition.getBuild_number());
                protoAdapter.encodeWithTag(q7i, 4, systemCondition.getChannel_id());
                protoAdapter.encodeWithTag(q7i, 5, systemCondition.getPlatform_brand());
                protoAdapter.encodeWithTag(q7i, 6, systemCondition.getPlatform_os_version());
                protoAdapter2.encodeWithTag(q7i, 7, systemCondition.getPlatform_android_version());
                protoAdapter.encodeWithTag(q7i, 8, systemCondition.getModel());
                protoAdapter.encodeWithTag(q7i, 9, systemCondition.getRegion_code());
                protoAdapter2.encodeWithTag(q7i, 10, systemCondition.getAdg_model());
                protoAdapter2.encodeWithTag(q7i, 11, systemCondition.getPreview());
                q7i.c(systemCondition.unknownFields());
            }

            public int encodedSize(SystemCondition systemCondition) {
                Intrinsics.checkParameterIsNotNull(systemCondition, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, systemCondition.getPackage_name());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
                int encodedSizeWithTag2 = protoAdapter2.encodedSizeWithTag(7, systemCondition.getPlatform_android_version()) + protoAdapter.encodedSizeWithTag(6, systemCondition.getPlatform_os_version()) + protoAdapter.encodedSizeWithTag(5, systemCondition.getPlatform_brand()) + protoAdapter.encodedSizeWithTag(4, systemCondition.getChannel_id()) + protoAdapter.encodedSizeWithTag(3, systemCondition.getBuild_number()) + protoAdapter2.encodedSizeWithTag(2, systemCondition.getVersion_code()) + encodedSizeWithTag;
                int encodedSizeWithTag3 = protoAdapter2.encodedSizeWithTag(10, systemCondition.getAdg_model()) + protoAdapter.encodedSizeWithTag(9, systemCondition.getRegion_code()) + protoAdapter.encodedSizeWithTag(8, systemCondition.getModel()) + encodedSizeWithTag2;
                ByteString unknownFields = systemCondition.unknownFields();
                Intrinsics.checkExpressionValueIsNotNull(unknownFields, "value.unknownFields()");
                return Okio_api_250Kt.sizes(unknownFields) + protoAdapter2.encodedSizeWithTag(11, systemCondition.getPreview()) + encodedSizeWithTag3;
            }

            public SystemCondition redact(SystemCondition systemCondition) {
                Intrinsics.checkParameterIsNotNull(systemCondition, "value");
                return SystemCondition.copy$default(systemCondition, null, null, null, null, null, null, null, null, null, null, null, ByteString.EMPTY, 2047, null);
            }
        };
    }

    public SystemCondition() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, GalleryOpenProvider.TYPE_RECOMMEND_ALL, null);
    }

    public static /* synthetic */ SystemCondition copy$default(SystemCondition systemCondition, String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString byteString, int i, Object obj) {
        ByteString byteString2;
        String str8 = (i & 1) != 0 ? systemCondition.package_name : str;
        Integer num5 = (i & 2) != 0 ? systemCondition.version_code : num;
        String str9 = (i & 4) != 0 ? systemCondition.build_number : str2;
        String str10 = (i & 8) != 0 ? systemCondition.channel_id : str3;
        String str11 = (i & 16) != 0 ? systemCondition.platform_brand : str4;
        String str12 = (i & 32) != 0 ? systemCondition.platform_os_version : str5;
        Integer num6 = (i & 64) != 0 ? systemCondition.platform_android_version : num2;
        String str13 = (i & 128) != 0 ? systemCondition.model : str6;
        String str14 = (i & 256) != 0 ? systemCondition.region_code : str7;
        Integer num7 = (i & 512) != 0 ? systemCondition.adg_model : num3;
        Integer num8 = (i & 1024) != 0 ? systemCondition.preview : num4;
        if ((i & 2048) != 0) {
            byteString2 = systemCondition.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString2, "this.unknownFields()");
        } else {
            byteString2 = byteString;
        }
        return systemCondition.copy(str8, num5, str9, str10, str11, str12, num6, str13, str14, num7, num8, byteString2);
    }

    public final SystemCondition copy(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        return new SystemCondition(str, num, str2, str3, str4, str5, num2, str6, str7, num3, num4, byteString);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SystemCondition)) {
            return false;
        }
        SystemCondition systemCondition = (SystemCondition) obj;
        if (!Intrinsics.areEqual(unknownFields(), systemCondition.unknownFields()) || !Intrinsics.areEqual(this.package_name, systemCondition.package_name) || !Intrinsics.areEqual(this.version_code, systemCondition.version_code) || !Intrinsics.areEqual(this.build_number, systemCondition.build_number) || !Intrinsics.areEqual(this.channel_id, systemCondition.channel_id) || !Intrinsics.areEqual(this.platform_brand, systemCondition.platform_brand) || !Intrinsics.areEqual(this.platform_os_version, systemCondition.platform_os_version) || !Intrinsics.areEqual(this.platform_android_version, systemCondition.platform_android_version) || !Intrinsics.areEqual(this.model, systemCondition.model) || !Intrinsics.areEqual(this.region_code, systemCondition.region_code) || !Intrinsics.areEqual(this.adg_model, systemCondition.adg_model) || !Intrinsics.areEqual(this.preview, systemCondition.preview)) {
            return false;
        }
        return true;
    }

    public final Integer getAdg_model() {
        return this.adg_model;
    }

    public final String getBuild_number() {
        return this.build_number;
    }

    public final String getChannel_id() {
        return this.channel_id;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getPackage_name() {
        return this.package_name;
    }

    public final Integer getPlatform_android_version() {
        return this.platform_android_version;
    }

    public final String getPlatform_brand() {
        return this.platform_brand;
    }

    public final String getPlatform_os_version() {
        return this.platform_os_version;
    }

    public final Integer getPreview() {
        return this.preview;
    }

    public final String getRegion_code() {
        return this.region_code;
    }

    public final Integer getVersion_code() {
        return this.version_code;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = this.hashCode;
        if (i11 != 0) {
            return i11;
        }
        String str = this.package_name;
        int i12 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i13 = i * 37;
        Integer num = this.version_code;
        if (num != null) {
            i2 = num.hashCode();
        } else {
            i2 = 0;
        }
        int i14 = (i13 + i2) * 37;
        String str2 = this.build_number;
        if (str2 != null) {
            i3 = str2.hashCode();
        } else {
            i3 = 0;
        }
        int i15 = (i14 + i3) * 37;
        String str3 = this.channel_id;
        if (str3 != null) {
            i4 = str3.hashCode();
        } else {
            i4 = 0;
        }
        int i16 = (i15 + i4) * 37;
        String str4 = this.platform_brand;
        if (str4 != null) {
            i5 = str4.hashCode();
        } else {
            i5 = 0;
        }
        int i17 = (i16 + i5) * 37;
        String str5 = this.platform_os_version;
        if (str5 != null) {
            i6 = str5.hashCode();
        } else {
            i6 = 0;
        }
        int i18 = (i17 + i6) * 37;
        Integer num2 = this.platform_android_version;
        if (num2 != null) {
            i7 = num2.hashCode();
        } else {
            i7 = 0;
        }
        int i19 = (i18 + i7) * 37;
        String str6 = this.model;
        if (str6 != null) {
            i8 = str6.hashCode();
        } else {
            i8 = 0;
        }
        int i20 = (i19 + i8) * 37;
        String str7 = this.region_code;
        if (str7 != null) {
            i9 = str7.hashCode();
        } else {
            i9 = 0;
        }
        int i21 = (i20 + i9) * 37;
        Integer num3 = this.adg_model;
        if (num3 != null) {
            i10 = num3.hashCode();
        } else {
            i10 = 0;
        }
        int i22 = (i21 + i10) * 37;
        Integer num4 = this.preview;
        if (num4 != null) {
            i12 = num4.hashCode();
        }
        int i23 = i22 + i12;
        this.hashCode = i23;
        return i23;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message, java.lang.Object
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.package_name != null) {
            qa3.a(new StringBuilder("package_name="), this.package_name, arrayList);
        }
        if (this.version_code != null) {
            arrayList.add("version_code=" + this.version_code);
        }
        if (this.build_number != null) {
            qa3.a(new StringBuilder("build_number="), this.build_number, arrayList);
        }
        if (this.channel_id != null) {
            qa3.a(new StringBuilder("channel_id="), this.channel_id, arrayList);
        }
        if (this.platform_brand != null) {
            qa3.a(new StringBuilder("platform_brand="), this.platform_brand, arrayList);
        }
        if (this.platform_os_version != null) {
            qa3.a(new StringBuilder("platform_os_version="), this.platform_os_version, arrayList);
        }
        if (this.platform_android_version != null) {
            arrayList.add("platform_android_version=" + this.platform_android_version);
        }
        if (this.model != null) {
            qa3.a(new StringBuilder("model="), this.model, arrayList);
        }
        if (this.region_code != null) {
            qa3.a(new StringBuilder("region_code="), this.region_code, arrayList);
        }
        if (this.adg_model != null) {
            arrayList.add("adg_model=" + this.adg_model);
        }
        if (this.preview != null) {
            arrayList.add("preview=" + this.preview);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "SystemCondition{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ SystemCondition(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : num3, (i & 1024) != 0 ? null : num4, (i & 2048) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SystemCondition(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        this.package_name = str;
        this.version_code = num;
        this.build_number = str2;
        this.channel_id = str3;
        this.platform_brand = str4;
        this.platform_os_version = str5;
        this.platform_android_version = num2;
        this.model = str6;
        this.region_code = str7;
        this.adg_model = num3;
        this.preview = num4;
    }
}
