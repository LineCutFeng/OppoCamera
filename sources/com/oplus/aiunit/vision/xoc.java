package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaTypeAlbumSet.kt */
@SourceDebugExtension({"SMAP\nMediaTypeAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaTypeAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/MediaTypeAlbumSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,155:1\n1#2:156\n*E\n"})
/* loaded from: classes8.dex */
public final class xoc extends uhc {
    public final ArrayList r = new ArrayList();
    public boolean s;
    public kda t;

    /* compiled from: MediaTypeAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$start = i;
            this.$count = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaSet exception, start:" + this.$start + ",count:" + this.$count;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xoc(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        Uri[] uriArr = {fa5.a()};
        fue.j(this);
        this.b = fue;
        Z(uriArr);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList(this.r);
        int size = arrayList.size();
        if (i < 0 || i2 < 1 || (i3 = i + i2) > size) {
            kg8.H("MediaTypeAlbumSet", 3, new a(i, i2));
            return new ArrayList();
        }
        List<wmc> subList = arrayList.subList(i, i3);
        Intrinsics.checkNotNullExpressionValue(subList, "subList(...)");
        return subList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        if (this.s) {
            return this.r.size();
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MediaTypeAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.t = kda;
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [T, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        int i;
        Object obj;
        int i2;
        Collection collection;
        dpc dpc;
        int i3;
        String str;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        kda kda = this.t;
        if (kda != null) {
            i = kda.d();
        } else {
            i = 3;
        }
        int g = cj0.g(i);
        Collection collection2 = null;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 3;
            aVar.a("album_set_scene", "3");
            aVar.a("album_set_scene_condition", String.valueOf(g));
            kda kda2 = this.t;
            if (kda2 instanceof dpc) {
                dpc = (dpc) kda2;
            } else {
                dpc = null;
            }
            if (dpc != null) {
                if (dpc.b) {
                    i3 = 256;
                } else {
                    i3 = 0;
                }
                if (dpc.c) {
                    i3 |= 512;
                }
                if (dpc.d) {
                    i3 |= 1024;
                }
            } else {
                i3 = 0;
            }
            if (i3 == 0) {
                str = null;
            } else {
                str = String.valueOf(i3);
            }
            if (str != null) {
                aVar.a("exclude_album_flags", str);
            }
            aVar.a("distinct", GalleryOpenProvider.STRING_TRUE);
            ys2.f12691a.getClass();
            aVar.f = ys2.i;
            aVar.m = new qf0();
            objectRef.element = new ebi(aVar).a();
            kg8.c("MediaTypeAlbumSet", 3, new zoc(this, objectRef, i, g));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.m("MediaTypeAlbumSet", 3, r7, new apc(i, g));
        }
        List list = (List) objectRef.element;
        if (list == null) {
            list = new ArrayList();
        }
        kda kda3 = this.t;
        if (kda3 != null) {
            i2 = kda3.d();
        } else {
            i2 = 3;
        }
        try {
            ys2 ys2 = ys2.f12691a;
            boolean z = this.q;
            ys2.getClass();
            collection = ys2.f(i2, list, false, z);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            Throwable c = vp1.c(th2);
            if (c != null) {
                kg8.H("MediaTypeAlbumSet", 3, new yoc(c, this));
            }
            collection = CollectionsKt.emptyList();
        }
        if (!collection.isEmpty()) {
            collection2 = collection;
        }
        ArrayList arrayList = this.r;
        if (collection2 != null) {
            arrayList.clear();
            arrayList.addAll(collection2);
        } else {
            arrayList.clear();
        }
        this.s = true;
    }
}
