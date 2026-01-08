package com.oplus.gallery.basebiz.uikit.activity;

import android.content.Context;
import com.oplus.aiunit.vision.q5a;
import com.oplus.aiunit.vision.x5a;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.uikit.activity.BaseActivity$Companion$stopCastIfNeed$1", f = "BaseActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BaseActivity$Companion$stopCastIfNeed$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,886:1\n81#2:887\n*S KotlinDebug\n*F\n+ 1 BaseActivity.kt\ncom/oplus/gallery/basebiz/uikit/activity/BaseActivity$Companion$stopCastIfNeed$1\n*L\n762#1:887\n*E\n"})
/* loaded from: classes8.dex */
public final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ boolean $isCurrentWindowFloating;
    final /* synthetic */ boolean $isCurrentWindowMulti;
    final /* synthetic */ boolean $isFloatingWindowChanged;
    final /* synthetic */ boolean $isMultiWindowChanged;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, boolean z, boolean z2, boolean z3, boolean z4, Continuation<? super d> continuation) {
        super(2, continuation);
        this.$applicationContext = context;
        this.$isFloatingWindowChanged = z;
        this.$isMultiWindowChanged = z2;
        this.$isCurrentWindowFloating = z3;
        this.$isCurrentWindowMulti = z4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.$applicationContext, this.$isFloatingWindowChanged, this.$isMultiWindowChanged, this.$isCurrentWindowFloating, this.$isCurrentWindowMulti, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        q5a q5a;
        boolean z;
        boolean z2;
        x5a j6;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.$applicationContext;
            Throwable th = null;
            if (context instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) context;
            } else {
                galleryApplication = th;
            }
            if (!(galleryApplication == 0 || (q5a = (q5a) galleryApplication.a(q5a.class)) == null)) {
                boolean z3 = this.$isFloatingWindowChanged;
                boolean z4 = this.$isMultiWindowChanged;
                boolean z5 = this.$isCurrentWindowFloating;
                boolean z6 = this.$isCurrentWindowMulti;
                if (z3 || z4) {
                    if (z5 || z6) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        try {
                            x5a j62 = q5a.j6();
                            if (j62 == null || !j62.L5()) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2 && (j6 = q5a.j6()) != null) {
                                x5a.a.a(j6, false, true, 4);
                            }
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
