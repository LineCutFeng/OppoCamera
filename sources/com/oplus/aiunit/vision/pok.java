package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.ntf;
import com.oplus.gallery.photo_page.ui.section.PhotoCloudSyncSection;
import com.oplus.tbl.exoplayer2.trackselection.ExoTrackSelection;
import com.oplus.tbl.exoplayer2.trackselection.RandomTrackSelection;
import com.oplus.tbl.exoplayer2.trackselection.TrackSelectionUtil;
import com.oua.util.OUAFileCipher;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class pok implements ListenerSet.Event, haa, AsyncLayoutInflater.OnInflateFinishedListener, NvsStreamingContext.SeekingCallback, fae, bkl, TrackSelectionUtil.AdaptiveTrackSelectionFactory, OUAFileCipher.Writer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f8591a;

    public /* synthetic */ pok(Object obj) {
        this.f8591a = obj;
    }

    @Override // com.oplus.aiunit.vision.fae
    public final void a(long j, long j2) {
        b90 b90 = (b90) this.f8591a;
        Intrinsics.checkNotNullParameter(b90, "this$0");
        b90.f2265a.a(j, j2);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.k.invoke$lambda$0((jle) this.f8591a);
    }

    @Override // com.oplus.tbl.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public final ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition) {
        return RandomTrackSelection.Factory.a((RandomTrackSelection.Factory) this.f8591a, definition);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return hbd.a("recordCommon: addTrackEvent exception:", (Throwable) this.f8591a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$30((SimpleBasePlayer.State) this.f8591a, (Player.Listener) obj);
    }

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        PhotoCloudSyncSection photoCloudSyncSection = (PhotoCloudSyncSection) this.f8591a;
        Intrinsics.checkNotNullParameter(photoCloudSyncSection, "this$0");
        Intrinsics.checkNotNullParameter(view, "inflatedView");
        photoCloudSyncSection.getClass();
        photoCloudSyncSection.j = new ntf.c(view, null, 56);
        photoCloudSyncSection.f0();
    }

    @Override // com.meicam.sdk.NvsStreamingContext.SeekingCallback
    public final void onSeekingTimelinePosition(NvsTimeline nvsTimeline, long j) {
        cbh cbh = (cbh) this.f8591a;
        Intrinsics.checkNotNullParameter(cbh, "this$0");
        kg8.b("PlayImpl", 3, "[onSeeking] position=" + j);
        Function1<? super Long, Unit> function1 = cbh.f;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j));
        }
    }

    @Override // com.oua.util.OUAFileCipher.Writer
    public final void write(byte[] bArr) {
        ((ByteBuffer) this.f8591a).put(bArr);
    }
}
