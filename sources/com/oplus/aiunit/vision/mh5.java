package com.oplus.aiunit.vision;

import android.app.RecoverableSecurityException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.deepthinker.platform.server.IDeepThinkerBridge;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Device.java */
/* loaded from: classes9.dex */
public final class mh5 {
    public static final nn4 a(m9i m9i, co4 co4) {
        Intrinsics.checkNotNullParameter(m9i, "<this>");
        Intrinsics.checkNotNullParameter(co4, "type");
        ra7 ra7 = (ra7) CollectionsKt.firstOrNull(m9i.a());
        if (ra7 != null) {
            return pz9.c(ra7, co4);
        }
        return null;
    }

    public static InputStream b(Context context, yce yce) {
        if (context == null) {
            kg8.l("MediaStoreOpenFileHelper", 3, "getInputStream context is null", null);
            return null;
        }
        Uri uri = yce.b;
        if (uri != null || (uri = wnc.l(context, yce)) != null) {
            return context.getContentResolver().openInputStream(uri);
        }
        kg8.b("MediaStoreOpenFileHelper", 3, "getInputStream uri = null");
        return null;
    }

    public static OutputStream c(Context context, yce yce) {
        String str;
        if (context == null) {
            kg8.l("MediaStoreOpenFileHelper", 3, "getOutStream context is null", null);
            return null;
        }
        Uri uri = yce.b;
        if (uri == null) {
            kg8.b("MediaStoreOpenFileHelper", 3, "getOutStream openFileRequest = " + yce.toString());
            uri = wnc.l(context, yce);
            if (uri == null) {
                kg8.b("MediaStoreOpenFileHelper", 3, "getOutStream uri = null");
                return null;
            }
        }
        try {
            ContentResolver contentResolver = context.getContentResolver();
            int i = yce.e;
            if (i == 1 || i == 2) {
                str = "w";
            } else {
                str = "r";
            }
            return contentResolver.openOutputStream(uri, str);
        } catch (RecoverableSecurityException e) {
            kg8.l("MediaStoreOpenFileHelper", 3, "getOutStream RecoverableSecurityException = " + e, null);
            qnc.a(context, e, 5799);
            return null;
        } catch (Exception e2) {
            kg8.l("MediaStoreOpenFileHelper", 3, "getOutStream openOutputStream failed Exception = " + e2, null);
            return null;
        }
    }

    public static final String d(Context context, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "locale");
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(str));
        String string = context.createConfigurationContext(configuration).getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static ArrayList e(IDeepThinkerBridge iDeepThinkerBridge, Bundle bundle) {
        if (iDeepThinkerBridge == null) {
            return null;
        }
        try {
            Bundle call = iDeepThinkerBridge.call("ability_userprofile", "query_user_profile", bundle);
            if (call != null) {
                return call.getParcelableArrayList("query_result_user_profile");
            }
            return null;
        } catch (Throwable th) {
            m8j.c("UserLabelUtils", "queryUserProfile: " + bundle.toString(), th);
            return null;
        }
    }
}
