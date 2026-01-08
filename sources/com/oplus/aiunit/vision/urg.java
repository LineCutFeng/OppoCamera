package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.jvm.internal.PropertyReference0Impl;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class urg extends PropertyReference0Impl {
    public urg(Object obj) {
        super(obj, PhotoPlaybackViewModel.class, "audioVolumeController", "getAudioVolumeController()Lcom/oplus/gallery/framework/abilities/hardware/audio/IAudioVolumeController;", 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
    public Object get() {
        int i = PhotoPlaybackViewModel.F;
        return ((PhotoPlaybackViewModel) this.receiver).m();
    }
}
