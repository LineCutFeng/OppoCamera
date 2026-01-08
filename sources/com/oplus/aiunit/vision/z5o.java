package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WpsStarter.kt */
/* loaded from: classes8.dex */
public final class z5o {
    public static boolean a(Context context, Uri uri, String str) {
        Boolean bool;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(str, "mimeType");
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(536870912);
            intent.addFlags(1);
            intent.setDataAndType(uri, str);
            Intrinsics.checkNotNullParameter(context, "context");
            if (!voe.h(context, "cn.wps.moffice_eng") || m51.e(context, "cn.wps.moffice_eng").compareTo("13.12.0") < 0 || !voe.g(context, "cn.wps.moffice_eng")) {
                str2 = "cn.wps.moffice.lite";
                if (!voe.h(context, str2) || !voe.g(context, str2)) {
                    str2 = null;
                }
            } else {
                str2 = "cn.wps.moffice_eng";
            }
            intent.setPackage(str2);
            if (Intrinsics.areEqual(str2, "cn.wps.moffice_eng")) {
                intent.putExtra("oplusPreview", 1);
            }
            context.startActivity(intent);
            bool = Result.m99constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(bool);
        if (r5 != null) {
            kg8.K("WpsStarter", "startWps, startActivity fail", r5);
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }
}
