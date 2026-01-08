package com.oua.albumclassifier;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.oua.classifier.core.b;
import com.oua.classifier.core.c;
import com.oua.classifier.worker.a;
import com.oua.tflite.Config;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class AlbumClassifier {
    public static final int DEVICE_CPU = 0;
    public static final int DEVICE_GPU = 2;
    public static final int NAVIGATION_MODE_LIST = 1;
    private static final String TAG = "com.oua.albumclassifier.AlbumClassifier";
    private final String modelVersion;
    private final com.oua.classifier.worker.a worker;

    /* loaded from: classes4.dex */
    public class a implements a.AbstractC1071a {
        public final /* synthetic */ List[] val$finalResult;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(List[] listArr) {
            this.val$finalResult = listArr;
        }

        @Override // com.oua.classifier.worker.a.AbstractC1071a
        public void a(Exception exc) {
            Log.e(AlbumClassifier.TAG, exc.getMessage(), exc);
        }

        @Override // com.oua.classifier.worker.a.AbstractC1071a
        public void b(String str, @NonNull List<Map.Entry<String, Float>> list) {
            this.val$finalResult[0] = list;
        }

        @Override // com.oua.classifier.worker.a.AbstractC1071a
        public void a(String str, List<Map.Entry<String, Float>> list) {
        }
    }

    private AlbumClassifier(Context context, String str, int i) {
        b createModelWrapperForAlbum = createModelWrapperForAlbum(context, str, i);
        this.modelVersion = createModelWrapperForAlbum.a();
        c cVar = new c(createModelWrapperForAlbum, new com.oua.classifier.decoder.b(context, null));
        cVar.setTimeLimit(30000);
        this.worker = new com.oua.classifier.worker.b(cVar, null);
    }

    private b createModelWrapperForAlbum(Context context, String str, int i) {
        int i2;
        Config.Device device = Config.Device.GPU;
        if (i == 0) {
            device = Config.Device.CPU;
            i2 = 4;
        } else {
            i2 = 1;
        }
        return new b(new com.oua.classifier.model.a(context, str, "model.tflite", device, i2, "OUA_CLASSIFIER_2021"), new com.oua.classifier.postprocess.c(context, str, "label_thresholds.csv", "label_hierarchy.csv", "OUA_CLASSIFIER_2021"));
    }

    public static AlbumClassifier createVideoClassifier(Context context, String str) {
        return new AlbumClassifier(context, str, 2);
    }

    public static String getSdkVersion() {
        return "2.0.10";
    }

    public void close() {
        com.oua.classifier.worker.b bVar = (com.oua.classifier.worker.b) this.worker;
        synchronized (bVar) {
            bVar.a(bVar.classifier);
        }
    }

    public String getModelVersion() {
        return this.modelVersion;
    }

    public Map<String, String> getSpecInfo() {
        return ((com.oua.classifier.worker.b) this.worker).classifier.getSpecInfo();
    }

    public List<Map.Entry<String, Float>> run(Uri uri) {
        List<Map.Entry<String, Float>>[] listArr = {null};
        com.oua.classifier.worker.a aVar = this.worker;
        a aVar2 = new a(listArr);
        com.oua.classifier.worker.b bVar = (com.oua.classifier.worker.b) aVar;
        synchronized (bVar) {
            synchronized (bVar) {
                bVar.b(new com.oua.classifier.task.a(uri, bVar.classifier), aVar2, false);
            }
            return listArr[0];
        }
        return listArr[0];
    }

    public static AlbumClassifier createVideoClassifier(Context context, String str, int i) {
        return new AlbumClassifier(context, str, i);
    }

    public void cancel() {
    }
}
