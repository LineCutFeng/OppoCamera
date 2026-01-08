package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: ShareTrackHelper.kt */
/* loaded from: classes9.dex */
public final class d9k extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ ResolveInfo $resolveInfo;
    final /* synthetic */ String $toast;

    /* compiled from: ShareTrackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.utils.ShareTrackHelper$trackToast$1$1", f = "ShareTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ResolveInfo $resolveInfo;
        final /* synthetic */ String $toast;
        final /* synthetic */ SingleTrack $track;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SingleTrack singleTrack, String str, ResolveInfo resolveInfo, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$track = singleTrack;
            this.$toast = str;
            this.$resolveInfo = resolveInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$track, this.$toast, this.$resolveInfo, continuation);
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
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    SingleTrack singleTrack = this.$track;
                    String str = this.$toast;
                    ResolveInfo resolveInfo = this.$resolveInfo;
                    singleTrack.putProperty("toast", str);
                    singleTrack.putProperty("send_to", resolveInfo.loadLabel(packageManager).toString());
                    singleTrack.save();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d9k(String str, ResolveInfo resolveInfo) {
        super(1);
        this.$toast = str;
        this.$resolveInfo = resolveInfo;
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
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new a(singleTrack, this.$toast, this.$resolveInfo, null), 3, null);
    }
}
