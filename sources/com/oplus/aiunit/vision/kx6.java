package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkMenuAdapter;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorWatermarkUIController.kt */
@SourceDebugExtension({"SMAP\nEditorWatermarkUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorWatermarkUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/EditorWatermarkUIController$showPrivacyDialog$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1883:1\n29#2:1884\n81#3:1885\n*S KotlinDebug\n*F\n+ 1 EditorWatermarkUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/watermark/EditorWatermarkUIController$showPrivacyDialog$1\n*L\n832#1:1884\n832#1:1885\n*E\n"})
/* loaded from: classes10.dex */
public final class kx6 implements mwe.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f6506a;
    public final /* synthetic */ dx6 b;

    /* compiled from: EditorWatermarkUIController.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.watermark.EditorWatermarkUIController$showPrivacyDialog$1$onPositiveClick$2", f = "EditorWatermarkUIController.kt", i = {}, l = {UIUtil.LARGE_WIDTH_DP}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ dx6 this$0;

        /* compiled from: EditorWatermarkUIController.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.watermark.EditorWatermarkUIController$showPrivacyDialog$1$onPositiveClick$2$location$1", f = "EditorWatermarkUIController.kt", i = {}, l = {838}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.kx6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0297a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends con, ? extends String>>, Object> {
            int label;
            final /* synthetic */ dx6 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0297a(dx6 dx6, Continuation<? super C0297a> continuation) {
                super(2, continuation);
                this.this$0 = dx6;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0297a(this.this$0, continuation);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends con, ? extends String>> continuation) {
                return invoke(coroutineScope, (Continuation<? super Pair<? extends con, String>>) continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:34:0x009e A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.label
                    r2 = 1
                    if (r1 == 0) goto L_0x0018
                    if (r1 != r2) goto L_0x0010
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L_0x009f
                L_0x0010:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L_0x0018:
                    kotlin.ResultKt.throwOnFailure(r7)
                    com.oplus.aiunit.vision.dx6 r7 = r6.this$0
                    android.view.animation.PathInterpolator r1 = com.oplus.aiunit.vision.dx6.B0
                    com.oplus.aiunit.vision.zw6 r7 = r7.G0()
                    r6.label = r2
                    com.oplus.aiunit.vision.ljk r7 = r7.g
                    boolean r1 = r7 instanceof com.oplus.aiunit.vision.hzn
                    r3 = 0
                    if (r1 == 0) goto L_0x002f
                    com.oplus.aiunit.vision.hzn r7 = (com.oplus.aiunit.vision.hzn) r7
                    goto L_0x0030
                L_0x002f:
                    r7 = r3
                L_0x0030:
                    if (r7 == 0) goto L_0x009b
                    kotlinx.coroutines.CancellableContinuationImpl r1 = new kotlinx.coroutines.CancellableContinuationImpl
                    kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r6)
                    r1.<init>(r4, r2)
                    r1.initCancellability()
                    com.oplus.aiunit.vision.isn r2 = r7.y()
                    com.oplus.aiunit.vision.jsn r2 = r2.e
                    if (r2 == 0) goto L_0x004e
                    com.oplus.aiunit.vision.opn r2 = r2.e
                    if (r2 == 0) goto L_0x004e
                    double[] r2 = r2.f
                    if (r2 != 0) goto L_0x0054
                L_0x004e:
                    r2 = 2
                    double[] r2 = new double[r2]
                    r2 = {x00a0: FILL_ARRAY_DATA  , data: [9221120237041090560, 9221120237041090560} // fill-array
                L_0x0054:
                    boolean r4 = com.oplus.aiunit.vision.ai8.e(r2)
                    if (r4 == 0) goto L_0x006f
                    android.content.Context r7 = r7.t()
                    java.lang.String r3 = "feature_is_camera_config_new_project"
                    r4 = 6
                    r5 = 0
                    boolean r3 = com.oplus.aiunit.vision.bq4.e(r3, r5, r4)
                    com.oplus.aiunit.vision.jzn r4 = new com.oplus.aiunit.vision.jzn
                    r4.<init>(r1)
                    com.oplus.aiunit.vision.rx2.b(r7, r2, r3, r4)
                    goto L_0x0084
                L_0x006f:
                    boolean r7 = r1.isActive()
                    if (r7 == 0) goto L_0x0084
                    kotlin.Result$Companion r7 = kotlin.Result.Companion
                    java.lang.String r7 = ""
                    kotlin.Pair r7 = kotlin.TuplesKt.to(r3, r7)
                    java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
                    r1.resumeWith(r7)
                L_0x0084:
                    java.lang.Object r7 = r1.getResult()
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    if (r7 != r1) goto L_0x0091
                    kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
                L_0x0091:
                    java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    if (r7 != r6) goto L_0x0098
                    goto L_0x009c
                L_0x0098:
                    r3 = r7
                    kotlin.Pair r3 = (kotlin.Pair) r3
                L_0x009b:
                    r7 = r3
                L_0x009c:
                    if (r7 != r0) goto L_0x009f
                    return r0
                L_0x009f:
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kx6.a.C0297a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends con, String>> continuation) {
                return ((C0297a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(dx6 dx6, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = dx6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            zw6 zw6;
            hzn hzn;
            boolean z;
            jsn jsn;
            jsn jsn2;
            opn opn;
            String str;
            con con;
            opn opn2;
            String str2;
            con con2;
            String str3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            WatermarkMenuAdapter watermarkMenuAdapter = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferred = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new C0297a(this.this$0, null), 3, null);
                dx6 dx6 = this.this$0;
                PathInterpolator pathInterpolator = dx6.B0;
                zw6 G0 = dx6.G0();
                this.L$0 = G0;
                this.label = 1;
                obj2 = deferred.await(this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zw6 = G0;
            } else if (i == 1) {
                zw6 = (zw6) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair pair = (Pair) obj2;
            ljk ljk = zw6.g;
            if (ljk instanceof hzn) {
                hzn = (hzn) ljk;
            } else {
                hzn = null;
            }
            if (hzn != null) {
                if (pair == null || (str3 = (String) pair.getSecond()) == null || !(!StringsKt.isBlank(str3))) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    isn y = hzn.y();
                    jsn jsn3 = y.e;
                    if (jsn3 != null) {
                        opn opn3 = jsn3.e;
                        if (opn3 != null) {
                            if (pair != null) {
                                str2 = (String) pair.getSecond();
                            } else {
                                str2 = null;
                            }
                            if (pair != null) {
                                con2 = (con) pair.getFirst();
                            } else {
                                con2 = null;
                            }
                            opn2 = opn.a(opn3, null, str2, null, null, con2, 59);
                        } else {
                            opn2 = null;
                        }
                        jsn = jsn.a(jsn3, null, null, null, null, opn2, null, null, null, null, null, null, false, 8175);
                    } else {
                        jsn = null;
                    }
                    y.e = jsn;
                    jsn jsn4 = hzn.w;
                    if (jsn4 != null) {
                        opn opn4 = jsn4.e;
                        if (opn4 != null) {
                            if (pair != null) {
                                str = (String) pair.getSecond();
                            } else {
                                str = null;
                            }
                            if (pair != null) {
                                con = (con) pair.getFirst();
                            } else {
                                con = null;
                            }
                            opn = opn.a(opn4, null, str, null, null, con, 59);
                        } else {
                            opn = null;
                        }
                        jsn2 = jsn.a(jsn4, null, null, null, null, opn, null, null, null, null, null, null, false, 8175);
                    } else {
                        jsn2 = null;
                    }
                    hzn.w = jsn2;
                }
            }
            WatermarkMenuAdapter watermarkMenuAdapter2 = this.this$0.Q;
            if (watermarkMenuAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWatermarkDisplayInfoAdapter");
            } else {
                watermarkMenuAdapter = watermarkMenuAdapter2;
            }
            watermarkMenuAdapter.S(1, true);
            ljk ljk2 = this.this$0.G0().g;
            Intrinsics.checkNotNull(ljk2, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
            ((hzn) ljk2).g0(true);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public kx6(Context context, dx6 dx6) {
        this.f6506a = context;
        this.b = dx6;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.aiunit.vision.mwe.c
    public final void b() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context context = zt4.f13129a;
        th = 0;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(bja.class);
        } else {
            autoCloseable = th;
        }
        bja bja = (bja) autoCloseable;
        if (bja != null) {
            try {
                bja.r8("authorize_location_resolve");
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        CopyOnWriteArrayList<tj8> copyOnWriteArrayList = vid.f11277a;
        vid.e(this.f6506a);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(this.b, th), 2, null);
    }
}
