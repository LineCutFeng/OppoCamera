package com.oua.classifier.core;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.c25;
import com.oplus.aiunit.vision.usk;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oua.classifier.decoder.Decoder;
import com.oua.classifier.decoder.b;
import com.oua.classifier.util.Util;
import com.oua.classifier.worker.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgproc.Imgproc;

/* loaded from: classes4.dex */
public class c extends a {
    public static final String TAG = "oua_c";
    public final Decoder decoder;
    public final b modelWrapper;
    public Map<String, String> specInfo = new HashMap();
    public int inferFrames = 0;
    public long inferTime = 0;

    public c(@NonNull b bVar, Decoder decoder) {
        this.modelWrapper = bVar;
        this.decoder = decoder;
    }

    @Override // com.oua.classifier.core.Classifier
    public synchronized void close() {
        this.modelWrapper.model.a();
        this.decoder.getClass();
    }

    @Override // com.oua.classifier.core.Classifier
    public Map<String, String> getSpecInfo() {
        return this.specInfo;
    }

    @Override // com.oua.classifier.core.Classifier
    public synchronized void run(com.oua.classifier.task.a aVar, a.AbstractC1071a aVar2) {
        run(aVar, aVar2, false);
    }

    @Override // com.oua.classifier.core.Classifier
    public synchronized void run(com.oua.classifier.task.a aVar, a.AbstractC1071a aVar2, boolean z) {
        if (aVar != null) {
            if (aVar.uri != null) {
                if (this.modelWrapper == null) {
                    aVar2.a(new IllegalStateException("Damaged model!"));
                    return;
                }
                this.specInfo.clear();
                Uri uri = aVar.uri;
                String str = Util.ROOT;
                String[] split = (BusinessConstants.AI_RECALL_RESOURCE_FILE.equalsIgnoreCase(uri.getScheme()) ? uri.getPath() : uri.toString()).split("/");
                String str2 = split[split.length - 1].split("\\.")[0];
                if (z) {
                    File file = new File(this.debugDir + str2);
                    if (!file.exists()) {
                        file.mkdir();
                    }
                }
                ((b) this.decoder).a(aVar.uri, new a(aVar, System.currentTimeMillis(), aVar2));
                return;
            }
        }
        aVar2.a(new IllegalStateException("Invalid image uri!"));
    }

    /* loaded from: classes4.dex */
    public class a implements Decoder.a {
        public final /* synthetic */ a.AbstractC1071a val$callback;
        public final /* synthetic */ long val$start;
        public final /* synthetic */ com.oua.classifier.task.a val$task;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(com.oua.classifier.task.a aVar, long j, a.AbstractC1071a aVar2) {
            this.val$task = aVar;
            this.val$start = j;
            this.val$callback = aVar2;
        }

        public void a(Mat mat) {
            if (this.val$task.isCanceled || System.currentTimeMillis() - this.val$start > ((long) c.this.timeLimitMs)) {
                ((b) c.this.decoder).isRunning = false;
            }
            long currentTimeMillis = System.currentTimeMillis();
            b bVar = c.this.modelWrapper;
            com.oua.classifier.postprocess.a aVar = bVar.postProcessor;
            com.oua.classifier.model.b bVar2 = bVar.model;
            bVar2.getClass();
            Mat mat2 = new Mat();
            if (mat.b() == bVar2.width && mat.k() == bVar2.height) {
                mat2 = mat;
            } else {
                Imgproc.a(mat, mat2, new usk((double) bVar2.width, (double) bVar2.height));
            }
            String str = Util.ROOT;
            float[] fArr = {123.675f, 116.28f, 103.53f};
            float[] fArr2 = {58.395f, 57.120003f, 57.375f};
            Mat mat3 = new Mat();
            ArrayList arrayList = new ArrayList();
            Core.b(arrayList, mat2);
            Mat mat4 = new Mat();
            int i = c25.b;
            float f = fArr2[0];
            ((Mat) arrayList.get(0)).c(mat4, i, (double) (1.0f / f), (double) ((-fArr[0]) / f));
            Mat mat5 = new Mat();
            Mat mat6 = (Mat) arrayList.get(1);
            float f2 = fArr2[1];
            mat6.c(mat5, i, (double) (1.0f / f2), (double) ((-fArr[1]) / f2));
            Mat mat7 = new Mat();
            Mat mat8 = (Mat) arrayList.get(2);
            float f3 = fArr2[2];
            mat8.c(mat7, i, (double) (1.0f / f3), (double) ((-fArr[2]) / f3));
            Core.a(Arrays.asList(mat4, mat5, mat7), mat3);
            float[] a2 = bVar2.a(mat3);
            com.oua.classifier.postprocess.c cVar = (com.oua.classifier.postprocess.c) aVar;
            cVar.inferFrameCount++;
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < a2.length; i2++) {
                String str2 = cVar.labels.get(i2);
                if (a2[i2] >= cVar.thresholds.get(i2).floatValue()) {
                    hashSet.add(str2);
                    if (cVar.label2ParentLabels.containsKey(str2)) {
                        hashSet.addAll(cVar.label2ParentLabels.get(str2));
                    }
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                Map<String, Long> map = cVar.accLabelCount;
                map.put(str3, Long.valueOf(map.getOrDefault(str3, 0L).longValue() + 1));
            }
            c.this.inferTime += System.currentTimeMillis() - currentTimeMillis;
            c.this.inferFrames++;
            mat.j();
        }

        public void a(float f) {
            if (this.val$task.isCanceled || System.currentTimeMillis() - this.val$start > ((long) c.this.timeLimitMs)) {
                ((b) c.this.decoder).isRunning = false;
            }
        }
    }
}
