package com.oplus.gallery.settingpage;

import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.data.config.PhotoPresentType;
import com.oplus.gallery.settingpage.SettingsActivity;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class y extends SettingsActivity.PreferenceChangeListener<String> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f15415a;

    public y(SettingsActivity.SettingFragment settingFragment) {
        this.f15415a = settingFragment;
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        PhotoPresentType photoPresentType;
        String str = (String) obj;
        SettingsActivity.SettingFragment settingFragment = this.f15415a;
        FragmentActivity activity = settingFragment.getActivity();
        if (activity == null || activity.isFinishing() || settingFragment.y.getAssignment() == str) {
            return false;
        }
        settingFragment.y.setAssignment(str);
        boolean equals = settingFragment.getString(R$string.base_photos_present_type_immerse).equals(str);
        if (equals) {
            photoPresentType = PhotoPresentType.IMMERSE;
        } else {
            photoPresentType = PhotoPresentType.DATE;
        }
        int value = photoPresentType.value();
        boolean b = bq4.b("no_more_show_photo_view_present_type_guide");
        StringBuilder sb = new StringBuilder("[initPresentTypePref] onPreferenceChanged : setPhotoPresentType = ");
        sb.append(value);
        sb.append(" , isImmerse = ");
        sb.append(equals);
        sb.append(" , isNoMoreShow = ");
        al2.b(sb, b, "SettingsActivity", 3);
        if (equals && !b) {
            settingFragment.F.V7();
        }
        settingFragment.F.R2(value);
        return true;
    }
}
