package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: LottieComposition.java */
/* loaded from: classes.dex */
public final class y0c {
    public Map<String, List<Layer>> c;
    public Map<String, i1c> d;
    public Map<String, i48> e;
    public List<p9c> f;
    public SparseArrayCompat<o48> g;
    public LongSparseArray<Layer> h;
    public List<Layer> i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public boolean n;

    /* renamed from: a  reason: collision with root package name */
    public final ove f12345a = new ove();
    public final HashSet<String> b = new HashSet<>();
    public int o = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void a(String str) {
        p0c.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (float) ((long) (((this.l - this.k) / this.m) * 1000.0f));
    }

    @Nullable
    public final p9c c(String str) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            p9c p9c = this.f.get(i);
            String str2 = p9c.f8397a;
            boolean z = true;
            if (!str2.equalsIgnoreCase(str) && (!str2.endsWith("\r") || !str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                z = false;
            }
            if (z) {
                return p9c;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        for (Layer layer : this.i) {
            sb.append(layer.a("\t"));
        }
        return sb.toString();
    }
}
