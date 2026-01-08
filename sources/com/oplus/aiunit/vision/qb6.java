package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class qb6 implements FragmentResultListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8900a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qb6(Object obj, int i) {
        this.f8900a = i;
        this.b = obj;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        pb6 pb6;
        a40 a40;
        int i = this.f8900a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ub6 ub6 = (ub6) obj;
                Intrinsics.checkNotNullParameter(ub6, "this$0");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                ub6.getClass();
                if (Intrinsics.areEqual(bundle.getString(FontsContractCompat.Columns.RESULT_CODE), "result_cancel")) {
                    kg8.K("EditorAiFilterUIController", "onSelectionFinished: cancel select items.", null);
                    return;
                }
                String string = bundle.getString("result_data");
                if (string == null) {
                    kg8.K("EditorAiFilterUIController", "startSelectionActivity: pathStr is null", null);
                    return;
                }
                fue b = fue.b(string);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                Uri d = j45.d(b);
                if (d != null) {
                    zd6 zd6 = ub6.p;
                    if (zd6 instanceof pb6) {
                        pb6 = (pb6) zd6;
                    } else {
                        pb6 = null;
                    }
                    if (pb6 != null) {
                        Intrinsics.checkNotNullParameter(d, "uri");
                        ljk ljk = pb6.g;
                        if (ljk instanceof a40) {
                            a40 = (a40) ljk;
                        } else {
                            a40 = null;
                        }
                        if (a40 != null) {
                            Intrinsics.checkNotNullParameter(d, "uri");
                            a40.e.j.e(0);
                            l10 l10 = a40.u;
                            if (l10 != null) {
                                d40 d40 = new d40(a40);
                                Intrinsics.checkNotNullParameter(d, RequestParamConstant.PARAM_KEY_IMAGE_URI);
                                Intrinsics.checkNotNullParameter(d40, Constants.METHOD_CALLBACK);
                                Job unused = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), null, null, new n20(l10, d, d40, null), 3, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                SharedAlbumMainFragment sharedAlbumMainFragment = (SharedAlbumMainFragment) obj;
                int i2 = SharedAlbumMainFragment.e0;
                Intrinsics.checkNotNullParameter(sharedAlbumMainFragment, "this$0");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                FragmentActivity activity = sharedAlbumMainFragment.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
                BaseActivity baseActivity = (BaseActivity) activity;
                String tag = sharedAlbumMainFragment.getTag();
                if (tag != null) {
                    boolean unused2 = baseActivity.u(1, tag);
                    baseActivity.getSupportFragmentManager().beginTransaction().remove(sharedAlbumMainFragment).commitAllowingStateLoss();
                }
                Intrinsics.checkNotNullParameter(sharedAlbumMainFragment, "<this>");
                Intrinsics.checkNotNullParameter(bundle, "data");
                Bundle bundle2 = new Bundle();
                bundle2.putAll(bundle);
                yck.b(sharedAlbumMainFragment, "router://shared_album/timeline_fragment", bundle2);
                return;
        }
    }
}
