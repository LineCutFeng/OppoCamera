package co.polarr.tagging.probdet;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import co.polarr.tagging.probdet.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class TaggingUtil {
    public static Map<String, Object> tagPhoto(@NonNull AssetManager assetManager, @NonNull Bitmap bitmap) {
        HashMap hashMap = null;
        if (assetManager != null && bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() == 224 && bitmap.getHeight() == 224) {
            hashMap = new HashMap();
            d.a(assetManager);
            c a2 = d.a(bitmap);
            StringBuilder sb = new StringBuilder();
            if (a2 != null) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                while (i < 3 && i < a2.f404a.size()) {
                    a.C0002a aVar = a2.f404a.get(i);
                    arrayList.add(aVar.a());
                    sb.append(aVar.c());
                    if (i < 2) {
                        sb.append(",");
                    }
                    i++;
                }
                if (!arrayList.isEmpty()) {
                    hashMap.put("scene_top1", arrayList.get(0));
                    hashMap.put("scene_top1_prob", a2.f404a.get(0).b());
                }
                hashMap.put("scene_top3", arrayList);
                hashMap.put("scene_probability", a2.b);
                hashMap.put("scene_top3_output", sb.toString());
            }
        }
        return hashMap;
    }
}
