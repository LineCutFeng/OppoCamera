package com.oplus.aiunit.vision;

import android.view.MenuItem;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.si7;
import com.oplus.aiunit.vision.ykd;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumTimelineFragment;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ui7 implements n2l.a, BottomNavigationView.OnNavigationItemSelectedListener, haa, ykd.a, SettingsActivity.b, COUIFloatingButton.OnFloatingButtonClickListener, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10821a;

    public /* synthetic */ ui7(Object obj) {
        this.f10821a = obj;
    }

    public final void a(List list, List list2) {
        q6d q6d = (q6d) this.f10821a;
        if (list != null) {
            HashSet hashSet = q6d.z;
            hashSet.addAll(list);
            if (q6d.b0 == null) {
                q6d.b0 = new HashSet();
            }
            q6d.b0.addAll(hashSet);
        } else {
            q6d.getClass();
            kg8.e("MosaicSheet", "parseSensitiveRegion: defaultRegions is null", null);
        }
        if (list2 != null) {
            if (q6d.b0 == null) {
                q6d.b0 = new HashSet();
            }
            q6d.b0.addAll(list2);
        } else {
            kg8.e("MosaicSheet", "parseSensitiveRegion: optionRegions is null", null);
        }
        q6d.o0();
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        si7.e.invoke$lambda$2((si7) this.f10821a);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.e1.invoke$lambda$0((jle) this.f10821a);
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.b
    public final void d(FragmentActivity fragmentActivity) {
        int i = SettingsActivity.SettingFragment.R;
        ((SettingsActivity.SettingFragment) this.f10821a).W1(fragmentActivity);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((JSONException) this.f10821a).toString();
    }

    @Override // com.coui.appcompat.floatingactionbutton.COUIFloatingButton.OnFloatingButtonClickListener
    public final void onClick() {
        SharedAlbumTimelineFragment sharedAlbumTimelineFragment = (SharedAlbumTimelineFragment) this.f10821a;
        int i = SharedAlbumTimelineFragment.y1;
        Intrinsics.checkNotNullParameter(sharedAlbumTimelineFragment, "this$0");
        sharedAlbumTimelineFragment.S4();
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarView.OnItemSelectedListener
    public final boolean onNavigationItemSelected(MenuItem menuItem) {
        TemplateFragment templateFragment = (TemplateFragment) this.f10821a;
        int i = TemplateFragment.c0;
        Intrinsics.checkNotNullParameter(templateFragment, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "it");
        templateFragment.j3(menuItem);
        return true;
    }
}
