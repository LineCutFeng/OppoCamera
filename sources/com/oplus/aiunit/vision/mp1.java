package com.oplus.aiunit.vision;

import androidx.annotation.CallSuper;
import com.oplus.aiunit.vision.cke;
import com.oplus.aiunit.vision.y18;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseFileProcessTask.kt */
@SourceDebugExtension({"SMAP\nBaseFileProcessTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFileProcessTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/BaseFileProcessTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,180:1\n1855#2,2:181\n*S KotlinDebug\n*F\n+ 1 BaseFileProcessTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/BaseFileProcessTask\n*L\n76#1:181,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class mp1 implements Runnable {
    public List<Integer> b;
    public y18 e;
    public by2 f;
    public Object i;

    /* renamed from: a  reason: collision with root package name */
    public final int f7267a = 1;
    public final boolean c = false;
    public mp1 d = null;
    public final ArrayList<z6i> g = new ArrayList<>();
    public boolean h = true;
    public int j = -1;

    public mp1(ArrayList arrayList, cke.a aVar) {
        Intrinsics.checkNotNullParameter(arrayList, "galleryIds");
        this.b = arrayList;
        this.e = aVar;
    }

    @CallSuper
    public void b(boolean z) {
        int i;
        if (z) {
            i = 200;
        } else {
            i = 0;
        }
        y18 y18 = this.e;
        if (y18 != null) {
            y18.a.a(y18, z, i, 4);
        }
        qje qje = (qje) this;
        wv7.b.remove(qje);
        mp1 mp1 = this.d;
        if (mp1 != null) {
            if (z) {
                mp1.i = this.i;
                wv7.c(mp1);
                kg8.e("BaseFileProcessTask", "onDone: task " + getClass().getSimpleName() + " has done successfully, post next task " + mp1.getClass().getSimpleName(), null);
            } else {
                kg8.K("BaseFileProcessTask", "onDone: task " + getClass().getSimpleName() + " has done failed, abandon next task " + mp1.getClass().getSimpleName(), null);
            }
        }
        this.e = null;
        qje.u = true;
    }

    public void a() {
    }
}
