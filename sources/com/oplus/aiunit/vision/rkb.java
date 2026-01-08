package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* compiled from: LaunchExitPopupTrackHelper.kt */
/* loaded from: classes9.dex */
public final class rkb {

    /* renamed from: a  reason: collision with root package name */
    public static final rkb f9520a = new rkb();
    public static final qm0 b = new qm0();

    /* compiled from: LaunchExitPopupTrackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.tracing.helper.LaunchExitPopupTrackHelper$trackStartUpSourceAndTarget$1", f = "LaunchExitPopupTrackHelper.kt", i = {0, 0}, l = {316}, m = "invokeSuspend", n = {"counters", "albumStart"}, s = {"L$0", "L$1"})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $entranceType;
        Object L$0;
        Object L$1;
        int label;

        /* compiled from: LaunchExitPopupTrackHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.rkb$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0437a extends Lambda implements Function1<SingleTrack, Unit> {
            final /* synthetic */ String $albumStart;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0437a(String str) {
                super(1);
                this.$albumStart = str;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
                invoke(singleTrack);
                return Unit.INSTANCE;
            }

            public final void invoke(SingleTrack singleTrack) {
                Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
                singleTrack.putProperty("album_start", this.$albumStart);
                singleTrack.save();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$entranceType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$entranceType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Map<String, Integer> map;
            boolean z;
            boolean z2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$entranceType.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return Unit.INSTANCE;
                }
                qm0 qm0 = rkb.b;
                String str2 = this.$entranceType;
                qm0.getClass();
                Intrinsics.checkNotNullParameter(str2, "key");
                Map<String, Integer> map2 = qm0.f9055a;
                Integer num = map2.get(str2);
                if (num != null) {
                    int intValue = num.intValue();
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    int i2 = intValue + 1;
                    r8j.j(context, "pref_album_start_record", str2, i2);
                    map2.put(str2, Integer.valueOf(i2));
                }
                rkb.f9520a.getClass();
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                if (System.currentTimeMillis() - r8j.e(context2, null, "pref_last_user_action_key", 0) <= TextUtil.ONE_DAY) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return Unit.INSTANCE;
                }
                String h = ydb.h(map2);
                w8k.a("trackStartUpSourceAndTarget counters = ", h, "LaunchExitPopupTrackHelper", 3);
                this.L$0 = map2;
                this.L$1 = h;
                this.label = 1;
                if (DelayKt.delay(3000, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map = map2;
                str = h;
            } else if (i == 1) {
                str = (String) this.L$1;
                map = (Map) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rkb rkb = rkb.f9520a;
            C0437a aVar = new C0437a(str);
            rkb.getClass();
            rkb.a("2006000025", aVar);
            Map<String, Integer> map3 = rkb.b.f9055a;
            for (String str3 : map3.keySet()) {
                map3.put(str3, 0);
                Context context3 = zt4.f13129a;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context3 = null;
                }
                r8j.j(context3, "pref_album_start_record", str3, 0);
            }
            kg8.b("LaunchExitPopupTrackHelper", 3, "trackStartUpSourceAndTarget counters = " + ydb.h(map));
            rkb.f9520a.getClass();
            Context context4 = zt4.f13129a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            r8j.k(context4, null, "pref_last_user_action_key", System.currentTimeMillis());
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static void a(String str, @WorkerThread Function1 function1) {
        ynm.c(kom.b, str, "2006", null, false, function1, 12);
    }

    public static void b(String str, String str2, int i, int i2, Function0 function0, int i3) {
        if ((i3 & 32) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(str, "itemId");
        okb okb = new okb(str, str2, i, i2, function0, null);
        f9520a.getClass();
        a("2006000008", okb);
    }

    public static void c(String str, WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(str, "enterPage");
        if (weakReference == null) {
            kg8.e("LaunchExitPopupTrackHelper", "trackSendEnterGallery--activityRef is null", null);
        } else {
            a("2006000001", new qkb(str, weakReference));
        }
    }

    @JvmStatic
    public static final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "entranceType");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new a(str, null), 3, null);
    }
}
