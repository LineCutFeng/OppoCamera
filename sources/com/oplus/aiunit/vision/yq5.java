package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleBeanId;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DoodleSection.kt */
/* loaded from: classes10.dex */
public final class yq5 extends cre {
    public final /* synthetic */ DoodleSection b;

    /* compiled from: DoodleSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onAddedNode]";
        }
    }

    /* compiled from: DoodleSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$initListener$2$onAddedNode$2", f = "DoodleSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ DoodleSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(DoodleSection doodleSection, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = doodleSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DoodleSection doodleSection = this.this$0;
                gmd<Unit> gmd = doodleSection.z;
                if (gmd != null) {
                    Object[] objArr = new Object[1];
                    DoodleBeanId doodleBeanId = DoodleBeanId.UPDATE_DOODLE_CANVAS_BITMAP;
                    PaintView paintView = doodleSection.q;
                    if (paintView != null) {
                        bitmap = paintView.getCanvasBitmap();
                    } else {
                        bitmap = null;
                    }
                    objArr[0] = new tr5(doodleBeanId, false, null, false, bitmap, false, 3070);
                    gmd.a(objArr);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: DoodleSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onGenerateImage]";
        }
    }

    public yq5(DoodleSection doodleSection) {
        this.b = doodleSection;
    }

    @Override // com.oplus.aiunit.vision.cre, com.oplusos.vfxsdk.doodleengine.PaintView.g
    public final void c() {
        super.c();
        doj doj = DoodleSection.D;
        DoodleSection doodleSection = this.b;
        doodleSection.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection), Dispatchers.getMain(), null, new fr5(doodleSection, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.cre, com.oplusos.vfxsdk.doodleengine.PaintView.g
    public final void d(float f, float f2, float f3, int i) {
        super.d(f, f2, f3, i);
        doj doj = DoodleSection.D;
        DoodleSection doodleSection = this.b;
        doodleSection.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection), Dispatchers.getMain(), null, new hr5(doodleSection, f, f2, f3, null), 2, null);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void l() {
        kg8.i("PaintViewAdaptListener", a.INSTANCE, 2);
        DoodleSection doodleSection = this.b;
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection), Dispatchers.getMain(), null, new b(doodleSection, null), 2, null);
    }

    @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
    public final void m() {
        kg8.i("PaintViewAdaptListener", c.INSTANCE, 2);
        doj doj = DoodleSection.D;
        DoodleSection doodleSection = this.b;
        doodleSection.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection), Dispatchers.getMain(), null, new er5(doodleSection, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.cre, com.oplusos.vfxsdk.doodleengine.PaintView.g
    public final void o() {
        super.o();
        doj doj = DoodleSection.D;
        DoodleSection doodleSection = this.b;
        doodleSection.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(doodleSection), Dispatchers.getMain(), null, new gr5(doodleSection, null), 2, null);
    }
}
