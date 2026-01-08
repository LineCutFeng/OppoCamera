package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.oplus.aiunit.vision.ljk;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Sheet.java */
/* loaded from: classes10.dex */
public abstract class ljk implements l9e, kae {

    /* renamed from: a  reason: collision with root package name */
    public jy8 f6802a;
    public q8h b;
    public vn6 c;
    public PhotoEditorView d;
    public zd6 e;
    public rtl f;
    public yyl g;
    public myn k;
    public orf m;
    public c p;
    public re8.c q;
    public boolean h = false;
    public boolean i = true;
    public boolean j = false;
    public int l = 0;
    public boolean n = false;
    public boolean o = false;

    /* compiled from: Sheet.java */
    /* loaded from: classes10.dex */
    public static class a implements re8.a<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<ljk> f6803a;

        public a(ljk ljk) {
            this.f6803a = new WeakReference<>(ljk);
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            if (this.f6803a.get() != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            if (cVar.b) {
                kg8.e("Sheet", "InitJob, cancelled!", null);
                return Boolean.FALSE;
            }
            pe8 pe8 = cVar.d;
            if (pe8 == null) {
                kg8.K("Sheet", "InitJob, canvas is null!", null);
                return Boolean.FALSE;
            }
            ljk ljk = this.f6803a.get();
            if (ljk == null) {
                kg8.K("Sheet", "InitJob, sheet had release!", null);
                return Boolean.FALSE;
            }
            b bVar = new b(ljk);
            c cVar2 = new c(bVar, pe8);
            ljk.p = cVar2;
            synchronized (c.c) {
                HashMap<b, c> hashMap = c.d;
                if (!hashMap.containsKey(bVar)) {
                    hashMap.put(bVar, cVar2);
                }
            }
            ljk.H(cVar);
            return Boolean.TRUE;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            this.f6803a.clear();
            return false;
        }
    }

    /* compiled from: Sheet.java */
    /* loaded from: classes10.dex */
    public static class b implements re8.a<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<ljk> f6804a;

        public b(ljk ljk) {
            this.f6804a = new WeakReference<>(ljk);
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(re8.c cVar) {
            if (this.f6804a.get() != null) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(re8.c cVar) {
            if (cVar.b) {
                kg8.e("Sheet", "ReleaseJob, cancelled!", null);
                return Boolean.FALSE;
            } else if (cVar.d == null) {
                kg8.K("Sheet", "ReleaseJob, canvas is null!", null);
                return Boolean.FALSE;
            } else {
                synchronized (c.c) {
                    c.d.remove(this);
                }
                ljk ljk = this.f6804a.get();
                if (ljk != null) {
                    ljk.J();
                } else {
                    kg8.K("Sheet", "ReleaseJob, sheet had release!", null);
                }
                return Boolean.TRUE;
            }
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            this.f6804a.clear();
            return false;
        }
    }

    /* compiled from: Sheet.java */
    /* loaded from: classes10.dex */
    public static class c {
        public static final Object c = new Object();
        public static final HashMap<b, c> d = new HashMap<>();

        /* renamed from: a  reason: collision with root package name */
        public final b f6805a;
        public final int b;

        public c(b bVar, pe8 pe8) {
            this.f6805a = bVar;
            this.b = pe8.hashCode();
        }
    }

    /* compiled from: Sheet.java */
    /* loaded from: classes10.dex */
    public interface d {
        void a(boolean z, Bitmap bitmap, yyl yyl);
    }

    public ljk() {
        new Matrix();
    }

    public void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        this.b = q8h;
        this.c = vn6;
        this.f = vn6.h;
        this.d = photoEditorView;
        this.e = zd6;
        yyl yyl = vn6.b.e;
        if (yyl != null) {
            photoEditorView.d0(yyl);
            this.d.g0(false);
        }
        this.f6802a = new jy8(this.b.v0(), this);
        this.k = new myn(this.b.v0(), this.f);
        this.m = this.e.b.n0;
    }

    public final boolean B() {
        if (!this.h || !this.i) {
            return false;
        }
        return true;
    }

