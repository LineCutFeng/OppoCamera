package com.oplus.gallery.settingpage;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.hh2;
import com.oplus.aiunit.vision.i2k;
import com.oplus.aiunit.vision.imc;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jmc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kmc;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.zn4;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.config.PhotoOrder;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class x extends SettingsActivity.PreferenceChangeListener<String> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettingsActivity.SettingFragment f15414a;

    public x(SettingsActivity.SettingFragment settingFragment) {
        this.f15414a = settingFragment;
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        PhotoOrder photoOrder;
        PhotoOrder photoOrder2;
        Object obj2;
        String str = (String) obj;
        SettingsActivity.SettingFragment settingFragment = this.f15414a;
        FragmentActivity activity = settingFragment.getActivity();
        if (activity == null || activity.isFinishing() || settingFragment.x.getAssignment() == str) {
            return false;
        }
        settingFragment.x.setAssignment(str);
        boolean equals = settingFragment.getString(R$string.settings_photos_sort_asc).equals(str);
        StringBuilder sb = new StringBuilder("initSortPref. setOrder: ");
        if (equals) {
            photoOrder = PhotoOrder.ASC;
        } else {
            photoOrder = PhotoOrder.DESC;
        }
        sb.append(photoOrder.value());
        kg8.e("SettingsActivity", sb.toString(), null);
        if (equals) {
            photoOrder2 = PhotoOrder.ASC;
        } else {
            photoOrder2 = PhotoOrder.DESC;
        }
        int value = photoOrder2.value();
        hh2.f5064a = Integer.valueOf(value);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        zn4.f(context, "pref_photo_order", value);
        ContentResolver contentResolver = settingFragment.getContext().getContentResolver();
        if (contentResolver != null) {
            try {
                Result.Companion companion = Result.Companion;
                Bundle bundle = new Bundle();
                bundle.putInt("key_gallery_browse_order", value);
                contentResolver.call(MediaStore.AUTHORITY_URI, "gallery_change_browse_order", (String) null, bundle);
                kg8.x("MediaProviderNotifier", 3, imc.INSTANCE);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m102exceptionOrNullimpl(obj2) != null) {
                kg8.s("MediaProviderNotifier", 3, null, jmc.INSTANCE, 4);
            }
            Result.m98boximpl(obj2);
        } else {
            kg8.s("MediaProviderNotifier", 3, null, kmc.INSTANCE, 4);
        }
        activity.getContentResolver().notifyChange(j45.c, null);
        ynm.c(kom.b, "2006003001", "2006003", null, false, new i2k(equals), 12);
        return true;
    }
}
