package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ExpandParseManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.mediadbsync.parse.ExpandParseManager$saveDb$1", f = "ExpandParseManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExpandParseManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpandParseManager.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/parse/ExpandParseManager$saveDb$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,955:1\n13309#2,2:956\n*S KotlinDebug\n*F\n+ 1 ExpandParseManager.kt\ncom/oplus/gallery/framework/abilities/mediadbsync/parse/ExpandParseManager$saveDb$1\n*L\n783#1:956,2\n*E\n"})
/* loaded from: classes9.dex */
public final class xe7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $isCompleted;
    final /* synthetic */ Ref.IntRef $successCount;
    final /* synthetic */ HashMap<String, ContentValues> $valuesMap;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: ExpandParseManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $successCount;
        final /* synthetic */ long $time;
        final /* synthetic */ HashMap<String, ContentValues> $valuesMap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(HashMap<String, ContentValues> hashMap, Ref.IntRef intRef, long j) {
            super(0);
            this.$valuesMap = hashMap;
            this.$successCount = intRef;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("saveDb, count:");
            sb.append(this.$valuesMap.size());
            sb.append(", successCount = ");
            sb.append(this.$successCount.element);
            sb.append(", cost:");
            return gg8.a(System.currentTimeMillis(), this.$time, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xe7(HashMap<String, ContentValues> hashMap, Ref.IntRef intRef, Ref.BooleanRef booleanRef, Continuation<? super xe7> continuation) {
        super(2, continuation);
        this.$valuesMap = hashMap;
        this.$successCount = intRef;
        this.$isCompleted = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        xe7 xe7 = new xe7(this.$valuesMap, this.$successCount, this.$isCompleted, continuation);
        xe7.L$0 = obj;
        return xe7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            qi8.d("ExpandParseManager.saveDb");
            long currentTimeMillis = System.currentTimeMillis();
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            for (Map.Entry<String, ContentValues> entry : this.$valuesMap.entrySet()) {
                h6n.a aVar2 = new h6n.a();
                aVar2.g = "media_id = ? ";
                aVar2.h = new String[]{entry.getKey()};
                aVar2.f6623a = 0;
                aVar2.b = 0;
                aVar2.e.put("no-notify", "1");
                aVar2.f = new gjj(entry.getValue(), 1);
                aVar.a(new h6n(aVar2));
            }
            oz1[] a2 = new nz1(aVar).a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            Ref.IntRef intRef = this.$successCount;
            for (oz1 oz1 : a2) {
                Integer num = oz1.b;
                if (num != null) {
                    Intrinsics.checkNotNullExpressionValue(num, "getCount(...)");
                    if (num.intValue() > 0) {
                        intRef.element++;
                    }
                }
            }
            kg8.c("ExpandParseManager", 3, new a(this.$valuesMap, this.$successCount, currentTimeMillis));
            Ref.BooleanRef booleanRef = this.$isCompleted;
            try {
                Result.Companion companion = Result.Companion;
                Object obj3 = qe7.e;
                synchronized (obj3) {
                    booleanRef.element = true;
                    obj3.notify();
                }
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r10 = Result.m102exceptionOrNullimpl(obj2);
            if (r10 != null) {
                kg8.J("mediadbsyncability", "ExpandParseManager", 3, "saveDb notify error:", r10);
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xe7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* access modifiers changed from: private */
    public static final ContentValues invokeSuspend$lambda$0(ContentValues contentValues, Void r1) {
        return contentValues;
    }
}
