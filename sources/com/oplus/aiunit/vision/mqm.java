package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.transform.MediaType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class mqm implements wd8 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qqm f7289a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ mqm(qqm qqm, List list, LinkedHashMap linkedHashMap, Function1 function1) {
        this.f7289a = qqm;
        this.b = list;
        this.c = linkedHashMap;
        this.d = function1;
    }

    @Override // com.oplus.aiunit.vision.wd8
    public final void a(Future future) {
        qqm qqm = this.f7289a;
        Intrinsics.checkNotNullParameter(qqm, "this$0");
        Map map = this.c;
        Intrinsics.checkNotNullParameter(map, "$result");
        Intrinsics.checkNotNullParameter(future, "future");
        List list = (List) d65.b(future);
        if (list != null) {
            map.put(MediaType.HEIF, list);
        }
        t5o t5o = qqm.b;
        List list2 = this.b;
        t5o.i(new ul9(list2), new wd8(list2, map, this.d) { // from class: com.oplus.aiunit.vision.oqm
            public final /* synthetic */ List b;
            public final /* synthetic */ Map c;
            public final /* synthetic */ Function1 d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.oplus.aiunit.vision.wd8
            public final void a(Future future2) {
                qqm qqm2 = qqm.this;
                Intrinsics.checkNotNullParameter(qqm2, "this$0");
                Map map2 = this.c;
                Intrinsics.checkNotNullParameter(map2, "$result");
                Intrinsics.checkNotNullParameter(future2, "hdrVideoMap");
                HashMap hashMap = (HashMap) d65.b(future2);
                if (hashMap != null) {
                    map2.putAll(hashMap);
                }
                qqm2.b.i(new ns9(this.b), 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002f: INVOKE  
                      (wrap: com.oplus.aiunit.vision.t5o : 0x001f: IGET  (r4v3 com.oplus.aiunit.vision.t5o A[REMOVE]) = (r0v0 'qqm2' com.oplus.aiunit.vision.qqm) com.oplus.aiunit.vision.qqm.b com.oplus.aiunit.vision.t5o)
                      (wrap: com.oplus.aiunit.vision.ns9 : 0x0025: CONSTRUCTOR  (r0v1 com.oplus.aiunit.vision.ns9 A[REMOVE]) = 
                      (wrap: java.util.List : 0x0023: IGET  (r2v2 java.util.List A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.oqm A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.oqm.b java.util.List)
                     call: com.oplus.aiunit.vision.ns9.<init>(java.util.List):void type: CONSTRUCTOR)
                      (wrap: com.oplus.aiunit.vision.pqm : 0x002c: CONSTRUCTOR  (r2v3 com.oplus.aiunit.vision.pqm A[REMOVE]) = 
                      (r1v1 'map2' java.util.Map)
                      (wrap: kotlin.jvm.functions.Function1 : 0x002a: IGET  (r3v1 kotlin.jvm.functions.Function1 A[REMOVE]) = (r3v0 'this' com.oplus.aiunit.vision.oqm A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.oqm.d kotlin.jvm.functions.Function1)
                     call: com.oplus.aiunit.vision.pqm.<init>(java.util.Map, kotlin.jvm.functions.Function1):void type: CONSTRUCTOR)
                     type: VIRTUAL call: com.oplus.aiunit.vision.t5o.i(com.oplus.aiunit.vision.ecb, com.oplus.aiunit.vision.wd8):com.oplus.aiunit.vision.o5o in method: com.oplus.aiunit.vision.oqm.a(java.util.concurrent.Future):void, file: classes8.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.pqm, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    com.oplus.aiunit.vision.qqm r0 = com.oplus.aiunit.vision.qqm.this
                    java.lang.String r1 = "this$0"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
                    java.util.Map r1 = r3.c
                    java.lang.String r2 = "$result"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
                    java.lang.String r2 = "hdrVideoMap"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                    java.lang.Object r4 = com.oplus.aiunit.vision.d65.b(r4)
                    java.util.HashMap r4 = (java.util.HashMap) r4
                    if (r4 == 0) goto L_0x001f
                    r1.putAll(r4)
                L_0x001f:
                    com.oplus.aiunit.vision.t5o r4 = r0.b
                    com.oplus.aiunit.vision.ns9 r0 = new com.oplus.aiunit.vision.ns9
                    java.util.List r2 = r3.b
                    r0.<init>(r2)
                    com.oplus.aiunit.vision.pqm r2 = new com.oplus.aiunit.vision.pqm
                    kotlin.jvm.functions.Function1 r3 = r3.d
                    r2.<init>(r1, r3)
                    r4.i(r0, r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oqm.a(java.util.concurrent.Future):void");
            }
        });
    }
}
