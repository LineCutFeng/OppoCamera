package com.heytap.nearx.cloudconfig.bean;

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

/* compiled from: PluginInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJE\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0002H\u0017J\b\u0010\u001c\u001a\u00020\u0004H\u0016R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/PluginInfo;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "pluginName", "", "md5", "size", "", "path", "unknownFields", "Lokio/ByteString;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lokio/ByteString;)V", "getMd5", "()Ljava/lang/String;", "getPath", "getPluginName", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/PluginInfo;", "equals", "", "other", "", "hashCode", "", "newBuilder", "toString", "Companion", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class PluginInfo extends Message {
    @JvmField
    public static final ProtoAdapter<PluginInfo> ADAPTER;
    public static final Companion Companion;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 2)
    private final String md5;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 4)
    private final String path;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#STRING", tag = 1)
    private final String pluginName;
    @WireField(adapter = "com.heytap.nearx.protobuff.wire.ProtoAdapter#UINT64", tag = 3)
    private final Long size;

    /* compiled from: PluginInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/PluginInfo$Companion;", "", "()V", "ADAPTER", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/PluginInfo;", "cloudconfig-proto"}, k = 1, mv = {1, 1, 16})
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
        ADAPTER = new ProtoAdapter<PluginInfo>(FieldEncoding.LENGTH_DELIMITED, companion.getClass()) { // from class: com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            public PluginInfo decode(p7i p7i) {
                Intrinsics.checkParameterIsNotNull(p7i, "reader");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = null;
                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                objectRef4.element = null;
                return new PluginInfo((String) objectRef.element, (String) objectRef2.element, (Long) objectRef3.element, (String) objectRef4.element, WireUtilKt.forEachTag(p7i, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004b: RETURN  
                      (wrap: com.heytap.nearx.cloudconfig.bean.PluginInfo : 0x0048: CONSTRUCTOR  (r11v1 com.heytap.nearx.cloudconfig.bean.PluginInfo A[REMOVE]) = 
                      (wrap: java.lang.String : 0x0036: CHECK_CAST (r1v2 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0033: IGET  (r10v3 T A[REMOVE]) = (r10v2 'objectRef' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.String : 0x003b: CHECK_CAST (r2v2 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0038: IGET  (r10v4 T A[REMOVE]) = (r6v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.Long : 0x0040: CHECK_CAST (r3v2 java.lang.Long A[REMOVE]) = (java.lang.Long) (wrap: T : 0x003d: IGET  (r10v5 T A[REMOVE]) = (r7v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: java.lang.String : 0x0045: CHECK_CAST (r4v2 java.lang.String A[REMOVE]) = (java.lang.String) (wrap: T : 0x0042: IGET  (r10v6 T A[REMOVE]) = (r8v0 'objectRef4' kotlin.jvm.internal.Ref$ObjectRef) kotlin.jvm.internal.Ref.ObjectRef.element java.lang.Object))
                      (wrap: okio.ByteString : 0x002d: INVOKE  (r5v1 okio.ByteString A[REMOVE]) = 
                      (r11v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (wrap: com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1$decode$unknownFields$1 : 0x002a: CONSTRUCTOR  (r9v0 com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1$decode$unknownFields$1 A[REMOVE]) = 
                      (r10v2 'objectRef' kotlin.jvm.internal.Ref$ObjectRef)
                      (r11v0 'p7i' com.oplus.aiunit.vision.p7i)
                      (r6v0 'objectRef2' kotlin.jvm.internal.Ref$ObjectRef)
                      (r7v0 'objectRef3' kotlin.jvm.internal.Ref$ObjectRef)
                      (r8v0 'objectRef4' kotlin.jvm.internal.Ref$ObjectRef)
                     call: com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1$decode$unknownFields$1.<init>(kotlin.jvm.internal.Ref$ObjectRef, com.oplus.aiunit.vision.p7i, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.internal.Ref$ObjectRef):void type: CONSTRUCTOR)
                     type: STATIC call: com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(com.oplus.aiunit.vision.p7i, kotlin.jvm.functions.Function1):okio.ByteString)
                     call: com.heytap.nearx.cloudconfig.bean.PluginInfo.<init>(java.lang.String, java.lang.String, java.lang.Long, java.lang.String, okio.ByteString):void type: CONSTRUCTOR)
                     in method: com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.PluginInfo, file: classes6.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1$decode$unknownFields$1, state: NOT_LOADED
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
                    kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
                    r6.<init>()
                    r6.element = r0
                    kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
                    r7.<init>()
                    r7.element = r0
                    kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
                    r8.<init>()
                    r8.element = r0
                    com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1$decode$unknownFields$1 r9 = new com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1$decode$unknownFields$1
                    r0 = r9
                    r1 = r10
                    r2 = r11
                    r3 = r6
                    r4 = r7
                    r5 = r8
                    r0.<init>(r1, r2, r3, r4, r5)
                    okio.ByteString r5 = com.heytap.nearx.cloudconfig.bean.WireUtilKt.forEachTag(r11, r9)
                    com.heytap.nearx.cloudconfig.bean.PluginInfo r11 = new com.heytap.nearx.cloudconfig.bean.PluginInfo
                    T r10 = r10.element
                    r1 = r10
                    java.lang.String r1 = (java.lang.String) r1
                    T r10 = r6.element
                    r2 = r10
                    java.lang.String r2 = (java.lang.String) r2
                    T r10 = r7.element
                    r3 = r10
                    java.lang.Long r3 = (java.lang.Long) r3
                    T r10 = r8.element
                    r4 = r10
                    java.lang.String r4 = (java.lang.String) r4
                    r0 = r11
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.bean.PluginInfo$Companion$ADAPTER$1.decode(com.oplus.aiunit.vision.p7i):com.heytap.nearx.cloudconfig.bean.PluginInfo");
            }

            public void encode(q7i q7i, PluginInfo pluginInfo) {
                Intrinsics.checkParameterIsNotNull(q7i, "writer");
                Intrinsics.checkParameterIsNotNull(pluginInfo, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                protoAdapter.encodeWithTag(q7i, 1, pluginInfo.getPluginName());
                protoAdapter.encodeWithTag(q7i, 2, pluginInfo.getMd5());
                ProtoAdapter.UINT64.encodeWithTag(q7i, 3, pluginInfo.getSize());
                protoAdapter.encodeWithTag(q7i, 4, pluginInfo.getPath());
                q7i.c(pluginInfo.unknownFields());
            }

            public int encodedSize(PluginInfo pluginInfo) {
                Intrinsics.checkParameterIsNotNull(pluginInfo, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
                int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(2, pluginInfo.getMd5()) + protoAdapter.encodedSizeWithTag(1, pluginInfo.getPluginName());
                int encodedSizeWithTag2 = protoAdapter.encodedSizeWithTag(4, pluginInfo.getPath());
                ByteString unknownFields = pluginInfo.unknownFields();
                Intrinsics.checkExpressionValueIsNotNull(unknownFields, "value.unknownFields()");
                return Okio_api_250Kt.sizes(unknownFields) + encodedSizeWithTag2 + ProtoAdapter.UINT64.encodedSizeWithTag(3, pluginInfo.getSize()) + encodedSizeWithTag;
            }

            public PluginInfo redact(PluginInfo pluginInfo) {
                Intrinsics.checkParameterIsNotNull(pluginInfo, "value");
                return PluginInfo.copy$default(pluginInfo, null, null, null, null, ByteString.EMPTY, 15, null);
            }
        };
    }

    public PluginInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ PluginInfo copy$default(PluginInfo pluginInfo, String str, String str2, Long l, String str3, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pluginInfo.pluginName;
        }
        if ((i & 2) != 0) {
            str2 = pluginInfo.md5;
        }
        if ((i & 4) != 0) {
            l = pluginInfo.size;
        }
        if ((i & 8) != 0) {
            str3 = pluginInfo.path;
        }
        if ((i & 16) != 0) {
            byteString = pluginInfo.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "this.unknownFields()");
        }
        return pluginInfo.copy(str, str2, l, str3, byteString);
    }

    public final PluginInfo copy(String str, String str2, Long l, String str3, ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        return new PluginInfo(str, str2, l, str3, byteString);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PluginInfo)) {
            return false;
        }
        PluginInfo pluginInfo = (PluginInfo) obj;
        if (!Intrinsics.areEqual(unknownFields(), pluginInfo.unknownFields()) || !Intrinsics.areEqual(this.pluginName, pluginInfo.pluginName) || !Intrinsics.areEqual(this.md5, pluginInfo.md5) || !Intrinsics.areEqual(this.size, pluginInfo.size) || !Intrinsics.areEqual(this.path, pluginInfo.path)) {
            return false;
        }
        return true;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getPluginName() {
        return this.pluginName;
    }

    public final Long getSize() {
        return this.size;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = this.hashCode;
        if (i4 != 0) {
            return i4;
        }
        String str = this.pluginName;
        int i5 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i6 = i * 37;
        String str2 = this.md5;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 37;
        Long l = this.size;
        if (l != null) {
            i3 = l.hashCode();
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 37;
        String str3 = this.path;
        if (str3 != null) {
            i5 = str3.hashCode();
        }
        int i9 = i8 + i5;
        this.hashCode = i9;
        return i9;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message, java.lang.Object
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.pluginName != null) {
            qa3.a(new StringBuilder("pluginName="), this.pluginName, arrayList);
        }
        if (this.md5 != null) {
            qa3.a(new StringBuilder("md5="), this.md5, arrayList);
        }
        if (this.size != null) {
            arrayList.add("size=" + this.size);
        }
        if (this.path != null) {
            qa3.a(new StringBuilder("path="), this.path, arrayList);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "PluginInfo{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ PluginInfo(String str, String str2, Long l, String str3, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? ByteString.EMPTY : byteString);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PluginInfo(String str, String str2, Long l, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        Intrinsics.checkParameterIsNotNull(byteString, "unknownFields");
        this.pluginName = str;
        this.md5 = str2;
        this.size = l;
        this.path = str3;
    }
}
