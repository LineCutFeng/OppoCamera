package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.android.material.internal.ViewUtils;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

/* compiled from: EntityMatch.java */
/* loaded from: classes7.dex */
public final class nb7 {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f7519a = new HashMap();
    public static final ArrayList b = new ArrayList();
    public static final HashMap c;

    static {
        new HashMap();
        HashMap hashMap = new HashMap();
        c = hashMap;
        new ArrayList();
        new ArrayList();
        hashMap.put("year", 1);
        hashMap.put("month", 2);
        hashMap.put("person", 144);
        hashMap.put("country", 512);
        hashMap.put(NearFieldEvent.BUNDLE_KEY_PROVINCE, Integer.valueOf((int) ViewUtils.EDGE_TO_EDGE_FLAGS));
        hashMap.put(NearFieldEvent.BUNDLE_KEY_CITY, 1024);
        hashMap.put("district", Integer.valueOf((int) VideoUtils.VIDEO_RESOLUTION_1280));
        hashMap.put("street", 1536);
        hashMap.put(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, 16);
        hashMap.put("recycle_album", 64);
        hashMap.put("video_album", 32);
        hashMap.put("enhance_text_album", 80);
        hashMap.put("portrait_blur_album", 128);
        hashMap.put("other_album", 192);
        hashMap.put("label", 4096);
        hashMap.put("memories", 160);
        hashMap.put("festival", 10);
        hashMap.put("hour_range", 9);
        hashMap.put("month_range", 7);
        hashMap.put("media_type", 3145728);
        hashMap.put("resolution", 2097152);
    }

    public static void a(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        if (i == 0 || TextUtils.isEmpty(str)) {
            yzb.h("EntityMatch", "[addDataNotRepeating] type == 0 || value == null");
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 < arrayList.size()) {
                if (((Integer) arrayList.get(i2)).intValue() == i && ((String) arrayList2.get(i2)).equals(str)) {
                    z = true;
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        if (!z) {
            arrayList.add(Integer.valueOf(i));
            arrayList2.add(str);
        }
    }

    public static void b(rqj rqj) {
        int i;
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder();
        int size = rqj.f9581a.size();
        int size2 = rqj.e.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            List list = (List) rqj.b.get(i11);
            if (!list.isEmpty()) {
                if (list.stream().anyMatch(new ib7())) {
                    i3++;
                }
                if (!list.stream().anyMatch(new xcd(1)) || !list.stream().noneMatch(new kb7())) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    i4++;
                }
                if (!list.stream().noneMatch(new lb7(0)) || !list.stream().noneMatch(new mb7(0)) || !list.stream().noneMatch(new bb7()) || !list.stream().noneMatch(new uf3(1)) || !list.stream().noneMatch(new cb7()) || !list.stream().noneMatch(new db7())) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    i5++;
                }
                i2 = i2;
                int i12 = 0;
                while (i12 < list.size()) {
                    int intValue = ((Integer) list.get(i12)).intValue();
                    if ((intValue & 15) > 0) {
                        i7++;
                    }
                    if ((intValue & 3840) > 0) {
                        i6++;
                    }
                    if (intValue == 144) {
                        i9++;
                    }
                    if (intValue == 720896) {
                        i2++;
                    }
                    if (intValue == 524288) {
                        i8++;
                    }
                    if (intValue == 655360 || intValue == 589824) {
                        i10++;
                    }
                    i12++;
                    list = list;
                }
                i3 = i3;
            }
        }
        if (size2 == 1) {
            i = 0;
            sb.append(os7.a(rqj.e.get(0).f2796a, rqj.e.get(0).c, rqj.e.get(0).b));
        } else {
            i = 0;
            for (int i13 = 0; i13 < size; i13++) {
                sb.append(os7.a(16711680, (String) rqj.f9581a.get(i13), (String) rqj.f9581a.get(i13)));
            }
        }
        for (int i14 = i; i14 < size; i14++) {
            List list2 = (List) rqj.b.get(i14);
            String str = (String) rqj.f9581a.get(i14);
            upl upl = rqj.g;
            if (!(upl == null || upl.a() == null)) {
                rqj.u = rqj.g.a().size();
                if (list2.stream().anyMatch(new Predicate(str) { // from class: com.oplus.aiunit.vision.jb7
                    public final /* synthetic */ String b;

                    {
                        this.b = r2;
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        if ((((Integer) obj).intValue() & 61440) <= 0 || !rqj.this.h(this.b)) {
                            return false;
                        }
                        return true;
                    }
                })) {
                    rqj.t++;
                }
            }
        }
        rqj.i = sb.toString();
        rqj.j = i3;
        rqj.k = i3;
        rqj.l = i6;
        rqj.m = i7;
        rqj.n = i8;
        rqj.o = i9;
        rqj.p = i10;
        rqj.q = i2;
        rqj.r = i4;
        rqj.s = i5;
    }

    public static ArrayList c(String str) {
        List list;
        ArrayList arrayList = new ArrayList();
        String lowerCase = str.toLowerCase(Locale.getDefault());
        HashMap hashMap = f7519a;
        if (hashMap.containsKey(lowerCase) && (list = (List) hashMap.get(lowerCase)) != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public static vu0 d() {
        vu0 vu0 = (vu0) c("截屏录屏").stream().filter(new fb7()).findFirst().orElse(null);
        yzb.a("EntityMatch", "[getAlbumScreenshotAndRecordingPrivateData] AlbumScreenshot: " + vu0);
        return vu0;
    }

    public static vu0 e() {
        vu0 vu0 = (vu0) c("截图").stream().filter(new hb7()).findFirst().orElse(null);
        yzb.a("EntityMatch", "[getLabelScreenshotPrivateData] LabelScreenshot: " + vu0);
        return vu0;
    }

    public static vu0 f() {
        vu0 vu0 = (vu0) c("幻灯片").stream().filter(new gb7()).findFirst().orElse(null);
        yzb.a("EntityMatch", "[getLabelSlidePrivateData] LabelSlide: " + vu0);
        return vu0;
    }

    public static boolean g(int i, String str, String str2) {
        if (!str.equals("截图") && !str.equals("幻灯片")) {
            return false;
        }
        vu0 e = e();
        vu0 f = f();
        vu0 vu0 = new vu0(null, i, str2, str);
        if (vu0.equals(e) || vu0.equals(f)) {
            return true;
        }
        return false;
    }

    public static void h(ArrayList arrayList, boolean z) {
        HashMap hashMap = f7519a;
        ArrayList arrayList2 = b;
        if (!z) {
            arrayList2.clear();
            hashMap.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vu0 vu0 = (vu0) it.next();
            if (vu0.b != 0) {
                String lowerCase = vu0.d.toLowerCase(Locale.getDefault());
                vu0.d = lowerCase;
                if (hashMap.containsKey(lowerCase)) {
                    List list = (List) hashMap.get(vu0.d);
                    if (list != null && !list.contains(vu0)) {
                        list.add(vu0);
                    }
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(vu0);
                    hashMap.put(lowerCase, arrayList3);
                }
                arrayList2.add(vu0);
            }
        }
    }
}
