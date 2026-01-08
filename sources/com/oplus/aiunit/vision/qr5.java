package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.qr5;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.zd6;

/* compiled from: DoodleSheet.java */
/* loaded from: classes10.dex */
public class qr5 extends ljk {
    public b r;
    public boolean s = false;
    public pr5 t;

    /* compiled from: DoodleSheet.java */
    /* loaded from: classes10.dex */
    public class a implements zd6.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ zd6.b f9132a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(zd6.b bVar) {
            this.f9132a = bVar;
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void a(int i) {
            zd6.b bVar = this.f9132a;
            if (bVar != null) {
                bVar.a(i);
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void b(Uri uri, fue fue, fue fue2, Bitmap bitmap) {
            zd6.b bVar = this.f9132a;
            if (bVar != null) {
                bVar.b(uri, fue, fue2, bitmap);
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void c(boolean z) {
            zd6.b bVar = this.f9132a;
            qr5 qr5 = qr5.this;
            if (z && qr5.s) {
                qr5.j = qr5.c.n(bVar);
            }
            if (!qr5.s && bVar != null) {
                bVar.c(z);
            }
        }

        @Override // com.oplus.aiunit.vision.zd6.b
        public final void onPrepared() {
            zd6.b bVar = this.f9132a;
            if (bVar != null) {
                bVar.onPrepared();
            }
        }
    }

    /* compiled from: DoodleSheet.java */
    /* loaded from: classes10.dex */
    public interface b {
        Bitmap a(Bitmap bitmap);

        boolean q();
    }

    /* compiled from: DoodleSheet.java */
    /* loaded from: classes10.dex */
    public class c implements na1.b<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        public final Bitmap f9133a;

        public c(Bitmap bitmap) {
            this.f9133a = bitmap;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            if (this.f9133a != null) {
                return true;
            }
            return false;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.na1.b
        public final Bitmap b(na1.d dVar) {
            b bVar = qr5.this.r;
            Bitmap bitmap = this.f9133a;
            if (bVar != null) {
                return bVar.a(bitmap);
            }
            return bitmap;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return false;
        }
    }

    public qr5() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void F() {
        boolean z;
        super.F();
        zd6 zd6 = this.e;
        if (zd6 instanceof dg6) {
            pe6 pe6 = zd6.h;
            r86 r86 = ((dg6) zd6).b;
            if (!(r86 == null || pe6.k == null)) {
                js6 js6 = r86.Q;
                String a2 = js6.a();
                if (TextUtils.equals(a2, js6.b) || TextUtils.equals(a2, js6.f6020a)) {
                    z = true;
                } else {
                    z = false;
                }
                this.s = z;
            }
            pr5 pr5 = new pr5((ig6) pe6);
            this.t = pr5;
            this.c.a(pr5);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public void G() {
        this.c.m(this.t);
        this.t = null;
        super.G();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        return super.L(new a(bVar));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void M() {
        super.M();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean N(MotionEvent motionEvent) {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        if (bVar != null) {
            bVar.onPrepared();
        }
        yyl yyl = this.c.b.e;
        if (yyl == null) {
            kg8.K("DoodleSheet", "saveInternal, texture is null!", null);
            q(bVar, false);
            return 2;
        }
        this.f.b(new rcj(yyl.f12773a), new na1.c(bVar) { // from class: com.oplus.aiunit.vision.mr5
            public final /* synthetic */ zd6.b b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                qr5 qr5 = qr5.this;
                zd6.b bVar2 = this.b;
                if (bitmap == null) {
                    qr5.getClass();
                } else if (qr5.r != null) {
                    if (qr5.f.c(new qr5.c(bitmap), 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.nr5, state: NOT_LOADED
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
                        	at jadx.core.codegen.ConditionGen.addCompare(ConditionGen.java:129)
                        	at jadx.core.codegen.ConditionGen.add(ConditionGen.java:57)
                        	at jadx.core.codegen.ConditionGen.add(ConditionGen.java:46)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                        	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:170)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:147)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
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
                        */
                    /*
                        this = this;
                        android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
                        r0 = 0
                        com.oplus.aiunit.vision.qr5 r1 = com.oplus.aiunit.vision.qr5.this
                        com.oplus.aiunit.vision.zd6$b r6 = r6.b
                        r2 = 0
                        java.lang.String r3 = "DoodleSheet"
                        if (r7 == 0) goto L_0x002c
                        com.oplus.aiunit.vision.qr5$b r4 = r1.r
                        if (r4 != 0) goto L_0x0011
                        goto L_0x002f
                    L_0x0011:
                        com.oplus.aiunit.vision.rtl r4 = r1.f
                        com.oplus.aiunit.vision.qr5$c r5 = new com.oplus.aiunit.vision.qr5$c
                        r5.<init>(r7)
                        com.oplus.aiunit.vision.nr5 r7 = new com.oplus.aiunit.vision.nr5
                        r7.<init>(r1, r6)
                        com.oplus.aiunit.vision.na1$e r7 = r4.c(r5, r7)
                        if (r7 != 0) goto L_0x0037
                        java.lang.String r7 = "saveInternal, DoodleSaveJob failed!"
                        com.oplus.aiunit.vision.kg8.K(r3, r7, r0)
                        r1.q(r6, r2)
                        goto L_0x0037
                    L_0x002c:
                        r1.getClass()
                    L_0x002f:
                        java.lang.String r7 = "saveInternal, load bitmap from texture failed!"
                        com.oplus.aiunit.vision.kg8.K(r3, r7, r0)
                        r1.q(r6, r2)
                    L_0x0037:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mr5.a(java.lang.Object):void");
                }
            });
            return 0;
        }

        @Override // com.oplus.aiunit.vision.ljk
        public String x() {
            return "DoodleSheet";
        }

        @Override // com.oplus.aiunit.vision.ljk
        public final boolean z() {
            b bVar = this.r;
            if (bVar != null) {
                return bVar.q();
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ljk
        public final void X() {
        }

        @Override // com.oplus.aiunit.vision.ljk
        public final void s(re8.c cVar) {
        }
    }
