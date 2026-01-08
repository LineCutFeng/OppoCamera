package com.oplus.gallery.settingpage;

import android.content.Intent;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.hh2;
import com.oplus.aiunit.vision.q8j;
import com.oplus.aiunit.vision.t0m;
import com.oplus.aiunit.vision.tcd;
import com.oplus.aiunit.vision.xl9;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ISettingDM;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/settingpage/SettingDM;", "Lcom/oplus/gallery/business_lib/api/ISettingDM;", "<init>", "()V", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SettingDM implements ISettingDM {

    /* renamed from: a  reason: collision with root package name */
    public final t0m f15396a = new t0m();
    public final q8j b = new q8j();

    @Override // com.oplus.gallery.business_lib.api.ISettingDM
    public final boolean a() {
        Boolean bool = xl9.f12172a;
        Intrinsics.checkNotNullExpressionValue(bool, "PREFERENCE_VIDEO_AUTO_CONVERT_VALUE_DEFAULT");
        return tcd.a("pref_video_auto_convert_key", bool.booleanValue());
    }

    @Override // com.oplus.gallery.business_lib.api.ISettingDM
    public final t0m b() {
        return this.f15396a;
    }

    @Override // com.oplus.gallery.business_lib.api.ISettingDM
    public final boolean c() {
        if (!e01.c().F(CloudSyncChannelType.OPLUS_CHANNEL) || !bq4.e("global_enabled", false, 4)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.business_lib.api.ISettingDM
    public final Intent d() {
        this.b.getClass();
        Intent intent = new Intent("com.coloros.bootreg.activity.statementpage");
        intent.putExtra("statement_intent_flag", 2);
        return intent;
    }

    @Override // com.oplus.gallery.business_lib.api.ISettingDM
    public final boolean e() {
        return hh2.c();
    }

    @Override // com.oplus.gallery.business_lib.api.ISettingDM
    public final boolean f() {
        return tcd.a("use_enable_heif_convert", false);
    }
}
