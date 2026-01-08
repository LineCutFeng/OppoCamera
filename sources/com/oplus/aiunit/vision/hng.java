package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.aiunit.vision.eng;
import com.oplus.aiunit.vision.hzg;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPagerContract.kt */
@SourceDebugExtension({"SMAP\nPhotoPagerContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerContract.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/coordinate/PhotoPagerContract$onPageChangeCallback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,220:1\n1#2:221\n*E\n"})
/* loaded from: classes9.dex */
public final class hng extends ViewPager.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ eng f5146a;
    public final /* synthetic */ String b = "contract_id_photo_pager";

    public hng(eng eng) {
        this.f5146a = eng;
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void a(int i) {
        eng eng = this.f5146a;
        Pools.SimplePool<eng.a> simplePool = eng.a.e;
        eng.a b = eng.a.C0169a.b((eng.a) eng.a());
        b.d = i;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        eng.i(b, z);
        eng.h(new hzg.b.h(this.b, i));
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void b(int i, float f, int i2) {
        eng eng = this.f5146a;
        Pools.SimplePool<eng.a> simplePool = eng.a.e;
        eng.a b = eng.a.C0169a.b((eng.a) eng.a());
        b.f3774a = i;
        b.b = f;
        eng.i(b, false);
    }

    @Override // com.oplus.gallery.photopager.viewpager.widget.ViewPager.g
    public final void c(int i) {
        eng eng = this.f5146a;
        Pools.SimplePool<eng.a> simplePool = eng.a.e;
        eng.a b = eng.a.C0169a.b((eng.a) eng.a());
        b.f3774a = i;
        b.c = i;
        eng.i(b, false);
    }
}
