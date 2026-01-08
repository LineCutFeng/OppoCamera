package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OPOldHiddenCollectionHelper.kt */
/* loaded from: classes8.dex */
public final class srd extends Lambda implements Function0<SharedPreferences.OnSharedPreferenceChangeListener> {
    final /* synthetic */ zrd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public srd(zrd zrd) {
        super(0);
        this.this$0 = zrd;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(zrd zrd, SharedPreferences sharedPreferences, String str) {
        Intrinsics.checkNotNullParameter(zrd, "this$0");
        if (zrd.k && Intrinsics.areEqual("key_meta_data_backup_anchor", str) && e01.c().m()) {
            zrd.e();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final SharedPreferences.OnSharedPreferenceChangeListener invoke() {
        return new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.rrd
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                srd.invoke$lambda$0(zrd.this, sharedPreferences, str);
            }
        };
    }
}
