package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: IntelliFuncSwitchHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.IntelliFuncSwitchHelper$updateConfig$1", f = "IntelliFuncSwitchHelper.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nIntelliFuncSwitchHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelliFuncSwitchHelper.kt\ncom/oplus/gallery/settingpage/IntelliFuncSwitchHelper$updateConfig$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,273:1\n29#2:274\n81#3:275\n*S KotlinDebug\n*F\n+ 1 IntelliFuncSwitchHelper.kt\ncom/oplus/gallery/settingpage/IntelliFuncSwitchHelper$updateConfig$1\n*L\n249#1:274\n249#1:275\n*E\n"})
/* loaded from: classes10.dex */
public final class r5b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $callback;
    int label;
    final /* synthetic */ q5b this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r5b(q5b q5b, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super r5b> continuation) {
        super(2, continuation);
        this.this$0 = q5b;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r5b(this.this$0, this.$callback, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r8v10 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context applicationContext = this.this$0.f8814a.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(yla.class);
            } else {
                obj2 = th;
            }
            yla yla = (yla) obj2;
            if (yla != null) {
                try {
                    yla.U6(this.this$0.f8814a, "flaw_recognize_download_state", "is_agree_ai_unit_privacy", "is_aiunit_config_available");
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            Function1<Continuation<? super Unit>, Object> function1 = this.$callback;
            this.label = 1;
            if (function1.invoke(this) == coroutine_suspended) {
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
        return ((r5b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
