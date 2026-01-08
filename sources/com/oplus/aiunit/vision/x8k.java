package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Xml;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: ShareSortListConfig.java */
/* loaded from: classes8.dex */
public final class x8k extends rk {
    public static volatile x8k n;
    public final HashMap<String, List<a>> j = new HashMap<>();
    public final HashMap<String, List<String>> k = new HashMap<>();
    public final HashMap<String, List<String>> l = new HashMap<>();
    public ArrayList<a> m = null;

    /* compiled from: ShareSortListConfig.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f12012a;

        public a(String str) {
            this.f12012a = str;
        }

        public final String toString() {
            return vdo.a(new StringBuilder("RankInfo{mActivityName='"), this.f12012a, "', mLabel='null', mRank=0}");
        }
    }

    public x8k() {
        super("sys_resolver_apptop_list", "sys_resolver_apptop_list.xml", "");
        e();
    }

    public static x8k p() {
        if (n == null) {
            synchronized (x8k.class) {
                if (n == null) {
                    n = new x8k();
                }
            }
        }
        return n;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "ShareSortListConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        InputStream a2;
        try {
            a2 = a();
            try {
                XmlPullParser newPullParser = Xml.newPullParser();
                newPullParser.setInput(a2, null);
                o(newPullParser);
                this.m = (ArrayList) this.j.get("gallery");
                yfa.a(a2);
                return true;
            } catch (Exception e) {
                kg8.b("ShareSortListConfig", 3, "parseBlock, error: " + e);
                yfa.a(a2);
                return false;
            }
        } catch (Throwable th) {
            yfa.a(a2);
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean j() {
        return false;
    }

    public final void o(XmlPullParser xmlPullParser) {
        int next = xmlPullParser.next();
        String str = null;
        while (next != 1) {
            String name = xmlPullParser.getName();
            if (next == 2) {
                if ("default".equals(name)) {
                    int attributeCount = xmlPullParser.getAttributeCount();
                    if (attributeCount > 0) {
                        for (int i = 0; i < attributeCount; i++) {
                            String attributeName = xmlPullParser.getAttributeName(i);
                            String attributeValue = xmlPullParser.getAttributeValue(i);
                            if ("type".equals(attributeName)) {
                                str = attributeValue;
                                break;
                            }
                        }
                    }
                    str = null;
                    w8k.a("doParser, curAppType=", str, "ShareSortListConfig", 3);
                } else if (str != null) {
                    if ("black_choose_package".equals(name)) {
                        xmlPullParser.next();
                        String trim = xmlPullParser.getText().trim();
                        if (!TextUtils.isEmpty(trim)) {
                            HashMap<String, List<String>> hashMap = this.k;
                            List<String> list = hashMap.get(str);
                            if (list == null) {
                                list = new ArrayList<>();
                            }
                            if (!list.contains(trim)) {
                                list.add(trim);
                                kg8.b("ShareSortListConfig", 3, "parseTagBlackChoosePackage, blackPackage=" + trim);
                            }
                            hashMap.put(str, list);
                        }
                    } else if ("black_choose_activity".equals(name)) {
                        xmlPullParser.next();
                        String trim2 = xmlPullParser.getText().trim();
                        if (!TextUtils.isEmpty(trim2)) {
                            HashMap<String, List<String>> hashMap2 = this.l;
                            List<String> list2 = hashMap2.get(str);
                            if (list2 == null) {
                                list2 = new ArrayList<>();
                            }
                            if (!list2.contains(trim2)) {
                                list2.add(trim2);
                                kg8.b("ShareSortListConfig", 3, "parseTagBlackChooseActivity, blackActivity=" + trim2);
                            }
                            hashMap2.put(str, list2);
                        }
                    } else if ("choose".equals(name)) {
                        xmlPullParser.next();
                        String trim3 = xmlPullParser.getText().trim();
                        if (!TextUtils.isEmpty(trim3)) {
                            a aVar = new a(trim3);
                            HashMap<String, List<a>> hashMap3 = this.j;
                            List<a> list3 = hashMap3.get(str);
                            if (list3 == null) {
                                list3 = new ArrayList<>();
                            }
                            if (!list3.contains(aVar)) {
                                list3.add(aVar);
                            }
                            hashMap3.put(str, list3);
                        }
                    }
                }
            } else if (next == 3 && "default".equals(name)) {
                str = null;
            }
            next = xmlPullParser.next();
        }
    }
}
