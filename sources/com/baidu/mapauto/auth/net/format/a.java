package com.baidu.mapauto.auth.net.format;

import com.baidu.mapapi.http.HttpClient;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.ydo;
import java.io.File;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f801a;
    public static final String b;
    public static final String c;

    static {
        String uuid = UUID.randomUUID().toString();
        f801a = uuid;
        b = if3.a("\r\n--", uuid, HttpClient.NEWLINE);
        c = if3.a("\r\n--", uuid, "--\r\n");
    }

    public final String a(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (String str : hashMap.keySet()) {
            Object obj = hashMap.get(str);
            if (obj instanceof File) {
                throw new UnsupportedOperationException();
            } else if (obj != null) {
                String obj2 = obj.toString();
                ydo.a(sb, b, "Content-Disposition: form-data; name=\"", str, "\"\r\n\r\n");
                sb.append(obj2);
            }
        }
        sb.append(c);
        return sb.toString();
    }
}
