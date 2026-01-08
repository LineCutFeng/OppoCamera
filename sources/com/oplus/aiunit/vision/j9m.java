package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.k9m;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimeChangeManager.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.globalbroadcast.TimeChangeManager$TimeChangeReceiver$updateDateTaken$1", f = "TimeChangeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTimeChangeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeChangeManager.kt\ncom/coloros/gallery3d/app/globalbroadcast/TimeChangeManager$TimeChangeReceiver$updateDateTaken$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,162:1\n31#2,6:163\n*S KotlinDebug\n*F\n+ 1 TimeChangeManager.kt\ncom/coloros/gallery3d/app/globalbroadcast/TimeChangeManager$TimeChangeReceiver$updateDateTaken$1\n*L\n130#1:163,6\n*E\n"})
/* loaded from: classes5.dex */
public final class j9m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ k9m.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j9m(k9m.a aVar, Continuation<? super j9m> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        j9m j9m = new j9m(this.this$0, continuation);
        j9m.L$0 = obj;
        return j9m;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            k9m.a aVar = this.this$0;
            long nanoTime = System.nanoTime();
            try {
                Result.Companion companion = Result.Companion;
                gfi.a aVar2 = new gfi.a();
                aVar2.f6623a = 0;
                aVar2.b = 20;
                aVar2.h = new e93();
                aVar2.f = " UPDATE local_media SET datetaken = datetaken";
                aVar2.g = null;
                Cursor cursor = (Cursor) new gfi(aVar2).a();
                if (cursor != null) {
                    Intrinsics.checkNotNull(cursor);
                    Cursor cursor2 = cursor;
                    Cursor cursor3 = cursor2;
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor2, null);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj2 = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj2);
            if (r3 != null) {
                kg8.K("TimeChangeReceiver", "updateDateTaken, Exception=", r3);
            }
            if (Result.m106isSuccessimpl(obj2)) {
                Unit unit3 = (Unit) obj2;
                Context context = aVar.f6242a;
                if (context != null) {
                    context.getContentResolver().notifyChange(j45.c, (ContentObserver) null, 32768);
                } else {
                    kg8.K("TimeChangeReceiver", "updateDateTaken, need call register first.", null);
                }
            }
            kg8.K("TimeChangeReceiver", lp6.a("updateDateTaken, cost time : ", System.nanoTime() - nanoTime, " ns"), null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((j9m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
