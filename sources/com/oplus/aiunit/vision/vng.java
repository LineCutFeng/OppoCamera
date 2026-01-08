package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPagerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoPagerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPagerSection.kt\ncom/oplus/gallery/photo_page/ui/section/photopagersection/PhotoPagerSection$diffedFocusViewDataChangeCollector$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3044:1\n1#2:3045\n*E\n"})
/* loaded from: classes9.dex */
public final class vng<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPagerSection f11347a;

    public vng(PhotoPagerSection photoPagerSection) {
        this.f11347a = photoPagerSection;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        String str;
        Pair<String, Float> pair;
        ly8 e;
        boolean z;
        boolean z2;
        jj5 jj5 = (jj5) obj;
        qi8.d("PhotoPagerSection.focusSlotViewDataDiff");
        PhotoPagerSection photoPagerSection = this.f11347a;
        jj5 value = PhotoPagerSection.a0(photoPagerSection).H().f.getValue();
        if (value != null) {
            photoPagerSection.I0();
            boolean k0 = photoPagerSection.k0();
            PhotoItemViewData photoItemViewData = value.b;
            PhotoItemViewData photoItemViewData2 = value.f5920a;
            boolean z3 = false;
            if (k0) {
                if (photoItemViewData2 != null || photoItemViewData == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    IntRange until = RangesKt.until(0, e7j.j(photoPagerSection.D().H()));
                    Set of = SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(photoPagerSection.W() - 1), Integer.valueOf(photoPagerSection.W() + 1)});
                    ArrayList arrayList = new ArrayList();
                    for (T t : of) {
                        int intValue = ((Number) t).intValue();
                        int first = until.getFirst();
                        if (intValue > until.getLast() || first > intValue) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            arrayList.add(t);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        int intValue2 = ((Number) it.next()).intValue();
                        qig qig = photoPagerSection.e;
                        if (qig == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("photoPageAdapter");
                            qig = null;
                        }
                        qig.e(intValue2);
                    }
                    kg8.i("PhotoPagerSection", new mog(photoPagerSection, arrayList), 2);
                }
            }
            if (photoItemViewData2 != null) {
                if (photoItemViewData != null) {
                    str = photoItemViewData.c;
                } else {
                    str = null;
                }
                String str2 = photoItemViewData2.c;
                if (!Intrinsics.areEqual(str2, str) && (pair = photoPagerSection.W) != null) {
                    float floatValue = pair.component2().floatValue();
                    if (Intrinsics.areEqual(str2, pair.component1())) {
                        int i = photoItemViewData2.b;
                        if (photoItemViewData != null && i == photoItemViewData.b) {
                            z3 = true;
                        }
                        if (!z3) {
                            PhotoPager photoPager = photoPagerSection.d;
                            if (photoPager == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                                photoPager = null;
                            }
                            d k = photoPager.k(i);
                            if (!(k == null || (e = k.e()) == null)) {
                                PathInterpolator pathInterpolator = nxg.d;
                                Intrinsics.checkNotNullParameter(e, "provider");
                                e.d = new lxg(floatValue);
                            }
                        }
                        photoPagerSection.W = null;
                    }
                }
            }
            if (!photoPagerSection.b.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                kg8.i("PhotoPagerSection", new epg(photoPagerSection, value), 2);
                photoPagerSection.f.a(photoPagerSection.W(), 1);
            }
        }
        qi8.g();
        return Unit.INSTANCE;
    }
}
