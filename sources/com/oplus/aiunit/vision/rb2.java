package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.GlobalScope;

/* compiled from: PhotoIsolationBottomMenu.kt */
@SourceDebugExtension({"SMAP\nPhotoIsolationBottomMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoIsolationBottomMenu.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/BottomMenuPreloader\n+ 2 -JvmPlatform.kt\nokio/_JvmPlatformKt\n*L\n1#1,350:1\n33#2:351\n33#2:352\n33#2:353\n*S KotlinDebug\n*F\n+ 1 PhotoIsolationBottomMenu.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/BottomMenuPreloader\n*L\n257#1:351\n269#1:352\n319#1:353\n*E\n"})
/* loaded from: classes9.dex */
public final class rb2 {

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f9353a = new ReentrantLock();
    public Pair<Integer, oa1<BottomNavigationView>> b;

    public static final oa1<BottomNavigationView> b(rb2 rb2, Context context, int i) {
        rb2.getClass();
        oa1<BottomNavigationView> oa1 = new oa1<>(GlobalScope.INSTANCE, null, false, new ib2(context, i), 6);
        rb2.b = new Pair<>(Integer.valueOf(i), oa1);
        return oa1;
    }

    public final oa1 a(int i, Context context) {
        oa1<BottomNavigationView> oa1;
        Intrinsics.checkNotNullParameter(context, "context");
        ReentrantLock reentrantLock = this.f9353a;
        reentrantLock.lock();
        try {
            Pair<Integer, oa1<BottomNavigationView>> pair = this.b;
            if (i == 0) {
                if (pair != null) {
                    oa1 = pair.getSecond();
                } else {
                    oa1 = null;
                }
                if (oa1 == null) {
                    oa1 = b(this, context, i);
                    kg8.z("BottomMenuPreloader", null, new jb2(oa1));
                } else {
                    kg8.z("BottomMenuPreloader", null, new kb2(pair));
                }
                return oa1;
            } else if (pair == null) {
                oa1<BottomNavigationView> b = b(this, context, i);
                kg8.z("BottomMenuPreloader", null, new lb2(b, i));
                return b;
            } else if (pair.getFirst().intValue() != i) {
                pair.getSecond().a();
                oa1<BottomNavigationView> b2 = b(this, context, i);
                kg8.z("BottomMenuPreloader", null, new mb2(b2, i, pair));
                return b2;
            } else {
                kg8.z("BottomMenuPreloader", null, new nb2(pair, i));
                return pair.getSecond();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
