package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import com.bumptech.glide.a;
import com.oplus.aiunit.vision.aw8;
import com.oplus.aiunit.vision.evi;
import com.oplus.aiunit.vision.evm;
import com.oplus.aiunit.vision.h87;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.lvi;
import com.oplus.aiunit.vision.rni;
import com.oplus.aiunit.vision.vxb;
import com.oplus.aiunit.vision.x69;
import com.oplus.aiunit.vision.z69;
import java.util.List;
import java.util.Map;

/* compiled from: GlideContext.java */
/* loaded from: classes5.dex */
public final class c extends ContextWrapper {
    @VisibleForTesting
    public static final aw8 k = new aw8();

    /* renamed from: a  reason: collision with root package name */
    public final k61 f1250a;
    public final z69 b;
    public final vxb c;
    public final a.AbstractC0056a d;
    public final List<evi<Object>> e;
    public final Map<Class<?>, evm<?, ?>> f;
    public final h87 g;
    public final x69 h;
    public final int i;
    @Nullable
    @GuardedBy("this")
    public lvi j;

    public c(@NonNull Context context, @NonNull k61 k61, @NonNull rni rni, @NonNull vxb vxb, @NonNull b bVar, @NonNull ArrayMap arrayMap, @NonNull List list, @NonNull h87 h87, @NonNull x69 x69, int i) {
        super(context.getApplicationContext());
        this.f1250a = k61;
        this.c = vxb;
        this.d = bVar;
        this.e = list;
        this.f = arrayMap;
        this.g = h87;
        this.h = x69;
        this.i = i;
        this.b = new z69(rni);
    }

    @NonNull
    public final Registry a() {
        return (Registry) this.b.get();
    }
}
