package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncAlbumActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class as3 implements Preference.OnPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSyncAlbumActivity.LocalAlbumListFragment f2054a;
    public final /* synthetic */ Context b;

    public /* synthetic */ as3(CloudSyncAlbumActivity.LocalAlbumListFragment localAlbumListFragment, FragmentActivity fragmentActivity) {
        this.f2054a = localAlbumListFragment;
        this.b = fragmentActivity;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        int i = CloudSyncAlbumActivity.LocalAlbumListFragment.u;
        CloudSyncAlbumActivity.LocalAlbumListFragment localAlbumListFragment = this.f2054a;
        Intrinsics.checkNotNullParameter(localAlbumListFragment, "this$0");
        Context context = this.b;
        Intrinsics.checkNotNullParameter(context, "$context");
        localAlbumListFragment.Q1(true);
        localAlbumListFragment.P1(context, true);
        return true;
    }
}
