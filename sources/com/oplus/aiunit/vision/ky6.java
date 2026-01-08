package com.oplus.aiunit.vision;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.oplus.anim.model.layer.Layer;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: EffectiveAnimationComposition.java */
/* loaded from: classes7.dex */
public final class ky6 {
    public Map<String, List<Layer>> c;
    public Map<String, vz6> d;
    public Map<String, h48> e;
    public List<o9c> f;
    public SparseArrayCompat<n48> g;
    public LongSparseArray<Layer> h;
    public List<Layer> i;
    public Rect j;
    public float k;
    public float l;
    public float m;
    public boolean n;

    /* renamed from: a  reason: collision with root package name */
    public final pve f6532a = new pve();
    public final HashSet<String> b = new HashSet<>();
    public int o = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void a(String str) {
        l0c.b(str);
        this.b.add(str);
    }

    public final float b() {
        return (float) ((long) (((this.l - this.k) / this.m) * 1000.0f));
    }

    @Nullable
    public final o9c c(String str) {
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            o9c o9c = this.f.get(i);
            String str2 = o9c.f7950a;
            boolean z = true;
            if (!str2.equalsIgnoreCase(str) && (!s9n.f(str2, "\r") || !str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                z = false;
            }
            if (z) {
                return o9c;
            }
        }
        return null;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("EffectiveAnimationComposition:\n");
        for (Layer layer : this.i) {
            sb.append(layer.a("\t"));
        }
        return sb.toString();
    }
}
