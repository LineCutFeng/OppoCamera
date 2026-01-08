package com.oplus.gallery.pictureeditorpage.app.preview.section;

import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.d90;
import com.oplus.aiunit.vision.g4j;
import com.oplus.aiunit.vision.luh;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tz1;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.w4d;
import com.oplus.aiunit.vision.wy5;
import com.oplus.aiunit.vision.x30;
import com.oplus.aiunit.vision.zz1;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PreviewPreCheckSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewPreCheckSection;", "Lcom/oplus/gallery/pictureeditorpage/app/preview/section/BasePreviewSheetSection;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PreviewPreCheckSection extends BasePreviewSheetSection {
    public final vn6 b;
    public d90 c;
    public zz1 d;
    public x30 e;
    public tz1 f;
    public final HashMap<Integer, Boolean> g;
    public final w4d h;
    public Function1<? super Boolean, Unit> i;

    /* compiled from: PreviewPreCheckSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewPreCheckSection$onResume$1", f = "PreviewPreCheckSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PreviewPreCheckSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PreviewPreCheckSection previewPreCheckSection, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = previewPreCheckSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PreviewPreCheckSection previewPreCheckSection;
            tz1 tz1;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                long currentTimeMillis = System.currentTimeMillis();
                g4j d = this.this$0.b.g.d();
                wy5.a(currentTimeMillis, new StringBuilder("topState, end! cost time: "), "ms", "PreviewPreCheckSection", null);
                if (!(d == null || this.this$0.g.containsKey(Boxing.boxInt(d.f4417a)) || (tz1 = (previewPreCheckSection = this.this$0).f) == null)) {
                    tz1.f(previewPreCheckSection.b);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewPreCheckSection(BaseActivity baseActivity, vn6 vn6) {
        super(baseActivity);
        BaseActivity baseActivity2;
        Intrinsics.checkNotNullParameter(baseActivity, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        this.b = vn6;
        q8h q8h = vn6.c;
        if (q8h != null) {
            baseActivity2 = q8h.r0();
        } else {
            baseActivity2 = null;
        }
        this.c = new d90(baseActivity2);
        this.d = new zz1();
        this.e = new x30();
        this.g = new HashMap<>();
        this.h = new w4d();
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void b() {
        BaseActivity baseActivity;
        vn6 vn6 = this.b;
        q8h q8h = vn6.c;
        if (q8h != null) {
            baseActivity = q8h.r0();
        } else {
            baseActivity = null;
        }
        this.c = new d90(baseActivity);
        this.e = new x30();
        this.d = new zz1();
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), tfj.b(Dispatchers.INSTANCE), null, new luh(vn6.d, this, null), 2, null);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void e(g4j g4j) {
        k(g4j);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void f() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new a(this, null), 2, null);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void i(g4j g4j) {
        k(g4j);
    }

    public final void k(g4j g4j) {
        if (g4j != null) {
            HashMap<Integer, Boolean> hashMap = this.g;
            int i = g4j.f4417a;
            if (hashMap.containsKey(Integer.valueOf(i))) {
                Boolean bool = hashMap.get(Integer.valueOf(i));
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                this.c.f12252a.f11863a = bool.booleanValue();
                this.d.f12252a.f11863a = bool.booleanValue();
            }
        }
    }
}
