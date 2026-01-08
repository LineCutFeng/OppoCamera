package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.cu4;
import com.oplus.aiunit.vision.hzg;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPagerContract.kt */
/* loaded from: classes9.dex */
public final class eng extends cu4<hzg.a> {
    public final Function1<ViewPager.g, Unit> c;
    public final Function1<ViewPager.g, Unit> d;
    public final hng e = new hng(this);

    /* compiled from: PhotoPagerContract.kt */
    /* loaded from: classes9.dex */
    public static final class a extends cu4.a {
        public static final Pools.SimplePool<a> e = new Pools.SimplePool<>(3);

        /* renamed from: a  reason: collision with root package name */
        public int f3774a;
        public float b;
        public int c;
        public int d;

        /* compiled from: PhotoPagerContract.kt */
        @SourceDebugExtension({"SMAP\nPhotoPagerContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/PhotoPagerContract$PhotoPagerContractState$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n1#2:221\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.eng$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0169a {
            public static a a() {
                a acquire = a.e.acquire();
                if (acquire != null) {
                    acquire.f3774a = 0;
                    acquire.b = 0.0f;
                    acquire.c = 0;
                    acquire.d = 0;
                } else {
                    acquire = null;
                }
                if (acquire == null) {
                    return new a();
                }
                return acquire;
            }

            public static a b(a aVar) {
                if (aVar == null) {
                    return a();
                }
                Pools.SimplePool<a> simplePool = a.e;
                a a2 = a();
                a2.f3774a = aVar.f3774a;
                a2.b = aVar.b;
                a2.c = aVar.c;
                a2.d = aVar.d;
                return a2;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eng(tzg tzg, uzg uzg) {
        super("contract_id_photo_pager");
        Intrinsics.checkNotNullParameter("contract_id_photo_pager", "id");
        Intrinsics.checkNotNullParameter(tzg, "registerOnPageChangeCallback");
        Intrinsics.checkNotNullParameter(uzg, "unregisterOnPageChangeCallback");
        this.c = tzg;
        this.d = uzg;
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final List<String> b() {
        return CollectionsKt.listOf("contract_id_thumb_line");
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void d() {
        this.c.invoke(this.e);
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void e(hzg.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, NotificationCompat.CATEGORY_EVENT);
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void g() {
        this.d.invoke(this.e);
    }

    @Override // com.oplus.aiunit.vision.cu4
    public final void f() {
    }
}
