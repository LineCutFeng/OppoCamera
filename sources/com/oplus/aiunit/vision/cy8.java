package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.Looper;
import android.view.animation.BaseInterpolator;
import android.view.animation.PathInterpolator;
import com.heytap.mcssdk.constant.MessageConstant$CommandId;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.IdentityMatrix;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.foundation.opengl.transform.Vector;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* compiled from: GestureAnimator.java */
/* loaded from: classes9.dex */
public final class cy8 implements o8a {
    public static final PathInterpolator N = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public final dzk A;
    public final xan K;
    public final l38 L;
    public final Pose i;
    public final dzk x;
    public final dzk y;
    public final ezk z;

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f3042a = new Matrix();
    public final float[] b = new float[12];
    public final ArrayList<WeakReference<a>> c = new ArrayList<>();
    public boolean d = false;
    public boolean e = false;
    public final CompoundMatrixProxy f = new CompoundMatrixProxy();
    public final CompoundMatrixProxy g = new CompoundMatrixProxy();
    public final CompoundMatrixProxy h = new CompoundMatrixProxy();
    public final Pose j = new Pose();
    public final Pose k = new Pose();
    public final RectF l = new RectF();
    public final RectF m = new RectF();
    public final RectF n = new RectF();
    public final RectF o = new RectF();
    public final RectF p = new RectF();
    public final RectF q = new RectF();
    public final RectF r = new RectF();
    public final RectF s = new RectF();
    public final RectF t = new RectF();
    public final AABBBox u = new AABBBox();
    public final AABBBox v = new AABBBox();
    public final AABBBox w = new AABBBox();
    public c B = null;
    public b C = null;
    public final by8 D = new by8(this, Looper.getMainLooper());
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public float H = 1.0f;
    public int I = 0;
    public boolean J = false;
    public boolean M = true;

    /* compiled from: GestureAnimator.java */
    /* loaded from: classes9.dex */
    public interface a {
        void c(int i);

        void m(int i);

        void onAnimationStart(int i);
    }

    /* compiled from: GestureAnimator.java */
    /* loaded from: classes9.dex */
    public interface b {
        void k(int i, int i2, RectF rectF, RectF rectF2);
    }

    /* compiled from: GestureAnimator.java */
    /* loaded from: classes9.dex */
    public interface c {
    }

    public cy8() {
        Pose pose = new Pose();
        this.i = pose;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        PathInterpolator pathInterpolator = N;
        xan xan = new xan(pathInterpolator);
        this.K = xan;
        l38 l38 = new l38(pathInterpolator);
        this.L = l38;
        dzk dzk = new dzk(0.3f, 0.001f);
        this.x = dzk;
        dzk dzk2 = new dzk(0.3f, 0.001f);
        this.y = dzk2;
        ezk ezk = new ezk();
        this.z = ezk;
        dzk2.d = 255.0f;
        dzk.e = false;
        dzk2.e = false;
        ezk.i = false;
        dzk dzk3 = new dzk(0.25f, 0.001f);
        this.A = dzk3;
        dzk3.e = false;
        dzk3.c = 255.0f;
        dzk3.d = 255.0f;
        pose.setMirrorAnimator(l38);
        pose.setRotateAnimator(xan);
    }

    public static RectF J(RectF rectF, RectF rectF2) {
        float j = oya.j(rectF.width(), rectF.height(), rectF2.width(), rectF2.height(), 2);
        float width = (rectF.width() * j) / 2.0f;
        float height = (rectF.height() * j) / 2.0f;
        return new RectF(rectF2.centerX() - width, rectF2.centerY() - height, rectF2.centerX() + width, rectF2.centerY() + height);
    }

    public static boolean k(RectF rectF, RectF rectF2) {
        if (Math.abs(rectF.top - rectF2.top) >= 0.001f || Math.abs(rectF.left - rectF2.left) >= 0.001f || Math.abs(rectF.right - rectF2.right) >= 0.001f || Math.abs(rectF.bottom - rectF2.bottom) >= 0.001f) {
            return false;
        }
        return true;
    }

    public final synchronized boolean A() {
        return this.g.getDrawPartialArea();
    }

