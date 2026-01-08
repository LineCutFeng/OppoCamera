package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class k50 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6152a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k50(Context context, View view, Triple triple) {
        this.f6152a = 1;
        this.c = context;
        this.d = view;
        this.b = 0;
        this.e = triple;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6152a;
        int i2 = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                m50 m50 = (m50) obj3;
                vy4 vy4 = (vy4) obj;
                Intrinsics.checkNotNullParameter(m50, "this$0");
                Intrinsics.checkNotNullParameter(vy4, "$cropRect");
                m50.k0((Bitmap) obj2, vy4, i2);
                return;
            default:
                Triple triple = (Triple) obj;
                kim.b((Context) obj3);
                kim.f6341a.setView((View) obj2);
                kim.f6341a.setDuration(i2);
                kim.f6341a.setGravity(((Integer) triple.getFirst()).intValue(), ((Integer) triple.getSecond()).intValue(), ((Integer) triple.getThird()).intValue());
                kim.f6341a.show();
                return;
        }
    }

    public /* synthetic */ k50(m50 m50, Bitmap bitmap, vy4 vy4, int i) {
        this.f6152a = 0;
        this.c = m50;
        this.d = bitmap;
        this.e = vy4;
        this.b = i;
    }
}