    public final PointF C(float f, float f2) {
        RectF rectF;
        PhotoEditorView photoEditorView = this.d;
        if (photoEditorView == null) {
            return new PointF(f, f2);
        }
        cy8 cy8 = photoEditorView.A;
        if (cy8 != null) {
            rectF = cy8.q();
        } else {
            rectF = null;
        }
        PointF pointF = new PointF();
        if (rectF != null) {
            float width = rectF.width();
            float height = rectF.height();
            if (Float.compare(width, 0.0f) == 0 || Float.compare(height, 0.0f) == 0) {
                pointF.set(0.0f, 0.0f);
            } else {
                float f3 = 1.0f / height;
                float f4 = rectF.left;
                float f5 = rectF.top;
                pointF.x = (f - f4) * (1.0f / width);
                pointF.y = (f2 - f5) * f3;
            }
        }
        return pointF;
    }

    public void D() {
        P(false);
        R();
        orf orf = this.m;
        if (orf != null) {
            orf.a(this.e.getClass());
        }
    }

    public void E(boolean z) {
        vn6.g gVar = this.c.b;
        if (z) {
            yyl yyl = gVar.e;
            if (yyl != null) {
                this.d.d0(yyl);
            } else {
                kg8.I("Sheet", "onCompare, preTexture is null!");
            }
        } else {
            yyl yyl2 = gVar.f;
            if (yyl2 != null) {
                this.d.d0(yyl2);
            } else {
                kg8.I("Sheet", "onCompare, postTexture is null!");
            }
        }
    }

    public void F() {
        this.n = true;
        kg8.d("Sheet", "onCreate: " + this);
    }

    public void G() {
        this.n = false;
        V();
        this.d.U = false;
        kg8.e("Sheet", "onDestroyed: " + this, null);
    }

    public void H(re8.c cVar) {
        s(cVar);
    }

    public void I() {
        StringBuilder sb = new StringBuilder("onPause: ");
        sb.append(this);
        sb.append(", mIsActive = ");
        k3c.a(sb, this.o, "Sheet", null);
        if (this.o) {
            this.o = false;
            re8.c cVar = this.q;
            if (cVar != null) {
                cVar.cancel();
            }
            O();
        }
    }

    public void J() {
        this.p = null;
    }

    public void K() {
        StringBuilder sb = new StringBuilder("onResume: ");
        sb.append(this);
        sb.append(", mIsActive = ");
        k3c.a(sb, this.o, "Sheet", null);
        if (!this.o) {
            this.o = true;
            S();
        }
    }

    public int L(zd6.b bVar) {
        kg8.d("Sheet", "onSave, mIsSaving = " + this.j + ", this = " + this);
        if (this.j) {
            return 1;
        }
        this.j = true;
        if (z()) {
            return T(bVar);
        }
        kg8.I("Sheet", "onSave, texture is no changed!");
        q(bVar, false);
        orf orf = this.m;
        if (orf == null) {
            return 3;
        }
        orf.a(this.e.getClass());
        return 3;
    }

    public void M() {
        kg8.d("Sheet", "onStop: " + this);
    }

    public boolean N(MotionEvent motionEvent) {
        jy8 jy8;
        if (this.o && (jy8 = this.f6802a) != null && jy8.a(motionEvent)) {
            return true;
        }
        return false;
    }

    public void O() {
        V();
    }

    public void P(boolean z) {
        vn6.g gVar = this.c.b;
        yyl yyl = gVar.e;
        yyl yyl2 = gVar.f;
        kg8.d("Sheet", String.format("releaseTexture, isSucceed: %b, , mTexture: %s, , preTexture: %s, , postTexture: %s", Boolean.valueOf(z), this.g, yyl, yyl2));
        boolean B = B();
        if (!z || B) {
            if (yyl2 != null) {
                yyl2.i();
                gVar.f = null;
                gVar.e = null;
                if (yyl != null) {
                    if (z) {
                        yyl.j();
                    } else {
                        yyl.k(B);
                    }
                    this.d.d0(yyl);
                }
            } else if (yyl != null) {
                if (z) {
                    yyl.j();
                } else {
                    yyl.k(B);
                }
                this.d.d0(yyl);
            }
        } else if (yyl2 != null) {
            if (yyl != null) {
                yyl.i();
            }
            yyl2.j();
            gVar.e = yyl2;
            gVar.f = null;
            this.d.d0(yyl2);
        } else {
            kg8.I("Sheet", "releaseTexture, save succeed but postTexture is null!");
            if (yyl != null) {
                yyl.j();
                this.d.d0(yyl);
            }
        }
    }

