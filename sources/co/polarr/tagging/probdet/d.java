package co.polarr.tagging.probdet;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import co.polarr.tagging.probdet.a;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class d {
    private static final int IMAGE_MEAN = 128;
    private static final float IMAGE_STD = 128.0f;
    private static final String INPUT_NAME = "input";
    private static final int INPUT_SIZE = 224;
    private static final String LABEL_FILE = "file:///android_asset/imagenet-classes-dummy.txt";
    private static final String LABEL_FILE_NAME = "imagenet-classes-dummy.txt";
    private static final String MODEL_FILE = "file:///android_asset/frozen_mobilenet_v1_025_224.pb";
    private static final int NUM_CLASSES = 1001;
    private static final String OUTPUT_NAME = "MobilenetV1/Predictions/Reshape_1";

    /* renamed from: a  reason: collision with root package name */
    private static String[] f405a;
    private static a b;

    public static c a(Bitmap bitmap) {
        float f;
        c cVar = new c();
        List<a.C0002a> a2 = b.a(bitmap);
        cVar.f404a = a2;
        ArrayList arrayList = new ArrayList();
        cVar.b = arrayList;
        String[] strArr = f405a;
        for (String str : strArr) {
            Iterator<a.C0002a> it = a2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    f = 0.0f;
                    break;
                }
                a.C0002a next = it.next();
                if (next.a().equals(str)) {
                    f = next.b().floatValue();
                    break;
                }
            }
            arrayList.add(Float.valueOf(f));
        }
        return cVar;
    }

    public static void a(AssetManager assetManager) {
        if (b == null) {
            try {
                b = b.a(assetManager, MODEL_FILE, LABEL_FILE, 224, 128, IMAGE_STD, INPUT_NAME, OUTPUT_NAME);
                f405a = new String[1001];
                InputStream open = assetManager.open(LABEL_FILE_NAME);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, Charset.forName("UTF-8")));
                int i = 0;
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        i++;
                        f405a[i] = readLine;
                    } else {
                        open.close();
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
