package com.oplus.aiunit.vision;

import android.net.Uri;
import android.provider.BaseColumns;
import android.util.Base64;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.nio.charset.StandardCharsets;

/* loaded from: classes4.dex */
public final class fco {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4080a = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1LmRi".getBytes(StandardCharsets.UTF_8), 2), StandardCharsets.UTF_8);

    /* loaded from: classes4.dex */
    public static final class a implements BaseColumns {

        /* renamed from: a  reason: collision with root package name */
        public static final Uri f4081a;

        static {
            StringBuilder d = h19.d(UriUtils.CONTENT_PREFIX);
            d.append(fco.f4080a);
            d.append("/update_info");
            f4081a = Uri.parse(d.toString());
        }
    }
}