    public final void Q() {
        Bitmap w = w(true);
        if (w == null) {
            kg8.d("Sheet", "reloadTextureSync, bitmap is null!");
            return;
        }
        yyl yyl = new yyl(w);
        this.c.b.e = yyl;
        this.d.d0(yyl);
        this.d.g0(false);
        Bitmap v = v();
        if (v != null) {
            yyl yyl2 = new yyl(v);
            this.g = yyl2;
            this.c.b.f = yyl2;
            this.d.d0(yyl2);
            return;
        }
        this.c.b.f = null;
    }

    public void R() {
        boolean z;
        isn y = y();
        if (y == null || !y.j()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            try {
                Bitmap bitmap = this.c.k().c;
                if (bitmap != null) {
                    yyl yyl = new yyl(bitmap);
                    this.d.d0(yyl);
                    yyl yyl2 = this.c.b.e;
                    if (yyl2 != null) {
                        yyl2.i();
                    }
                    this.c.b.e = yyl;
                }
            } catch (Exception e) {
                kg8.l("Sheet", 3, "restoreTextureWhenExit error:" + e, null);
            }
        }
    }

    public void S() {
        if (this.c.b.e == null) {
            kg8.d("Sheet", "reloadTexture");
            Q();
        }
        U();
        X();
    }

    public int T(zd6.b bVar) {
        return 0;
    }

    public final void U() {
        re8.c cVar = this.q;
        if (cVar != null) {
            cVar.cancel();
        }
        this.q = this.f.a(new a(this));
    }

    public final void V() {
        b bVar;
        c cVar = this.p;
        if (cVar == null || (bVar = cVar.f6805a) == null) {
            kg8.K("Sheet", "startReleaseJob, had not ReleaseJob!", null);
        } else {
            this.f.a(bVar);
        }
    }

    public void W() {
        this.e.J(z());
    }

    public void X() {
        W();
    }

