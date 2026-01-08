package com.oplus.aiunit.vision;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpUrlParse.kt */
/* loaded from: classes6.dex */
public final class o1a implements cpa {

    /* renamed from: a  reason: collision with root package name */
    public final Pattern f7866a = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    @Override // com.oplus.aiunit.vision.cpa
    public final i8n a(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        try {
            Uri parse = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(parse, "uri");
            return new i8n(parse.getScheme(), parse.getUserInfo(), parse.getAuthority(), parse.getHost(), parse.getPort(), parse.getPathSegments(), parse.getQuery(), parse.getFragment(), parse.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.cpa
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "host");
        return this.f7866a.matcher(str).matches();
    }
}
