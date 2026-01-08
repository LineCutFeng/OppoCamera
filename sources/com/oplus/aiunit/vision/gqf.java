package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MotionEvent;
import com.oplus.aiunit.vision.lpf;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.photopagersection.a0;
import com.oplus.gallery.photo_page.ui.section.photopagersection.z;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDetailsOverlayTouchEventHandler.kt */
@SourceDebugExtension({"SMAP\nPhotoDetailsOverlayTouchEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsOverlayTouchEventHandler.kt\ncom/oplus/gallery/photo_page/ui/section/details/PhotoDetailsOverlayTouchEventHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,381:1\n1#2:382\n*E\n"})
/* loaded from: classes9.dex */
public final class gqf {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4703a;
    public final PhotoPagerSection b;
    public final Function0<Boolean> c;
    public final Function1<? super a0, Boolean> d;
    public final Function1<? super z, Boolean> e;
    public final Function1<Boolean, Unit> f;
    public boolean g;
    public MotionEvent h;
    public MotionEvent l;
    public MotionEvent m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public float r;
    public float s;
    public final xpf i = new xpf(this);
    public final ypf j = new ypf(this);
    public final zpf k = new zpf(this);
    public boolean t = true;
    public boolean u = true;
    public final Lazy v = LazyKt.lazy(new wpf(this));

    public gqf(Context context, PhotoPagerSection photoPagerSection, lpf.o.a aVar, lpf.m mVar, lpf.l lVar, lpf.o.b bVar) {
        Intrinsics.checkNotNullParameter(aVar, "canOperateOverlayGetter");
        Intrinsics.checkNotNullParameter(mVar, "overlaySlideUpListener");
        Intrinsics.checkNotNullParameter(lVar, "overlaySlideDownListener");
        Intrinsics.checkNotNullParameter(bVar, "onTransitionDirectionChanged");
        this.f4703a = context;
        this.b = photoPagerSection;
        this.c = aVar;
        this.d = mVar;
        this.e = lVar;
        this.f = bVar;
    }
}