    public final void Y(yyl yyl, d dVar) {
        this.f.b(new rcj(yyl), new na1.c(dVar, yyl) { // from class: com.oplus.aiunit.vision.hjk
            public final /* synthetic */ ljk.d b;
            public final /* synthetic */ yyl c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                boolean z;
                Bitmap bitmap = (Bitmap) obj;
                ljk ljk = ljk.this;
                isn y = ljk.y();
                if (y == null || !y.j()) {
                    z = false;
                } else {
                    z = true;
                }
                ljk.d dVar2 = this.b;
                if (z) {
                    ijk ijk = new ijk(ljk, dVar2, bitmap);
                    isn y2 = ljk.y();
                    if (y2 != null) {
                        ljk.k.b(bitmap, ljk.p(), false, 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002f: INVOKE  
                              (wrap: com.oplus.aiunit.vision.myn : 0x0028: IGET  (r4v1 com.oplus.aiunit.vision.myn A[REMOVE]) = (r0v0 'ljk' com.oplus.aiunit.vision.ljk) com.oplus.aiunit.vision.ljk.k com.oplus.aiunit.vision.myn)
                              (r7v1 'bitmap' android.graphics.Bitmap)
                              (wrap: com.oplus.aiunit.vision.jsn : 0x0024: INVOKE  (r3v1 com.oplus.aiunit.vision.jsn A[REMOVE]) = (r0v0 'ljk' com.oplus.aiunit.vision.ljk) type: VIRTUAL call: com.oplus.aiunit.vision.ljk.p():com.oplus.aiunit.vision.jsn)
                              false
                              (wrap: com.oplus.aiunit.vision.jjk : 0x002c: CONSTRUCTOR  (r5v0 com.oplus.aiunit.vision.jjk A[REMOVE]) = 
                              (r0v0 'ljk' com.oplus.aiunit.vision.ljk)
                              (r7v1 'bitmap' android.graphics.Bitmap)
                              (r1v3 'y2' com.oplus.aiunit.vision.isn)
                              (r6v4 'ijk' com.oplus.aiunit.vision.ijk)
                             call: com.oplus.aiunit.vision.jjk.<init>(com.oplus.aiunit.vision.ljk, android.graphics.Bitmap, com.oplus.aiunit.vision.isn, com.oplus.aiunit.vision.ijk):void type: CONSTRUCTOR)
                             type: VIRTUAL call: com.oplus.aiunit.vision.myn.b(android.graphics.Bitmap, com.oplus.aiunit.vision.jsn, boolean, kotlin.jvm.functions.Function1):void in method: com.oplus.aiunit.vision.hjk.a(java.lang.Object):void, file: classes10.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.jjk, state: NOT_LOADED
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
                            	... 31 more
                            */
                        /*
                            this = this;
                            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
                            com.oplus.aiunit.vision.ljk r0 = com.oplus.aiunit.vision.ljk.this
                            com.oplus.aiunit.vision.isn r1 = r0.y()
                            r2 = 0
                            if (r1 == 0) goto L_0x0013
                            boolean r1 = r1.j()
                            if (r1 == 0) goto L_0x0013
                            r1 = 1
                            goto L_0x0014
                        L_0x0013:
                            r1 = r2
                        L_0x0014:
                            r3 = 0
                            com.oplus.aiunit.vision.ljk$d r4 = r6.b
                            if (r1 == 0) goto L_0x003e
                            com.oplus.aiunit.vision.ijk r6 = new com.oplus.aiunit.vision.ijk
                            r6.<init>(r0, r4, r7)
                            com.oplus.aiunit.vision.isn r1 = r0.y()
                            if (r1 == 0) goto L_0x0033
                            com.oplus.aiunit.vision.jsn r3 = r0.p()
                            com.oplus.aiunit.vision.myn r4 = r0.k
                            com.oplus.aiunit.vision.jjk r5 = new com.oplus.aiunit.vision.jjk
                            r5.<init>(r0, r7, r1, r6)
                            r4.b(r7, r3, r2, r5)
                            goto L_0x0056
                        L_0x0033:
                            java.lang.String r0 = "Sheet"
                            java.lang.String r1 = "[generateWatermarkTexture] can't generate watermark because image pack is null"
                            com.oplus.aiunit.vision.kg8.o(r0, r1, r3)
                            r6.a(r2, r7, r3)
                            goto L_0x0056
                        L_0x003e:
                            com.oplus.aiunit.vision.yyl r6 = r6.c
                            boolean r1 = r0.Z(r6, r7)
                            r4.a(r1, r7, r6)
                            if (r1 == 0) goto L_0x0056
                            com.oplus.aiunit.vision.vn6 r6 = r0.c
                            com.oplus.aiunit.vision.ewn r6 = r6.f11337a
                            com.oplus.gallery.pictureeditorpage.app.watermark.OperationType r7 = com.oplus.gallery.pictureeditorpage.app.watermark.OperationType.WATERMARK_OPERATION_NONE
                            com.oplus.aiunit.vision.jsn r0 = r0.p()
                            r6.b(r7, r0, r3)
                        L_0x0056:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hjk.a(java.lang.Object):void");
                    }
                });
            }

            public final boolean Z(yyl yyl, Bitmap bitmap) {
                yyl yyl2;
                if (bitmap == null || yyl == null) {
                    return false;
                }
                orf orf = this.m;
                if (orf != null) {
                    Class<?> cls = this.e.getClass();
                    Intrinsics.checkNotNullParameter(cls, "fromState");
                    for (fia fia : orf.d.values()) {
                        fia.d(cls);
                    }
                }
                vn6.g gVar = this.c.b;
                if (B()) {
                    yyl2 = gVar.e;
                } else {
                    yyl2 = gVar.f;
                }
                if (yyl2 != yyl) {
                    if (yyl2 != null) {
                        yyl2.i();
                    } else {
                        kg8.o("Sheet", "[updateTexture] can't release olderTexture because currentTexture is null", null);
                    }
                    this.d.d0(yyl);
                    if (B()) {
                        gVar.e = yyl;
                    } else {
                        gVar.f = yyl;
                    }
                }
                vn6 vn6 = this.c;
                return vn6.g.e(bitmap, vn6.b.d);
            }

            @Override // com.oplus.aiunit.vision.kae
            public final void b() {
                this.e.G();
            }

            @Override // com.oplus.aiunit.vision.kdj.b
            public boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
                return false;
            }

            @Override // com.oplus.aiunit.vision.kae
            public final void e() {
                zd6 zd6 = this.e;
                zd6.getClass();
                kg8.e("EditorBaseState", "onJobCancel", null);
                pe6 pe6 = zd6.h;
                if (pe6 != null) {
                    pe6.Z();
                }
                zd6.j.a(500);
            }

            @Override // com.oplus.aiunit.vision.f0a.a
            public final boolean g() {
                return false;
            }

            @Override // com.oplus.aiunit.vision.kdj.b
            public boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
                return false;
            }

            @Override // com.oplus.aiunit.vision.kdj.b
            public boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
                return false;
            }

            @Override // com.oplus.aiunit.vision.kae
            public void k(yyl yyl) {
                boolean z = false;
                try {
                    kg8.d("Sheet", "onJobEnd, texture = " + yyl);
                    if (yyl != null && (yyl.g() || yyl.d != null)) {
                        z = true;
                    }
                    if (!this.n) {
                        if (z) {
                            yyl.k(true);
                        }
                        kg8.I("Sheet", "onTextureUploaded, sheet is destroy! getSheetTag = " + x());
                        return;
                    }
                    if (z) {
                        this.d.d0(yyl);
                    }
                    X();
                } finally {
                    this.e.F(false);
                }
            }

            @Override // com.oplus.aiunit.vision.t5n.a
            public boolean n(MotionEvent motionEvent) {
                return false;
            }

            @Override // com.oplus.aiunit.vision.f0a.a
            public final boolean o() {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent motionEvent) {
                return false;
            }

            public final jsn p() {
                isn y = y();
                if (y != null) {
                    return y.c();
                }
                return new jsn();
            }

            public void q(zd6.b bVar, boolean z) {
                P(z);
                if (bVar != null) {
                    bVar.c(z);
                }
            }

            public void r(boolean z) {
                kg8.d("Sheet", "focusChange hasFocus: " + z);
            }

            public abstract void s(re8.c cVar);

            public final Context t() {
                q8h q8h = this.b;
                if (q8h != null) {
                    return q8h.v0();
                }
                return null;
            }

            public final Bitmap u(yyl yyl) {
                Bitmap bitmap;
                g4j k = this.c.k();
                if (k != null) {
                    bitmap = k.c;
                } else {
                    kg8.n("Sheet", "[getCurrentShowingBitmap] topState is null.");
                    if (yyl == null) {
                        kg8.n("Sheet", "[getBitmapByTextureTask] preEffectTexture is null.");
                        bitmap = null;
                    } else {
                        bitmap = this.c.b.f11340a.a();
                    }
                }
                if (bitmap == null) {
                    kg8.n("Sheet", "[getCurrentShowingBitmap] srcBitmap is null.");
                }
                return bitmap;
            }

            public Bitmap v() {
                return null;
            }

            public Bitmap w(boolean z) {
                Bitmap bitmap = this.c.f11337a.c;
                if (bitmap == null || bitmap.isRecycled()) {
                    return u(this.c.b.e);
                }
                if (z) {
                    return w52.f(bitmap, null);
                }
                return bitmap;
            }

            public String x() {
                return "Sheet";
            }

            public final isn y() {
                sua sua = this.c.b.f11340a;
                if (sua instanceof isn) {
                    return (isn) sua;
                }
                return null;
            }

            public boolean z() {
                yyl yyl = this.c.b.f;
                if (this.g == null || yyl == null || !yyl.h()) {
                    return false;
                }
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent motionEvent) {
            }
        }
