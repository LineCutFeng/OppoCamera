package com.oplus.gallery.timelinepage.childview;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.preference.COUIPreferenceFragment;
import com.oplus.aiunit.vision.fd3;
import com.oplus.aiunit.vision.gzn;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lmh;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.timelinepage.R$string;
import com.oplus.gallery.timelinepage.R$xml;
import kotlin.Metadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PreferenceViewTipFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/timelinepage/childview/PreferenceViewTipFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceFragment;", "<init>", "()V", "timelinepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPreferenceViewTipFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferenceViewTipFragment.kt\ncom/oplus/gallery/timelinepage/childview/PreferenceViewTipFragment\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n29#2:131\n81#3:132\n1#4:133\n*S KotlinDebug\n*F\n+ 1 PreferenceViewTipFragment.kt\ncom/oplus/gallery/timelinepage/childview/PreferenceViewTipFragment\n*L\n85#1:131\n85#1:132\n*E\n"})
/* loaded from: classes10.dex */
public final class PreferenceViewTipFragment extends COUIPreferenceFragment {
    public static final /* synthetic */ int f = 0;
    public COUIPreference d;
    public COUIPreference e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r3v21 */
    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(Bundle bundle, String str) {
        int i;
        GalleryApplication galleryApplication;
        Object obj;
        addPreferencesFromResource(R$xml.import_photo_preference);
        this.d = (COUIPreference) findPreference("cloud_import_photo");
        this.e = (COUIPreference) findPreference("local_import_photo");
        COUIPreference cOUIPreference = this.d;
        if (cOUIPreference != null) {
            cOUIPreference.setOnPreferenceClickListener(new fd3(this, 3));
        }
        COUIPreference cOUIPreference2 = this.e;
        if (cOUIPreference2 != null) {
            cOUIPreference2.setOnPreferenceClickListener(new gzn(this));
        }
        Context context = getContext();
        boolean z = false;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj = galleryApplication.a(h7a.class);
            } else {
                obj = th;
            }
            h7a h7a = (h7a) obj;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("is_tablet", false);
                    if (l6 != null) {
                        z = l6.booleanValue();
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(h7a, th2);
                    }
                }
            }
        }
        kg8.c("FloatViewTipFragment", 5, new lmh(z));
        COUIPreference cOUIPreference3 = this.e;
        if (cOUIPreference3 != null) {
            if (z) {
                i = R$string.main_tablet_clone;
            } else {
                i = R$string.main_phone_clone;
            }
            cOUIPreference3.setTitle(i);
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        COUIRecyclerView cOUIRecyclerView;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (onCreateView instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) onCreateView;
        } else {
            viewGroup2 = null;
        }
        if (viewGroup2 != null) {
            viewGroup2.removeView(((ViewGroup) onCreateView).findViewById(R$id.appbar_layout));
        }
        if (!(onCreateView == null || (cOUIRecyclerView = (COUIRecyclerView) onCreateView.findViewById(R$id.recycler_view)) == null)) {
            cOUIRecyclerView.setOverScrollEnable(false);
        }
        return onCreateView;
    }
}
