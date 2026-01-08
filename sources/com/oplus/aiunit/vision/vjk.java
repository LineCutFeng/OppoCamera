package com.oplus.aiunit.vision;

import android.content.ContentValues;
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

/* compiled from: ShortcutAlbumSet.kt */
@SourceDebugExtension({"SMAP\nShortcutAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/local/set/ShortcutAlbumSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,562:1\n1#2:563\n819#3:564\n847#3,2:565\n1855#3,2:567\n1855#3,2:569\n1855#3,2:571\n1855#3,2:573\n1855#3,2:575\n1855#3,2:577\n1864#3,3:579\n*S KotlinDebug\n*F\n+ 1 ShortcutAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/local/set/ShortcutAlbumSet\n*L\n216#1:564\n216#1:565,2\n289#1:567,2\n298#1:569,2\n308#1:571,2\n423#1:573,2\n434#1:575,2\n452#1:577,2\n468#1:579,3\n*E\n"})
/* loaded from: classes8.dex */
public final class vjk extends uhc implements apa {
    public kda r;
    public boolean t;
    public ida u;
    public final ArrayList s = new ArrayList();
    public boolean v = true;

    /* compiled from: ShortcutAlbumSet.kt */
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
            return "getSubMediaSet exception, start:" + this.$start + "count:" + this.$count;
        }
    }

    /* compiled from: ShortcutAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyContentChanged:skip " + this.$uri + ' ';
        }
    }

    /* compiled from: ShortcutAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ List<com.oplus.gallery.foundation.database.album.entry.a> $albumEntryList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<com.oplus.gallery.foundation.database.album.entry.a> list) {
            super(0);
            this.$albumEntryList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return irl.a(new StringBuilder("onReload albumEntryList "), this.$albumEntryList, ' ');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vjk(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        Uri[] uriArr = {fa5.a(), Uri.parse("content://com.oplus.gallery.database.provider.cache/albumShortcut"), j45.b, wq4.a()};
        fue.j(this);
        this.b = fue;
        Z(uriArr);
    }

    public static ContentValues i0(dkk dkk) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("shortcut_album_id", Integer.valueOf(dkk.f3315a));
        contentValues.put("shortcut_album_name", dkk.b);
        if (((List) dm0.b.getValue()).contains(Integer.valueOf(dkk.f3315a))) {
            contentValues.put("shortcut_flags", (Integer) 1);
        } else {
            contentValues.put("shortcut_flags", (Integer) 2);
        }
        contentValues.put("shortcut_sort", Integer.valueOf(dkk.d));
        return contentValues;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        return (wmc) CollectionsKt.firstOrNull((List<? extends Object>) O(i, 1));
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        ArrayList arrayList = new ArrayList(this.s);
        int size = arrayList.size();
        if (i < 0 || i2 < 1 || (i3 = i + i2) > size) {
            kg8.H("ShortcutAlbumSet", 3, new a(i, i2));
            return new ArrayList();
        }
        List<wmc> subList = arrayList.subList(i, i3);
        Intrinsics.checkNotNullExpressionValue(subList, "subList(...)");
        return subList;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        if (this.t) {
            return this.s.size();
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ShortcutAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void W(Uri uri) {
        String str;
        if (uri != null) {
            str = uri.getQueryParameter("uriType");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "1")) {
            l();
            kg8.c("ShortcutAlbumSet", 3, new b(uri));
            return;
        }
        super.W(uri);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.r = kda;
    }

    /* JADX WARN: Type inference failed for: r7v8, types: [T, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        int i;
        int i2;
        Object obj;
        int i3;
        Collection collection;
        dpc dpc;
        int i4;
        String str;
        boolean z;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        kda kda = this.r;
        if (kda != null) {
            i = kda.d();
        } else {
            i = 3;
        }
        if ((i & 8192) == 8192) {
            i2 = 7;
        } else {
            i2 = cj0.g(i);
        }
        Collection collection2 = null;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 3;
            aVar.a("album_set_scene", "4");
            aVar.a("album_set_scene_condition", String.valueOf(i2));
            kda kda2 = this.r;
            if (kda2 instanceof dpc) {
                dpc = (dpc) kda2;
            } else {
                dpc = null;
            }
            if (dpc != null) {
                if (dpc.b) {
                    i4 = 256;
                } else {
                    i4 = 0;
                }
                if (dpc.c) {
                    i4 |= 512;
                }
                if (dpc.d) {
                    i4 |= 1024;
                }
            } else {
                i4 = 0;
            }
            if ((i & 16384) == 16384) {
                ida ida = this.u;
                if (ida != null) {
                    z = ida.isSupportMap();
                } else {
                    kg8.G(3, "ShortcutAlbumSet", "shouldShowMapAlbum checker null");
                    z = false;
                }
                if (!z) {
                    i4 |= 16;
                }
                str = String.valueOf(i4 | 64 | 32 | 128);
            } else {
                if (!this.v) {
                    i4 |= 64;
                }
                str = String.valueOf(i4);
            }
            if (str != null) {
                aVar.a("exclude_album_flags", str);
            }
            String j0 = j0(i);
            if (j0 != null) {
                aVar.a("include_album_flags", j0);
            }
            aVar.a("distinct", GalleryOpenProvider.STRING_TRUE);
            aVar.m = new qf0();
            objectRef.element = new ebi(aVar).a();
            kg8.c("ShortcutAlbumSet", 3, new yjk(this, objectRef, i, i2));
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.m("ShortcutAlbumSet", 3, r7, new zjk(i, i2));
        }
        List list = (List) objectRef.element;
        if (list == null) {
            list = new ArrayList();
        }
        kg8.c("ShortcutAlbumSet", 3, new c(list));
        kda kda3 = this.r;
        if (kda3 != null) {
            i3 = kda3.d();
        } else {
            i3 = 3;
        }
        try {
            ys2 ys2 = ys2.f12691a;
            boolean z2 = this.q;
            ys2.getClass();
            collection = ys2.f(i3, list, false, z2);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            Throwable c2 = vp1.c(th2);
            if (c2 != null) {
                kg8.H("ShortcutAlbumSet", 3, new xjk(c2, this));
            }
            collection = CollectionsKt.emptyList();
        }
        if (!collection.isEmpty()) {
            collection2 = collection;
        }
        ArrayList arrayList = this.s;
        if (collection2 != null) {
            arrayList.clear();
            arrayList.addAll(collection2);
        } else {
            arrayList.clear();
        }
        this.t = true;
    }

    public final String j0(int i) {
        int i2;
        boolean z;
        if ((i & 16384) != 16384) {
            if (this.v) {
                i2 = 224;
            } else {
                i2 = 160;
            }
            if (ys2.j()) {
                i2 |= 1;
            }
            ida ida = this.u;
            if (ida != null) {
                z = ida.isSupportMap();
            } else {
                kg8.G(3, "ShortcutAlbumSet", "shouldShowMapAlbum checker null");
                z = false;
            }
            if (z) {
                i2 |= 16;
            }
            kg8.b("ShortcutAlbumSet", 3, "getIncludeShortcutFlagsKey inner " + i2);
            return String.valueOf(i2);
        } else if ((i & 8192) == 8192 && ys2.j()) {
            return "1";
        } else {
            kg8.b("ShortcutAlbumSet", 3, "getIncludeShortcutFlagsKey outer null");
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final synchronized List<fue> o() {
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.apa
    public final void updateSafeBoxStatus(boolean z) {
        this.v = z;
    }
}
