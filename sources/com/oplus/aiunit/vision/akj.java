package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.aiunit.vision.vjb;
import java.io.InputStream;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: SearchLabelListConfig.java */
/* loaded from: classes8.dex */
public final class akj extends rk {
    public static volatile akj k = new akj();
    public final ArrayList j = new ArrayList();

    public akj() {
        super("apps_gallery_white_label_lists_config", "default_white_label_lists_config.xml", "");
        e();
    }

    public static vjb.b p(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "reject");
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "recommend");
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "id");
        vjb.b bVar = new vjb.b();
        bVar.f11295a = attributeValue;
        bVar.b = Integer.parseInt(attributeValue2);
        bVar.c = Integer.parseInt(attributeValue3);
        bVar.d = Integer.parseInt(attributeValue4);
        return bVar;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "SearchLabelListConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        return o(a());
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        return o(b());
    }

    public final boolean o(InputStream inputStream) {
        try {
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            newPullParser.setInput(inputStream, null);
            newPullParser.next();
            vjb.a aVar = null;
            vjb.b bVar = null;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                String name = newPullParser.getName();
                if (eventType != 2) {
                    if (eventType == 3) {
                        if (!(!name.equals("label") || aVar == null || bVar == null)) {
                            if (bVar.b > 0) {
                                ArrayList arrayList = aVar.c;
                                if (arrayList == null) {
                                    ArrayList arrayList2 = new ArrayList();
                                    aVar.c = arrayList2;
                                    arrayList2.add(bVar);
                                } else {
                                    arrayList.add(bVar);
                                }
                            } else if (bVar.c > 0) {
                                ArrayList arrayList3 = aVar.d;
                                if (arrayList3 == null) {
                                    ArrayList arrayList4 = new ArrayList();
                                    aVar.d = arrayList4;
                                    arrayList4.add(bVar);
                                } else {
                                    arrayList3.add(bVar);
                                }
                            }
                            bVar = null;
                        }
                        if (name.equals("country") && aVar != null) {
                            this.j.add(aVar);
                            aVar = null;
                        }
                    }
                } else if (name.equals("country")) {
                    String attributeValue = newPullParser.getAttributeValue(null, "name");
                    String attributeValue2 = newPullParser.getAttributeValue(null, "region");
                    String attributeValue3 = newPullParser.getAttributeValue(null, "nickName");
                    vjb.a aVar2 = new vjb.a();
                    if (!TextUtils.isEmpty(attributeValue)) {
                        ArrayList arrayList5 = aVar2.b;
                        if (arrayList5 == null) {
                            ArrayList arrayList6 = new ArrayList();
                            aVar2.b = arrayList6;
                            arrayList6.add(attributeValue);
                        } else {
                            arrayList5.add(attributeValue);
                        }
                    }
                    aVar2.f11294a = attributeValue2;
                    if (!TextUtils.isEmpty(attributeValue3)) {
                        ArrayList arrayList7 = aVar2.b;
                        if (arrayList7 == null) {
                            ArrayList arrayList8 = new ArrayList();
                            aVar2.b = arrayList8;
                            arrayList8.add(attributeValue3);
                        } else {
                            arrayList7.add(attributeValue3);
                        }
                    }
                    aVar = aVar2;
                } else if (name.equals("label")) {
                    bVar = p(newPullParser);
                }
            }
            return true;
        } catch (Exception e) {
            r6o.a("parseBlock, error: ", e, "SearchLabelListConfig", null);
            return false;
        }
    }
}
