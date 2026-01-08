package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.xa8;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaAsset.kt */
/* loaded from: classes8.dex */
public abstract class zhc implements yhc {

    /* renamed from: a  reason: collision with root package name */
    public final qyc f13004a;
    public final com.oplus.gallery.cobox.systemdependencies.asset.a b;
    public final MediaType c;
    public volatile boolean e;
    public final a d = new a(this);
    public final AtomicLong f = new AtomicLong(0);

    /* compiled from: MediaAsset.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final yhc f13005a;
        public Function1<? super yhc, Unit> b;
        public Function2<? super yhc, ? super com.oplus.gallery.cobox.assets.b, Unit> c;

        public a() {
            throw null;
        }

        public a(yhc yhc) {
            Intrinsics.checkNotNullParameter(yhc, "owner");
            this.f13005a = yhc;
            this.b = null;
            this.c = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13005a, aVar.f13005a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f13005a.hashCode() * 31;
            Function1<? super yhc, Unit> function1 = this.b;
            int i2 = 0;
            if (function1 == null) {
                i = 0;
            } else {
                i = function1.hashCode();
            }
            int i3 = (hashCode + i) * 31;
            Function2<? super yhc, ? super com.oplus.gallery.cobox.assets.b, Unit> function2 = this.c;
            if (function2 != null) {
                i2 = function2.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            Function1<? super yhc, Unit> function1 = this.b;
            Function2<? super yhc, ? super com.oplus.gallery.cobox.assets.b, Unit> function2 = this.c;
            return "MediaAssetEventPortImpl(owner=" + this.f13005a + ", onReady=" + function1 + ", onError=" + function2 + ")";
        }
    }

    /* compiled from: MediaAsset.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<xa8, Unit> {
        final /* synthetic */ zhc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zhc zhc) {
            super(1);
            this.this$0 = zhc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8) {
            invoke(xa8);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8) {
            a aVar;
            Function1<? super yhc, Unit> function1;
            Intrinsics.checkNotNullParameter(xa8, "it");
            if (this.this$0.isReady() && (function1 = (aVar = this.this$0.d).b) != null) {
                function1.invoke(aVar.f13005a);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: MediaAsset.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<xa8, com.oplus.gallery.cobox.assets.b, Unit> {
        final /* synthetic */ zhc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(zhc zhc) {
            super(2);
            this.this$0 = zhc;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(xa8 xa8, com.oplus.gallery.cobox.assets.b bVar) {
            invoke(xa8, bVar);
            return Unit.INSTANCE;
        }

        public final void invoke(xa8 xa8, com.oplus.gallery.cobox.assets.b bVar) {
            Intrinsics.checkNotNullParameter(xa8, "frameProviderCtrl");
            Intrinsics.checkNotNullParameter(bVar, "error");
            a aVar = this.this$0.d;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(bVar, "error");
            Function2<? super yhc, ? super com.oplus.gallery.cobox.assets.b, Unit> function2 = aVar.c;
            if (function2 != null) {
                function2.invoke(aVar.f13005a, bVar);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public zhc(Uri uri, qyc qyc, com.oplus.gallery.cobox.systemdependencies.asset.a aVar, MediaType mediaType) {
        Intrinsics.checkNotNullParameter(uri, "content");
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        Intrinsics.checkNotNullParameter(aVar, "options");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.f13004a = qyc;
        this.b = aVar;
        this.c = mediaType;
    }

    @Override // com.oplus.aiunit.vision.xhc
    public final MediaType a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.yhc
    public final a b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.yhc
    public xa8 c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yhc
    public xa8 d() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.b71
    public final void destroy() {
        a aVar = this.d;
        aVar.b = null;
        aVar.c = null;
    }

    @Override // com.oplus.aiunit.vision.yhc
    public final void e() {
        this.f.incrementAndGet();
    }

    @Override // com.oplus.aiunit.vision.yhc
    public final void g() {
        this.e = false;
    }

    @Override // com.oplus.aiunit.vision.yhc
    public xa8 h() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.yhc
    public boolean isReady() {
        boolean z;
        boolean z2;
        boolean z3;
        if (!this.e) {
            return false;
        }
        xa8 h = h();
        if (h == null || h.isReady()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return false;
        }
        xa8 c2 = c();
        if (c2 == null || c2.isReady()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return false;
        }
        xa8 d = d();
        if (d == null || d.isReady()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            return true;
        }
        return false;
    }

    public final long j() {
        return this.f.get();
    }

    public final void k(xa8 xa8, xa8 xa82) {
        xa8.a aVar;
        xa8.a aVar2;
        xa8.a aVar3;
        xa8.a aVar4 = null;
        if (xa8 != null) {
            aVar = xa8.b();
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.a(null);
        }
        if (xa82 != null) {
            aVar2 = xa82.b();
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            aVar2.a(new b(this));
        }
        if (xa8 != null) {
            aVar3 = xa8.b();
        } else {
            aVar3 = null;
        }
        if (aVar3 != null) {
            aVar3.b(null);
        }
        if (xa82 != null) {
            aVar4 = xa82.b();
        }
        if (aVar4 != null) {
            aVar4.b(new c(this));
        }
    }
}
