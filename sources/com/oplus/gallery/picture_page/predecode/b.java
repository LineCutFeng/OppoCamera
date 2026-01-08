package com.oplus.gallery.picture_page.predecode;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.aiunit.vision.edo;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lu2;
import com.oplus.aiunit.vision.zu2;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import com.oplus.gallery.picture_page.predecode.a;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CameraThumbInfoProcessor.kt */
@DebugMetadata(c = "com.oplus.gallery.picture_page.predecode.CameraThumbInfoProcessor$saveBitmapToCache$1", f = "CameraThumbInfoProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ g5a.b $cache;
    final /* synthetic */ lu2 $cacheKey;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: CameraThumbInfoProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmapToCache] [DebugS6] put disk cache failed! " + this.$bitmap + " is recycled.";
        }
    }

    /* compiled from: CameraThumbInfoProcessor.kt */
    /* renamed from: com.oplus.gallery.picture_page.predecode.b$b  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0983b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0983b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmapToCache] [DebugS6] put disk cache failed! " + this.$it;
        }
    }

    /* compiled from: CameraThumbInfoProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ lu2 $cacheKey;
        final /* synthetic */ long $diskCacheStartTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, lu2 lu2) {
            super(0);
            this.$diskCacheStartTime = j;
            this.$cacheKey = lu2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[saveBitmapToCache] [DebugS6] put disk cache cost time:");
            long j = this.$diskCacheStartTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, " cacheKey:");
            sb.append(this.$cacheKey);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Bitmap bitmap, g5a.b bVar, lu2 lu2, Continuation<? super b> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$cache = bVar;
        this.$cacheKey = lu2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b bVar = new b(this.$bitmap, this.$cache, this.$cacheKey, continuation);
        bVar.L$0 = obj;
        return bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            long currentTimeMillis = System.currentTimeMillis();
            zu2 zu2 = new zu2(a.e, StorageType.DISK_ONLY, null, 0, 0.0f, 28);
            if (this.$bitmap.isRecycled()) {
                kg8.H("CameraThumbInfo", 3, new a(this.$bitmap));
                return Unit.INSTANCE;
            }
            g5a.b bVar = this.$cache;
            lu2 lu2 = this.$cacheKey;
            Bitmap bitmap = this.$bitmap;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.m99constructorimpl(bVar.b(lu2, bitmap, zu2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj2);
            if (r11 != null) {
                kg8.H("CameraThumbInfo", 3, new C0983b(r11));
            }
            Lazy<Bundle> lazy = a.c;
            if (a.c.a()) {
                kg8.c("CameraThumbInfo", 3, new c(currentTimeMillis, this.$cacheKey));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
