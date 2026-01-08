package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: OptimalScannerConfig.java */
/* loaded from: classes8.dex */
public final class pie {
    public static volatile pie d;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f8517a;
    public final HashMap b = new HashMap();
    public final ArrayList c = new ArrayList();

    public pie() {
        HashMap hashMap = new HashMap();
        this.f8517a = hashMap;
        hashMap.put("memories_pic_count_min", 30);
        hashMap.put("memories_pic_count_max", 500);
        hashMap.put("memories_count_max", 100);
        hashMap.put("face_memories_interval", 4);
        hashMap.put("same_face_memories_interval", 30);
        hashMap.put("single_person_memories_top_count", 5);
        hashMap.put("memories_with_single_face_pic_count_min", 5);
        hashMap.put("pet_memories_interval", 30);
        hashMap.put("white_screen_loading_delay_time", 2000);
    }

    public static pie a() {
        if (d == null) {
            synchronized (pie.class) {
                if (d == null) {
                    d = new pie();
                }
            }
        }
        return d;
    }

    public static int b(String str) {
        Integer num = (Integer) a().b.get(str);
        if (num != null) {
            return num.intValue();
        }
        return ((Integer) a().f8517a.get(str)).intValue();
    }

    public static void c(int i, String str) {
        kg8.e("OptimalScannerConfig", "putIntConfig, key=" + str + ", value=" + i, null);
        a().b.put(str, Integer.valueOf(i));
    }

    public final void d(XmlPullParser xmlPullParser) {
        try {
            String name = xmlPullParser.getName();
            if (TextUtils.isEmpty(name)) {
                return;
            }
            if (this.f8517a.keySet().contains(name)) {
                c(Integer.parseInt(xmlPullParser.nextText()), name);
            } else if ("memories_label_filter".equals(name)) {
                this.c.add(xmlPullParser.nextText());
            }
        } catch (IOException | XmlPullParserException e) {
            kg8.o("OptimalScannerConfig", IndexProtocol.METHOD_UPDATE, e);
        }
    }
}
