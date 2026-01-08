package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.channel.client.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SortBitmapGeneratorManager.kt */
/* loaded from: classes11.dex */
public final class d1l {

    /* renamed from: a  reason: collision with root package name */
    public static NvsIconGenerator f3085a;
    public static b b;

    /* compiled from: SortBitmapGeneratorManager.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Long f3086a;
        public final Function3<Bitmap, Long, Long, Unit> b;

        public a(Long l, com.oplus.gallery.videoeditorpage.video.business.sort.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            this.f3086a = l;
            this.b = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f3086a, aVar.f3086a) && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            Long l = this.f3086a;
            if (l == null) {
                i = 0;
            } else {
                i = l.hashCode();
            }
            return this.b.hashCode() + (i * 31);
        }

        public final String toString() {
            return "CallbackInfo(taskId=" + this.f3086a + ", callback=" + this.b + ')';
        }
    }

    /* compiled from: SortBitmapGeneratorManager.kt */
    /* loaded from: classes11.dex */
    public static final class b implements NvsIconGenerator.IconCallback {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f3087a = new ArrayList();

        @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
        public final void onIconReady(Bitmap bitmap, long j, long j2) {
            boolean z;
            StringBuilder a2 = gq.a("[onIconReady] position: ", j, ", taskId: ");
            a2.append(j2);
            a2.append(", bitmap: ");
            if (bitmap != null) {
                z = true;
            } else {
                z = false;
            }
            al2.b(a2, z, "SortBitmapGeneratorManager", 3);
            Iterator it = this.f3087a.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                Long l = aVar.f3086a;
                if (l != null && l.longValue() == j2) {
                    aVar.b.invoke(bitmap, Long.valueOf(j), Long.valueOf(j2));
                    it.remove();
                }
            }
        }
    }
}
