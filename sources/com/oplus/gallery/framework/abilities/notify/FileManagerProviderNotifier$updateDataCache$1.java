package com.oplus.gallery.framework.abilities.notify;

import android.content.Context;
import android.provider.Settings;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.cv7;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.zt4;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FileManagerProviderNotifier.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.notify.FileManagerProviderNotifier$updateDataCache$1", f = "FileManagerProviderNotifier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class FileManagerProviderNotifier$updateDataCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public FileManagerProviderNotifier$updateDataCache$1(Continuation<? super FileManagerProviderNotifier$updateDataCache$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileManagerProviderNotifier$updateDataCache$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String string = Settings.Global.getString(context.getContentResolver(), "file_manager_shortcut_id_list");
            Set<Long> set = cv7.f3003a;
            Object b = ydb.b(string, new TypeToken<Set<? extends Long>>() { // from class: com.oplus.gallery.framework.abilities.notify.FileManagerProviderNotifier$updateDataCache$1.1
            });
            Intrinsics.checkNotNullExpressionValue(b, "fromJson(...)");
            cv7.f3003a = (Set) b;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileManagerProviderNotifier$updateDataCache$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
