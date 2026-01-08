package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.coui.appcompat.lunarutil.COUILunarUtil;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.nt7;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.function.Function;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: SearchFestivalListConfig.java */
/* loaded from: classes8.dex */
public final class jjj extends rk {
    public static volatile jjj k;
    public ArrayList j = new ArrayList();

    public jjj() {
        super("apps_gallery_white_festival_lists_config", "default_white_festival_lists_config.xml", "local_festival_version");
        e();
    }

    public static ContentValues o(nt7.b bVar, String str, int i) {
        ContentValues contentValues = new ContentValues();
        if (bVar == null) {
            kg8.o("SearchFestivalListConfig", "createContentValues FestivalInfo is null!", null);
            return contentValues;
        }
        contentValues.put("is_force", (Integer) 1);
        contentValues.put(FFmpegMediaMetadataRetriever.METADATA_KEY_DATE, str);
        contentValues.put("festival_name", bVar.d);
        contentValues.put("filterType", Integer.valueOf(i));
        contentValues.put("festival_nick_name", bVar.e);
        contentValues.put("level", Integer.valueOf(bVar.c));
        contentValues.put("type", Integer.valueOf(bVar.b));
        contentValues.put("country_name", bVar.f);
        contentValues.put("country_nick_name", bVar.g);
        contentValues.put("region", bVar.h);
        return contentValues;
    }

    public static nt7.b q(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "level");
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "nickName");
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "type");
        nt7.b bVar = new nt7.b();
        bVar.a(attributeValue);
        bVar.a(attributeValue3);
        bVar.b = Integer.parseInt(attributeValue4);
        bVar.c = Integer.parseInt(attributeValue2);
        return bVar;
    }

    public static void r(ArrayList arrayList, nt7.b bVar, int i, int i2, int i3, int i4) {
        boolean z;
        if (i2 == COUILunarUtil.leapMonth(i)) {
            z = true;
        } else {
            z = false;
        }
        Date lunarToSolar = COUILunarUtil.lunarToSolar(i, i2, i3, z);
        if (lunarToSolar != null) {
            arrayList.add(o(bVar, uam.d("yyyyMMdd", Locale.ENGLISH).format(lunarToSolar), i4));
        }
    }

    @Override // com.oplus.aiunit.vision.rk
    public final String c() {
        return "SearchFestivalListConfig";
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean f() {
        long currentTimeMillis = System.currentTimeMillis();
        boolean p = p(a());
        StringBuilder sb = new StringBuilder("loadDefaultConfig end parseBlock cost:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.d("SearchFestivalListConfig", sb.toString());
        return p;
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean g() {
        Cursor cursor;
        Throwable th;
        int i;
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 21;
            aVar.m = new e93();
            cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                try {
                    if (cursor.getCount() > 0) {
                        int columnIndex = cursor.getColumnIndex(FFmpegMediaMetadataRetriever.METADATA_KEY_DATE);
                        int columnIndex2 = cursor.getColumnIndex("filterType");
                        int columnIndex3 = cursor.getColumnIndex("festival_name");
                        int columnIndex4 = cursor.getColumnIndex("festival_nick_name");
                        int columnIndex5 = cursor.getColumnIndex("level");
                        int columnIndex6 = cursor.getColumnIndex("type");
                        int columnIndex7 = cursor.getColumnIndex("country_name");
                        int columnIndex8 = cursor.getColumnIndex("country_nick_name");
                        int columnIndex9 = cursor.getColumnIndex("region");
                        HashMap hashMap = new HashMap();
                        while (cursor.moveToNext()) {
                            String string = cursor.getString(columnIndex7);
                            String string2 = cursor.getString(columnIndex8);
                            String string3 = cursor.getString(columnIndex9);
                            String string4 = cursor.getString(columnIndex3);
                            nt7.a aVar2 = (nt7.a) hashMap.computeIfAbsent(string3, new Function(string, string3, string2) { // from class: com.oplus.aiunit.vision.hjj

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ String f5112a;
                                public final /* synthetic */ String b;
                                public final /* synthetic */ String c;

                                {
                                    this.f5112a = r1;
                                    this.b = r2;
                                    this.c = r3;
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    String str = (String) obj;
                                    nt7.a aVar3 = new nt7.a();
                                    aVar3.a(this.f5112a);
                                    aVar3.c = this.b;
                                    aVar3.a(this.c);
                                    return aVar3;
                                }
                            });
                            nt7.b bVar = (nt7.b) aVar2.b.get(string4);
                            if (bVar == null) {
                                bVar = new nt7.b();
                                i = columnIndex7;
                                bVar.c = cursor.getInt(columnIndex5);
                                bVar.a(string4);
                                bVar.a(cursor.getString(columnIndex4));
                                bVar.b = cursor.getInt(columnIndex6);
                                bVar.f = string;
                                bVar.g = string2;
                                bVar.h = string3;
                                aVar2.b.put(bVar.d, bVar);
                            } else {
                                i = columnIndex7;
                            }
                            bVar.b(cursor.getInt(columnIndex2), cursor.getString(columnIndex));
                            columnIndex3 = columnIndex3;
                            columnIndex7 = i;
                        }
                        this.j = new ArrayList(hashMap.values());
                        yfa.a(cursor);
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    throw th;
                }
            }
            yfa.a(cursor);
            return false;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    @Override // com.oplus.aiunit.vision.rk
    public final boolean h() {
        return p(b());
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x00a1  */
    @Override // com.oplus.aiunit.vision.rk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m() {
        /*
        // Method dump skipped, instructions count: 454
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jjj.m():boolean");
    }

    public final boolean p(InputStream inputStream) {
        try {
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            newPullParser.setInput(inputStream, null);
            newPullParser.nextTag();
            nt7.a aVar = null;
            nt7.b bVar = null;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                String name = newPullParser.getName();
                if (eventType != 2) {
                    if (eventType == 3) {
                        if (!(!name.equals("festival") || aVar == null || bVar == null)) {
                            aVar.b.put(bVar.d, bVar);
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
                    nt7.a aVar2 = new nt7.a();
                    aVar2.a(attributeValue);
                    aVar2.c = attributeValue2;
                    aVar2.a(attributeValue3);
                    aVar = aVar2;
                } else if (name.equals("festival")) {
                    bVar = q(newPullParser);
                } else if (name.equals(FFmpegMediaMetadataRetriever.METADATA_KEY_DATE)) {
                    String attributeValue4 = newPullParser.getAttributeValue(null, "filterType");
                    String nextText = newPullParser.nextText();
                    if (bVar != null) {
                        if (TextUtils.isEmpty(attributeValue4)) {
                            bVar.b(0, nextText);
                        } else {
                            int f = nt7.b.f(null);
                            String[] strArr = {attributeValue4};
                            if (attributeValue4.contains("|")) {
                                strArr = attributeValue4.split("\\|");
                            }
                            for (String str : strArr) {
                                f |= nt7.b.f(str);
                            }
                            bVar.b(f, nextText);
                        }
                    }
                }
            }
            return true;
        } catch (Exception e) {
            r6o.a("parseBlock, Exception is ", e, "SearchFestivalListConfig", null);
            return false;
        }
    }
}