    public final synchronized boolean B() {
        boolean z;
        if (!this.r.isEmpty()) {
            if (!this.q.isEmpty()) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    public final synchronized boolean C() {
        boolean z;
        Pose pose = this.j;
        AxisAngleTransform compositeRotate = pose.getCompositeRotate();
        if (pose.equalsRzTSTransform(this.k) && compositeRotate.getAllPastTransform().equalsTransform(IdentityMatrix.INSTANCE)) {
            if (Float.compare(compositeRotate.getFormatAngle(), 0.0f) == 0) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    public final void D(a aVar) {
        if (aVar != null) {
            synchronized (this.c) {
                Iterator<WeakReference<a>> it = this.c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().get() == aVar) {
                            it.remove();
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
        }
    }

    public final void E() {
        c cVar = this.B;
        if (cVar != null && !this.d) {
            ((PhotoEditorView) cVar).t();
        }
    }

    public final void F(boolean z) {
        synchronized (this) {
            if (B()) {
                g();
                this.g.setDrawPartialArea(false);
                l38 l38 = this.L;
                l38.h = 0.0f;
                l38.i = 0.0f;
                l38.e = false;
                kg8.f("GestureAnimator", null, new Function0(z) { // from class: com.oplus.aiunit.vision.yx8

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ boolean f12758a;

                    {
                        this.f12758a = r1;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return "[revert] revert gesture animator withAnimation " + this.f12758a;
                    }
                });
                if (!z || !this.M) {
                    this.H = 1.0f;
                    this.g.reset();
                    this.h.reset();
                    this.i.set(this.k);
                    this.j.set(this.k);
                    this.i.affine(this.g, r(), s());
                    this.j.affine(this.h, r(), s());
                    RectF u = u();
                    RectF rectF = new RectF();
                    if (!rectF.setIntersect(u, this.q)) {
                        rectF.set(u);
                    }
                    ezk ezk = this.z;
                    ezk.getClass();
                    ezk.e = rectF.left;
                    ezk.g = rectF.top;
                    ezk.f = rectF.right;
                    ezk.h = rectF.bottom;
                    ezk ezk2 = this.z;
                    ezk2.f3904a = ezk2.e;
                    ezk2.b = ezk2.f;
                    ezk2.c = ezk2.g;
                    ezk2.d = ezk2.h;
                    this.p.set(rectF);
                    this.m.set(rectF);
                } else {
                    this.h.reset();
                    if (this.I % 2 == 0) {
                        this.i.apply(this.g.getFinalMatrix());
                        this.i.affine(this.g, r(), s());
                        this.j.set(this.k);
                        this.j.affine(this.h, r(), s());
                    } else {
                        j();
                    }
                    synchronized (this) {
                        xan xan = this.K;
                        xan.l = true;
                        xan.c();
                        this.g.setDrawPartialArea(false);
                        RectF u2 = u();
                        RectF rectF2 = new RectF();
                        if (!rectF2.setIntersect(u2, this.q)) {
                            rectF2.set(u2);
                        }
                        ezk ezk3 = this.z;
                        ezk3.getClass();
                        ezk3.e = rectF2.left;
                        ezk3.g = rectF2.top;
                        ezk3.f = rectF2.right;
                        ezk3.h = rectF2.bottom;
                        this.p.set(rectF2);
                    }
                }
                this.I = 0;
                E();
            }
        }
    }

    public final synchronized void G(float f, float f2, float f3) {
        kg8.f("GestureAnimator", null, new Function0(f, f2, f3) { // from class: com.oplus.aiunit.vision.jx8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ float f6082a;
            public final /* synthetic */ float b;
            public final /* synthetic */ float c;

            {
                this.f6082a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return String.format("[rotate] rotate %f° around (%f, %f) with animation", Float.valueOf(this.f6082a), Float.valueOf(this.b), Float.valueOf(this.c));
            }
        });
        this.f.reset();
        this.f.rotate(f, f2, f3);
        this.h.postConcat(this.f);
        this.j.apply(this.h);
        E();
    }

    public final synchronized void H(float f) {
        I(f, this.q.centerX(), this.q.centerY());
    }

    public final synchronized void I(float f, float f2, float f3) {
        kg8.f("GestureAnimator", null, new Function0(f, f2, f3) { // from class: com.oplus.aiunit.vision.ay8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ float f2143a;
            public final /* synthetic */ float b;
            public final /* synthetic */ float c;

            {
                this.f2143a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return String.format("[scale] scale %f%% around (%f, %f)", Float.valueOf(this.f2143a * 100.0f), Float.valueOf(this.b), Float.valueOf(this.c));
            }
        });
        this.f.reset();
        this.f.scale(f, f, f, f2, f3);
        this.h.postConcat(this.f);
        this.j.apply(this.h);
        E();
    }

    public final synchronized void K() {
        RectF rectF = this.r;
        RectF outBound = v(true).getOutBound();
        if (!rectF.contains(outBound)) {
            float max = Math.max(outBound.width() / rectF.width(), 1.0f);
            float max2 = Math.max(outBound.height() / rectF.height(), 1.0f);
            if (max > 1.0f || max2 > 1.0f) {
                H(Math.max(max, max2));
            }
        }
        float w = w();
        float x = x();
        if (x > w) {
            H(w / x);
            kg8.f("GestureAnimator", null, new Function0(w) { // from class: com.oplus.aiunit.vision.wx8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ float f11896a;

                {
                    this.f11896a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return String.format("[scaleImageBack] scale back to %f%%", Float.valueOf(this.f11896a * 100.0f));
                }
            });
        } else {
            kg8.f("GestureAnimator", null, new Function0(x) { // from class: com.oplus.aiunit.vision.xx8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ float f12310a;

                {
                    this.f12310a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return String.format("[scaleImageBack] scale back to %f%%", Float.valueOf(this.f12310a * 100.0f));
                }
            });
        }
    }

    public final synchronized void L() {
        float f;
        float f2;
        RectF rectF = this.r;
        RectF outBound = v(true).getOutBound();
        if (!k(rectF, outBound)) {
            float centerX = outBound.centerX();
            float centerY = outBound.centerY();
            float f3 = outBound.top;
            float f4 = rectF.top;
            if (f3 < f4) {
                f = Math.max((f3 - centerY) / (f4 - centerY), 1.0f);
            } else {
                f = 1.0f;
            }
            float f5 = outBound.bottom;
            float f6 = rectF.bottom;
            if (f5 > f6) {
                f = Math.max((f5 - centerY) / (f6 - centerY), f);
            }
            float f7 = outBound.left;
            float f8 = rectF.left;
            if (f7 < f8) {
                f2 = Math.max((f7 - centerX) / (f8 - centerX), 1.0f);
            } else {
                f2 = 1.0f;
            }
            float f9 = outBound.right;
            float f10 = rectF.right;
            if (f9 > f10) {
                f2 = Math.max((f9 - centerX) / (f10 - centerX), f2);
            }
            float max = Math.max(f2, 1.0f);
            float max2 = Math.max(f, 1.0f);
            if (Float.compare(max, 1.0f) > 0 || Float.compare(max2, 1.0f) > 0) {
                float max3 = Math.max(max, max2);
                H(max3);
                if (!A()) {
                    m();
                }
                E();
                kg8.f("GestureAnimator", null, new Function0(max3) { // from class: com.oplus.aiunit.vision.zx8
                    public final /* synthetic */ float b;

                    {
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return String.format("[scaleOutBoundToFitClipRect] scale image with %f, now scale is %f", Float.valueOf(this.b), Float.valueOf(cy8.this.x()));
                    }
                });
            }
        }
    }

    public final synchronized void M(float f, float f2) {
        kg8.f("GestureAnimator", null, new Function0(f, f2) { // from class: com.oplus.aiunit.vision.ix8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ float f5667a;
            public final /* synthetic */ float b;

            {
                this.f5667a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return String.format("[scroll] scroll (%f, %f)", Float.valueOf(this.f5667a), Float.valueOf(this.b));
            }
        });
        this.f.reset();
        this.f.postConcat(this.g.calculateTranslateTransform(f, f2, r(), s()));
        this.h.preConcat(this.f);
        this.j.apply(this.h);
        E();
    }

    public final synchronized void N() {
        float f;
        float f2;
        RectF rectF = this.r;
        RectF outBound = v(false).getOutBound();
        if (!k(rectF, outBound)) {
            float centerX = outBound.centerX();
            float centerY = outBound.centerY();
            float centerX2 = rectF.centerX();
            float centerY2 = rectF.centerY();
            if (centerX < centerX2) {
                f = Math.max(rectF.left - outBound.left, 0.0f);
            } else {
                f = Math.min(rectF.right - outBound.right, 0.0f);
            }
            if (centerY < centerY2) {
                f2 = Math.max(rectF.top - outBound.top, 0.0f);
            } else {
                f2 = Math.min(rectF.bottom - outBound.bottom, 0.0f);
            }
            if (!(f == 0.0f && f2 == 0.0f)) {
                float[] fArr = {f, f2, 0.0f};
                this.h.map3DVectors(fArr);
                X(fArr[0], fArr[1]);
                kg8.f("GestureAnimator", null, new tx8(fArr, 0));
            }
        }
    }

    public final void O(boolean z) {
        this.M = z;
        nl.f("[setAnimationEnable] isAnimationEnable:", z, "GestureAnimator", null);
        if (!this.M) {
            m();
        }
    }

    public final synchronized void P(float f, float f2, float f3, float f4) {
        if (bi8.g0()) {
            kg8.e("GestureAnimator", String.format(Locale.ENGLISH, "[setClipRect] rect = [%f, %f, %f, %f]", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)), null);
        }
        this.p.set(f, f2, f3, f4);
        ezk ezk = this.z;
        ezk.e = f;
        ezk.f = f3;
        ezk.g = f2;
        ezk.h = f4;
        ezk.f3904a = f;
        ezk.b = f3;
        ezk.c = f2;
        ezk.d = f4;
        E();
    }

    public final synchronized void Q(RectF rectF, boolean z, int i) {
        RectF rectF2 = new RectF(this.q);
        this.q.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
        kg8.e("GestureAnimator", "setDisplayRect, mDisplayRect = " + this.q + " withAnimation " + z + " executeType " + i, null);
        if (i == 1) {
            l(z, rectF2, this.q);
        } else if (i == 2) {
            F(z);
        }
    }

    public final synchronized void R(int i, int i2) {
        boolean z;
        float width;
        float centerX;
        float centerY;
        kg8.e("GestureAnimator", "[setImageSize] image size is (" + i + ", " + i2 + ")", null);
        float f = (float) i;
        if (this.r.width() != f || this.r.height() != ((float) i2)) {
            float f2 = (float) i2;
            if (Math.abs((this.r.width() / f) - (this.r.height() / f2)) < 0.01f) {
                z = true;
            } else {
                z = false;
            }
            boolean B = B();
            if (!z || !B) {
                this.r.set(0.0f, 0.0f, f, f2);
                F(false);
            } else {
                synchronized (this) {
                    Pose pose = this.j;
                    RectF u = u();
                    width = u.width();
                    float height = u.height();
                    if (width <= height) {
                        width = height;
                    }
                    centerX = u.centerX();
                    centerY = u.centerY();
                    float degree = pose.getDegree();
                    this.r.set(0.0f, 0.0f, f, f2);
                    F(false);
                    synchronized (this) {
                        this.K.l = false;
                        G(degree, this.q.centerX(), this.q.centerY());
                    }
                }
                RectF u2 = u();
                float width2 = u2.width();
                float height2 = u2.height();
                float centerX2 = u2.centerX();
                float centerY2 = u2.centerY();
                if (width2 <= height2) {
                    width2 = height2;
                }
                I(width / width2, centerX2, centerY2);
                X(centerX2 - centerX, centerY2 - centerY);
                m();
            }
        }
    }

    public final synchronized void S(float f, float f2) {
        this.s.set(0.0f, 0.0f, f, f2);
        if (!this.l.isEmpty() && (this.l.width() < this.s.width() || this.l.height() < this.s.height())) {
            F(false);
        }
    }

    public final void T() {
        kg8.e("GestureAnimator", String.format("[showClipRectDelay] delay %dms to show clip rect", 433L), null);
        kg8.e("GestureAnimator", "[removeClipRectMessages]", null);
        by8 by8 = this.D;
        by8.removeMessages(MessageConstant$CommandId.COMMAND_STATISTIC);
        by8.removeMessages(MessageConstant$CommandId.COMMAND_UNREGISTER);
        by8.sendEmptyMessageDelayed(MessageConstant$CommandId.COMMAND_UNREGISTER, 433);
    }

    public final void U() {
        kg8.e("GestureAnimator", "[showGridLine]", null);
        by8 by8 = this.D;
        by8.removeMessages(12289);
        by8.removeMessages(MessageConstant$CommandId.COMMAND_BASE);
        this.x.d = 255.0f;
        E();
    }

    public final void V(long j, PathInterpolator pathInterpolator, boolean z) {
        Vector.setDiffFactor(0.0f);
        synchronized (this) {
            this.i.reset();
            this.i.apply(this.g);
            this.i.storeOriginVector();
        }
        t3c.a().post(new Runnable(pathInterpolator, j, z) { // from class: com.oplus.aiunit.vision.sx8
            public final /* synthetic */ BaseInterpolator b;
            public final /* synthetic */ long c;
            public final /* synthetic */ boolean d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                cy8 cy8 = cy8.this;
                cy8.getClass();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(this.b);
                ofFloat.setDuration(this.c);
                ofFloat.addUpdateListener(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0020: INVOKE  
                      (r1v2 'ofFloat' android.animation.ValueAnimator)
                      (wrap: com.oplus.aiunit.vision.rx8 : 0x001d: CONSTRUCTOR  (r2v2 com.oplus.aiunit.vision.rx8 A[REMOVE]) = 
                      (r0v0 'cy8' com.oplus.aiunit.vision.cy8)
                      (wrap: boolean : 0x001b: IGET  (r4v1 boolean A[REMOVE]) = (r4v0 'this' com.oplus.aiunit.vision.sx8 A[IMMUTABLE_TYPE, THIS]) com.oplus.aiunit.vision.sx8.d boolean)
                     call: com.oplus.aiunit.vision.rx8.<init>(com.oplus.aiunit.vision.cy8, boolean):void type: CONSTRUCTOR)
                     type: VIRTUAL call: android.animation.ValueAnimator.addUpdateListener(android.animation.ValueAnimator$AnimatorUpdateListener):void in method: com.oplus.aiunit.vision.sx8.run():void, file: classes9.dex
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.rx8, state: NOT_LOADED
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
                    com.oplus.aiunit.vision.cy8 r0 = com.oplus.aiunit.vision.cy8.this
                    r0.getClass()
                    r1 = 2
                    float[] r1 = new float[r1]
                    r1 = {x0028: FILL_ARRAY_DATA  , data: [0, 1065353216} // fill-array
                    android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofFloat(r1)
                    android.view.animation.BaseInterpolator r2 = r4.b
                    r1.setInterpolator(r2)
                    long r2 = r4.c
                    r1.setDuration(r2)
                    com.oplus.aiunit.vision.rx8 r2 = new com.oplus.aiunit.vision.rx8
                    boolean r4 = r4.d
                    r2.<init>(r0, r4)
                    r1.addUpdateListener(r2)
                    r1.start()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.sx8.run():void");
            }
        });
        if (z) {
            this.F = true;
        } else {
            this.G = true;
        }
    }

    public final synchronized void W(RectF rectF, RectF rectF2) {
        this.d = true;
        F(false);
        float height = rectF.height() / rectF2.height();
        float centerX = rectF2.centerX();
        float centerY = rectF2.centerY();
        I(height, centerX, centerY);
        X(centerX - rectF.centerX(), centerY - rectF.centerY());
        m();
        F(true);
        this.d = false;
    }

    public final synchronized void X(float f, float f2) {
        kg8.f("GestureAnimator", null, new Function0(f, f2) { // from class: com.oplus.aiunit.vision.ux8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ float f11013a;
            public final /* synthetic */ float b;

            {
                this.f11013a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return String.format("[translate] translate (%f, %f)", Float.valueOf(this.f11013a), Float.valueOf(this.b));
            }
        });
        this.f.reset();
        this.f.translate(-f, -f2);
        this.h.postConcat(this.f);
        this.j.apply(this.h);
        E();
    }

    public final void Y() {
        xan xan = this.K;
        xan.h.clear();
        ArrayList<Vector> arrayList = xan.h;
        Pose pose = this.i;
        arrayList.add(pose.getPolyOg());
        xan.h.add(pose.getPolyUp());
        xan.h.add(pose.getPolyRt());
        xan.h.add(pose.getPolyFt());
        xan.i.clear();
        ArrayList<Vector> arrayList2 = xan.i;
        Pose pose2 = this.j;
        arrayList2.add(pose2.getPolyOg());
        xan.i.add(pose2.getPolyUp());
        xan.i.add(pose2.getPolyRt());
        xan.i.add(pose2.getPolyFt());
    }

    public final synchronized RectF Z(RectF rectF) {
        RectF rectF2;
        float centerX = rectF.centerX() - this.q.centerX();
        float centerY = rectF.centerY() - this.q.centerY();
        float j = oya.j(rectF.width(), rectF.height(), this.q.width(), this.q.height(), 2);
        float centerX2 = this.q.centerX();
        float centerY2 = this.q.centerY();
        M(centerX, centerY);
        I(j, centerX2, centerY2);
        float width = rectF.width() * j * 0.5f;
        float height = rectF.height() * j * 0.5f;
        rectF2 = new RectF(centerX2 - width, centerY2 - height, width + centerX2, height + centerY2);
        kg8.f("GestureAnimator", null, new Function0(rectF, rectF2, j, centerX2, centerY2, centerX, centerY) { // from class: com.oplus.aiunit.vision.ox8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ RectF f8262a;
            public final /* synthetic */ RectF b;
            public final /* synthetic */ float c;
            public final /* synthetic */ float d;
            public final /* synthetic */ float e;
            public final /* synthetic */ float f;
            public final /* synthetic */ float g;

            {
                this.f8262a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return String.format("[zoomIn] zoom in rect is %s, zoom to rect %s, sacle %f%% round (%f, %f), translate (%f %f)", this.f8262a, this.b, Float.valueOf(this.c * 100.0f), Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g));
            }
        });
        return rectF2;
    }

    @Override // com.oplus.aiunit.vision.o8a
    public final synchronized float a() {
        float f;
        RectF rectF = this.r;
        if (rectF == null) {
            f = 0.0f;
        } else {
            f = rectF.height();
        }
        return f;
    }

    public final synchronized void a0(RectF rectF) {
        RectF Z = Z(rectF);
        kg8.f("GestureAnimator", null, new Function0(rectF, Z) { // from class: com.oplus.aiunit.vision.mx8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ RectF f7366a;
            public final /* synthetic */ RectF b;

            {
                this.f7366a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "[zoomToRect] clip = " + this.f7366a + " -> dest = " + this.b;
            }
        });
        f(Z);
        this.p.set(Z);
        kg8.f("GestureAnimator", null, new Function0() { // from class: com.oplus.aiunit.vision.nx8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RectF rectF2;
                StringBuilder sb = new StringBuilder("[zoomToRect] finalClipRect = ");
                cy8 cy8 = cy8.this;
                synchronized (cy8) {
                    rectF2 = cy8.p;
                }
                sb.append(rectF2);
                return sb.toString();
            }
        });
        h(Z.left, Z.top, Z.right, Z.bottom);
        K();
        N();
    }

    @Override // com.oplus.aiunit.vision.o8a
    public final synchronized float b() {
        float f;
        RectF rectF = this.r;
        if (rectF == null) {
            f = 0.0f;
        } else {
            f = rectF.width();
        }
        return f;
    }

    @Override // com.oplus.aiunit.vision.o8a
    public final synchronized Matrix c() {
        return this.g.getFinalMatrix();
    }

    public final void d(a aVar) {
        boolean z;
        if (aVar != null) {
            synchronized (this.c) {
                Iterator<WeakReference<a>> it = this.c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().get() == aVar) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    this.c.add(new WeakReference<>(aVar));
                }
            }
        }
    }

    public final boolean e() {
        boolean a2;
        boolean a3;
        boolean a4;
        boolean drawPartialArea;
        int i;
        boolean z;
        RectF rectF;
        boolean z2;
        synchronized (this) {
            try {
                a2 = this.z.a();
                a3 = this.x.a();
                a4 = this.y.a();
                drawPartialArea = this.g.getDrawPartialArea();
                boolean a5 = this.A.a();
                if (a3) {
                    i = 8;
                } else {
                    i = 0;
                }
                z = a5 | false | a3 | a2 | a4;
                this.i.reset();
                this.i.apply(this.g);
                this.j.reset();
                this.j.apply(this.h);
                Y();
                if (!this.i.equals(this.j)) {
                    Pose pose = this.i;
                    Pose pose2 = this.j;
                    if (!this.F && !this.G) {
                        z2 = false;
                        i |= pose.forward(pose2, z2);
                        this.i.affine(this.g, r(), s());
                        z = true;
                    }
                    z2 = true;
                    i |= pose.forward(pose2, z2);
                    this.i.affine(this.g, r(), s());
                    z = true;
                } else {
                    xan xan = this.K;
                    xan.d = false;
                    xan.l = false;
                    this.L.d = false;
                }
                if (!this.K.d && !this.L.d) {
                    if (this.I == 0) {
                        this.H = 1.0f;
                    }
                    this.g.setDrawPartialArea(false);
                    drawPartialArea = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        List<a> o = o();
        if (!z && this.e) {
            for (a aVar : o) {
                aVar.c(i);
                aVar.m(i);
            }
        } else if (z && !this.e) {
            for (a aVar2 : o) {
                aVar2.onAnimationStart(i);
                aVar2.c(i);
            }
        } else if (!z || !this.e) {
            kg8.e("GestureAnimator", "animate: hasMoreAnimation is false and mIsLastFrameAnimated is false", null);
        } else {
            for (a aVar3 : o) {
                aVar3.c(i);
            }
        }
        if (a2 || a4 || a3 || drawPartialArea || this.J) {
            this.J = false;
            b bVar = this.C;
            if (bVar != null) {
                RectF p = p();
                int i2 = (int) this.x.c;
                int i3 = (int) this.y.c;
                synchronized (this) {
                    if (!A() || this.K.a() >= 0.99f) {
                        this.o.set(this.m);
                    } else {
                        RectF rectF2 = this.o;
                        rectF2.set(Math.min(rectF2.left, this.z.e), Math.min(this.o.top, this.z.g), Math.max(this.o.right, this.z.f), Math.max(this.o.bottom, this.z.h));
                    }
                    rectF = this.o;
                }
                bVar.k(i2, i3, p, rectF);
            }
        }
        this.e = z;
        return z;
    }

    public final synchronized void f(RectF rectF) {
        this.f3042a.reset();
        this.h.makeFinalMatrix(r(), s());
        if (this.h.getFinalMatrix().invert(this.f3042a)) {
            float[] fArr = this.b;
            fArr[0] = rectF.left;
            fArr[1] = rectF.top;
            fArr[2] = 0.0f;
            fArr[3] = rectF.right;
            fArr[4] = rectF.bottom;
            fArr[5] = 0.0f;
            this.f3042a.map3DPoints(fArr);
            RectF rectF2 = this.t;
            float[] fArr2 = this.b;
            rectF2.left = Math.min(fArr2[0], fArr2[3]);
            RectF rectF3 = this.t;
            float[] fArr3 = this.b;
            rectF3.top = Math.min(fArr3[1], fArr3[4]);
            RectF rectF4 = this.t;
            float[] fArr4 = this.b;
            rectF4.right = Math.max(fArr4[0], fArr4[3]);
            RectF rectF5 = this.t;
            float[] fArr5 = this.b;
            rectF5.bottom = Math.max(fArr5[1], fArr5[4]);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c7 A[Catch: all -> 0x0129, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003c, B:8:0x0044, B:10:0x0071, B:14:0x0091, B:23:0x00a8, B:27:0x00b6, B:30:0x00bc, B:32:0x00c0, B:34:0x00c7, B:36:0x00cd, B:37:0x00d2, B:39:0x00da, B:40:0x00e4, B:42:0x00ea, B:43:0x00ef, B:45:0x00f7, B:46:0x0100), top: B:51:0x0003 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e4 A[Catch: all -> 0x0129, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x003c, B:8:0x0044, B:10:0x0071, B:14:0x0091, B:23:0x00a8, B:27:0x00b6, B:30:0x00bc, B:32:0x00c0, B:34:0x00c7, B:36:0x00cd, B:37:0x00d2, B:39:0x00da, B:40:0x00e4, B:42:0x00ea, B:43:0x00ef, B:45:0x00f7, B:46:0x0100), top: B:51:0x0003 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void g() {
        /*
        // Method dump skipped, instructions count: 300
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cy8.g():void");
    }

    public final synchronized void h(float f, float f2, float f3, float f4) {
        if (bi8.g0()) {
            kg8.e("GestureAnimator", String.format(Locale.ENGLISH, "[setClipRect] rect = [%f, %f, %f, %f]", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)), null);
        }
        this.p.set(f, f2, f3, f4);
        ezk ezk = this.z;
        ezk.e = f;
        ezk.f = f3;
        ezk.g = f2;
        ezk.h = f4;
        p();
        E();
    }

    public final synchronized void i(AxisAngleTransform axisAngleTransform) {
        float f;
        AxisAngleTransform axisAngleTransform2 = this.g.getAxisAngleTransform();
        if (axisAngleTransform.getAxis().equals(axisAngleTransform2.getAxis())) {
            f = axisAngleTransform2.getAngle();
        } else {
            f = 0.0f;
        }
        l38 l38 = this.L;
        float angle = axisAngleTransform.getAngle();
        l38.h = f;
        l38.i = angle;
        l38.e = false;
        l38 l382 = this.L;
        l382.d = true;
        l382.c = System.currentTimeMillis();
        l382.e = false;
        this.g.setDrawPartialArea(true);
    }

    public final synchronized void j() {
        Vector axis = this.g.getAxisAngleTransform().getAxis();
        float formatAngle = this.g.getAxisAngleTransform().getFormatAngle();
        AxisAngleTransform axisAngleTransform = this.g.getAxisAngleTransform();
        axisAngleTransform.apply(new AxisAngleTransform(axisAngleTransform.getAxis(), -axisAngleTransform.getAngle()));
        this.g.makeFinalMatrix(r(), s());
        CompoundMatrixProxy compoundMatrixProxy = this.g;
        compoundMatrixProxy.set(compoundMatrixProxy.getFinalMatrix());
        this.g.setAxisAngleTransform(new AxisAngleTransform(axis.clone(), formatAngle));
        this.i.apply(this.g);
        this.i.affine(this.g, r(), s());
        this.j.set(this.k);
        this.j.affine(this.h, r(), s());
        this.h.setAxisAngleTransform(new AxisAngleTransform(axis.clone(), 0.0f));
        this.j.apply(this.h);
        this.j.affine(this.h, r(), s());
        i(this.h.getAxisAngleTransform());
    }

    public final synchronized void l(boolean z, RectF rectF, RectF rectF2) {
        if (B() && !this.p.isEmpty()) {
            kg8.f("GestureAnimator", null, new Function0(z, rectF, rectF2) { // from class: com.oplus.aiunit.vision.kx8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ boolean f6507a;
                public final /* synthetic */ RectF b;
                public final /* synthetic */ RectF c;

                {
                    this.f6507a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "evolution. withAnimation = " + this.f6507a + ", prevDisplayRect = " + this.b + ", displayClipRect = " + this.c;
                }
            });
            g();
            float j = oya.j(this.p.width(), this.p.height(), rectF2.width(), rectF2.height(), 2);
            float centerX = rectF2.centerX() - rectF.centerX();
            float centerY = rectF2.centerY() - rectF.centerY();
            if (!z || !this.M) {
                this.f.reset();
                this.f.translate(centerX, centerY);
                this.f.scale(j, j, j, this.p.centerX(), this.p.centerY());
                this.h.postConcat(this.f);
                this.j.apply(this.h);
                this.i.set(this.j);
                this.g.set(this.h);
                this.i.affine(this.g, r(), s());
                RectF J = J(this.p, rectF2);
                this.p.set(J);
                this.m.set(J);
                E();
            } else {
                I(j, this.p.centerX(), this.p.centerY());
                X(-centerX, -centerY);
                RectF rectF3 = this.p;
                rectF3.set(J(rectF3, rectF2));
                if (centerX == 0.0f && centerY == 0.0f && ((double) j) == 1.0d) {
                    o().forEach(new lx8());
                }
            }
        }
    }

    public final synchronized void m() {
        kg8.d("GestureAnimator", "[forceStop]");
        this.g.reset();
        this.i.set(this.j);
        this.i.affine(this.g, r(), s());
        E();
    }

    public final synchronized RectF n() {
        g();
        this.h.reset();
        this.i.set(this.k);
        this.j.set(this.k);
        this.i.affine(this.g, r(), s());
        this.j.affine(this.h, r(), s());
        return u();
    }

    public final List<a> o() {
        synchronized (this.c) {
            if (this.c.isEmpty()) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<WeakReference<a>> it = this.c.iterator();
            while (it.hasNext()) {
                a aVar = it.next().get();
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
            return arrayList;
        }
    }

    public final synchronized RectF p() {
        if (!A()) {
            RectF rectF = this.m;
            ezk ezk = this.z;
            rectF.set(ezk.f3904a, ezk.c, ezk.b, ezk.d);
            this.n.set(this.m);
        } else if (this.K.a() < 0.5f) {
            this.m.set(this.n);
        } else {
            RectF rectF2 = this.m;
            ezk ezk2 = this.z;
            rectF2.set(ezk2.e, ezk2.g, ezk2.f, ezk2.d);
        }
        return this.m;
    }

    public final synchronized RectF q() {
        this.v.set(this.r);
        this.v.mapByMatrix(this.g);
        return this.v.getOutBound();
    }

    public final synchronized float r() {
        float f;
        RectF rectF = this.q;
        if (rectF != null) {
            f = rectF.centerX();
        } else {
            f = 0.0f;
        }
        return f;
    }

    public final synchronized float s() {
        float f;
        RectF rectF = this.q;
        if (rectF != null) {
            f = rectF.centerY();
        } else {
            f = 0.0f;
        }
        return f;
    }

    public final synchronized RectF t() {
        return this.q;
    }

    public final synchronized RectF u() {
        AABBBox aABBBox;
        aABBBox = this.u;
        synchronized (this) {
        }
        return this.u.getOutBound();
        aABBBox.set(this.r);
        this.h.makeFinalMatrix(r(), s());
        this.u.mapByMatrix(this.h.getFinalMatrix());
        return this.u.getOutBound();
    }

    public final synchronized AABBBox v(boolean z) {
        AABBBox aABBBox;
        aABBBox = this.w;
        aABBBox.set(this.p);
        this.f3042a.reset();
        CompoundMatrixProxy compoundMatrixProxy = this.h;
        CompoundMatrixProxy compoundMatrixProxy2 = compoundMatrixProxy;
        if (z) {
            compoundMatrixProxy.makeFinalMatrix(r(), s());
            compoundMatrixProxy2 = this.h.getFinalMatrix();
        }
        if (compoundMatrixProxy2.invert(this.f3042a)) {
            aABBBox.mapByMatrix(this.f3042a);
        }
        return aABBBox;
    }

    public final synchronized float w() {
        return Math.max(this.k.getScale(), ((float) Math.hypot((double) this.q.width(), (double) this.q.height())) / Math.min(this.r.width(), this.r.height())) * 24.0f;
    }

    public final synchronized float x() {
        return this.j.getScale();
    }

    public final void y(boolean z) {
        kg8.d("GestureAnimator", "[hideClipRect] withAnimation " + z);
        dzk dzk = this.y;
        dzk.d = 0.0f;
        dzk.e = !z;
        if (!z) {
            this.J = true;
        }
        E();
    }

    public final synchronized boolean z() {
        RectF u = u();
        if (Math.abs(this.p.left - u.left) <= 0.01f && Math.abs(this.p.top - u.top) <= 0.01f && Math.abs(this.p.right - u.right) <= 0.01f) {
            if (Math.abs(this.p.bottom - u.bottom) <= 0.01f) {
                return false;
            }
        }
        return true;
    }
}
