package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kqh;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentationPlaybackControlManager.kt */
@SourceDebugExtension({"SMAP\nPresentationPlaybackControlManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationPlaybackControlManager.kt\ncom/oplus/gallery/cast_page/viewmodel/playbackcontrol/PresentationPlaybackControlManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
/* loaded from: classes8.dex */
public final class iqh {

    /* renamed from: a  reason: collision with root package name */
    public final gqh f5604a;
    public gqh b;

    public iqh(IAudioVolumeController iAudioVolumeController, kqh.a aVar, lqh lqh) {
        Intrinsics.checkNotNullParameter(lqh, "playbackInfoChangedListener");
        gqh gqh = new gqh(aVar, iAudioVolumeController, lqh);
        gqh.f = true;
        this.f5604a = gqh;
        this.b = gqh;
    }
}
