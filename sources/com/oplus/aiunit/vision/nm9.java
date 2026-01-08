package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.settingpage.CloudStorageSpacePreference;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class nm9 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7653a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nm9(Object obj, int i) {
        this.f7653a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f7653a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((b.c) obj).f13976a = String.valueOf((int) ahe.h(((om9) obj2).d));
                return null;
            default:
                SettingsActivity.SettingFragment settingFragment = (SettingsActivity.SettingFragment) obj2;
                CloudStorageSpacePreference.FunctionType functionType = (CloudStorageSpacePreference.FunctionType) obj;
                if (!settingFragment.O) {
                    kim.g(R$string.common_network_disconnected);
                } else {
                    settingFragment.S1(new ahd(functionType));
                }
                return null;
        }
    }
}
