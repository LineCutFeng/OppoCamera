package com.oplus.aiunit.vision;

import android.util.Log;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.md7;
import com.oplus.aiunit.vision.yjj;
import com.oplus.aiunit.vision.yzb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: QueryCompletion.java */
/* loaded from: classes7.dex */
public final class x9i {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList f12020a;
    public final md7 b = md7.a.f7140a;

    public x9i() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f12020a = copyOnWriteArrayList;
        copyOnWriteArrayList.add(new r95());
    }

    public static ArrayList a(List list) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y9i y9i = (y9i) it.next();
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                y9i y9i2 = (y9i) it2.next();
                if (y9i2.d.equals(y9i.d)) {
                    y9i.c += "," + y9i2.c;
                    z = false;
                    break;
                }
            }
            if (z) {
                arrayList.add(y9i);
            } else {
                yzb.a("QueryCompletion", "[distinctLabelCompletion] completion entry repeat:" + y9i.d + ", " + st0.h(y9i.b));
            }
        }
        yzb.a("QueryCompletion", "[distinctLabelCompletion] entryList.size:" + list.size() + ",entryDistinctList.size:" + arrayList.size());
        return arrayList;
    }

    public static void b(String str, ArrayList arrayList) {
        List<String> list = cni.f2913a;
        Intrinsics.checkNotNullParameter(str, "text");
        if (new Regex("(省|市|区|县|镇|乡|街|景|景区|风景区|大|学|院|大学|学院)").matches(str)) {
            arrayList.removeIf(new w9i(0));
        }
    }

    @NonNull
    public static List d(f7a f7a, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        List list = (List) f7a.c(str).stream().distinct().collect(Collectors.toList());
        if (f7a.b() == 4) {
            list = a(list);
        }
        if (f7a.b() == 3) {
            e(list);
        }
        String simpleName = f7a.getClass().getSimpleName();
        yzb.b bVar = yzb.f12778a;
        System.currentTimeMillis();
        mve.a(simpleName, "相册", "补全子项");
        yzb.a("QueryCompletion", "[getCompletionEntries] " + st0.a(f7a.b()) + ", query: " + str + ", " + yzb.f(currentTimeMillis) + ", completionEntries: " + list + ", thread: " + mr4.a());
        Lazy<yjj> lazy = yjj.b;
        yjj a2 = yjj.b.a();
        fte fte = fte.c;
        d9l d9l = d9l.c;
        q8l q8l = q8l.c;
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        a2.b(fte, d9l, q8l, currentTimeMillis2, "[getCompletionEntries] " + st0.a(f7a.b()) + ", query: " + str + ", completionEntries: " + list + ", thread: " + mr4.a());
        return list;
    }

    public static void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y9i y9i = (y9i) it.next();
            if (y9i.b == 1792) {
                List<vu0> list2 = (List) nb7.c(y9i.d).stream().filter(new t9i(0)).collect(Collectors.toList());
                if (list2.isEmpty()) {
                    Log.w("QueryCompletion", "[handlePoiCompletion] Not Find Poi Entry:" + y9i);
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (vu0 vu0 : list2) {
                        sb.append(vu0.c);
                        sb.append(",");
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    y9i.c = sb.toString();
                }
            }
        }
    }

    public final f7a c(int i) {
        Iterator it = this.f12020a.iterator();
        while (it.hasNext()) {
            f7a f7a = (f7a) it.next();
            if (f7a.b() == i) {
                return f7a;
            }
        }
        return null;
    }
}
