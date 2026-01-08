package com.oplus.gallery.pictureeditorpage.app.preview.section;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cvh;
import com.oplus.aiunit.vision.ewn;
import com.oplus.aiunit.vision.fyj;
import com.oplus.aiunit.vision.g4j;
import com.oplus.aiunit.vision.huh;
import com.oplus.aiunit.vision.isn;
import com.oplus.aiunit.vision.iuh;
import com.oplus.aiunit.vision.juh;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.r54;
import com.oplus.aiunit.vision.sua;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tla;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.xf1;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PreviewMosaicSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewMosaicSection;", "Lcom/oplus/gallery/pictureeditorpage/app/preview/section/BasePreviewSheetSection;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PreviewMosaicSection extends BasePreviewSheetSection {
    public final cvh b;
    public final vn6 c;
    public final PhotoEditorView d;
    public final Context e;
    public fyj g;
    public final HashMap<Integer, Boolean> f = new HashMap<>();
    public final juh h = new juh(this);
    public final iuh i = new iuh(this);
    public final huh j = new huh(this);

    /* compiled from: PreviewMosaicSection.kt */
    /* loaded from: classes10.dex */
    public static final class a implements tla {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PreviewMosaicSection f15314a;
        public final /* synthetic */ g4j b;

        public a(PreviewMosaicSection previewMosaicSection, g4j g4j) {
            this.f15314a = previewMosaicSection;
            this.b = g4j;
        }

        @Override // com.oplus.aiunit.vision.tla
        public final void a(boolean z, boolean z2) {
            g4j g4j = this.b;
            PreviewMosaicSection previewMosaicSection = this.f15314a;
            if (!z || z2) {
                previewMosaicSection.n(false, g4j);
            } else {
                previewMosaicSection.n(true, g4j);
            }
        }
    }

    /* compiled from: PreviewMosaicSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection$onResume$1", f = "PreviewMosaicSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPreviewMosaicSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewMosaicSection.kt\ncom/oplus/gallery/pictureeditorpage/app/preview/section/PreviewMosaicSection$onResume$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,237:1\n1#2:238\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PreviewMosaicSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PreviewMosaicSection previewMosaicSection, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = previewMosaicSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:15:0x0046, code lost:
            if (r1.j() == true) goto L_0x004a;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r8.label
                if (r0 != 0) goto L_0x0082
                kotlin.ResultKt.throwOnFailure(r9)
                long r1 = java.lang.System.currentTimeMillis()
                com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection r9 = r8.this$0
                com.oplus.aiunit.vision.vn6 r9 = r9.c
                com.oplus.aiunit.vision.tu2 r9 = r9.g
                com.oplus.aiunit.vision.g4j r9 = r9.d()
                if (r9 != 0) goto L_0x001d
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L_0x001d:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r0 = "topState, end! cost time: "
                r3.<init>(r0)
                java.lang.String r4 = "ms"
                java.lang.String r0 = "PreviewMosaicSection"
                r7 = 0
                r5 = r0
                r6 = r7
                com.oplus.aiunit.vision.wy5.a(r1, r3, r4, r5, r6)
                com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection r1 = r8.this$0
                com.oplus.aiunit.vision.vn6 r1 = r1.c
                com.oplus.aiunit.vision.vn6$g r1 = r1.b
                com.oplus.aiunit.vision.sua r1 = r1.f11340a
                boolean r2 = r1 instanceof com.oplus.aiunit.vision.isn
                if (r2 == 0) goto L_0x003d
                com.oplus.aiunit.vision.isn r1 = (com.oplus.aiunit.vision.isn) r1
                goto L_0x003e
            L_0x003d:
                r1 = r7
            L_0x003e:
                r2 = 0
                if (r1 == 0) goto L_0x0049
                boolean r1 = r1.j()
                r3 = 1
                if (r1 != r3) goto L_0x0049
                goto L_0x004a
            L_0x0049:
                r3 = r2
            L_0x004a:
                if (r3 != 0) goto L_0x0078
                com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection r1 = r8.this$0
                java.util.HashMap<java.lang.Integer, java.lang.Boolean> r1 = r1.f
                int r3 = r9.f4417a
                java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
                boolean r1 = r1.containsKey(r3)
                if (r1 != 0) goto L_0x0078
                com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection r1 = r8.this$0
                r1.getClass()
                java.lang.String r1 = "feature_is_support_privacy_protection_assistant"
                r3 = 6
                boolean r1 = com.oplus.aiunit.vision.bq4.e(r1, r2, r3)
                if (r1 == 0) goto L_0x0078
                java.lang.String r1 = "onResume call isSensitive"
                com.oplus.aiunit.vision.kg8.e(r0, r1, r7)
                android.graphics.Bitmap r0 = r9.c
                if (r0 == 0) goto L_0x0078
                com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection r1 = r8.this$0
                r1.k(r9, r0)
            L_0x0078:
                com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection r8 = r8.this$0
                android.content.Context r8 = r8.e
                com.oplus.aiunit.vision.xf1.a(r8)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L_0x0082:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PreviewMosaicSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection$startAutoMosaicDetect$1", f = "PreviewMosaicSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PreviewMosaicSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PreviewMosaicSection previewMosaicSection, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = previewMosaicSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                xf1.a(this.this$0.e);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PreviewMosaicSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection$updateSensitiveState$1", f = "PreviewMosaicSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isSensitive;
        final /* synthetic */ g4j $topState;
        int label;
        final /* synthetic */ PreviewMosaicSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PreviewMosaicSection previewMosaicSection, boolean z, g4j g4j, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = previewMosaicSection;
            this.$isSensitive = z;
            this.$topState = g4j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, this.$isSensitive, this.$topState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PreviewMosaicSection previewMosaicSection = this.this$0;
                previewMosaicSection.b.c.h.f12252a.b = this.$isSensitive;
                g4j g4j = this.$topState;
                if (g4j != null) {
                    previewMosaicSection.f.put(Boxing.boxInt(g4j.f4417a), Boxing.boxBoolean(this.$isSensitive));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewMosaicSection(BaseActivity baseActivity, cvh cvh, vn6 vn6, PhotoEditorView photoEditorView) {
        super(baseActivity);
        Intrinsics.checkNotNullParameter(baseActivity, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cvh, "sections");
        Intrinsics.checkNotNullParameter(vn6, "adapter");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
        this.b = cvh;
        this.c = vn6;
        this.d = photoEditorView;
        Context context = photoEditorView.e;
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.e = context;
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void b() {
        this.d.M(this.h);
        this.c.a(this.i);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void c() {
        fyj fyj = this.g;
        if (fyj != null) {
            fyj.e = null;
            fyj.c = null;
            fyj.d = null;
        }
        this.d.P(this.h);
        vn6 vn6 = this.c;
        ewn ewn = vn6.f11337a;
        ewn.getClass();
        huh huh = this.j;
        Intrinsics.checkNotNullParameter(huh, "listener");
        ewn.b.remove(huh);
        vn6.m(this.i);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void e(g4j g4j) {
        l(g4j);
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void f() {
        if (this.g != null) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new b(this, null), 2, null);
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void h() {
        kg8.e("PreviewMosaicSection", "onTextureChanged", null);
        m();
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.preview.section.BasePreviewSheetSection
    public final void i(g4j g4j) {
        l(g4j);
    }

    public final void k(g4j g4j, Bitmap bitmap) {
        Integer num;
        fyj fyj = this.g;
        Context context = this.e;
        if (fyj != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            num = Integer.valueOf(fyj.a(applicationContext));
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 100) {
            fyj fyj2 = this.g;
            if (fyj2 != null) {
                Context applicationContext2 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                r54 r54 = new r54(this, g4j, bitmap);
                Intrinsics.checkNotNullParameter(applicationContext2, "context");
                fyj2.e = r54;
                PicPrivacyParser.initAsync(applicationContext2, (PicPrivacyParser.InitCallBack) fyj2.j.getValue());
            }
        } else if (num != null && num.intValue() == 102) {
            n(true, g4j);
        } else {
            n(false, g4j);
        }
    }

    public final void l(g4j g4j) {
        if (g4j != null) {
            HashMap<Integer, Boolean> hashMap = this.f;
            int i = g4j.f4417a;
            if (hashMap.containsKey(Integer.valueOf(i)) && bq4.e("feature_is_support_privacy_protection_assistant", false, 6)) {
                Boolean bool = hashMap.get(Integer.valueOf(i));
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
                this.b.c.h.f12252a.b = bool.booleanValue();
            }
        }
    }

    public final void m() {
        boolean z;
        isn isn;
        PhotoEditorView photoEditorView = this.d;
        PhotoEditorView.a aVar = photoEditorView.h0;
        PhotoEditorView.a aVar2 = PhotoEditorView.a.ENDED;
        boolean z2 = true;
        if (aVar == aVar2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            vn6 vn6 = this.c;
            sua sua = vn6.b.f11340a;
            if (sua != null) {
                if (sua instanceof isn) {
                    isn = (isn) sua;
                } else {
                    isn = null;
                }
                if (isn == null || !isn.j()) {
                    z2 = false;
                }
                ewn ewn = vn6.f11337a;
                if (z2 && ewn.c == null) {
                    kg8.e("PreviewMosaicSection", "[startAutoMosaicDetect] wait remove watermark", null);
                    return;
                } else if (!bq4.e("feature_is_support_privacy_protection_assistant", false, 6)) {
                    kg8.e("PreviewMosaicSection", "[startAutoMosaicDetect] not support Auto Mosaic", null);
                    return;
                } else {
                    if (this.g == null) {
                        this.g = new fyj();
                    }
                    Bitmap bitmap = ewn.c;
                    if ((bitmap == null || bitmap.isRecycled()) && (bitmap = vn6.b.f11340a.a()) == null) {
                        g4j k = vn6.k();
                        if (k != null) {
                            bitmap = k.c;
                        } else {
                            bitmap = null;
                        }
                    }
                    g4j d2 = vn6.g.d();
                    if (bitmap == null || d2 == null) {
                        kg8.o("PreviewMosaicSection", "[startAutoMosaicDetect] bitmap: " + bitmap + ", topState: " + d2, null);
                    } else {
                        kg8.e("PreviewMosaicSection", "[startAutoMosaicDetect]startAutoMosaicDetect call isSensitive", null);
                        k(d2, bitmap);
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getIO(), null, new c(this, null), 2, null);
                    return;
                }
            }
        }
        StringBuilder sb = new StringBuilder("[startAutoMosaicDetect] imagePack is null or photoEditorView isAnimationEnded = ");
        if (photoEditorView.h0 != aVar2) {
            z2 = false;
        }
        k3c.a(sb, z2, "PreviewMosaicSection", null);
    }

    public final void n(boolean z, g4j g4j) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new d(this, z, g4j, null), 2, null);
    }
}
