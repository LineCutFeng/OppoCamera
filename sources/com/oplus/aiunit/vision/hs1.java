package com.oplus.aiunit.vision;

import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.Constants;
import java.net.URL;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: BaseNetworkControl.kt */
/* loaded from: classes11.dex */
public abstract class hs1 {

    /* renamed from: a  reason: collision with root package name */
    public final rnm f5193a;

    public hs1(rnm rnm) {
        Intrinsics.checkParameterIsNotNull(rnm, "trackRequest");
        this.f5193a = rnm;
    }

    public final URL a() {
        rnm rnm = this.f5193a;
        String str = rnm.f9555a;
        String str2 = Constants.STRING_VALUE_UNSET;
        if (StringsKt__StringsKt.contains$default(str, str2, false, 2, (Object) null)) {
            str2 = BuildHeader.CONNECT_CHAR;
        }
        for (Map.Entry<String, String> entry : rnm.c.entrySet()) {
            StringBuilder b = zm7.b(str, str2);
            b.append(entry.getKey());
            b.append('=');
            b.append(entry.getValue());
            str = b.toString();
            str2 = BuildHeader.CONNECT_CHAR;
        }
        URL url = new URL(str);
        i0c i0c = tmm.f10424a;
        i0c.b(i0c, "TrackUpload", "sendRequest url=[" + url + ']', null, 12);
        return url;
    }
}
