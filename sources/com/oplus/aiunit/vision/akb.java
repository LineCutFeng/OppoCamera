package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: LabelWord.java */
/* loaded from: classes8.dex */
public final class akb {
    public static final String[] h = {"scene_id", "name", "keyword", "parent_ids", "child_ids", "synonym_ids", "is_show", "dic_type"};

    /* renamed from: a  reason: collision with root package name */
    public final int f1964a;
    public final String b;
    public final String c;
    public final Set<Integer> d;
    public final Set<Integer> e;
    public final String f;
    public final String g;

    /* compiled from: LabelWord.java */
    /* loaded from: classes8.dex */
    public static class a implements s7a<Cursor, List<akb>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final List<akb> convert(Cursor cursor) {
            String str;
            String str2;
            String str3;
            String str4;
            Cursor cursor2 = cursor;
            if (cursor2 == null) {
                kg8.N("LabelWordConvert", null, new wjb(0));
                return null;
            } else if (cursor2.getCount() <= 0) {
                kg8.N("LabelWordConvert", null, new xjb(0));
                return null;
            } else {
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursor2.moveToNext()) {
                        int i = cursor2.getInt(0);
                        String string = cursor2.getString(1);
                        Pattern pattern = jyl.f6094a;
                        if (string == null) {
                            str = "-1";
                        } else {
                            str = string;
                        }
                        String string2 = cursor2.getString(2);
                        if (string2 == null) {
                            str2 = "-1";
                        } else {
                            str2 = string2;
                        }
                        String string3 = cursor2.getString(3);
                        String string4 = cursor2.getString(4);
                        String string5 = cursor2.getString(5);
                        if (string5 == null) {
                            str3 = "-1";
                        } else {
                            str3 = string5;
                        }
                        String string6 = cursor2.getString(6);
                        if (string6 == null) {
                            str4 = "-1";
                        } else {
                            str4 = string6;
                        }
                        arrayList.add(new akb(i, str2, str, akb.a(string3), akb.a(string4), str3, str4));
                    }
                    kg8.f("LabelWordConvert", null, new yjb(arrayList, 0));
                    return arrayList;
                } catch (Exception e) {
                    kg8.q("LabelWordConvert", e, new zjb(0));
                    return null;
                }
            }
        }
    }

    public akb(int i, String str, String str2, Set<Integer> set, Set<Integer> set2, String str3, String str4) {
        this.f1964a = i;
        this.b = str;
        this.c = str2;
        this.d = set;
        this.e = set2;
        this.f = str3;
        this.g = str4;
    }

    public static LinkedHashSet a(String str) {
        if (str == null || "-1".equals(str) || str.isEmpty()) {
            return new LinkedHashSet();
        }
        ArrayList b = ew7.b(str);
        if (b != null) {
            return new LinkedHashSet(b);
        }
        return null;
    }

    public static ContentValues b(int i, akb akb) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("scene_id", Integer.valueOf(akb.f1964a));
        contentValues.put("name", akb.c);
        contentValues.put("keyword", akb.b);
        String valueOf = String.valueOf((char) FileHighlighter.PARAMS_DIVIDER);
        contentValues.put("parent_ids", c(valueOf, akb.d));
        contentValues.put("child_ids", c(valueOf, akb.e));
        contentValues.put("synonym_ids", akb.f);
        contentValues.put("is_show", akb.g);
        contentValues.put("dic_type", Integer.valueOf(i));
        return contentValues;
    }

    public static String c(String str, Set set) {
        if (set == null || set.isEmpty()) {
            return "-1";
        }
        StringBuilder sb = new StringBuilder(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sb.append((Integer) it.next());
            sb.append(str);
        }
        int lastIndexOf = sb.lastIndexOf(str);
        if (lastIndexOf > 0) {
            sb.deleteCharAt(lastIndexOf);
        }
        return sb.toString();
    }
}
