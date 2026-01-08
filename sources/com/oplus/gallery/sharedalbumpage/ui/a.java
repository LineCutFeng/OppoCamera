package com.oplus.gallery.sharedalbumpage.ui;

import com.coui.appcompat.preference.COUIJumpPreference;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.vdk;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumSettingFragment;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumSettingFragment.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function1<SharedAlbumResponse, Unit> {
    final /* synthetic */ SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment) {
        super(1);
        this.this$0 = sharedAlbumSettingPreferenceFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SharedAlbumResponse sharedAlbumResponse) {
        invoke(sharedAlbumResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(SharedAlbumResponse sharedAlbumResponse) {
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, "it");
        SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment sharedAlbumSettingPreferenceFragment = this.this$0;
        int i = SharedAlbumSettingFragment.SharedAlbumSettingPreferenceFragment.i;
        SharedAlbumMainViewModel sharedAlbumMainViewModel = (SharedAlbumMainViewModel) sharedAlbumSettingPreferenceFragment.d.getValue();
        sharedAlbumMainViewModel.getClass();
        Intrinsics.checkNotNullParameter(sharedAlbumResponse, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new vdk(sharedAlbumMainViewModel, sharedAlbumResponse, null), 2, null);
        COUIJumpPreference cOUIJumpPreference = this.this$0.f;
        if (cOUIJumpPreference != null) {
            cOUIJumpPreference.setAssignment(sharedAlbumResponse.getAlbumName());
        }
    }
}
