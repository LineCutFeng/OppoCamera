package com.oplus.gallery.framework.abilities.search;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.vjb;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.zhb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchAbilityImpl.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/framework/abilities/search/SearchAbilityImpl$localeChangeBroadcastReceiver$1", "Landroid/content/BroadcastReceiver;", "searchability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SearchAbilityImpl$localeChangeBroadcastReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchAbilityImpl f14235a;

    public SearchAbilityImpl$localeChangeBroadcastReceiver$1(SearchAbilityImpl searchAbilityImpl) {
        this.f14235a = searchAbilityImpl;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual((String) y11.a.c.getValue(), str)) {
            qi8.d("suggestionProvider.localeChangeBroadcastReceiver");
            long currentTimeMillis = System.currentTimeMillis();
            SearchAbilityImpl searchAbilityImpl = this.f14235a;
            searchAbilityImpl.e.c();
            searchAbilityImpl.e.a();
            vjb vjb = searchAbilityImpl.d;
            vjb.getClass();
            vjb.f11293a = vjb.b();
            zhb.b(vjb.a());
            StringBuilder sb = new StringBuilder("[localeChangeBroadcastReceiver] costTime:");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            kg8.e("Search.SearchAbilityImpl", sb.toString(), null);
            qi8.g();
        }
    }
}
