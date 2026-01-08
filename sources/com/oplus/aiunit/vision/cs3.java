package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Message;
import androidx.preference.Preference;
import com.oplus.aiunit.vision.oll;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncAlbumActivity;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.LocalAlbumPreference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class cs3 implements Preference.OnPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSyncAlbumActivity.LocalAlbumListFragment f2969a;

    public /* synthetic */ cs3(CloudSyncAlbumActivity.LocalAlbumListFragment localAlbumListFragment) {
        this.f2969a = localAlbumListFragment;
    }

    @Override // androidx.preference.Preference.OnPreferenceChangeListener
    public final boolean onPreferenceChange(Preference preference, Object obj) {
        String str;
        int i = CloudSyncAlbumActivity.LocalAlbumListFragment.u;
        CloudSyncAlbumActivity.LocalAlbumListFragment localAlbumListFragment = this.f2969a;
        Intrinsics.checkNotNullParameter(localAlbumListFragment, "this$0");
        if (preference instanceof LocalAlbumPreference) {
            qub qub = ((LocalAlbumPreference) preference).f14216a;
            localAlbumListFragment.getClass();
            if (!(qub.f9172a == null || (str = qub.h) == null)) {
                Intrinsics.checkNotNull(str);
                Context context = null;
                if (qub.c == 1 || (StringsKt__StringsJVMKt.equals(oj5.e.toString(), str, true))) {
                    kg8.e("LocalAlbumListFragment", "dealClickItem, click CAMERA_DIR never change item", null);
                } else {
                    qub.b = !qub.b;
                    Context context2 = zt4.f13129a;
                    if (context2 != null) {
                        context = context2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    oll.a aVar = oll.b(context).b;
                    aVar.removeMessages(100);
                    Message obtainMessage = aVar.obtainMessage(100);
                    obtainMessage.obj = qub;
                    aVar.sendMessage(obtainMessage);
                }
            }
        }
        return true;
    }
}
