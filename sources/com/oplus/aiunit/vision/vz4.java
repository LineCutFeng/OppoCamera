package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class vz4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11489a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vz4(int i, Object obj, Object obj2) {
        this.f11489a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11489a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                a05 a05 = (a05) obj2;
                a05.getClass();
                HashSet hashSet = new HashSet();
                hashSet.add((String) obj);
                a05.g(hashSet, true);
                return;
            case 1:
                Bitmap bitmap = (Bitmap) obj2;
                s92 s92 = (s92) obj;
                int i2 = s92.o;
                Intrinsics.checkNotNullParameter(s92, "this$0");
                if (bitmap == null || bitmap.isRecycled()) {
                    ie7 ie7 = s92.h;
                    if (ie7 != null) {
                        ie7.a(false, true);
                        return;
                    }
                    return;
                }
                r52 r52 = new r52(bitmap, false);
                r52.load();
                Job unused = BuildersKt__Builders_commonKt.launch$default(s92, Dispatchers.getMain(), null, new u92(s92, r52, null), 2, null);
                return;
            default:
                bj6 bj6 = (bj6) obj2;
                ni6 ni6 = (ni6) obj;
                Intrinsics.checkNotNullParameter(bj6, "this$0");
                Intrinsics.checkNotNullParameter(ni6, "$this_run");
                bj6.I0();
                ni6.f0(bj6.U);
                bj6.F0();
                return;
        }
    }
}
