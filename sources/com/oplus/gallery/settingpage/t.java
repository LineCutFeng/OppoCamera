package com.oplus.gallery.settingpage;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.f0n;
import com.oplus.aiunit.vision.g0n;
import com.oplus.aiunit.vision.h0n;
import com.oplus.aiunit.vision.hoc;
import com.oplus.aiunit.vision.ioc;
import com.oplus.aiunit.vision.joc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mwe;
import com.oplus.aiunit.vision.yla;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsActivity.java */
/* loaded from: classes10.dex */
public final class t extends SettingsActivity.PreferenceChangeListener<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUISwitchPreference f15408a;
    public final /* synthetic */ SettingsActivity.SettingFragment b;

    public t(SettingsActivity.SettingFragment settingFragment, COUISwitchPreference cOUISwitchPreference) {
        this.b = settingFragment;
        this.f15408a = cOUISwitchPreference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r7v11 */
    @Override // com.oplus.gallery.settingpage.SettingsActivity.PreferenceChangeListener
    public final boolean a(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        Boolean bool = (Boolean) obj;
        kg8.c("SettingsActivity", 3, new hoc(bool, 2));
        SettingsActivity.SettingFragment settingFragment = this.b;
        FragmentActivity activity = settingFragment.getActivity();
        if (TextUtils.isEmpty(bool.toString()) || activity == null || activity.isFinishing()) {
            kg8.H("SettingsActivity", 3, new ioc(1));
            return false;
        }
        if (bool.booleanValue()) {
            joc joc = new joc(this, this.f15408a);
            Intrinsics.checkNotNullParameter(activity, "context");
            Intrinsics.checkNotNullParameter(joc, "permissionResultListener");
            f0n.f3916a = joc;
            Context applicationContext = activity.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(bja.class);
            } else {
                obj2 = th;
            }
            bja bja = (bja) obj2;
            if (bja != null) {
                try {
                    if (Intrinsics.areEqual(bja.A1("authorize_travel_scan"), Boolean.TRUE)) {
                        f0n.b(activity);
                        Unit unit = Unit.INSTANCE;
                    } else {
                        int i = mwe.f7357a;
                        mwe.i(activity, new g0n(activity), new h0n(joc));
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(bja, th2);
                    }
                }
            }
        }
        yla yla = settingFragment.F;
        if (yla == null) {
            return true;
        }
        yla.L0(bool.booleanValue() ? 1 : 0);
        return true;
    }
}
