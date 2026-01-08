package com.oplus.aiunit.vision;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SecurityUrlImpl.java */
/* loaded from: classes5.dex */
public final class ppj {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f8604a = fo7.h("debug.gallery.videoeditor.test", false);
    public static final boolean b = fo7.h("debug.gallery.videoeditor.prepublish.test", false);
    public static final boolean c = fo7.h("debug.gallery.videoeditor.prepublish", false);

    public ppj() {
        kg8.d("SecurityUrlImpl", "SecurityUrlImpl, domesticRelease");
    }

    public final String a() {
        StringBuilder sb = new StringBuilder("https://ocloud-webdata-cn.heytapmobi.com");
        String str = "/cloud-album/?pageStyle=3&interceptBack=true&backPress=true&needAddTaskBarMargin=false";
        try {
            String encode = URLEncoder.encode(str, StandardCharsets.UTF_8.toString());
            Intrinsics.checkNotNullExpressionValue(encode, "encode(...)");
            str = encode;
        } catch (UnsupportedEncodingException e) {
            kg8.K("SecurityUrlDomestic", "getCloudAlbumH5Url, utf-8 is not supported, path:/cloud-album/?pageStyle=3&interceptBack=true&backPress=true&needAddTaskBarMargin=false", e);
        }
        sb.append(str);
        return sb.toString();
    }

    public final String b() {
        if (f8604a) {
            return "https://videoclip-romtest.wanyol.com";
        }
        if (b) {
            return "https://videoclip-server-test.wanyol.com";
        }
        if (c) {
            return "https://videoclip-pretest-cn.allawntech.com";
        }
        return "https://fourier-videoclip-cn.allawntech.com";
    }
}
