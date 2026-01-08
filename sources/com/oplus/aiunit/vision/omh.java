package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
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
import kotlinx.coroutines.TimeoutKt;

/* compiled from: PreferencesUtils.kt */
@DebugMetadata(c = "com.oplus.gallery.questionnaire.utils.PreferencesUtils$put$1", f = "PreferencesUtils.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class omh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SharedPreferences.Editor>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $key;
    final /* synthetic */ String $preferencesName;
    final /* synthetic */ Object $value;
    int label;

    /* compiled from: PreferencesUtils.kt */
    @DebugMetadata(c = "com.oplus.gallery.questionnaire.utils.PreferencesUtils$put$1$1", f = "PreferencesUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SharedPreferences.Editor>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $key;
        final /* synthetic */ String $preferencesName;
        final /* synthetic */ Object $value;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, String str, String str2, Object obj, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$preferencesName = str;
            this.$key = str2;
            this.$value = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$context, this.$preferencesName, this.$key, this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SharedPreferences.Editor edit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SharedPreferences sharedPreferences = this.$context.getSharedPreferences(this.$preferencesName, 0);
                String str = null;
                if (sharedPreferences == null || (edit = sharedPreferences.edit()) == null) {
                    return null;
                }
                String str2 = this.$key;
                Object obj2 = this.$value;
                if (obj2 instanceof Integer) {
                    edit.putInt(str2, ((Number) obj2).intValue());
                } else if (obj2 instanceof Float) {
                    edit.putFloat(str2, ((Number) obj2).floatValue());
                } else if (obj2 instanceof Boolean) {
                    edit.putBoolean(str2, ((Boolean) obj2).booleanValue());
                } else if (obj2 instanceof Long) {
                    edit.putLong(str2, ((Number) obj2).longValue());
                } else if (obj2 instanceof Set) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    edit.putStringSet(str2, (Set) obj2);
                } else {
                    if (obj2 != null) {
                        str = obj2.toString();
                    }
                    edit.putString(str2, str);
                }
                edit.apply();
                return edit;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SharedPreferences.Editor> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public omh(Context context, String str, String str2, Object obj, Continuation<? super omh> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$preferencesName = str;
        this.$key = str2;
        this.$value = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new omh(this.$context, this.$preferencesName, this.$key, this.$value, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar = new a(this.$context, this.$preferencesName, this.$key, this.$value, null);
            this.label = 1;
            obj = TimeoutKt.withTimeout(300, aVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SharedPreferences.Editor> continuation) {
        return ((omh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
