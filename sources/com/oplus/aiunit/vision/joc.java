package com.oplus.aiunit.vision;

import android.os.ConditionVariable;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.oplus.aiunit.vision.f0n;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.settingpage.t;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class joc implements MediaStoreScannerHelper.b, f0n.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f5979a;
    public final /* synthetic */ Object b;

    public /* synthetic */ joc(Object obj, Object obj2) {
        this.f5979a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper.b
    public final void a(Map map) {
        ((Map) this.f5979a).putAll(map);
        ((ConditionVariable) this.b).open();
    }

    public final void b(boolean z) {
        t tVar = (t) this.f5979a;
        COUISwitchPreference cOUISwitchPreference = (COUISwitchPreference) this.b;
        tVar.getClass();
        kg8.c("SettingsActivity", 3, new Function0(z) { // from class: com.oplus.aiunit.vision.f3k

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f3953a;

            {
                this.f3953a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "[initTravelLocatePref.onPreferenceChanged] checkPermission: " + this.f3953a;
            }
        });
        if (!z) {
            cOUISwitchPreference.setChecked(false);
            yla yla = tVar.b.F;
            if (yla != null) {
                yla.L0(0);
            }
        }
    }
}
