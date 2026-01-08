package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RestrictWatermarkPopupHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.helper.restrict.RestrictWatermarkPopupHelper$markGuideDialogShow$1", f = "RestrictWatermarkPopupHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class d3j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ v1j $popEntry;
    int label;
    final /* synthetic */ b3j this$0;

    /* compiled from: RestrictWatermarkPopupHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$result = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkWatermarkPopupIsShow] result: is " + this.$result;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d3j(v1j v1j, b3j b3j, Continuation<? super d3j> continuation) {
        super(2, continuation);
        this.$popEntry = v1j;
        this.this$0 = b3j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d3j(this.$popEntry, this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int d = b2j.d(b2j.f2196a, this.$popEntry);
            String str2 = this.$popEntry.f11068a;
            if (str2 != null) {
                b3j b3j = this.this$0;
                Intrinsics.checkNotNullParameter(str2, "guidePopId");
                LinkedHashSet linkedHashSet = b2j.b;
                if (linkedHashSet != null) {
                    linkedHashSet.remove(str2);
                }
                b3j.getClass();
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
                    autoCloseable = galleryApplication.a(ika.class);
                } else {
                    autoCloseable = th;
                }
                ika ika = (ika) autoCloseable;
                if (ika != null) {
                    try {
                        k2j.f6135a.getClass();
                        Intrinsics.checkNotNullParameter(str2, "guidePopId");
                        l3j l3j = (l3j) CollectionsKt.firstOrNull((List<? extends Object>) k2j.d("guide_pop_id = ? ", new String[]{str2}));
                        if (l3j != null) {
                            str = l3j.f6604a;
                        } else {
                            str = th;
                        }
                        if (str != null) {
                            ika.w6(System.currentTimeMillis(), str);
                            Unit unit = Unit.INSTANCE;
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            kg8.x("RestrictWatermarkPopupHelper", 3, new a(d));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d3j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
