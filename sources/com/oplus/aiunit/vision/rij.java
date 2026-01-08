package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchActivity;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class rij implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9496a;

    public /* synthetic */ rij(int i) {
        this.f9496a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f9496a) {
            case 0:
                int[] iArr = SearchActivity.o0;
                return "cleanHistoricalRecords";
            case 1:
                return "[generateResult] result name is empty";
            default:
                int i = SettingsActivity.SettingFragment.R;
                return Boolean.TRUE;
        }
    }
}
