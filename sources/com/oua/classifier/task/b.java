package com.oua.classifier.task;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.kf8;
import com.oua.classifier.core.Classifier;
import com.oua.classifier.task.b;
import com.oua.classifier.worker.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes4.dex */
public class b {
    public String currentTask;
    public final Map<String, a> tasksInQueue = new HashMap();
    public final Handler workHandler;

    /* loaded from: classes4.dex */
    public class a implements a.AbstractC1071a {
        public final /* synthetic */ a.AbstractC1071a val$callback;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(a.AbstractC1071a aVar) {
            this.val$callback = aVar;
        }

        @Override // com.oua.classifier.worker.a.AbstractC1071a
        public void a(Exception exc) {
            this.val$callback.a(exc);
            b bVar = b.this;
            bVar.tasksInQueue.remove(bVar.currentTask);
        }

        @Override // com.oua.classifier.worker.a.AbstractC1071a
        public void b(String str, @NonNull List<Map.Entry<String, Float>> list) {
            this.val$callback.b(str, list);
            b bVar = b.this;
            bVar.tasksInQueue.remove(bVar.currentTask);
        }

        @Override // com.oua.classifier.worker.a.AbstractC1071a
        public void a(String str, List<Map.Entry<String, Float>> list) {
            this.val$callback.a(str, list);
            b bVar = b.this;
            bVar.tasksInQueue.remove(bVar.currentTask);
        }
    }

    public b(Handler handler) {
        this.workHandler = handler;
    }

    public synchronized String b(a aVar, a.AbstractC1071a aVar2, boolean z) {
        String uuid;
        uuid = UUID.randomUUID().toString();
        aVar.id = uuid;
        this.tasksInQueue.put(uuid, aVar);
        Handler handler = this.workHandler;
        if (handler != null) {
            handler.post(new Runnable(aVar, aVar2, z) { // from class: com.oplus.aiunit.vision.pbo
                public final /* synthetic */ com.oua.classifier.task.a b;
                public final /* synthetic */ a.AbstractC1071a c;
                public final /* synthetic */ boolean d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    b.this.a(this.b, this.c, this.d);
                }
            });
        } else {
            a(aVar, aVar2, z);
        }
        return uuid;
    }

    /* renamed from: c */
    public final void a(a aVar, a.AbstractC1071a aVar2, boolean z) {
        String str = aVar.id;
        this.currentTask = str;
        if (aVar.isCanceled) {
            aVar2.a(str, null);
            return;
        }
        aVar.classifier.run(aVar, new a(aVar2), z);
    }

    public synchronized void a(Classifier classifier) {
        Handler handler = this.workHandler;
        if (handler != null) {
            Objects.requireNonNull(classifier);
            handler.post(new kf8(classifier, 10));
        } else {
            classifier.close();
        }
    }
}
