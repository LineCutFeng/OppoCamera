package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class bsg implements IAudioVolumeController.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackViewModel f2504a;

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isMute;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isMute = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "playerAudioStateChangeListener onOLiveStateChanged isMute=" + this.$isMute;
        }
    }

    /* compiled from: PhotoPlaybackViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$playerAudioStateChangeListener$1$onStateChanged$2", f = "PhotoPlaybackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isMute;
        int label;
        final /* synthetic */ PhotoPlaybackViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoPlaybackViewModel photoPlaybackViewModel, boolean z, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = photoPlaybackViewModel;
            this.$isMute = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, this.$isMute, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.D.e.b(this.$isMute);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public bsg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        this.f2504a = photoPlaybackViewModel;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.a
    public final void a() {
        kg8.i("PhotoPlaybackViewModel", new zrg(false), 2);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.f2504a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new asg(this.f2504a, null), 2, null);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.a
    public final void c(IAudioVolumeController.AudioState audioState, IAudioVolumeController.AudioMode audioMode) {
        boolean z;
        Intrinsics.checkNotNullParameter(audioState, "state");
        Intrinsics.checkNotNullParameter(audioMode, "audioMode");
        if (audioState == IAudioVolumeController.AudioState.AUDIO_STATE_MUTE) {
            z = true;
        } else {
            z = false;
        }
        kg8.c("PhotoPlaybackViewModel", 3, new a(z));
        PhotoPlaybackViewModel photoPlaybackViewModel = this.f2504a;
        MainCoroutineDispatcher immediate = tfj.i(Dispatchers.INSTANCE).getImmediate();
        PhotoPlaybackViewModel photoPlaybackViewModel2 = this.f2504a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(photoPlaybackViewModel, immediate, null, new b(photoPlaybackViewModel2, z, null), 2, null);
        if (!z) {
            photoPlaybackViewModel2.c.a0().r("mute_or_not", "0", "volume");
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.a
    public final void d(IAudioVolumeController.AudioMode audioMode) {
        Intrinsics.checkNotNullParameter(audioMode, "audioMode");
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.a
    public final void b() {
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.a
    public final void e() {
    }
}
