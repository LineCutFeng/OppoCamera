package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import com.oplus.aiunit.vision.vvg;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rvg implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vvg f9652a;
    public final /* synthetic */ vvg.c b;
    public final /* synthetic */ t7l c;
    public final /* synthetic */ zv5 d;
    public final /* synthetic */ Drawable e;

    public /* synthetic */ rvg(vvg vvg, t7l t7l, Drawable drawable, vvg.c cVar, zv5 zv5) {
        this.f9652a = vvg;
        this.b = cVar;
        this.c = t7l;
        this.d = zv5;
        this.e = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vvg vvg = this.f9652a;
        vvg.c cVar = this.b;
        t7l t7l = this.c;
        zv5 zv5 = this.d;
        Drawable drawable = this.e;
        Intrinsics.checkNotNullParameter(vvg, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "$this_performAttachContentToRenderer");
        Intrinsics.checkNotNullParameter(t7l, "$reply");
        Intrinsics.checkNotNullParameter(zv5, "$renderer");
        svg svg = new Runnable(t7l, drawable, cVar, zv5) { // from class: com.oplus.aiunit.vision.svg
            public final /* synthetic */ vvg.c b;
            public final /* synthetic */ t7l c;
            public final /* synthetic */ zv5 d;
            public final /* synthetic */ Drawable e;

            {
                this.b = r4;
                this.c = r2;
                this.d = r5;
                this.e = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                vvg vvg2 = vvg.this;
                vvg.c cVar2 = this.b;
                t7l t7l2 = this.c;
                zv5 zv52 = this.d;
                Drawable drawable2 = this.e;
                Intrinsics.checkNotNullParameter(vvg2, "this$0");
                Intrinsics.checkNotNullParameter(cVar2, "$this_performAttachContentToRenderer");
                Intrinsics.checkNotNullParameter(t7l2, "$reply");
                Intrinsics.checkNotNullParameter(zv52, "$renderer");
                uvg uvg = 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0023: CONSTRUCTOR  (r7v5 'uvg' com.oplus.aiunit.vision.uvg) = 
                      (r6v0 'vvg2' com.oplus.aiunit.vision.vvg)
                      (r2v0 't7l2' com.oplus.aiunit.vision.t7l)
                      (r3v0 'drawable2' android.graphics.drawable.Drawable)
                      (r4v0 'cVar2' com.oplus.aiunit.vision.vvg$c)
                      (r5v0 'zv52' com.oplus.aiunit.vision.zv5)
                     call: com.oplus.aiunit.vision.uvg.<init>(com.oplus.aiunit.vision.vvg, com.oplus.aiunit.vision.t7l, android.graphics.drawable.Drawable, com.oplus.aiunit.vision.vvg$c, com.oplus.aiunit.vision.zv5):void type: CONSTRUCTOR in method: com.oplus.aiunit.vision.svg.run():void, file: classes9.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.uvg, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                    	... 15 more
                    */
                /*
                    this = this;
                    com.oplus.aiunit.vision.vvg r6 = com.oplus.aiunit.vision.vvg.this
                    com.oplus.aiunit.vision.vvg$c r4 = r7.b
                    com.oplus.aiunit.vision.t7l r2 = r7.c
                    com.oplus.aiunit.vision.zv5 r5 = r7.d
                    android.graphics.drawable.Drawable r3 = r7.e
                    java.lang.String r7 = "this$0"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r7)
                    java.lang.String r7 = "$this_performAttachContentToRenderer"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
                    java.lang.String r7 = "$reply"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r7)
                    java.lang.String r7 = "$renderer"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r7)
                    com.oplus.aiunit.vision.uvg r7 = new com.oplus.aiunit.vision.uvg
                    r0 = r7
                    r1 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    r6.getClass()
                    android.view.Choreographer r0 = android.view.Choreographer.getInstance()
                    com.oplus.aiunit.vision.tvg r1 = new com.oplus.aiunit.vision.tvg
                    r1.<init>(r7)
                    r0.postFrameCallback(r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.svg.run():void");
            }
        };
        vvg.getClass();
        Choreographer.getInstance().postFrameCallback(new tvg(svg));
    }
}
