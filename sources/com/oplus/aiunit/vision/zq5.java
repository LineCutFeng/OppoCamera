package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DoodleSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$initPaintView$1", f = "DoodleSection.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDoodleSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoodleSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/doodle/DoodleSection$initPaintView$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,653:1\n1#2:654\n*E\n"})
/* loaded from: classes10.dex */
public final class zq5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ tr5 $doodleUIBean;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DoodleSection this$0;

    /* compiled from: DoodleSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$initPaintView$1$1$1", f = "DoodleSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ tr5 $doodleUIBean;
        final /* synthetic */ PaintView $newPaintView;
        int label;
        final /* synthetic */ DoodleSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(DoodleSection doodleSection, PaintView paintView, tr5 tr5, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = doodleSection;
            this.$newPaintView = paintView;
            this.$doodleUIBean = tr5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$newPaintView, this.$doodleUIBean, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            int i2;
            float f;
            float f2;
            ColorSpace colorSpace;
            Float f3;
            Float f4;
            Float f5;
            Toolkit toolkit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DoodleSection doodleSection = this.this$0;
                PaintView paintView = this.$newPaintView;
                tr5 tr5 = this.$doodleUIBean;
                if (doodleSection.r) {
                    kg8.c("DoodleSection", 3, jr5.INSTANCE);
                    paintView.removeZoomListener();
                    paintView.onDestroy();
                } else {
                    doodleSection.q = paintView;
                    if (!(paintView == null || (toolkit = doodleSection.t) == null)) {
                        toolkit.setPaintView(paintView);
                    }
                    Bitmap bitmap = tr5.d;
                    if (bitmap != null) {
                        i = bitmap.getWidth();
                    } else {
                        i = 0;
                    }
                    if (bitmap != null) {
                        i2 = bitmap.getHeight();
                    } else {
                        i2 = 0;
                    }
                    float[] fArr = null;
                    if (i == 0 || i2 == 0) {
                        kg8.o("DoodleSection", "[initPaintView] originBitmapWidth or originBitmapHeight is 0", null);
                    } else {
                        if (doodleSection.u != null) {
                            kg8.c("DoodleSection", 3, xq5.INSTANCE);
                        } else {
                            doodleSection.u = new yq5(doodleSection);
                        }
                        dre dre = tr5.h;
                        if (dre == null || (f5 = dre.b) == null) {
                            f = 1.0f;
                        } else {
                            f = f5.floatValue();
                        }
                        doodleSection.v = f;
                        dre dre2 = tr5.h;
                        float f6 = 0.0f;
                        if (dre2 == null || (f4 = dre2.c) == null) {
                            f2 = 0.0f;
                        } else {
                            f2 = f4.floatValue();
                        }
                        doodleSection.w = f2;
                        dre dre3 = tr5.h;
                        if (!(dre3 == null || (f3 = dre3.d) == null)) {
                            f6 = f3.floatValue();
                        }
                        doodleSection.x = f6;
                        PaintView paintView2 = doodleSection.q;
                        if (paintView2 != null) {
                            if (bitmap != null) {
                                colorSpace = bitmap.getColorSpace();
                            } else {
                                colorSpace = null;
                            }
                            if (colorSpace == ColorSpace.get(ColorSpace.Named.DISPLAY_P3)) {
                                kg8.i("DoodleSection", kr5.INSTANCE, 2);
                                paintView2.onCreate(i, i2, true);
                            } else {
                                kg8.i("DoodleSection", lr5.INSTANCE, 2);
                                paintView2.onCreate(i, i2, false);
                            }
                            paintView2.enableVibration();
                            dre dre4 = tr5.h;
                            if (dre4 != null) {
                                fArr = dre4.f3386a;
                            }
                            paintView2.initCanvas(fArr);
                            paintView2.onStart();
                            paintView2.setUnlimitedScale(true);
                            paintView2.addListener(doodleSection.u);
                            paintView2.setZoomListener(doodleSection.u);
                            han.e(doodleSection.j, "PreviewVM/EnableRenderTexture", Boolean.TRUE);
                            paintView2.setBackground(bitmap);
                            doodleSection.f0(paintView2, doodleSection.c.e().findViewById(R$id.compare_button));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: DoodleSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[setupPaintView] setupPaintView fail "));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zq5(DoodleSection doodleSection, tr5 tr5, Continuation<? super zq5> continuation) {
        super(2, continuation);
        this.this$0 = doodleSection;
        this.$doodleUIBean = tr5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        zq5 zq5 = new zq5(this.this$0, this.$doodleUIBean, continuation);
        zq5.L$0 = obj;
        return zq5;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: all -> 0x0062
            goto L_0x004c
        L_0x0010:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0018:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection r8 = r7.this$0
            com.oplus.aiunit.vision.tr5 r1 = r7.$doodleUIBean
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0062
            boolean r4 = r8.r     // Catch: all -> 0x0062
            if (r4 != 0) goto L_0x0052
            com.oplus.aiunit.vision.ala<com.oplus.gallery.photoeditor.EditingFragment, com.oplus.gallery.photoeditor.editingvvm.EditingVM> r4 = r8.c     // Catch: all -> 0x0062
            com.oplus.gallery.photoeditor.EditingFragment r4 = r4.Y()     // Catch: all -> 0x0062
            android.content.Context r4 = r4.getContext()     // Catch: all -> 0x0062
            if (r4 == 0) goto L_0x004f
            com.oplusos.vfxsdk.doodleengine.PaintView r5 = new com.oplusos.vfxsdk.doodleengine.PaintView     // Catch: all -> 0x0062
            r5.<init>(r4)     // Catch: all -> 0x0062
            kotlinx.coroutines.MainCoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: all -> 0x0062
            com.oplus.aiunit.vision.zq5$a r6 = new com.oplus.aiunit.vision.zq5$a     // Catch: all -> 0x0062
            r6.<init>(r8, r5, r1, r3)     // Catch: all -> 0x0062
            r7.label = r2     // Catch: all -> 0x0062
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r4, r6, r7)     // Catch: all -> 0x0062
            if (r8 != r0) goto L_0x004c
            return r0
        L_0x004c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0062
            goto L_0x005d
        L_0x004f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0062
            return r7
        L_0x0052:
            kotlinx.coroutines.Job r8 = r8.s     // Catch: all -> 0x0062
            if (r8 == 0) goto L_0x005c
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r8, r3, r2, r3)     // Catch: all -> 0x0062
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0062
            goto L_0x005d
        L_0x005c:
            r8 = r3
        L_0x005d:
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)     // Catch: all -> 0x0062
            goto L_0x006d
        L_0x0062:
            r8 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m99constructorimpl(r8)
        L_0x006d:
            com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection r7 = r7.this$0
            java.lang.Throwable r8 = kotlin.Result.m102exceptionOrNullimpl(r8)
            if (r8 == 0) goto L_0x0088
            com.oplus.aiunit.vision.zq5$b r0 = new com.oplus.aiunit.vision.zq5$b
            r0.<init>(r8)
            r8 = 4
            java.lang.String r1 = "DoodleSection"
            r4 = 3
            com.oplus.aiunit.vision.kg8.s(r1, r4, r3, r0, r8)
            kotlinx.coroutines.Job r7 = r7.s
            if (r7 == 0) goto L_0x0088
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r7, r3, r2, r3)
        L_0x0088:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zq5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zq5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
