package co.polarr.tagging.probdet;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import co.polarr.tagging.probdet.a;
import com.oplus.aiunit.vision.bic;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Vector;

/* loaded from: classes.dex */
public class b implements a {
    private static final int MAX_RESULTS = 1000;
    private static final String TAG = "TensorFlowImageClassifier";
    private static final float THRESHOLD = 0.0f;

    /* renamed from: a  reason: collision with root package name */
    private String f403a;
    private String b;
    private int c;
    private int d;
    private float e;
    private int[] g;
    private float[] h;
    private float[] i;
    private String[] j;
    private org.tensorflow.contrib.android.a l;
    private Vector<String> f = new Vector<>();
    private boolean k = false;

    /* loaded from: classes.dex */
    public class a implements Comparator<a.C0002a> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(a.C0002a aVar, a.C0002a aVar2) {
            return Float.compare(aVar2.b().floatValue(), aVar.b().floatValue());
        }
    }

    private b() {
    }

    public static a a(AssetManager assetManager, String str, String str2, int i, int i2, float f, String str3, String str4) {
        b bVar = new b();
        bVar.f403a = str3;
        bVar.b = str4;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(assetManager.open(str2.split("file:///android_asset/")[1])));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    bVar.f.add(readLine);
                } else {
                    bufferedReader.close();
                    org.tensorflow.contrib.android.a aVar = new org.tensorflow.contrib.android.a(assetManager, str);
                    bVar.l = aVar;
                    bVar.c = i;
                    bVar.d = i2;
                    bVar.e = f;
                    bVar.j = new String[]{str4};
                    int i3 = i * i;
                    bVar.g = new int[i3];
                    bVar.h = new float[i3 * 3];
                    bVar.i = new float[(int) aVar.a(str4).a(0).c().a(1)];
                    return bVar;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Problem reading label file!", e);
        }
    }

    @Override // co.polarr.tagging.probdet.a
    public List<a.C0002a> a(Bitmap bitmap) {
        bitmap.getPixels(this.g, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int i = 0;
        while (true) {
            int[] iArr = this.g;
            if (i >= iArr.length) {
                break;
            }
            int i2 = iArr[i];
            float[] fArr = this.h;
            int i3 = i * 3;
            int i4 = this.d;
            float f = this.e;
            fArr[i3 + 0] = ((float) (((i2 >> 16) & 255) - i4)) / f;
            fArr[i3 + 1] = ((float) (((i2 >> 8) & 255) - i4)) / f;
            fArr[i3 + 2] = ((float) ((i2 & 255) - i4)) / f;
            i++;
        }
        org.tensorflow.contrib.android.a aVar = this.l;
        String str = this.f403a;
        float[] fArr2 = this.h;
        long j = (long) this.c;
        aVar.a(str, fArr2, 1, j, j, 3);
        this.l.a(this.j, this.k);
        this.l.a(this.b, this.i);
        PriorityQueue priorityQueue = new PriorityQueue(3, new a());
        int i5 = 0;
        while (true) {
            float[] fArr3 = this.i;
            if (i5 >= fArr3.length) {
                break;
            }
            if (fArr3[i5] > 0.0f) {
                priorityQueue.add(new a.C0002a(bic.a("", i5), this.f.size() > i5 ? this.f.get(i5) : "unknown", Float.valueOf(this.i[i5]), null));
            }
            i5++;
        }
        ArrayList arrayList = new ArrayList();
        int min = Math.min(priorityQueue.size(), 1000);
        for (int i6 = 0; i6 < min; i6++) {
            arrayList.add(priorityQueue.poll());
        }
        return arrayList;
    }
}
