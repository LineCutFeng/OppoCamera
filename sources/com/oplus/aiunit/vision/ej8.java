package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.search.common.DataObserver$Operation;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GalleryDataChangeReceiver.java */
/* loaded from: classes7.dex */
public final class ej8 {
    public static final ej8 c = a.f3709a;

    /* renamed from: a  reason: collision with root package name */
    public ofb f3708a;
    public pjc b;

    /* compiled from: GalleryDataChangeReceiver.java */
    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final ej8 f3709a = new ej8();
    }

    public final void a(ut0 ut0) {
        boolean z;
        String str;
        if (this.f3708a == null) {
            yzb.h("GalleryDataChangeReceiver", "[onKeywordCacheDataChanged] mKeywordCacheDataObserver == null.");
            return;
        }
        yzb.a("GalleryDataChangeReceiver", "[onKeywordCacheDataChanged] keywordCache: " + ut0);
        ofb ofb = this.f3708a;
        DataObserver$Operation dataObserver$Operation = DataObserver$Operation.INSERT;
        ofb.f8024a = ut0;
        if (ut0 == null) {
            yzb.h("KeywordCacheDataObserve", "[saveKeywordCacheToDB] failed, mKeywordCache == null.");
            return;
        }
        HashSet hashSet = new HashSet();
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList = ofb.f8024a.f10965a;
        if (copyOnWriteArrayList != null) {
            Iterator<Integer> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                hashSet.add(new j4i(null, "year", String.valueOf(next), String.valueOf(next)));
            }
        }
        CopyOnWriteArrayList<Integer> copyOnWriteArrayList2 = ofb.f8024a.b;
        if (copyOnWriteArrayList2 != null) {
            Iterator<Integer> it2 = copyOnWriteArrayList2.iterator();
            while (it2.hasNext()) {
                Integer next2 = it2.next();
                hashSet.add(new j4i(null, "month", String.valueOf(next2), next2 + "月"));
            }
        }
        ConcurrentHashMap<Integer, String> concurrentHashMap = ofb.f8024a.e;
        if (concurrentHashMap != null) {
            for (Map.Entry<Integer, String> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue() != null) {
                    hashSet.add(new j4i(null, "person", String.valueOf(entry.getKey()), entry.getValue()));
                }
            }
        }
        CopyOnWriteArrayList<String[]> copyOnWriteArrayList3 = ofb.f8024a.c;
        if (copyOnWriteArrayList3 != null) {
            String[] strArr = {"country", NearFieldEvent.BUNDLE_KEY_PROVINCE, NearFieldEvent.BUNDLE_KEY_CITY, "district", "street"};
            Iterator<String[]> it3 = copyOnWriteArrayList3.iterator();
            while (it3.hasNext()) {
                String[] next3 = it3.next();
                for (int i = 1; i < next3.length; i++) {
                    String str2 = next3[i];
                    if (str2 != null) {
                        hashSet.add(new j4i(null, strArr[i - 1], str2, str2));
                    }
                }
            }
        }
        ConcurrentHashMap<String, nt0> concurrentHashMap2 = ofb.f8024a.h;
        if (concurrentHashMap2 != null) {
            for (Map.Entry<String, nt0> entry2 : concurrentHashMap2.entrySet()) {
                if (entry2.getValue() != null) {
                    hashSet.add(new j4i(null, "festival", entry2.getKey(), entry2.getKey()));
                }
            }
        }
        CopyOnWriteArrayList<kt0> copyOnWriteArrayList4 = ofb.f8024a.i;
        if (copyOnWriteArrayList4 == null) {
            yzb.h("KeywordCacheDataObserve", "[buildAlbumEntry] failed, mKeywordCache.getAlbumEntrySet() == null.");
        } else {
            Iterator<kt0> it4 = copyOnWriteArrayList4.iterator();
            while (it4.hasNext()) {
                kt0 next4 = it4.next();
                StringBuilder sb = new StringBuilder();
                int i2 = next4.f6457a;
                if (i2 == 0) {
                    for (int i3 = 0; i3 < next4.c.size(); i3++) {
                        sb.append(next4.c.get(i3));
                        sb.append(",");
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    hashSet.add(new j4i(null, FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, sb.toString(), next4.b));
                } else {
                    if (i2 == 2) {
                        str = "video_album";
                    } else if (i2 == 8) {
                        str = "portrait_blur_album";
                    } else if (i2 == 4) {
                        str = "recycle_album";
                    } else if (i2 != 5) {
                        str = "other_album";
                    } else {
                        str = "enhance_text_album";
                    }
                    String str3 = next4.b;
                    hashSet.add(new j4i(null, str, str3, str3));
                }
            }
        }
        ConcurrentHashMap<Integer, List<String>> concurrentHashMap3 = ofb.f8024a.f;
        if (concurrentHashMap3 != null) {
            for (Map.Entry<Integer, List<String>> entry3 : concurrentHashMap3.entrySet()) {
                if (entry3.getValue() != null) {
                    for (String str4 : entry3.getValue()) {
                        hashSet.add(new j4i(null, "label", String.valueOf(entry3.getKey()), str4));
                    }
                }
            }
        }
        CopyOnWriteArrayList<yt0> copyOnWriteArrayList5 = ofb.f8024a.j;
        if (copyOnWriteArrayList5 != null) {
            for (yt0 yt0 : copyOnWriteArrayList5) {
                hashSet.add(new j4i(null, "memories", String.valueOf(yt0.b), yt0.c));
            }
        }
        ArrayList arrayList = new ArrayList(hashSet);
        ArrayList a2 = vu0.a(arrayList);
        a2.addAll(ot0.d(pq4.f8611a.K));
        nb7.h(a2, false);
        ArrayList arrayList2 = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList6 = ofb.c;
        Iterator it5 = copyOnWriteArrayList6.iterator();
        while (it5.hasNext()) {
            j4i j4i = (j4i) it5.next();
            Iterator it6 = arrayList.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    z = true;
                    break;
                }
                j4i j4i2 = (j4i) it6.next();
                if (j4i.equals(j4i2)) {
                    arrayList.remove(j4i2);
                    z = false;
                    break;
                }
            }
            if (z && j4i.f5747a != null) {
                arrayList2.add(j4i);
            }
        }
        yu0 yu0 = ofb.b;
        if (yu0 != null) {
            if (!hashSet.isEmpty()) {
                Intrinsics.checkNotNullParameter(arrayList, "entries");
                Job unused = BuildersKt__Builders_commonKt.launch$default(z41.f12836a, Dispatchers.getIO(), null, new xu0(arrayList, yu0, null), 2, null);
                copyOnWriteArrayList6.addAll(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                arrayList2.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.nfb
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        j4i j4i3 = (j4i) obj;
                        yu0 yu02 = ofb.this.b;
                        yu02.getClass();
                        Intrinsics.checkNotNullParameter(j4i3, TrackHelper.KEY_ENTRY);
                        Job unused2 = BuildersKt__Builders_commonKt.launch$default(z41.f12836a, Dispatchers.getIO(), null, new wu0(yu02, j4i3, null), 2, null);
                    }
                });
                copyOnWriteArrayList6.removeAll(arrayList2);
            }
        }
    }
}
