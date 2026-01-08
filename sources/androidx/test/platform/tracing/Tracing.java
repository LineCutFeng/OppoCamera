package androidx.test.platform.tracing;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.test.annotation.ExperimentalTestApi;
import androidx.test.internal.util.Checks;
import androidx.test.platform.tracing.Tracer;
import com.google.errorprone.annotations.MustBeClosed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ExperimentalTestApi
/* loaded from: classes.dex */
public final class Tracing {
    private static final String TAG = "Tracing";
    private static final Tracing singleton = new Tracing();
    private final List<Tracer> tracers = Collections.synchronizedList(new ArrayList());

    /* loaded from: classes.dex */
    public class TracerSpan implements Tracer.Span {
        private final Map<Tracer, Tracer.Span> spans;

        @Override // androidx.test.platform.tracing.Tracer.Span
        @NonNull
        public Tracer.Span beginChildSpan(@NonNull String str) {
            HashMap hashMap;
            Checks.checkNotNull(str);
            synchronized (Tracing.this.tracers) {
                hashMap = new HashMap(Tracing.this.tracers.size());
                for (Tracer tracer : Tracing.this.tracers) {
                    Tracer.Span span = this.spans.get(tracer);
                    if (span != null) {
                        hashMap.put(tracer, Tracing.createUnmanagedChildSpan(span, str));
                    }
                }
            }
            return new TracerSpan(hashMap);
        }

        @Override // androidx.test.platform.tracing.Tracer.Span, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (Tracer.Span span : this.spans.values()) {
                span.close();
            }
        }

        private TracerSpan(@NonNull Map<Tracer, Tracer.Span> map) {
            this.spans = map;
        }
    }

    private Tracing() {
        registerTracer(new AndroidXTracer());
    }

    /* access modifiers changed from: private */
    public static Tracer.Span createUnmanagedChildSpan(Tracer.Span span, String str) {
        return span.beginChildSpan(str);
    }

    private static Tracer.Span createUnmanagedSpan(Tracer tracer, String str) {
        return tracer.beginSpan(str);
    }

    @NonNull
    public static Tracing getInstance() {
        return singleton;
    }

    @NonNull
    @MustBeClosed
    public Tracer.Span beginSpan(@NonNull String str) {
        HashMap hashMap;
        Checks.checkNotNull(str);
        synchronized (this.tracers) {
            hashMap = new HashMap(this.tracers.size());
            for (Tracer tracer : this.tracers) {
                hashMap.put(tracer, createUnmanagedSpan(tracer, str));
            }
        }
        return new TracerSpan(hashMap);
    }

    public void registerTracer(@NonNull Tracer tracer) {
        Checks.checkNotNull(tracer, "Tracer cannot be null.");
        if (this.tracers.contains(tracer)) {
            Log.w(TAG, "Tracer already present: ".concat(String.valueOf(tracer.getClass())));
            return;
        }
        Log.i(TAG, "Tracer added: ".concat(String.valueOf(tracer.getClass())));
        this.tracers.add(tracer);
    }

    public void unregisterTracer(Tracer tracer) {
        Class<?> cls;
        this.tracers.remove(tracer);
        String str = TAG;
        if (tracer == null) {
            cls = null;
        } else {
            cls = tracer.getClass();
        }
        Log.i(str, "Tracer removed: ".concat(String.valueOf(cls)));
    }
}
