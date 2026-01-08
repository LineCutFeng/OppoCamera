package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.dmp.sdk.search.bean.CommonBriefFilter;
import com.oplus.dmp.sdk.search.bean.Equal;
import com.oplus.dmp.sdk.search.bean.InRange;
import com.oplus.dmp.sdk.search.bean.SearchExpr;
import com.oplus.dmp.sdk.search.bean.SearchTerm;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheDataSink;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: IndexRequestBuilder.java */
/* loaded from: classes7.dex */
public final class p0b implements zja<bbi, o0b> {
    public static o0b a(int i, String str, String str2, String str3) {
        SearchExpr searchExpr;
        yzb.a("IndexRequestBuilder", "[buildSingleDmpRequest] " + st0.h(i) + ", query: " + str + ", entityValue: " + str2 + ", queryLabel: " + str3);
        chd chd = new chd(str, i, str, 0, 1);
        chd.f2796a = i;
        chd.b = str2;
        chd.g = new ArrayList();
        chd.h = new ArrayList();
        chd.g.add(Integer.valueOf(i));
        chd.h.add(str2);
        chd.c = str3;
        SearchExpr.Builder c = c(chd);
        o0b o0b = new o0b();
        o0b.f3427a = str;
        o0b.c = str2;
        o0b.d = str3;
        if (i == -1) {
            i = 16711680;
        }
        o0b.b = i;
        if (c.isExprEmpty()) {
            searchExpr = null;
        } else {
            searchExpr = c.build();
        }
        o0b.e = searchExpr;
        CommonBriefFilter b = b(chd);
        if (b != null) {
            ArrayList arrayList = o0b.f;
            arrayList.clear();
            arrayList.add(b);
        }
        return o0b;
    }

