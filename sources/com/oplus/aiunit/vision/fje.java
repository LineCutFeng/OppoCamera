package com.oplus.aiunit.vision;

import android.app.Activity;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OrigDownloadHelper.kt */
@SourceDebugExtension({"SMAP\nOrigDownloadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrigDownloadHelper.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1855#2,2:202\n1855#2,2:204\n*S KotlinDebug\n*F\n+ 1 OrigDownloadHelper.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadHelper\n*L\n45#1:202,2\n187#1:204,2\n*E\n"})
/* loaded from: classes8.dex */
public final class fje {

    /* compiled from: OrigDownloadHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f4167a;
        public final int b;

        public a(int i, int i2) {
            this.f4167a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f4167a == (aVar = (a) obj).f4167a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f4167a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MediaCount(imageCount=");
            sb.append(this.f4167a);
            sb.append(", videoCount=");
            return kj1.a(sb, this.b, ')');
        }
    }

    @JvmStatic
    public static final a a(List<wt5> list) {
        int i = 0;
        int i2 = 0;
        for (wt5 wt5 : list) {
            if (t0d.j(wt5.b)) {
                i++;
            } else {
                i2++;
            }
        }
        return new a(i, i2);
    }

    @JvmStatic
    public static final void b(Activity activity, List list) {
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(list, "downloadStates");
        if (!list.isEmpty()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new gje(a(list), activity, null), 2, null);
        }
    }

    @JvmStatic
    public static final void c(Activity activity, List list) {
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(list, "downloadStates");
        if (!list.isEmpty()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new ije(a(list), activity, null), 2, null);
        }
    }
}
