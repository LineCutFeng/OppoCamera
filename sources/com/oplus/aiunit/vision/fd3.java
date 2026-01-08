package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.animation.PathInterpolator;
import androidx.preference.Preference;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment;
import com.oplus.gallery.business_lib.cloudsync.EntryPoint;
import com.oplus.gallery.timelinepage.childview.PreferenceViewTipFragment;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriConsumer;
import org.apache.commons.io.output.UncheckedFilterOutputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class fd3 implements BottomNavigationView.OnNavigationItemSelectedListener, n2l.a, Preference.OnPreferenceClickListener, bkl, IOSupplier, IOTriConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4084a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fd3(Object obj, int i) {
        this.f4084a = i;
        this.b = obj;
    }

    public final void a(ed3 ed3) {
        hd3 hd3 = (hd3) this.b;
        hd3.getClass();
        hd3.a("getSignInAccount result " + ed3.toString());
        hd3.b = ed3;
        hd3.f5023a.countDown();
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public final void accept(Object obj, Object obj2, Object obj3) {
        UncheckedFilterOutputStream.a((UncheckedFilterOutputStream) this.b, (byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        Activity activity = (Activity) this.b;
        Intrinsics.checkNotNullParameter(activity, "$activity");
        new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        int i = this.f4084a;
        Object obj = this.b;
        switch (i) {
            case 4:
                HashMap hashMap = m01.f6990a;
                return "versionName=" + ((PackageInfo) obj).versionName;
            default:
                return FileUtils.lambda$sizeOfAsBigInteger$14((File) obj);
        }
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarView.OnItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        RecycleAlbumFragment recycleAlbumFragment = (RecycleAlbumFragment) this.b;
        PathInterpolator pathInterpolator = RecycleAlbumFragment.h2;
        Intrinsics.checkNotNullParameter(recycleAlbumFragment, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "it");
        recycleAlbumFragment.j3(menuItem);
        return true;
    }

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        PreferenceViewTipFragment preferenceViewTipFragment = (PreferenceViewTipFragment) this.b;
        int i = PreferenceViewTipFragment.f;
        Intrinsics.checkNotNullParameter(preferenceViewTipFragment, "this$0");
        Activity activity = null;
        kg8.e("FloatViewTipFragment", "onClick.cloudServiceViewPreferenceContainer", null);
        Context context = preferenceViewTipFragment.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        if (activity == null) {
            return true;
        }
        e01.d().c(activity, EntryPoint.EMPTY_PAGE);
        return true;
    }
}
