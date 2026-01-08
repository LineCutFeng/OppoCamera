package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.tool.trackinglib.GLog;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyAllowListParser.kt */
/* loaded from: classes4.dex */
public final class tub extends zm1 {
    public final Context c;
    public final String d = "default_tracker_allow_list_config.xml";

    public tub(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("default_tracker_allow_list_config.xml", "xmlName");
        this.c = context;
    }

    @Override // com.oplus.aiunit.vision.zm1
    public final InputStream a() {
        try {
            return this.c.getAssets().open(this.d);
        } catch (Exception e) {
            GLog.b("getInputStream, error: ", e);
            return null;
        }
    }
}
