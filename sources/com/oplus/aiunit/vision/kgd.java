package com.oplus.aiunit.vision;

import android.net.Uri;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.kp0;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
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
import kotlin.ranges.RangesKt;

/* compiled from: MyCacheAlbumSet.kt */
@SourceDebugExtension({"SMAP\nMyCacheAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyCacheAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/MyCacheAlbumSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,294:1\n1#2:295\n*E\n"})
/* loaded from: classes8.dex */
public final class kgd extends uhc {
    public static final String[] w = {"_id", "album_id", "album_path", GalleryOpenProvider.COLUMN_DISPLAY_NAME, "bucket_ids", "bucket_paths", "item_sort_type", "total_count", "trashed_count", Downloads.Impl.COLUMN_FLAGS, "ordered_position", "ordered_sub_position", "date_taken", GalleryOpenProvider.COLUMN_ITEM_MODIFIED, "cover_info"};
    public kda s;
    public ida v;
    public final boolean r = false;
    public final Object t = new Object();
    public int u = -1;

    /* compiled from: MyCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSet] start < 0 or count < 1";
        }
    }

    /* compiled from: MyCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $mediaType;
        final /* synthetic */ int $scene;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.$mediaType = i;
            this.$scene = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSet] mediaType=" + this.$mediaType + ",scene=" + this.$scene;
        }
    }

    /* compiled from: MyCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $cacheCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.IntRef intRef) {
            super(0);
            this.$cacheCount = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSetCount] cachedCount = " + this.$cacheCount.element;
        }
    }

    /* compiled from: MyCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $cacheCount;
        final /* synthetic */ int $countTmp;
        final /* synthetic */ boolean $shouldQuery;
        final /* synthetic */ kgd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, int i, Ref.IntRef intRef, kgd kgd) {
            super(0);
            this.$shouldQuery = z;
            this.$countTmp = i;
            this.$cacheCount = intRef;
            this.this$0 = kgd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSetCount] shouldQuery=" + this.$shouldQuery + " cacheCount=" + this.$countTmp + "->" + this.$cacheCount.element + ", cachedCount=" + this.this$0.u;
        }
    }

    /* compiled from: MyCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyContentChanged " + this.$uri + ' ';
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kgd(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        Uri[] uriArr = {fa5.a(), j45.b, wq4.a(), Uri.parse("content://com.oplus.gallery.database.provider.cache/albumShortcut")};
        fue.j(this);
        this.b = fue;
        Z(uriArr);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final kda B() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String H() {
        return "ordered_position ASC, ordered_sub_position ASC";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        return (wmc) CollectionsKt.firstOrNull((List<? extends Object>) O(i, 1));
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r8v0 int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r9v0 int)] */
    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        if (i < 0 || i2 < 1) {
            kg8.H("MyCacheAlbumSet", 3, a.INSTANCE);
            return CollectionsKt.emptyList();
        }
        int j0 = j0();
        if ((j0 & 64) != 64) {
            i3 = 7;
        } else {
            i3 = cj0.g(j0);
        }
        kg8.c("MyCacheAlbumSet", 3, new b(j0, i3));
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 3;
            aVar.a("album_set_scene", "0");
            aVar.a("album_set_scene_condition", String.valueOf(i3));
            String i0 = i0();
            if (i0 != null) {
                aVar.a("include_album_flags", i0);
            }
            j0();
            aVar.a("exclude_album_flags", "14");
            aVar.a("distinct", GalleryOpenProvider.STRING_TRUE);
            aVar.f = w;
            aVar.m = new qf0();
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(i2);
            aVar.l = sb.toString();
            List list = (List) new ebi(aVar).a();
            ys2 ys2 = ys2.f12691a;
            Intrinsics.checkNotNull(list);
            boolean z = this.q;
            ys2.getClass();
            return ys2.f(j0, list, false, z);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.J("dataabilitytmp", "MyCacheAlbumSet", 3, "[getSubMediaSet] error ", c2);
            }
            return CollectionsKt.emptyList();
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        int i;
        boolean z;
        Object obj;
        int i2;
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this.t) {
            i = this.u;
        }
        intRef.element = i;
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.c("MyCacheAlbumSet", 3, new c(intRef));
            return RangesKt.coerceAtLeast(intRef.element, 0);
        }
        try {
            Result.Companion companion = Result.Companion;
            int j0 = j0();
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 3;
            aVar.a("album_set_scene", "0");
            if ((j0 & 64) != 64) {
                i2 = 7;
            } else {
                i2 = cj0.g(j0);
            }
            aVar.a("album_set_scene_condition", String.valueOf(i2));
            String i0 = i0();
            if (i0 != null) {
                aVar.a("include_album_flags", i0);
            }
            j0();
            aVar.a("exclude_album_flags", "14");
            aVar.a("queryOperation", "2");
            aVar.a("distinct", GalleryOpenProvider.STRING_TRUE);
            aVar.m = new gw4();
            Object a2 = new ebi(aVar).a();
            Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
            int intValue = ((Number) a2).intValue();
            intRef.element = intValue;
            synchronized (this.t) {
                this.u = intValue;
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.J("dataabilitytmp", "MediaSet", 3, "[getSubMediaSetCount] Exception=", r5);
        }
        kg8.c("MediaSet", 3, new d(z, i, intRef, this));
        return RangesKt.coerceAtLeast(intRef.element, 0);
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
            kg8.c("MyCacheAlbumSet", 3, new e(uri));
            return;
        }
        super.W(uri);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.s = kda;
    }

    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        synchronized (this.t) {
            this.u = -1;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final String i0() {
        int i;
        boolean z;
        boolean z2;
        int j0 = j0();
        boolean z3 = true;
        if ((j0 & 4096) == 0 || !ys2.j()) {
            i = 0;
        } else {
            i = 1;
        }
        if ((j0 & 16) == 16) {
            z = true;
        } else {
            z = false;
        }
        ida ida = this.v;
        if (ida != null) {
            z2 = ida.isSupportMap();
        } else {
            kg8.G(3, "MyCacheAlbumSet", "shouldShowMapAlbum checker null");
            z2 = false;
        }
        if (!z || !z2) {
            z3 = false;
        }
        if (z3) {
            i |= 16;
        }
        if (i == 0) {
            return null;
        }
        return String.valueOf(i);
    }

    public final int j0() {
        kda kda = this.s;
        if (kda != null) {
            return kda.d();
        }
        return 3;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<fue> o() {
        if (this.n) {
            this.n = false;
            int j0 = j0();
            ys2 ys2 = ys2.f12691a;
            int P = P();
            String a2 = kp0.a.a(j0);
            String i0 = i0();
            j0();
            ys2.getClass();
            this.i = ys2.e(j0, ys2.d(P, a2, "0", i0, "14"), this.r);
        }
        return new ArrayList(this.i);
    }
}
