package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: QuerySceneData.kt */
@SourceDebugExtension({"SMAP\nQuerySceneData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuerySceneData.kt\ncom/oplus/andes/photos/kit/search/data/QuerySceneData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1855#2,2:201\n1855#2,2:203\n1855#2,2:205\n*S KotlinDebug\n*F\n+ 1 QuerySceneData.kt\ncom/oplus/andes/photos/kit/search/data/QuerySceneData\n*L\n105#1:201,2\n149#1:203,2\n174#1:205,2\n*E\n"})
/* loaded from: classes7.dex */
public final class ibi {
    public static final HashMap<String, List<Integer>> b;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, ArrayList<Integer>> f5419a = new HashMap<>();

    /* compiled from: QuerySceneData.kt */
    @SourceDebugExtension({"SMAP\nQuerySceneData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuerySceneData.kt\ncom/oplus/andes/photos/kit/search/data/QuerySceneData$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,200:1\n1747#2,3:201\n1747#2,3:204\n526#3:207\n511#3,6:208\n*S KotlinDebug\n*F\n+ 1 QuerySceneData.kt\ncom/oplus/andes/photos/kit/search/data/QuerySceneData$Companion\n*L\n50#1:201,3\n58#1:204,3\n67#1:207\n67#1:208,6\n*E\n"})
    /* loaded from: classes7.dex */
    public static final class a {
        @JvmStatic
        public static boolean a(String str) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
            List<Integer> orDefault = ibi.b.getOrDefault(str, null);
            if (orDefault == null) {
                return false;
            }
            List<Integer> list = orDefault;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            for (Number number : list) {
                if (number.intValue() == 5) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        new a();
        HashMap<String, List<Integer>> hashMap = new HashMap<>();
        b = hashMap;
        String str = pq4.f8611a.M;
        ArrayList arrayList = ot0.f8209a;
        if (str == null || str.isEmpty()) {
            yzb.a("AndesDictUtil", "[loadQueryIntentDicDir] fail, filePath == null or empty.");
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            yzb.a("AndesDictUtil", "[loadQueryIntentDicDir] fail, !file.exists() || !file.isFile(), filePath: ".concat(str));
            return;
        }
        try {
            List<String> readAllLines = Files.readAllLines(file.toPath());
            if (readAllLines != null) {
                for (String str2 : readAllLines) {
                    String[] split = str2.split(Constants.DataMigration.SPLIT_TAG);
                    if (split.length == 2) {
                        if (!split[0].startsWith("/") && !split[0].startsWith("#")) {
                            String str3 = split[0];
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                for (String str4 : split[1].split(",")) {
                                    arrayList2.add(Integer.valueOf(Integer.parseInt(str4)));
                                }
                            } catch (NumberFormatException e) {
                                yzb.i("AndesDictUtil", "[getLabelId] fail.", e);
                            }
                            if (!str3.isEmpty() && !arrayList2.isEmpty()) {
                                hashMap.put(str3, arrayList2);
                            }
                        }
                    }
                    yzb.a("AndesDictUtil", "[loadQueryIntentDicDir] split.length != 2.");
                }
                yzb.a("AndesDictUtil", "[loadQuerySceneDicDir] success, filePath: ".concat(str));
            }
        } catch (IOException e2) {
            yzb.i("AndesDictUtil", "[loadQuerySceneDicDir] fail.", e2);
        }
    }

    public final boolean a(int i) {
        Collection<ArrayList<Integer>> values = this.f5419a.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            if (((ArrayList) it.next()).contains(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void b(String str, List<Integer> list) {
        Intrinsics.checkNotNullParameter(str, "word");
        Intrinsics.checkNotNullParameter(list, "sceneTypes");
        HashMap<String, ArrayList<Integer>> hashMap = this.f5419a;
        ArrayList<Integer> orDefault = hashMap.getOrDefault(str, new ArrayList<>());
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        ArrayList<Integer> arrayList = orDefault;
        arrayList.addAll(list);
        hashMap.put(str, arrayList);
    }

    public final String toString() {
        HashMap<String, ArrayList<Integer>> hashMap = this.f5419a;
        return "QuerySceneData(querySceneTypes=" + hashMap + ")";
    }
}
