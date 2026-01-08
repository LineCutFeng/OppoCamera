package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.utl;
import com.oplus.aiunit.vision.x2b;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.codec.language.Soundex;

/* compiled from: PrivacyPersonalInfoTableHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.database.helper.PrivacyPersonalInfoTableHelper$processUpdates$1", f = "PrivacyPersonalInfoTableHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class pxh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ConcurrentHashMap<String, Integer> $tasksToProcess;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pxh(ConcurrentHashMap<String, Integer> concurrentHashMap, Continuation<? super pxh> continuation) {
        super(2, continuation);
        this.$tasksToProcess = concurrentHashMap;
    }

    public static final void invokeSuspend$lambda$0(String str, String str2, int i) {
        nxh.f7828a.getClass();
        kg8.l("PrivacyPersonalInfoTableHelper", 3, str + i, null);
        String str3 = str2 + Soundex.SILENT_MARKER + str;
        ConcurrentHashMap<String, Integer> concurrentHashMap = nxh.d;
        Integer orDefault = concurrentHashMap.getOrDefault(str3, 0);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        int intValue = orDefault.intValue();
        ContentValues contentValues = new ContentValues();
        contentValues.put("date_ymd", Integer.valueOf(Integer.parseInt(str2)));
        contentValues.put("field_name", str);
        int i2 = intValue + i;
        concurrentHashMap.put(str3, Integer.valueOf(i2));
        contentValues.put("request_count", Integer.valueOf(i2));
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 2;
        aVar.b = 9;
        aVar.g = "date_ymd = ?  AND field_name = ? ";
        aVar.h = new String[]{str2, str};
        aVar.f = new ut4(contentValues);
        aVar.e.put("no-notify", "1");
        Integer a2 = new h6n(aVar).a();
        if (a2 != null && a2.intValue() == 0) {
            x2b.a aVar2 = new x2b.a();
            aVar2.f6623a = 2;
            aVar2.b = 9;
            aVar2.f = new ut4(contentValues);
            aVar2.e.put("no-notify", "1");
            new x2b(aVar2).a();
        }
        nxh.a(str2, false);
        u7n.b(null, 9, 2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pxh(this.$tasksToProcess, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            for (Map.Entry<String, Integer> entry : this.$tasksToProcess.entrySet()) {
                int intValue = entry.getValue().intValue();
                List list = StringsKt__StringsKt.split$default(entry.getKey(), new String[]{"-"}, false, 0, 6, (Object) null);
                if (list.size() == 2) {
                    String str = (String) list.get(1);
                    utl utl = nxh.c;
                    oxh oxh = new oxh(str, (String) list.get(0), intValue);
                    utl.getClass();
                    Intrinsics.checkNotNullParameter(oxh, "taskRunnable");
                    ConcurrentLinkedQueue<utl.a> concurrentLinkedQueue = utl.f10977a;
                    concurrentLinkedQueue.offer(new utl.a(oxh));
                    AtomicBoolean atomicBoolean = utl.b;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        while (!concurrentLinkedQueue.isEmpty()) {
                            try {
                                utl.a poll = concurrentLinkedQueue.poll();
                                Result.Companion companion = Result.Companion;
                                if (poll != null) {
                                    poll.run();
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Throwable r2 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(unit));
                                if (r2 != null) {
                                    kg8.s("TaskScheduler", 3, null, new vtl(r2), 4);
                                }
                            } finally {
                                atomicBoolean.set(false);
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pxh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
