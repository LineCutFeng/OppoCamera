package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.SoundPool;
import android.os.Looper;
import android.provider.Settings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: GlobalDeleteSoundUtil.kt */
/* loaded from: classes9.dex */
public final class j79 {

    /* renamed from: a  reason: collision with root package name */
    public static SoundPool f5789a;
    public static boolean b;
    public static int c;

    /* compiled from: GlobalDeleteSoundUtil.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.util.sound.GlobalDeleteSoundUtil$playDeleteSound$1", f = "GlobalDeleteSoundUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Object> $playSoundBlock;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<? extends Object> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$playSoundBlock = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$playSoundBlock, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$playSoundBlock.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GlobalDeleteSoundUtil.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Object> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object obj;
            Object obj2;
            Integer num = null;
            boolean z = true;
            int i = -1;
            try {
                Result.Companion companion = Result.Companion;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                i = Settings.Secure.getInt(context.getContentResolver(), "global_delete_sound", 1);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.o("GlobalDeleteSoundUtil", "isGlobalDeleteSoundSwitchOpen. Exception: ", r2);
            }
            if (i != 1) {
                z = false;
            }
            if (!z || !j79.b || j79.c == 0) {
                StringBuilder a2 = ddo.a("playDeleteSound. play delete sound failed, isDeleteSoundSwitchOpen=", z, ",isSoundPrepared=");
                a2.append(j79.b);
                a2.append(",deleteSoundId=");
                a2.append(j79.c);
                kg8.K("GlobalDeleteSoundUtil", a2.toString(), null);
                return Unit.INSTANCE;
            }
            try {
                kg8.b("GlobalDeleteSoundUtil", 3, "playDeleteSound. play delete sound");
                SoundPool soundPool = j79.f5789a;
                if (soundPool != null) {
                    num = Integer.valueOf(soundPool.play(j79.c, 1.0f, 1.0f, 1, 0, 1.0f));
                }
                obj2 = Result.m99constructorimpl(num);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
            if (r0 != null) {
                kg8.o("GlobalDeleteSoundUtil", "playDeleteSound. Exception: ", r0);
            }
            return Result.m98boximpl(obj2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(boolean r7) {
        /*
        // Method dump skipped, instructions count: 281
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j79.a(boolean):void");
    }

    @JvmStatic
    public static final void b() {
        b bVar = b.INSTANCE;
        Looper mainLooper = Looper.getMainLooper();
        boolean z = false;
        if (mainLooper != null && mainLooper.isCurrentThread()) {
            z = true;
        }
        if (z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new a(bVar, null), 3, null);
        } else {
            bVar.invoke();
        }
    }
}
