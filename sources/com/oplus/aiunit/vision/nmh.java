package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: PreferencesUtils.kt */
@DebugMetadata(c = "com.oplus.gallery.questionnaire.utils.PreferencesUtils$get$1", f = "PreferencesUtils.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class nmh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SharedPreferences>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Object $default;
    final /* synthetic */ boolean $isSet;
    final /* synthetic */ String $key;
    final /* synthetic */ String $preferencesName;
    final /* synthetic */ Ref.ObjectRef<Object> $result;
    int label;

    /* compiled from: PreferencesUtils.kt */
    @DebugMetadata(c = "com.oplus.gallery.questionnaire.utils.PreferencesUtils$get$1$1", f = "PreferencesUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SharedPreferences>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Object $default;
        final /* synthetic */ boolean $isSet;
        final /* synthetic */ String $key;
        final /* synthetic */ String $preferencesName;
        final /* synthetic */ Ref.ObjectRef<Object> $result;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, String str, Ref.ObjectRef<Object> objectRef, Object obj, String str2, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$preferencesName = str;
            this.$result = objectRef;
            this.$default = obj;
            this.$key = str2;
            this.$isSet = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$context, this.$preferencesName, this.$result, this.$default, this.$key, this.$isSet, continuation);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r6v24, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r6v25, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r6v26, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r6v27, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r6v28, resolved type: T */
        /* JADX DEBUG: Multi-variable search result rejected for r6v29, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            T t;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean z = false;
                SharedPreferences sharedPreferences = this.$context.getSharedPreferences(this.$preferencesName, 0);
                String str = null;
                Set<String> set = null;
                if (sharedPreferences == null) {
                    return null;
                }
                Ref.ObjectRef<Object> objectRef = this.$result;
                Object obj2 = this.$default;
                String str2 = this.$key;
                boolean z2 = this.$isSet;
                if (obj2 instanceof Integer) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    t = Boxing.boxInt(sharedPreferences.getInt(str2, ((Integer) obj2).intValue()));
                } else if (obj2 instanceof Float) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Float");
                    t = Boxing.boxFloat(sharedPreferences.getFloat(str2, ((Float) obj2).floatValue()));
                } else if (obj2 instanceof Boolean) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                    t = Boxing.boxBoolean(sharedPreferences.getBoolean(str2, ((Boolean) obj2).booleanValue()));
                } else if (obj2 instanceof Long) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
                    t = Boxing.boxLong(sharedPreferences.getLong(str2, ((Long) obj2).longValue()));
                } else {
                    if (z2 && (obj2 == null || (obj2 instanceof Set))) {
                        z = true;
                    }
                    if (Intrinsics.areEqual(obj2, Boxing.boxBoolean(z))) {
                        if (obj2 instanceof Set) {
                            set = (Set) obj2;
                        }
                        t = sharedPreferences.getStringSet(str2, set);
                    } else {
                        if (obj2 != null) {
                            str = obj2.toString();
                        }
                        t = sharedPreferences.getString(str2, str);
                    }
                }
                objectRef.element = t;
                return sharedPreferences;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SharedPreferences> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nmh(Context context, String str, Ref.ObjectRef<Object> objectRef, Object obj, String str2, boolean z, Continuation<? super nmh> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$preferencesName = str;
        this.$result = objectRef;
        this.$default = obj;
        this.$key = str2;
        this.$isSet = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new nmh(this.$context, this.$preferencesName, this.$result, this.$default, this.$key, this.$isSet, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar = new a(this.$context, this.$preferencesName, this.$result, this.$default, this.$key, this.$isSet, null);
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SharedPreferences> continuation) {
        return ((nmh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
