package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: GalleryOpenListConfig.java */
/* loaded from: classes8.dex */
public final class ek8 extends rk {
    public static final String m;
    public static volatile ek8 n;
    public HashMap<String, a> j;
    public HashSet k;
    public a l;

    /* compiled from: GalleryOpenListConfig.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f3724a = null;
        public final ArrayList b;
        public final ArrayList c;

        public a() {
            this.b = null;
            this.c = null;
            this.b = new ArrayList();
            this.c = new ArrayList();
        }

        public final void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.b.add(str);
            }
        }

        public final String toString() {
            return "PackageBean{mTags=" + this.b + '}';
        }
    }

    static {
        String str;
        if (ps7.h()) {
            str = "apps_gallery_open_common_config";
        } else {
            str = "apps_gallery_open_common_config_exp";
        }
        m = str;
    }

    public ek8() {
        super(m, "default_gallery_open_list_config.xml", "");
        HashMap<String, a> hashMap = this.j;
        if (hashMap == null) {
            this.j = new HashMap<>();
        } else {
            hashMap.clear();
        }
        this.k = new HashSet();
        a aVar = new a();
        this.l = aVar;
        String packageName = zt4.f13129a.getPackageName();
        if (!TextUtils.isEmpty(packageName)) {
            aVar.f3724a = packageName;
        }
        this.l.a(GalleryOpenProvider.RECOMMEND_YEAR);
        this.l.a(GalleryOpenProvider.RECOMMEND_LABEL);
        this.l.a(GalleryOpenProvider.RECOMMEND_MONTH);
        this.l.a(GalleryOpenProvider.RECOMMEND_PERSON);
        this.l.a(GalleryOpenProvider.RECOMMEND_FESTIVAL);
        this.l.a(GalleryOpenProvider.RECOMMEND_LOCATION);
        this.l.a(GalleryOpenProvider.RECOMMEND_MEMORIES);
        this.l.a(GalleryOpenProvider.VIRTUAL_ALL_PIC);
        this.l.a(GalleryOpenProvider.VIRTUAL_FAVORIES);
        this.l.a(GalleryOpenProvider.VIRTUAL_VIDEO);
        this.l.a(GalleryOpenProvider.VIRTUAL_GIF);
        this.l.a(GalleryOpenProvider.VIRTUAL_CSHOT);
        this.l.a(GalleryOpenProvider.VIRTUAL_PANORAMA);
        this.l.a(GalleryOpenProvider.VIRTUAL_FASTVIDEO);
        this.l.a(GalleryOpenProvider.TAG_SEARCH_INFO);
        e();
    }

    public static ek8 p() {
        if (n == null) {
            synchronized (ek8.class) {
                if (n == null) {
                    n = new ek8();
                }
            }
        }
        return n;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "GalleryOpenListConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        return q(a());
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        return q(b());
    }

    public final a o(int i, String str) {
        a aVar;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            kg8.K("GalleryOpenListConfig", "getAllowedPackageBean, packageName is null.", null);
            return null;
        } else if (this.j == null || (aVar = this.l) == null) {
            kg8.K("GalleryOpenListConfig", "getAllowedPackageBean, mPackageBeans or mDefaultBean is null.", null);
            return null;
        } else if (aVar.f3724a.equalsIgnoreCase(str)) {
            kg8.K("GalleryOpenListConfig", "getAllowedPackageBean, return mDefaultBean", null);
            return this.l;
        } else {
            a aVar2 = this.j.get(str);
            if (aVar2 == null) {
                z2c.a("getAllowedPackageBean, packageBean is null,uid:", i, "GalleryOpenListConfig", null);
                return null;
            } else if (this.k.contains(Integer.valueOf(i))) {
                sum.a("getAllowedPackageBean, mSignatureSummaries contains, uid:", i, "GalleryOpenListConfig", null);
                return aVar2;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                Context context = zt4.f13129a;
                String[] c = n93.c(context, "android");
                String[] c2 = n93.c(context, str);
                List asList = Arrays.asList(c);
                int length = c2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    } else if (asList.contains(c2[i2])) {
                        z = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z) {
                    this.k.add(Integer.valueOf(i));
                    kg8.e("GalleryOpenListConfig", "getAllowedPackageBean, uid:" + i + ", sha1 is system", null);
                    return aVar2;
                }
                String[] c3 = n93.c(zt4.f13129a, str);
                StringBuilder sb = new StringBuilder("getCertificateSHA1, cost time:");
                kg8 kg8 = kg8.f6299a;
                xn.c(currentTimeMillis, sb, "GalleryOpenListConfig", null);
                for (String str2 : c3) {
                    Iterator it = aVar2.c.iterator();
                    while (it.hasNext()) {
                        if (str2.equals((String) it.next())) {
                            this.k.add(Integer.valueOf(i));
                            return aVar2;
                        }
                    }
                }
                return null;
            }
        }
    }

    public final boolean q(InputStream inputStream) {
        try {
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            newPullParser.setInput(inputStream, null);
            newPullParser.nextTag();
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                if (2 == eventType) {
                    if ("tagblock".equalsIgnoreCase(newPullParser.getName()) && "gallery_open_package_lists_config".equalsIgnoreCase(newPullParser.getAttributeValue(null, "name"))) {
                        r(newPullParser);
                    }
                }
            }
            return true;
        } catch (Exception e) {
            kg8.K("GalleryOpenListConfig", "parseConfigValueFromXml, Exception is ", e);
            return false;
        }
    }

    public final void r(XmlPullParser xmlPullParser) {
        xmlPullParser.nextTag();
        int eventType = xmlPullParser.getEventType();
        String name = xmlPullParser.getName();
        a aVar = null;
        String str = null;
        String str2 = null;
        while (eventType != 1) {
            if (eventType != 3 || !"tagblock".equals(name)) {
                if (2 == eventType) {
                    if ("allow_package_name".equalsIgnoreCase(name)) {
                        String attributeValue = xmlPullParser.getAttributeValue(null, "packageName");
                        aVar = new a();
                        if (!TextUtils.isEmpty(attributeValue)) {
                            aVar.f3724a = attributeValue;
                        }
                    } else if (TriggerEvent.NOTIFICATION_TAG.equalsIgnoreCase(name)) {
                        str = xmlPullParser.getAttributeValue(null, "name");
                    } else if ("signature_summary".equalsIgnoreCase(name)) {
                        str2 = xmlPullParser.getAttributeValue(null, "name");
                    }
                } else if (3 == eventType) {
                    if ("allow_package_name".equalsIgnoreCase(name)) {
                        if (aVar != null) {
                            this.j.put(aVar.f3724a.toLowerCase(), aVar);
                            aVar = null;
                        }
                    } else if (TriggerEvent.NOTIFICATION_TAG.equalsIgnoreCase(name)) {
                        if (!(aVar == null || str == null)) {
                            aVar.a(str);
                            str = null;
                        }
                    } else if (!(!"signature_summary".equalsIgnoreCase(name) || aVar == null || str2 == null)) {
                        if (!TextUtils.isEmpty(str2)) {
                            aVar.c.add(str2);
                        }
                        str2 = null;
                    }
                }
                eventType = xmlPullParser.next();
                name = xmlPullParser.getName();
            } else {
                return;
            }
        }
    }
}