    public static CommonBriefFilter b(chd chd) {
        CommonBriefFilter commonBriefFilter;
        int i = chd.f2796a;
        String str = chd.b;
        if (i == 5) {
            String[] split = str.split(",");
            commonBriefFilter = new CommonBriefFilter("date_taken", new InRange(split[0], split[1]));
        } else if (i != 3145728) {
            return null;
        } else {
            commonBriefFilter = new CommonBriefFilter("media_type", new Equal(str));
        }
        return commonBriefFilter;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public static SearchExpr.Builder c(chd chd) {
        SearchTerm searchTerm;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        chd chd2 = chd;
        int size = chd2.g.size();
        SearchExpr.Builder builder = new SearchExpr.Builder();
        String lowerCase = chd2.c.toLowerCase(Locale.getDefault());
        if (TextUtils.isEmpty(lowerCase)) {
            return builder;
        }
        int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            int intValue = chd2.g.get(i8).intValue();
            String lowerCase2 = chd2.h.get(i8).toLowerCase(Locale.getDefault());
            if (!TextUtils.isEmpty(lowerCase2)) {
                int i9 = 1;
                if (intValue == 1) {
                    searchTerm = new SearchTerm(lowerCase2, "year");
                } else if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue == 6) {
                            String[] split = lowerCase2.split(",");
                            for (int parseInt = Integer.parseInt(split[i7]); parseInt <= Integer.parseInt(split[1]); parseInt++) {
                                builder.orHave(new SearchTerm(String.format(Locale.getDefault(), "%04d", Integer.valueOf(parseInt)), "year"));
                            }
                        } else if (intValue != 7) {
                            if (intValue != 8) {
                                switch (intValue) {
                                    case 10:
                                        searchTerm = new SearchTerm(lowerCase, "festival");
                                        break;
                                    case 16:
                                        if (lowerCase2.contains(",")) {
                                            String[] split2 = lowerCase2.split(",");
                                            int length = split2.length;
                                            for (int i10 = i7; i10 < length; i10++) {
                                                builder.orHaveSubQuery(split2[i10], "bucket_id");
                                            }
                                            break;
                                        } else {
                                            builder.orHaveSubQuery(lowerCase2, "bucket_id");
                                            break;
                                        }
                                    case 144:
                                        builder.orHaveSubQuery("\"" + lowerCase2 + "\"", "person_id");
                                        break;
                                    case 160:
                                        builder.orHaveSubQuery("\"" + lowerCase2 + "\"", GalleryOpenProvider.COLUMN_MEMORIES_ID);
                                        break;
                                    case 512:
                                        searchTerm = new SearchTerm(lowerCase2, "country");
                                        break;
                                    case ViewUtils.EDGE_TO_EDGE_FLAGS:
                                        searchTerm = new SearchTerm(lowerCase2, NearFieldEvent.BUNDLE_KEY_PROVINCE);
                                        break;
                                    case 1024:
                                        searchTerm = new SearchTerm(lowerCase2, NearFieldEvent.BUNDLE_KEY_CITY);
                                        break;
                                    case VideoUtils.VIDEO_RESOLUTION_1280:
                                        searchTerm = new SearchTerm(lowerCase2, "district");
                                        break;
                                    case 1536:
                                        searchTerm = new SearchTerm(lowerCase2, "street");
                                        break;
                                    case 4096:
                                    case 8192:
                                        builder.orHaveSubQuery("\"" + lowerCase2 + "\"", "label_id");
                                        break;
                                    case CacheDataSink.DEFAULT_BUFFER_SIZE:
                                        searchTerm = new SearchTerm(lowerCase2, "mime_type");
                                        break;
                                    case 131072:
                                        builder.orHaveSubQuery(lowerCase, GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME);
                                        break;
                                }
                            } else {
                                String[] split3 = lowerCase2.split(",");
                                if (split3[i7].length() > 2) {
                                    String substring = split3[i7].substring(i7, 2);
                                    String substring2 = split3[i7].substring(2);
                                    String substring3 = split3[1].substring(i7, 2);
                                    String substring4 = split3[1].substring(2);
                                    int parseInt2 = Integer.parseInt(substring);
                                    while (parseInt2 <= Integer.parseInt(substring3)) {
                                        if (parseInt2 == Integer.parseInt(substring)) {
                                            i5 = Integer.parseInt(substring2);
                                        } else {
                                            i5 = i9;
                                        }
                                        if (parseInt2 == Integer.parseInt(substring3)) {
                                            i6 = Integer.parseInt(substring4);
                                        } else {
                                            i6 = 31;
                                        }
                                        while (i5 <= i6) {
                                            SearchExpr.Builder builder2 = new SearchExpr.Builder();
                                            builder2.mustHave(new SearchTerm(String.valueOf(parseInt2), "month"));
                                            builder2.mustHave(new SearchTerm(String.valueOf(i5), "day"));
                                            builder.orHaveExpr(builder2.build());
                                            i5++;
                                        }
                                        parseInt2++;
                                        i7 = 0;
                                        i9 = 1;
                                    }
                                } else {
                                    int parseInt3 = Integer.parseInt(split3[i7]);
                                    int i11 = 1;
                                    int parseInt4 = Integer.parseInt(split3[1]);
                                    if (parseInt4 < parseInt3) {
                                        parseInt4 += 31;
                                    }
                                    while (parseInt3 <= parseInt4) {
                                        Locale locale = Locale.getDefault();
                                        Object[] objArr = new Object[i11];
                                        if (parseInt3 > 31) {
                                            i4 = parseInt3 % 31;
                                        } else {
                                            i4 = parseInt3;
                                        }
                                        objArr[0] = Integer.valueOf(i4);
                                        builder.orHave(new SearchTerm(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, objArr), "day"));
                                        parseInt3++;
                                        i11 = 1;
                                    }
                                }
                            }
                            searchTerm = null;
                        } else {
                            String[] split4 = lowerCase2.split(",");
                            if (split4[i7].length() > 2) {
                                String substring5 = split4[i7].substring(i7, 4);
                                String substring6 = split4[i7].substring(4);
                                String substring7 = split4[1].substring(i7, 4);
                                String substring8 = split4[1].substring(4);
                                for (int parseInt5 = Integer.parseInt(substring5); parseInt5 <= Integer.parseInt(substring7); parseInt5++) {
                                    SearchExpr.Builder builder3 = new SearchExpr.Builder();
                                    if (parseInt5 == Integer.parseInt(substring5)) {
                                        i2 = Integer.parseInt(substring6);
                                    } else {
                                        i2 = 1;
                                    }
                                    if (parseInt5 == Integer.parseInt(substring7)) {
                                        i3 = Integer.parseInt(substring8);
                                    } else {
                                        i3 = 12;
                                    }
                                    while (i2 < i3) {
                                        builder3.mustHave(new SearchTerm(String.valueOf(parseInt5), "year"));
                                        builder3.mustHave(new SearchTerm(String.valueOf(i2), "month"));
                                        builder.orHaveExpr(builder3.build());
                                        i2++;
                                    }
                                }
                            } else {
                                int parseInt6 = Integer.parseInt(split4[i7]);
                                int i12 = 1;
                                int parseInt7 = Integer.parseInt(split4[1]);
                                if (parseInt7 < parseInt6) {
                                    parseInt7 += 12;
                                }
                                while (parseInt6 <= parseInt7) {
                                    Locale locale2 = Locale.getDefault();
                                    Object[] objArr2 = new Object[i12];
                                    if (parseInt6 > 12) {
                                        i = parseInt6 % 12;
                                    } else {
                                        i = parseInt6;
                                    }
                                    objArr2[0] = Integer.valueOf(i);
                                    builder.orHave(new SearchTerm(String.format(locale2, TimeModel.ZERO_LEADING_NUMBER_FORMAT, objArr2), "month"));
                                    parseInt6++;
                                    i12 = 1;
                                }
                            }
                        }
                        i7 = 0;
                        searchTerm = null;
                    } else {
                        if (lowerCase2.length() > 4) {
                            String substring9 = lowerCase2.substring(0, 4);
                            String substring10 = lowerCase2.substring(4, 6);
                            String substring11 = lowerCase2.substring(6);
                            SearchExpr.Builder builder4 = new SearchExpr.Builder();
                            builder4.mustHave(new SearchTerm(substring9, "year"));
                            builder4.mustHave(new SearchTerm(substring10, "month"));
                            builder4.mustHave(new SearchTerm(substring11, "day"));
                            builder.orHaveExpr(builder4.build());
                        } else if (lowerCase2.length() > 2) {
                            String substring12 = lowerCase2.substring(0, 2);
                            String substring13 = lowerCase2.substring(2);
                            SearchExpr.Builder builder5 = new SearchExpr.Builder();
                            builder5.mustHave(new SearchTerm(substring12, "month"));
                            builder5.mustHave(new SearchTerm(substring13, "day"));
                            builder.orHaveExpr(builder5.build());
                        } else {
                            searchTerm = new SearchTerm(lowerCase2, "day");
                            i7 = 0;
                        }
                        i7 = 0;
                        searchTerm = null;
                    }
                } else if (lowerCase2.length() > 2) {
                    i7 = 0;
                    String substring14 = lowerCase2.substring(0, 4);
                    String substring15 = lowerCase2.substring(4);
                    SearchExpr.Builder builder6 = new SearchExpr.Builder();
                    builder6.mustHave(new SearchTerm(substring14, "year"));
                    builder6.mustHave(new SearchTerm(substring15, "month"));
                    builder.orHaveExpr(builder6.build());
                    searchTerm = null;
                } else {
                    i7 = 0;
                    searchTerm = new SearchTerm(lowerCase2, "month");
                }
                if (searchTerm != null) {
                    builder.orHave(searchTerm);
                }
            }
            i8++;
            chd2 = chd;
        }
        return builder;
    }
}
