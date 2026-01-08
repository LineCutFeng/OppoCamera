package com.oua.classifier.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import com.oplus.gallery.frameextractor_lib.VideoFrameExtractor;
import com.oua.classifier.core.Classifier;
import com.oua.classifier.core.c;
import com.oua.classifier.decoder.Decoder;
import com.oua.classifier.decoder.b;
import com.oua.classifier.task.a;
import com.oua.classifier.worker.a;
import java.util.List;
import java.util.Map;
import org.opencv.android.Utils;
import org.opencv.core.Mat;

/* loaded from: classes4.dex */
public class b extends a {
    public static final String TAG = "oua_b";
    public int width = -1;
    public int height = -1;
    public long duration = -1;
    public boolean isRunning = true;
    public int decodeFrames = 0;

    public b(Context context, Handler handler) {
        super(context, null);
    }

    /* renamed from: b */
    public final void a(Decoder.a aVar, double d) {
        c.a aVar2 = (c.a) aVar;
        aVar2.getClass();
        Log.i(c.TAG, "Inference finished!");
        Map<String, String> map = c.this.specInfo;
        String str = Classifier.RuntimeMetric.DECODER_TYPE.toString();
        ((b) c.this.decoder).getClass();
        map.put(str, Decoder.DecoderType.ALL_FRAME.toString());
        c.this.specInfo.put(Classifier.RuntimeMetric.INFERRED_FRAMES.toString(), String.valueOf(c.this.inferFrames));
        c.this.specInfo.put(Classifier.RuntimeMetric.DECODED_FRAMES.toString(), String.valueOf(((b) c.this.decoder).decodeFrames));
        c.this.specInfo.put(Classifier.RuntimeMetric.VIDEO_DURATION.toString(), String.valueOf(((b) c.this.decoder).duration / 1000));
        c.this.specInfo.put(Classifier.RuntimeMetric.INFER_TIME.toString(), String.valueOf(c.this.inferTime));
        c.this.specInfo.put(Classifier.RuntimeMetric.FRAME_WIDTH.toString(), String.valueOf(((b) c.this.decoder).width));
        c.this.specInfo.put(Classifier.RuntimeMetric.FRAME_HEIGHT.toString(), String.valueOf(((b) c.this.decoder).height));
        a aVar3 = aVar2.val$task;
        if (aVar3.isCanceled) {
            a.AbstractC1071a aVar4 = aVar2.val$callback;
            String str2 = aVar3.id;
            com.oua.classifier.core.b bVar = c.this.modelWrapper;
            List<Map.Entry<String, Float>> a2 = ((com.oua.classifier.postprocess.c) bVar.postProcessor).a();
            com.oua.classifier.postprocess.c cVar = (com.oua.classifier.postprocess.c) bVar.postProcessor;
            cVar.inferFrameCount = 0;
            cVar.accLabelCount.clear();
            aVar4.a(str2, a2);
        } else {
            a.AbstractC1071a aVar5 = aVar2.val$callback;
            String str3 = aVar3.id;
            com.oua.classifier.core.b bVar2 = c.this.modelWrapper;
            List<Map.Entry<String, Float>> a3 = ((com.oua.classifier.postprocess.c) bVar2.postProcessor).a();
            com.oua.classifier.postprocess.c cVar2 = (com.oua.classifier.postprocess.c) bVar2.postProcessor;
            cVar2.inferFrameCount = 0;
            cVar2.accLabelCount.clear();
            aVar5.b(str3, a3);
        }
        c cVar3 = c.this;
        cVar3.inferFrames = 0;
        cVar3.inferTime = 0;
        try {
            Thread.sleep((long) ((((double) System.currentTimeMillis()) - d) * 0.2d));
        } catch (InterruptedException e) {
            Log.e(TAG, "Classifier went wrong!", e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Decoder.a aVar, Mat mat, int i) {
        c.a aVar2 = (c.a) aVar;
        aVar2.a(mat);
        aVar2.a(((float) (i + 1)) / ((float) this.decodeFrames));
    }

    public void a(Uri uri, Decoder.a aVar) {
        double currentTimeMillis = (double) System.currentTimeMillis();
        this.decodeFrames = 0;
        this.isRunning = true;
        try {
            VideoFrameExtractor videoFrameExtractor = new VideoFrameExtractor();
            videoFrameExtractor.setDataSource(this.context, uri);
            this.duration = Long.parseLong(videoFrameExtractor.extractMetadata(1));
            this.width = Integer.parseInt(videoFrameExtractor.extractMetadata(2));
            this.height = Integer.parseInt(videoFrameExtractor.extractMetadata(3));
            Log.i(TAG, "Started decoding!");
            int i = 0;
            int i2 = 0;
            while (this.isRunning) {
                long j = (long) i;
                if (j >= this.duration * 1000 || i2 >= 12) {
                    break;
                }
                Bitmap extractFrames = i2 % 2 == 0 ? videoFrameExtractor.extractFrames(j, 2) : videoFrameExtractor.extractFrames(j, 3);
                if (extractFrames == null) {
                    break;
                }
                this.decodeFrames++;
                Mat mat = new Mat();
                Utils.a(extractFrames, mat);
                Handler handler = this.decoderHandler;
                if (handler == null) {
                    c.a aVar2 = (c.a) aVar;
                    aVar2.a(mat);
                    aVar2.a(((float) (i + 1)) / ((float) this.decodeFrames));
                } else if (!handler.post(new Runnable(aVar, mat, i) { // from class: com.oplus.aiunit.vision.qbo
                    public final /* synthetic */ Decoder.a b;
                    public final /* synthetic */ Mat c;
                    public final /* synthetic */ int d;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.a(this.b, this.c, this.d);
                    }
                })) {
                    Log.e(TAG, "Handler post inference failed!");
                }
                i += 1000000;
                i2++;
            }
            videoFrameExtractor.release();
            Handler handler2 = this.decoderHandler;
            if (handler2 != null) {
                handler2.post(new Runnable(aVar, currentTimeMillis) { // from class: com.oplus.aiunit.vision.rbo
                    public final /* synthetic */ Decoder.a b;
                    public final /* synthetic */ double c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.a(this.b, this.c);
                    }
                });
            } else {
                a(aVar, currentTimeMillis);
            }
        } catch (Exception e) {
            Log.e(TAG, "Decoder went wrong!", e);
            c.a aVar3 = (c.a) aVar;
            if (aVar3.val$task.isCanceled || System.currentTimeMillis() - aVar3.val$start > ((long) c.this.timeLimitMs)) {
                ((b) c.this.decoder).isRunning = false;
            }
            aVar3.val$callback.a(e);
        }
    }
}
