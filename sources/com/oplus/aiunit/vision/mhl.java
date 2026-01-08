package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: SuperTextAdjustSheet.kt */
/* loaded from: classes10.dex */
public final class mhl extends nw1 {
    public pil s;
    public Bitmap t;
    public Bitmap u;
    public yvl v;
    public boolean w;
    public boolean x;
    public boolean y = true;

    /* compiled from: SuperTextAdjustSheet.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.adjust.SuperTextAdjustSheet$resumeInternal$1", f = "SuperTextAdjustSheet.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $hasEnhanceEffect;
        int label;
        final /* synthetic */ mhl this$0;

        /* compiled from: SuperTextAdjustSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.adjust.SuperTextAdjustSheet$resumeInternal$1$1", f = "SuperTextAdjustSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.mhl$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0332a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $hasEnhanceEffect;
            int label;
            final /* synthetic */ mhl this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0332a(boolean z, mhl mhl, Continuation<? super C0332a> continuation) {
                super(2, continuation);
                this.$hasEnhanceEffect = z;
                this.this$0 = mhl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0332a(this.$hasEnhanceEffect, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$hasEnhanceEffect) {
                        this.this$0.e.j.a(0);
                    }
                    this.this$0.y = false;
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0332a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, mhl mhl, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$hasEnhanceEffect = z;
            this.this$0 = mhl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$hasEnhanceEffect, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$hasEnhanceEffect) {
                    mhl mhl = this.this$0;
                    mhl.f0(mhl.v);
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C0332a aVar = new C0332a(this.$hasEnhanceEffect, this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        Bitmap bitmap;
        vn6.g gVar;
        int i;
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        this.r = new com.oplus.gallery.business_lib.supertext.a(q8h.v0());
        pil pil = this.s;
        if (pil != null) {
            bitmap = pil.d.d;
        } else {
            bitmap = null;
        }
        Bitmap d0 = nw1.d0(bitmap);
        this.u = d0;
        if (vn6 != null) {
            gVar = vn6.b;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            gVar.e = new yyl(d0);
        }
        super.A(q8h, photoEditorView, zd6, vn6);
        if (a0() == null) {
            kg8.o("SuperTextAdjustSheet", "initialize failed! imagePack = " + a0(), null);
            return;
        }
        pil a0 = a0();
        if (a0 != null) {
            i = a0.d.e;
        } else {
            i = 0;
        }
        this.v = xvl.a(i);
        this.w = true;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void D() {
        Bitmap bitmap;
        pil pil = this.s;
        Bitmap bitmap2 = null;
        if (pil != null) {
            bitmap = pil.d.f2823a;
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            kg8.o("SuperTextAdjustSheet", "onCancel originImagePack.bitmap is null", null);
            return;
        }
        this.x = true;
        vn6.g gVar = this.c.b;
        if (pil != null) {
            bitmap2 = pil.d.f2823a;
        }
        gVar.e = new yyl(bitmap2);
        super.D();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int L(zd6.b bVar) {
        Bitmap bitmap;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap d0;
        com.oplus.gallery.business_lib.supertext.a aVar;
        int[] iArr;
        kg8.e("SuperTextAdjustSheet", "onSave, mIsSaving = " + this.j + ", this = " + this, null);
        if (this.j) {
            return 1;
        }
        this.j = true;
        if (!z()) {
            D();
            return 3;
        } else if (!this.w) {
            kg8.o("SuperTextAdjustSheet", "saveInternal: failed, not initialized.", null);
            return 7;
        } else {
            if (a0() != null) {
                pil a0 = a0();
                if (a0 != null) {
                    bitmap = a0.d.d;
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    if (bVar != null) {
                        bVar.onPrepared();
                    }
                    pe6 pe6 = this.e.h;
                    Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.adjust.EditorSuperTextAdjustUIController");
                    pil z0 = ((dt6) pe6).z0(null);
                    com.oplus.gallery.business_lib.supertext.a aVar2 = this.r;
                    if (aVar2 != null) {
                        Bitmap bitmap4 = this.u;
                        if (z0 != null) {
                            iArr = z0.d();
                        } else {
                            iArr = null;
                        }
                        bitmap2 = aVar2.a(bitmap4, iArr);
                    } else {
                        bitmap2 = null;
                    }
                    yvl yvl = this.v;
                    if (yvl == null || (aVar = this.r) == null) {
                        bitmap3 = null;
                    } else {
                        bitmap3 = aVar.c(yvl.c, bitmap2);
                    }
                    if (bitmap3 == null || (d0 = nw1.d0(bitmap3)) == null) {
                        return 7;
                    }
                    kg8.e("SuperTextAdjustSheet", "submitSaveTask, result = " + d0, null);
                    vn6 vn6 = this.c;
                    boolean e = vn6.g.e(d0, vn6.b.d);
                    c0();
                    yyl yyl = new yyl(d0);
                    this.d.d0(yyl);
                    this.c.b.f = yyl;
                    q(bVar, e);
                    pe6 pe62 = this.e.h;
                    Intrinsics.checkNotNull(pe62, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.adjust.EditorSuperTextAdjustUIController");
                    pil z02 = ((dt6) pe62).z0(d0);
                    if (z02 != null) {
                        this.c.b.f11340a = z02;
                    }
                    this.j = this.c.o(a0(), bVar, new nhl(bVar, this));
                    return 0;
                }
            }
            kg8.o("SuperTextAdjustSheet", "saveInternal: failed, imagePack is null.", null);
            return 5;
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void S() {
        boolean z;
        super.S();
        if (!this.w) {
            kg8.e("SuperTextAdjustSheet", "resumeInternal isInitialized.not()", null);
            return;
        }
        k3c.a(new StringBuilder("resumeInternal isFirstEnter = "), this.y, "SuperTextAdjustSheet", null);
        if (this.y) {
            yvl yvl = this.v;
            if (yvl == null || yvl.c != 0) {
                z = false;
            } else {
                z = true;
            }
            boolean z2 = !z;
            if (z2) {
                this.e.j.e(0);
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new a(z2, this, null), 2, null);
            return;
        }
        f0(this.v);
    }

    public final void e0() {
        t3c.a().post(new ws4(this, 5));
    }

    public final void f0(yvl yvl) {
        if (yvl == null) {
            e0();
            return;
        }
        Bitmap bitmap = this.u;
        int i = yvl.c;
        if (i != 0) {
            com.oplus.gallery.business_lib.supertext.a aVar = this.r;
            if (aVar == null) {
                e0();
                return;
            }
            bitmap = aVar.c(i, bitmap);
            if (bitmap == null) {
                e0();
                return;
            }
        }
        c0();
        yyl yyl = new yyl(bitmap);
        this.d.d0(yyl);
        this.c.b.f = yyl;
        this.t = bitmap;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        Integer num;
        Integer num2;
        pe6 pe6 = this.e.h;
        Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.adjust.EditorSuperTextAdjustUIController");
        int[] iArr = null;
        pil z0 = ((dt6) pe6).z0(null);
        if (z0 == null) {
            return false;
        }
        yvl yvl = this.v;
        if (yvl != null) {
            num = Integer.valueOf(yvl.c);
        } else {
            num = null;
        }
        pil pil = this.s;
        if (pil != null) {
            num2 = Integer.valueOf(pil.d.e);
        } else {
            num2 = null;
        }
        boolean z = !Intrinsics.areEqual(num, num2);
        pil pil2 = this.s;
        if (pil2 != null) {
            iArr = pil2.d();
        }
        boolean z2 = !Arrays.equals(iArr, z0.d());
        if (z || z2) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
