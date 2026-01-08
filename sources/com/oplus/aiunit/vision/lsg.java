package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class lsg extends Lambda implements Function1<PhotoInputArgumentsViewModel.c, Unit> {
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInputArgumentsViewModel.c $features;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoInputArgumentsViewModel.c cVar) {
            super(0);
            this.$features = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[inputArguments.features] shouldUnmute=" + this.$features + ".shouldUnmute";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lsg(PhotoPlaybackViewModel photoPlaybackViewModel) {
        super(1);
        this.this$0 = photoPlaybackViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoInputArgumentsViewModel.c cVar) {
        invoke(cVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoInputArgumentsViewModel.c cVar) {
        if (cVar.e) {
            kg8.i("PhotoPlaybackViewModel", new a(cVar), 2);
            IAudioVolumeController m = this.this$0.m();
            if (m != null) {
                m.a();
            }
        }
    }
}
