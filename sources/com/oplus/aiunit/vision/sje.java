package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OrigDownloadTask.kt */
/* loaded from: classes8.dex */
public final class sje extends Lambda implements Function0<a> {
    final /* synthetic */ qje this$0;

    /* compiled from: OrigDownloadTask.kt */
    @SourceDebugExtension({"SMAP\nOrigDownloadTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask$fileDownloadListener$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,515:1\n1194#2,2:516\n1222#2,4:518\n1855#2,2:523\n1#3:522\n*S KotlinDebug\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask$fileDownloadListener$2$1\n*L\n282#1:516,2\n282#1:518,4\n332#1:523,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements nu7 {

        /* renamed from: a  reason: collision with root package name */
        public final CopyOnWriteArrayList<Integer> f9956a;
        public final int b;
        public final LinkedHashMap c;
        public final float d;
        public final /* synthetic */ qje e;

        public a(qje qje) {
            this.e = qje;
            CopyOnWriteArrayList<Integer> copyOnWriteArrayList = new CopyOnWriteArrayList<>(qje.b);
            this.f9956a = copyOnWriteArrayList;
            this.b = copyOnWriteArrayList.size();
            List<wt5> f = qje.f();
            LinkedHashMap linkedHashMap = new LinkedHashMap(z53.a(f, 16));
            for (Object obj : f) {
                linkedHashMap.put(Integer.valueOf(((wt5) obj).f11847a), obj);
            }
            this.c = linkedHashMap;
            long j = 0;
            for (wt5 wt5 : qje.f()) {
                j += wt5.f;
            }
            this.d = (float) j;
        }

        @Override // com.oplus.aiunit.vision.nu7
        public final void a(int i, int i2, boolean z, Uri uri) {
            boolean z2;
            if (z) {
                CopyOnWriteArrayList<Integer> copyOnWriteArrayList = this.f9956a;
                if (!copyOnWriteArrayList.remove(Integer.valueOf(i))) {
                    kg8.e("OrigDownloadTask", "[onDownloadFinish] " + i + " no observing", null);
                    return;
                }
                int size = this.b - copyOnWriteArrayList.size();
                kg8.e("OrigDownloadTask", cfi.a("[onDownloadFinish] galleryId = ", i, ", state: ", i2), null);
                qje qje = this.e;
                if (i2 == 2) {
                    if (7 == fo7.j("debug.gallery.original_download", 0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 || size != 2) {
                        wt5 wt5 = (wt5) this.c.get(Integer.valueOf(i));
                        if (wt5 != null) {
                            wt5.d = 100;
                        }
                        if (copyOnWriteArrayList.isEmpty()) {
                            qje.getClass();
                            y41 y41 = y41.f12395a;
                            Lazy lazy = wv7.f11873a;
                            Job unused = BuildersKt__Builders_commonKt.launch$default(y41, wv7.b(Dispatchers.INSTANCE), null, new zje(qje, 100, null), 2, null);
                            qje.c(qje, true);
                            return;
                        }
                        return;
                    }
                }
                kg8.K("OrigDownloadTask", "onDownloadFinish getDownloadFileState download fail", null);
                qje.c(qje, false);
            }
        }

        @Override // com.oplus.aiunit.vision.nu7
        public final void b(int i, int i2) {
            if (this.f9956a.contains(Integer.valueOf(i))) {
                kg8.e("OrigDownloadTask", cfi.a("[onProgressUpdate] galleryId = ", i, ", progress: ", i2), null);
                wt5 wt5 = (wt5) this.c.get(Integer.valueOf(i));
                if (wt5 != null) {
                    wt5.d = i2;
                }
                qje qje = this.e;
                float f = 0.0f;
                for (wt5 wt52 : qje.f()) {
                    f += (((float) wt52.d) / ((float) 100)) * ((float) wt52.f);
                }
                int roundToInt = MathKt.roundToInt((f / this.d) * ((float) 100));
                y41 y41 = y41.f12395a;
                Lazy lazy = wv7.f11873a;
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41, wv7.b(Dispatchers.INSTANCE), null, new zje(qje, roundToInt, null), 2, null);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sje(qje qje) {
        super(0);
        this.this$0 = qje;
    }

    @Override // kotlin.jvm.functions.Function0
    public final a invoke() {
        return new a(this.this$0);
    }
}
