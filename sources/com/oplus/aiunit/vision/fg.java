package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.foundation.tracing.constant.AIEditGalleryError;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairState;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairType;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AIRepairVM.kt */
/* loaded from: classes10.dex */
public final class fg extends Lambda implements Function0<Unit> {
    final /* synthetic */ vf this$0;

    /* compiled from: AIRepairVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ vf this$0;

        /* compiled from: AIRepairVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairVM$startRepair$1$1$2", f = "AIRepairVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.fg$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0181a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Bitmap $bitmap;
            int label;
            final /* synthetic */ vf this$0;

            /* compiled from: AIRepairVM.kt */
            /* renamed from: com.oplus.aiunit.vision.fg$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0182a extends Lambda implements Function0<Unit> {
                final /* synthetic */ Bitmap $bitmap;
                final /* synthetic */ vf this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0182a(vf vfVar, Bitmap bitmap) {
                    super(0);
                    this.this$0 = vfVar;
                    this.$bitmap = bitmap;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ald ald;
                    vf vfVar = this.this$0;
                    uf ufVar = vfVar.w;
                    if (ufVar != null) {
                        Bitmap bitmap = this.$bitmap;
                        jc r = vfVar.r();
                        Integer num = null;
                        AIRepairType type = r != null ? r.getType() : null;
                        e9a h = vfVar.h();
                        if (h != null) {
                            num = Integer.valueOf(h.e());
                        }
                        sf.a(ufVar, bitmap, type, num);
                    }
                    vf vfVar2 = this.this$0;
                    Bitmap bitmap2 = this.$bitmap;
                    jc r2 = vfVar2.r();
                    if (r2 != null) {
                        if (r2.getType() == AIRepairType.DEGLARE || r2.getType() == AIRepairType.DEFOG) {
                            ald = new jf(r2.b(), bitmap2);
                        } else {
                            ald = new kf(r2.b());
                        }
                        uf ufVar2 = vfVar2.w;
                        if (ufVar2 != null) {
                            ufVar2.c = System.currentTimeMillis();
                        }
                        s96.g(vfVar2, ald, OperatingType.ONLY_EFFECT, false, new yf(vfVar2, ald), 4);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0181a(vf vfVar, Bitmap bitmap, Continuation<? super C0181a> continuation) {
                super(2, continuation);
                this.this$0 = vfVar;
                this.$bitmap = bitmap;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0181a(this.this$0, this.$bitmap, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AIRepairType aIRepairType;
                Integer num;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    vf vfVar = this.this$0;
                    Bitmap bitmap = this.$bitmap;
                    vfVar.getClass();
                    uf ufVar = new uf();
                    vfVar.w = ufVar;
                    jc r = vfVar.r();
                    if (r != null) {
                        aIRepairType = r.getType();
                    } else {
                        aIRepairType = null;
                    }
                    e9a h = vfVar.h();
                    if (h != null) {
                        num = Integer.valueOf(h.e());
                    } else {
                        num = null;
                    }
                    sf.a(ufVar, bitmap, aIRepairType, num);
                    vf vfVar2 = this.this$0;
                    Bitmap bitmap2 = this.$bitmap;
                    vfVar2.getClass();
                    kg8.e("AIRepairVM", "[onRequestStart] inputBitmap:" + bitmap2, null);
                    vfVar2.x(AIRepairState.START, MapsKt.mapOf(TuplesKt.to("key_request_image", bitmap2)));
                    vf vfVar3 = this.this$0;
                    C0182a aVar = new C0182a(vfVar3, this.$bitmap);
                    xpa xpa = vfVar3.c;
                    if (xpa != null) {
                        han.j(xpa, "PreviewVM/PreviewLoaded", new ig(aVar));
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0181a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(vf vfVar) {
            super(1);
            this.this$0 = vfVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            if (this.this$0.v) {
                kg8.b("AIRepairVM", 3, "[startRepair] unnecessary start because viewModel is destroyed");
            } else if (bitmap == null) {
                vf.y(this.this$0, AIRepairState.ERROR_UNKNOWN);
                kg8.o("AIRepairVM", "[startRepair] error, can't not bitmap", null);
                vf vfVar = this.this$0;
                qlc qlc = vfVar.l;
                if (qlc != null) {
                    sf.c(qlc, vfVar.w, AIEditGalleryError.ERROR_DOWNLOAD_PREVIEW_BITMAP);
                }
            } else {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new C0181a(this.this$0, bitmap, null), 2, null);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fg(vf vfVar) {
        super(0);
        this.this$0 = vfVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x007e, code lost:
        if (r5.intValue() != r4) goto L_0x0081;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0083 A[ADDED_TO_REGION] */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r9 = this;
            com.oplus.aiunit.vision.vf r0 = r9.this$0
            boolean r0 = r0.v
            if (r0 == 0) goto L_0x000f
            java.lang.String r9 = "[startRepair] unnecessary download because vm is destroy"
            java.lang.String r0 = "AIRepairVM"
            r1 = 3
            com.oplus.aiunit.vision.kg8.b(r0, r1, r9)
            return
        L_0x000f:
            com.oplus.aiunit.vision.vf r9 = r9.this$0
            com.oplus.aiunit.vision.fg$a r0 = new com.oplus.aiunit.vision.fg$a
            r0.<init>(r9)
            com.oplus.aiunit.vision.xpa r1 = r9.c
            java.lang.String r2 = "PreviewVM/PreviewLoaded"
            r3 = 0
            if (r1 == 0) goto L_0x0028
            java.lang.Object r4 = com.oplus.aiunit.vision.han.b(r1, r2)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            goto L_0x0029
        L_0x0028:
            r4 = r3
        L_0x0029:
            r5 = 0
            if (r1 == 0) goto L_0x0035
            java.lang.String r6 = "InputArgumentsVM/Thumbnail"
            java.lang.Object r6 = com.oplus.aiunit.vision.han.b(r1, r6)
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            goto L_0x0036
        L_0x0035:
            r6 = r5
        L_0x0036:
            if (r4 != 0) goto L_0x0089
            com.oplus.aiunit.vision.e9a r4 = r9.h()
            if (r4 == 0) goto L_0x0046
            int r4 = r4.e()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
        L_0x0046:
            int r4 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_deblur
            r7 = 1
            if (r5 != 0) goto L_0x004c
            goto L_0x0053
        L_0x004c:
            int r8 = r5.intValue()
            if (r8 != r4) goto L_0x0053
            goto L_0x005e
        L_0x0053:
            int r4 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_dereflection
            if (r5 != 0) goto L_0x0058
            goto L_0x0060
        L_0x0058:
            int r8 = r5.intValue()
            if (r8 != r4) goto L_0x0060
        L_0x005e:
            r4 = r7
            goto L_0x0061
        L_0x0060:
            r4 = r3
        L_0x0061:
            if (r4 == 0) goto L_0x0064
            goto L_0x006f
        L_0x0064:
            int r4 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_deglare
            if (r5 != 0) goto L_0x0069
            goto L_0x0071
        L_0x0069:
            int r8 = r5.intValue()
            if (r8 != r4) goto L_0x0071
        L_0x006f:
            r4 = r7
            goto L_0x0072
        L_0x0071:
            r4 = r3
        L_0x0072:
            if (r4 == 0) goto L_0x0075
            goto L_0x0080
        L_0x0075:
            int r4 = com.oplus.gallery.photoeditor.R$id.strategy_specific_ai_defog
            if (r5 != 0) goto L_0x007a
            goto L_0x0081
        L_0x007a:
            int r5 = r5.intValue()
            if (r5 != r4) goto L_0x0081
        L_0x0080:
            r3 = r7
        L_0x0081:
            if (r3 == 0) goto L_0x0089
            if (r6 == 0) goto L_0x0089
            r0.invoke(r6)
            goto L_0x0097
        L_0x0089:
            long r3 = java.lang.System.currentTimeMillis()
            if (r1 == 0) goto L_0x0097
            com.oplus.aiunit.vision.xf r5 = new com.oplus.aiunit.vision.xf
            r5.<init>(r3, r9, r0)
            com.oplus.aiunit.vision.han.j(r1, r2, r5)
        L_0x0097:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fg.invoke():void");
    }
}
