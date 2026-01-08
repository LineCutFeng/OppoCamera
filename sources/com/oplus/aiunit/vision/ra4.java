package com.oplus.aiunit.vision;

import android.media.MediaPlayer;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.collagepage.viewmodel.guide.CollageGuideViewModel;
import com.oplus.gallery.collagepage.viewmodel.guide.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ra4 implements MediaPlayer.OnPreparedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CollageGuideViewModel f9345a;
    public final /* synthetic */ MediaPlayer b;

    public /* synthetic */ ra4(CollageGuideViewModel collageGuideViewModel, MediaPlayer mediaPlayer) {
        this.f9345a = collageGuideViewModel;
        this.b = mediaPlayer;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        CollageGuideViewModel collageGuideViewModel = this.f9345a;
        Intrinsics.checkNotNullParameter(collageGuideViewModel, "this$0");
        MediaPlayer mediaPlayer2 = this.b;
        Intrinsics.checkNotNullParameter(mediaPlayer2, "$this_apply");
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageGuideViewModel), Dispatchers.getMain().getImmediate(), null, new a(collageGuideViewModel, mediaPlayer2, null), 2, null);
    }
}
