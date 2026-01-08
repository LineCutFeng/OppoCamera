package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: MoreAlbumSet.kt */
@SourceDebugExtension({"SMAP\nMoreAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoreAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/MoreAlbumSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1855#2:143\n288#2,2:145\n1856#2:147\n1#3:144\n*S KotlinDebug\n*F\n+ 1 MoreAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/MoreAlbumSet\n*L\n119#1:143\n121#1:145,2\n119#1:147\n*E\n"})
/* loaded from: classes8.dex */
public final class w3d extends uhc {
    public final Object r = new Object();
    public int s = -1;

    /* compiled from: MoreAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSet] error ";
        }
    }

    /* compiled from: MoreAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSet] error ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w3d(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        Uri[] uriArr = {fa5.a()};
        fue.j(this);
        this.b = fue;
        Z(uriArr);
    }

    public static void i0(ArrayList arrayList, List list) {
        shc shc;
        boolean z;
        boolean z2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            wmc wmc = (wmc) it.next();
            Object obj = null;
            if (wmc instanceof shc) {
                shc = (shc) wmc;
            } else {
                shc = null;
            }
            if (shc != null) {
                if (shc.i0() == pr4.s()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    shc = null;
                }
                if (shc != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (((com.oplus.gallery.foundation.database.album.entry.a) next).f13970a == pr4.s()) {
                            z2 = true;
                            continue;
                        } else {
                            z2 = false;
                            continue;
                        }
                        if (z2) {
                            obj = next;
                            break;
                        }
                    }
                    com.oplus.gallery.foundation.database.album.entry.a aVar = (com.oplus.gallery.foundation.database.album.entry.a) obj;
                    if (aVar != null) {
                        kg8.c("MoreAlbumSet", 3, new x3d(shc, aVar));
                        ys2 ys2 = ys2.f12691a;
                        int l0 = shc.l0();
                        int i = aVar.h;
                        ys2.getClass();
                        if (l0 <= 0 || l0 == i) {
                            l0 = i;
                        }
                        shc.E0(l0, -1, -1);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        if (i < 0 || i2 < 1) {
            kg8.H("MoreAlbumSet", 3, a.INSTANCE);
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 1;
            ys2.f12691a.getClass();
            aVar.f = ys2.i;
            aVar.g = "flags  &  256 = 256";
            aVar.m = new qf0();
            aVar.l = i + "  ,  " + i2;
            aVar.k = "ordered_position, ordered_sub_position";
            List list = (List) new ebi(aVar).a();
            Intrinsics.checkNotNull(list);
            ArrayList f = ys2.f(3, list, false, this.q);
            i0(f, list);
            return f;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.m("MoreAlbumSet", 3, c, b.INSTANCE);
            }
            return CollectionsKt.emptyList();
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 1;
            aVar.f = new String[]{"count(*)"};
            aVar.g = "flags  &  256 = 256";
            aVar.m = new gw4();
            Integer num = (Integer) aVar.b().a();
            Intrinsics.checkNotNull(num);
            int intValue = num.intValue();
            synchronized (this.r) {
                this.s = intValue;
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.J("MoreAlbumSetModel", "MoreAlbumSet", 3, "[getSubMediaSetCount] Exception=", r1);
        }
        return RangesKt.coerceAtLeast(this.s, 0);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MoreAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String R() {
        return "flags  &  256 = 256";
    }
}
