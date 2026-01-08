package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: DefaultDataPack.kt */
/* loaded from: classes11.dex */
public final class w95 extends BaseDataPack {

    /* renamed from: a  reason: collision with root package name */
    public final String f11611a;
    public final String b;

    public w95(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        Intrinsics.checkNotNullParameter(str2, "targetAction");
        this.f11611a = str;
        this.b = str2;
    }

    @Override // com.oplus.cardwidget.domain.pack.BaseDataPack
    public final boolean onPack(q25 q25) {
        Intrinsics.checkNotNullParameter(q25, "coder");
        StringBuilder sb = new StringBuilder("onPack,widgetCode: ");
        String str = this.f11611a;
        sb.append(str);
        Context context = null;
        kg8.e(BaseDataPack.TAG, sb.toString(), null);
        ufo ufo = new ufo();
        ufo.b("widget_code", str);
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Object obj = ufo.f10795a;
        ((JSONObject) obj).put("packageName", packageName);
        String str2 = this.b;
        Intrinsics.checkNotNullParameter(str2, TrackHelper.KEY_ACTION_NAME);
        ((JSONObject) obj).put(TrackHelper.KEY_ACTION_NAME, str2);
        Intrinsics.checkNotNullParameter("android.intent.category.DEFAULT", "category");
        ((JSONObject) obj).put("category", "android.intent.category.DEFAULT");
        ufo.b("isNeedLauncherAnim", GalleryOpenProvider.STRING_FALSE);
        ufo.a(65536);
        ufo.a(268435456);
        q25.getClass();
        Intrinsics.checkNotNullParameter("mainLayout", "id");
        Intrinsics.checkNotNullParameter(ufo, "startActivityClickEntity");
        r25.a(q25.f8786a, "mainLayout", "onClick", (JSONObject) obj);
        return true;
    }
}
