package org.tensorflow.contrib.android;

import android.content.res.AssetManager;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.yxh;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import org.tensorflow.Graph;
import org.tensorflow.Operation;
import org.tensorflow.Session;
import org.tensorflow.Tensor;
import org.tensorflow.TensorFlow;

/* loaded from: classes3.dex */
public class a {
    private static final String ASSET_FILE_PREFIX = "file:///android_asset/";
    private static final String TAG = "TensorFlowInferenceInterface";

    /* renamed from: a  reason: collision with root package name */
    private final String f16396a;
    private final Graph b;
    private final Session c;
    private Session.b d;
    private List<String> e = new ArrayList();
    private List<Tensor<?>> f = new ArrayList();
    private List<String> g = new ArrayList();
    private List<Tensor<?>> h = new ArrayList();
    private RunStats i;

    /* renamed from: org.tensorflow.contrib.android.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C1077a {

        /* renamed from: a  reason: collision with root package name */
        public String f16397a;
        public int b;

        public static C1077a a(String str) {
            C1077a aVar = new C1077a();
            int lastIndexOf = str.lastIndexOf(58);
            if (lastIndexOf < 0) {
                aVar.b = 0;
                aVar.f16397a = str;
                return aVar;
            }
            try {
                aVar.b = Integer.parseInt(str.substring(lastIndexOf + 1));
                aVar.f16397a = str.substring(0, lastIndexOf);
            } catch (NumberFormatException unused) {
                aVar.b = 0;
                aVar.f16397a = str;
            }
            return aVar;
        }
    }

    public a(AssetManager assetManager, String str) {
        String str2;
        InputStream inputStream;
        b();
        this.f16396a = str;
        Graph graph = new Graph();
        this.b = graph;
        Session session = new Session(graph);
        this.c = session;
        this.d = session.a();
        boolean startsWith = str.startsWith(ASSET_FILE_PREFIX);
        if (startsWith) {
            try {
                str2 = str.split(ASSET_FILE_PREFIX)[1];
            } catch (IOException e) {
                if (!startsWith) {
                    try {
                        inputStream = new FileInputStream(str);
                    } catch (IOException unused) {
                        throw new RuntimeException(if3.a("Failed to load model from '", str, "'"), e);
                    }
                } else {
                    throw new RuntimeException(if3.a("Failed to load model from '", str, "'"), e);
                }
            }
        } else {
            str2 = str;
        }
        inputStream = assetManager.open(str2);
        try {
            Trace.beginSection("initializeTensorFlow");
            Trace.beginSection("readGraphDef");
            int available = inputStream.available();
            byte[] bArr = new byte[available];
            int read = inputStream.read(bArr);
            if (read == available) {
                Trace.endSection();
                a(bArr, this.b);
                inputStream.close();
                Log.i(TAG, "Successfully loaded model from '" + str + "'");
                Trace.endSection();
                return;
            }
            throw new IOException("read error: read only " + read + " of the graph, expected to read " + available);
        } catch (IOException e2) {
            throw new RuntimeException(if3.a("Failed to load model from '", str, "'"), e2);
        }
    }

    private Tensor<?> b(String str) {
        int i = 0;
        for (String str2 : this.g) {
            if (str2.equals(str)) {
                return this.h.get(i);
            }
            i++;
        }
        throw new RuntimeException(if3.a("Node '", str, "' was not provided to run(), so it cannot be read"));
    }

    private void c() {
        for (Tensor<?> tensor : this.f) {
            tensor.close();
        }
        this.f.clear();
        this.e.clear();
    }

    private void d() {
        for (Tensor<?> tensor : this.h) {
            tensor.close();
        }
        this.h.clear();
        this.g.clear();
    }

    public Operation a(String str) {
        Operation a2 = this.b.a(str);
        if (a2 != null) {
            return a2;
        }
        throw new RuntimeException(vdo.a(yxh.a("Node '", str, "' does not exist in model '"), this.f16396a, "'"));
    }

    public void finalize() {
        try {
            a();
        } finally {
            super.finalize();
        }
    }

    private void b() {
        Log.i(TAG, "Checking to see if TensorFlow native methods are already loaded");
        try {
            new RunStats();
            Log.i(TAG, "TensorFlow native methods already loaded");
        } catch (UnsatisfiedLinkError unused) {
            Log.i(TAG, "TensorFlow native methods not found, attempting to load via tensorflow_inference");
            try {
                System.loadLibrary("tensorflow_inference");
                Log.i(TAG, "Successfully loaded TensorFlow native methods (RunStats error may be ignored)");
            } catch (UnsatisfiedLinkError unused2) {
                throw new RuntimeException("Native TF methods not found; check that the correct native libraries are present in the APK.");
            }
        }
    }

    public void a() {
        c();
        d();
        this.c.close();
        this.b.close();
        RunStats runStats = this.i;
        if (runStats != null) {
            runStats.close();
        }
        this.i = null;
    }

    public void a(String str, FloatBuffer floatBuffer) {
        b(str).a(floatBuffer);
    }

    private void a(String str, Tensor<?> tensor) {
        C1077a a2 = C1077a.a(str);
        this.d.a(a2.f16397a, a2.b, tensor);
        this.e.add(str);
        this.f.add(tensor);
    }

    public void a(String str, float[] fArr) {
        a(str, FloatBuffer.wrap(fArr));
    }

    public void a(String str, float[] fArr, long... jArr) {
        a(str, Tensor.a(jArr, FloatBuffer.wrap(fArr)));
    }

    private void a(byte[] bArr, Graph graph) {
        long currentTimeMillis = System.currentTimeMillis();
        Trace.beginSection("importGraphDef");
        try {
            graph.a(bArr);
            Trace.endSection();
            long currentTimeMillis2 = System.currentTimeMillis();
            Log.i(TAG, "Model load took " + (currentTimeMillis2 - currentTimeMillis) + "ms, TensorFlow version: " + TensorFlow.version());
        } catch (IllegalArgumentException e) {
            throw new IOException("Not a valid TensorFlow Graph serialization: " + e.getMessage());
        }
    }

    public void a(String[] strArr, boolean z) {
        d();
        for (String str : strArr) {
            this.g.add(str);
            C1077a a2 = C1077a.a(str);
            this.d.a(a2.f16397a, a2.b);
        }
        try {
            try {
                if (z) {
                    Session.a b = this.d.a(RunStats.a()).b();
                    this.h = b.f16388a;
                    if (this.i == null) {
                        this.i = new RunStats();
                    }
                    this.i.a(b.b);
                } else {
                    this.h = this.d.a();
                }
            } catch (RuntimeException e) {
                Log.e(TAG, "Failed to run TensorFlow inference with inputs:[" + TextUtils.join(", ", this.e) + "], outputs:[" + TextUtils.join(", ", this.g) + "]");
                throw e;
            }
        } finally {
            c();
            this.d = this.c.a();
        }
    }
}
