package co.polarr.processing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import co.polarr.processing.a.c;
import co.polarr.processing.a.d;
import co.polarr.processing.entities.GroupingResultItem;
import co.polarr.processing.entities.ResultItem;
import com.oplus.aiunit.vision.j5i;
import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class Processing {
    public static int POOptimalGroupingCount(String str) {
        return e.a(str);
    }

    private static void checkAll() {
        Date date;
        try {
            date = new SimpleDateFormat("yyyyMMdd").parse("20181231");
        } catch (ParseException e) {
            e.printStackTrace();
            date = null;
        }
        if (System.currentTimeMillis() > date.getTime()) {
            throw new RuntimeException("Polarr SDK was out of date!");
        }
    }

    public static Map<String, Object> computeEmotion(Map<String, Object> map, List<List<PointF>> list, List<Rect> list2) {
        return computeEmotion(map, list, list2, 0, 0);
    }

    public static Map<String, Object> faceDetection(Context context, Bitmap bitmap) {
        HashMap hashMap = new HashMap();
        d.a(context, bitmap, hashMap);
        return hashMap;
    }

    public static ResultItem getBest(List<List<ResultItem>> list) {
        if (list == null) {
            return null;
        }
        return e.d(list);
    }

    public static Map<Integer, List<List<Integer>>> processingAllGrouping(String str, List<Map<String, Object>> list, POGenerateHClusterCallbackFunction pOGenerateHClusterCallbackFunction) {
        Map a2 = e.a(str, list, false, 1.0f, pOGenerateHClusterCallbackFunction);
        HashMap hashMap = new HashMap();
        for (Object obj : a2.keySet()) {
            int intValue = ((Integer) obj).intValue();
            ArrayList arrayList = new ArrayList();
            hashMap.put(Integer.valueOf(intValue), arrayList);
            for (Object obj2 : (List) a2.get(obj)) {
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(arrayList2);
                for (Integer num : (List) obj2) {
                    arrayList2.add(Integer.valueOf(num.intValue()));
                }
            }
        }
        return hashMap;
    }

    public static GroupingResultItem processingFaces(List<Map<String, Object>> list) {
        return e.a(list);
    }

    public static Map<String, Object> processingFile(@NonNull Context context, @NonNull Bitmap bitmap, long j, boolean z) {
        if (context == null || bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        Map<String, Object> a2 = d.a(context, false, z, bitmap);
        if (a2 == null) {
            return new HashMap();
        }
        a2.put("created_at", Long.valueOf(j));
        return a2;
    }

    public static GroupingResultItem processingGrouping(String str, @NonNull List<Map<String, Object>> list, boolean z, float f, POGenerateHClusterCallbackFunction pOGenerateHClusterCallbackFunction) {
        if (list == null) {
            return null;
        }
        Map a2 = e.a(str, list, z, f, pOGenerateHClusterCallbackFunction);
        HashMap hashMap = new HashMap();
        for (Object obj : a2.keySet()) {
            int intValue = ((Integer) obj).intValue();
            ArrayList arrayList = new ArrayList();
            hashMap.put(Integer.valueOf(intValue), arrayList);
            for (Object obj2 : (List) a2.get(obj)) {
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(arrayList2);
                for (Integer num : (List) obj2) {
                    arrayList2.add(Integer.valueOf(num.intValue()));
                }
            }
        }
        int POOptimalGroupingCount = POOptimalGroupingCount(str);
        GroupingResultItem groupingResultItem = new GroupingResultItem();
        groupingResultItem.groups = hashMap;
        groupingResultItem.optimalGroupIndex = POOptimalGroupingCount;
        return groupingResultItem;
    }

    public static void sortGroupsByScore(List<List<ResultItem>> list) {
        if (list != null) {
            e.b(list);
        }
    }

    public static void sortGroupsByTime(List<List<ResultItem>> list) {
        e.c(list);
    }

    public static Map<String, Object> computeEmotion(Map<String, Object> map, List<List<PointF>> list, List<Rect> list2, int i, int i2) {
        if (map == null) {
            map = new HashMap<>();
        }
        float f = (float) i;
        float f2 = (float) i2;
        if (f == 0.0f && map.containsKey("image_width")) {
            f = d.a(map.get("image_width"));
        }
        if (f2 == 0.0f && map.containsKey("image_height")) {
            f2 = d.a(map.get("image_height"));
        }
        if (list != null) {
            d.a(map, f, f2, list, list2);
        }
        return map;
    }

    public static Map<String, Object> processingFile(@NonNull Context context, @NonNull String str, boolean z) {
        checkAll();
        if (context == null || str == null || !j5i.a(str)) {
            return null;
        }
        BitmapFactory.Options a2 = c.a(str);
        if (a2.outWidth > 0 && a2.outHeight > 0) {
            co.polarr.processing.entities.c cVar = new co.polarr.processing.entities.c();
            cVar.f401a = a2.outWidth;
            cVar.b = a2.outHeight;
            cVar.c = str;
            Map<String, Object> a3 = d.a(context, false, z, cVar);
            if (a3 == null) {
                return new HashMap();
            }
            File file = new File(cVar.c);
            a3.put("created_at", Long.valueOf(file.lastModified()));
            a3.put("filename", file.getName());
            return a3;
        }
        return null;
    }
}
