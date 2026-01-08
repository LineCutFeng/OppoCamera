package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* compiled from: AllCacheAlbumSet.kt */
/* loaded from: classes8.dex */
public final class kp0 extends uhc {
    public final boolean r;
    public int s = -1;
    public kda t;

    /* compiled from: AllCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @JvmStatic
        public static String a(int i) {
            if ((i & 64) != 64) {
                return "7";
            }
            if ((i & 3) == 3) {
                if ((i & 2048) == 2048) {
                    return "2";
                }
            } else if ((i & 256) == 256) {
                ax9.a();
                if (ax9.e) {
                    return TrackHelper.VALUE_SOURCE_QQ_1;
                }
                return TrackHelper.VALUE_SOURCE_QQ_0;
            } else if ((i & 1) == 1) {
                if ((i & 2048) == 2048) {
                    return TrackHelper.VALUE_SOURCE_DD;
                }
                return "3";
            } else if ((i & 1024) == 1024) {
                return "4";
            } else {
                if ((i & 2) == 2) {
                    return "8";
                }
            }
            return "1";
        }
    }

    /* compiled from: AllCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSet] start < 0 or count < 1";
        }
    }

    /* compiled from: AllCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSet] error: " + this.$it;
        }
    }

    /* compiled from: AllCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSetCount] Exception: " + this.$it;
        }
    }

    /* compiled from: AllCacheAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $cacheCount;
        final /* synthetic */ int $countTmp;
        final /* synthetic */ boolean $shouldQuery;
        final /* synthetic */ kp0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z, int i, Ref.IntRef intRef, kp0 kp0) {
            super(0);
            this.$shouldQuery = z;
            this.$countTmp = i;
            this.$cacheCount = intRef;
            this.this$0 = kp0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSubMediaSetCount] shouldQuery=" + this.$shouldQuery + " cacheCount=" + this.$countTmp + "->" + this.$cacheCount.element + ", cachedCount=" + this.this$0.s;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kp0(fue fue, boolean z) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        this.r = z;
        Uri[] uriArr = {fa5.a(), wq4.a()};
        fue.j(this);
        this.b = fue;
        Z(uriArr);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String H() {
        return "ordered_position ASC, ordered_sub_position ASC";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        return (wmc) CollectionsKt.firstOrNull((List<? extends Object>) O(i, 1));
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r7v0 int), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char), (r8v0 int)] */
    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        if (i < 0 || i2 < 1) {
            kg8.H("AllCacheAlbumSet", 3, b.INSTANCE);
            return CollectionsKt.emptyList();
        }
        kda kda = this.t;
        if (kda != null) {
            i3 = kda.d();
        } else {
            i3 = 3;
        }
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 4;
            aVar.b = 1;
            ys2.f12691a.getClass();
            aVar.f = ys2.i;
            aVar.g = w07.e(new lp0(i3));
            aVar.i = "album.album_id";
            aVar.k = "ordered_position ASC, ordered_sub_position ASC";
            aVar.m = new qf0();
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(i2);
            aVar.l = sb.toString();
            List list = (List) new ebi(aVar).a();
            Intrinsics.checkNotNull(list);
            return ys2.f(i3, list, this.r, this.q);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.s("AllCacheAlbumSet", 3, null, new c(c2), 4);
            }
            return CollectionsKt.emptyList();
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        int i;
        boolean z;
        int i2;
        Object obj;
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this) {
            i = this.s;
        }
        intRef.element = i;
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        kda kda = this.t;
        if (kda != null) {
            i2 = kda.d();
        } else {
            i2 = 3;
        }
        if (z) {
            try {
                Result.Companion companion = Result.Companion;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 4;
                aVar.b = 1;
                aVar.f = new String[]{"count(DISTINCT  album_id )"};
                aVar.g = w07.e(new lp0(i2));
                aVar.m = new gw4();
                Object a2 = new ebi(aVar).a();
                Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
                int intValue = ((Number) a2).intValue();
                intRef.element = intValue;
                synchronized (this) {
                    this.s = intValue;
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r3 = Result.m102exceptionOrNullimpl(obj);
            if (r3 != null) {
                kg8.s("AllCacheAlbumSet", 3, null, new d(r3), 4);
            }
        }
        kg8.c("AllCacheAlbumSet", 3, new e(z, i, intRef, this));
        return RangesKt.coerceAtLeast(intRef.element, 0);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "AllCacheAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.t = kda;
    }

    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        synchronized (this) {
            this.s = -1;
        }
    }
}
