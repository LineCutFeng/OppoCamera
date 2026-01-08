package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class eqj implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3805a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eqj(Object obj, int i) {
        this.f3805a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        List list;
        int i = this.f3805a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                List list2 = (List) obj;
                ((rqj) obj2).getClass();
                if (list2.size() < 2) {
                    return true;
                }
                String join = String.join("", list2);
                float f = pq4.f8611a.O;
                HashMap hashMap = nb7.f7519a;
                ArrayList arrayList = new ArrayList();
                HashMap hashMap2 = nb7.f7519a;
                for (Map.Entry entry : hashMap2.entrySet()) {
                    String lowerCase = join.toLowerCase(Locale.getDefault());
                    String str = (String) entry.getKey();
                    List<String> list3 = cni.f2913a;
                    Intrinsics.checkNotNullParameter(str, "input");
                    String replace = new Regex("(省|自治区|壮族自治区|回族自治区|维吾尔自治区|特别行政区|市|地区|区|自治州|盟|县|街道|\\(中国\\))$").replace(str, "");
                    float length = (float) lowerCase.length();
                    float length2 = (float) replace.length();
                    if (replace.startsWith(lowerCase) && length / length2 >= f && (list = (List) hashMap2.get(replace)) != null && !list.isEmpty()) {
                        arrayList.addAll(list);
                    }
                }
                return ((List) arrayList.stream().filter(new gu0(1)).collect(Collectors.toList())).isEmpty();
            default:
                if (((Map) obj2).get((String) obj) == null) {
                    return true;
                }
                return false;
        }
    }
}
