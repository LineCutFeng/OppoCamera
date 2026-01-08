package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.mxm;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelAlbumSet.kt */
@SourceDebugExtension({"SMAP\nTravelAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/travel/set/TravelAlbumSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,156:1\n1855#2,2:157\n*S KotlinDebug\n*F\n+ 1 TravelAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/travel/set/TravelAlbumSet\n*L\n45#1:157,2\n*E\n"})
/* loaded from: classes8.dex */
public class dwm extends uhc {
    public static final Uri[] s;
    public volatile ArrayList r = new ArrayList();

    /* compiled from: TravelAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getCoverItems, travelAlbumList is empty";
        }
    }

    /* compiled from: TravelAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaSet, travelAlbumList is empty";
        }
    }

    /* compiled from: TravelAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $allCount;
        final /* synthetic */ int $count;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, int i3) {
            super(0);
            this.$start = i;
            this.$count = i2;
            this.$allCount = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaSet exception, start:" + this.$start + ", count:" + this.$count + ", allCount:" + this.$allCount;
        }
    }

    /* compiled from: TravelAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ dwm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, dwm dwm) {
            super(0);
            this.$index = i;
            this.this$0 = dwm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaSet, index is invalid, index:" + this.$index + ", count:" + this.this$0.P();
        }
    }

    /* compiled from: TravelAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(fue fue) {
            super(0);
            this.$path = fue;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getTravelAlbum, travel album is null, path:" + this.$path;
        }
    }

    /* compiled from: TravelAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $size;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i, int i2, int i3) {
            super(0);
            this.$start = i;
            this.$count = i2;
            this.$size = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "prepareCoverItemsBatch exception, start:" + this.$start + ", count:" + this.$count + ", size:" + this.$size;
        }
    }

    static {
        Uri uri = jt8.b;
        Intrinsics.checkNotNullExpressionValue(uri, "getLocalContentUri(...)");
        Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery/scan_travel");
        Intrinsics.checkNotNullExpressionValue(parse, "getContentUri(...)");
        Uri uri2 = j45.f5743a;
        Intrinsics.checkNotNullExpressionValue(uri2, "ALBUMS_SET_RELOAD_URI");
        s = new Uri[]{uri, parse, uri2};
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dwm(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return "旅程";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        if (i >= 0 && i < P()) {
            return (wmc) this.r.get(i);
        }
        kg8.H(Q(), 3, new d(i, this));
        return null;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        if (this.r.isEmpty()) {
            kg8.H(Q(), 3, b.INSTANCE);
            return new ArrayList();
        }
        int P = P();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= P) {
            return this.r.subList(i, i3);
        }
        kg8.H("TravelAlbumSet", 3, new c(i, i2, P));
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        return this.r.size();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String Q() {
        throw null;
    }

    public final wvm i0(mxm.a aVar, fue fue) {
        Intrinsics.checkNotNullParameter(aVar, TrackHelper.KEY_ENTRY);
        Intrinsics.checkNotNullParameter(fue, "parentPath");
        fue e2 = fue.e(aVar.d);
        Intrinsics.checkNotNull(e2);
        MediaObject g = j45.g(e2);
        if (g != null) {
            return (wvm) g;
        }
        kg8.c(Q(), 3, new e(e2));
        return null;
    }

    public final void j0(int i, int i2) {
        int size = this.r.size();
        int i3 = i + i2;
        if (i < 0 || i2 < 1 || i3 > size) {
            kg8.c(Q(), 3, new f(i, i2, size));
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (i < i3) {
            if (((wmc) this.r.get(i)).e.isEmpty()) {
                Object obj = this.r.get(i);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.travel.set.TravelAlbum");
                arrayList.add(((wvm) obj).y);
            }
            i++;
        }
        if (!arrayList.isEmpty()) {
            Uri[] uriArr = wvm.D;
            fue fue = c2l.c;
            mxm.f7372a.getClass();
            mxm.g(fue, arrayList);
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        if (this.r.isEmpty()) {
            kg8.H(Q(), 3, a.INSTANCE);
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.r.iterator();
            while (it.hasNext()) {
                wmc wmc = (wmc) it.next();
                Intrinsics.checkNotNull(wmc, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.travel.set.TravelAlbum");
                wvm wvm = (wvm) wmc;
                if (!((ArrayList) wvm.s()).isEmpty()) {
                    arrayList.add(((ArrayList) wvm.s()).get(0));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        return arrayList;
    }
}
