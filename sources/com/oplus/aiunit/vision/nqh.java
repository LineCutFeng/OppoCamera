package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PresentationPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class nqh implements IAudioVolumeController.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kqh f7722a;

    /* compiled from: PresentationPlaybackViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.cast_page.viewmodel.playbackcontrol.PresentationPlaybackViewModel$playerAudioStateChangeListener$1$onStateChanged$1", f = "PresentationPlaybackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isMute;
        int label;
        final /* synthetic */ kqh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kqh kqh, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = kqh;
            this.$isMute = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$isMute, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.m.b.b(this.$isMute);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public nqh(kqh kqh) {
        this.f7722a = kqh;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController.a
    public final void a() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.f7722a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new mqh(this.f7722a, null), 2, null);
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
        nl.f("playerAudioStateChangeListener onStateChanged isMute=", z, "PresentationPlaybackViewModel", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.f7722a, tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new a(this.f7722a, z, null), 2, null);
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
