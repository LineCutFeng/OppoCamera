package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.uze;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PersonPetAlbumSet.kt */
@SourceDebugExtension({"SMAP\nPersonPetAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/personpet/set/PersonPetAlbumSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
/* loaded from: classes8.dex */
public final class cye extends uhc implements vd8<List<? extends wmc>> {
    public static final Uri[] t = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/pet"), ot8.a(), j45.f5743a};
    public volatile List<wmc> r = new ArrayList();
    public Deferred<? extends List<? extends wmc>> s;

    /* compiled from: PersonPetAlbumSet.kt */
    @SourceDebugExtension({"SMAP\nPersonPetAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/personpet/set/PersonPetAlbumSet$AlbumsLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n1855#2,2:248\n*S KotlinDebug\n*F\n+ 1 PersonPetAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/personpet/set/PersonPetAlbumSet$AlbumsLoader\n*L\n118#1:248,2\n*E\n"})
    /* loaded from: classes8.dex */
    public final class a implements r0m.b<List<? extends wmc>> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<? extends wmc> a(r0m.c cVar) {
            Object obj;
            l3f l3f;
            uwe uwe;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            qi8.d("PersonAlbumSet:Loader");
            cye cye = cye.this;
            try {
                Result.Companion companion = Result.Companion;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (cVar.isCancelled()) {
                cye.getClass();
                kg8.c("PersonPetAlbumSet", 3, xxe.INSTANCE);
                qi8.g();
            } else {
                cye.getClass();
                kg8.c("PersonPetAlbumSet", 3, yxe.INSTANCE);
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList d = uze.d();
                if (cVar.isCancelled()) {
                    kg8.c("PersonPetAlbumSet", 3, zxe.INSTANCE);
                    qi8.g();
                } else {
                    ArrayList arrayList = new ArrayList();
                    fue fue = v1l.d;
                    fue fue2 = x1l.b;
                    Iterator it = d.iterator();
                    while (it.hasNext()) {
                        uze.a aVar = (uze.a) it.next();
                        String str = aVar.c;
                        if (Intrinsics.areEqual(str, "pet")) {
                            fue d2 = fue2.d(aVar.f11040a);
                            Intrinsics.checkNotNull(d2);
                            MediaObject g = j45.g(d2);
                            if (g instanceof l3f) {
                                l3f = (l3f) g;
                            } else {
                                l3f = null;
                            }
                            if (l3f == null) {
                                kg8.H("PersonPetAlbumSet", 3, new eye(d2));
                                l3f = null;
                            } else {
                                l3f.D0(l3f.u(cye.q));
                            }
                            if (l3f != null) {
                                l3f.a0();
                                l3f.e0(aVar.b);
                                l3f.E0(aVar.d, aVar.e, aVar.f);
                                arrayList.add(l3f);
                            }
                        } else if (Intrinsics.areEqual(str, "person")) {
                            fue d3 = fue.d(aVar.f11040a);
                            Intrinsics.checkNotNull(d3);
                            MediaObject g2 = j45.g(d3);
                            if (g2 instanceof uwe) {
                                uwe = (uwe) g2;
                            } else {
                                uwe = null;
                            }
                            if (uwe == null) {
                                kg8.H("PersonPetAlbumSet", 3, new dye(d3));
                                uwe = null;
                            } else {
                                uwe.D0(m65.y(false));
                            }
                            if (uwe != null) {
                                uwe.a0();
                                uwe.e0(aVar.b);
                                uwe.E0(aVar.d, aVar.e, aVar.f);
                                arrayList.add(uwe);
                            }
                        }
                    }
                    cye.r = arrayList;
                    kg8.c("PersonPetAlbumSet", 3, new aye(d, arrayList, currentTimeMillis));
                    cye.f13572a = MediaObject.k();
                    qi8.g();
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                    Throwable r13 = Result.m102exceptionOrNullimpl(obj);
                    if (r13 != null) {
                        kg8.m("PersonPetAlbumSet", 3, r13, bye.INSTANCE);
                        qi8.g();
                    }
                }
            }
            return null;
        }
    }

    /* compiled from: PersonPetAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaSet albumList is empty";
        }
    }

    /* compiled from: PersonPetAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2) {
            super(0);
            this.$start = i;
            this.$count = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getSubMediaSet exception, start:" + this.$start + " count:" + this.$count;
        }
    }

    /* compiled from: PersonPetAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ qd8<List<wmc>> $future;
        final /* synthetic */ cye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cye cye, qd8<List<wmc>> qd8) {
            super(0);
            this.this$0 = cye;
            this.$future = qd8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFutureDone ! mLoadTask=" + this.this$0.s + " future.getJob()=" + this.$future.b();
        }
    }

    /* compiled from: PersonPetAlbumSet.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.personpet.set.PersonPetAlbumSet$onFutureDone$2", f = "PersonPetAlbumSet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ cye this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(cye cye, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = cye;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.W(null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cye(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        Z(t);
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getResources().getString(R$string.model_face_album_set);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final wmc N(int i) {
        List<wmc> list = this.r;
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<wmc> O(int i, int i2) {
        int i3;
        List<wmc> list = this.r;
        if (list.isEmpty()) {
            kg8.H("PersonPetAlbumSet", 3, b.INSTANCE);
            return new ArrayList();
        }
        int size = list.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(list.subList(i, i3));
        }
        kg8.H("PersonPetAlbumSet", 3, new c(i, i2));
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        return this.r.size();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "PersonPetAlbumSet";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.qd8<java.util.List<com.oplus.aiunit.vision.wmc>>] */
    @Override // com.oplus.aiunit.vision.vd8
    public final synchronized void c(qd8<List<? extends wmc>> qd8) {
        Intrinsics.checkNotNullParameter(qd8, "future");
        if (this.s != qd8.b()) {
            kg8.m("PersonPetAlbumSet", 3, null, new d(this, qd8));
            return;
        }
        this.p = false;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new e(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        Deferred<? extends List<? extends wmc>> deferred = this.s;
        if (deferred != null) {
            deferred.cancel((CancellationException) null);
        }
        this.p = true;
        this.s = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new a(), this);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        qlc qlc;
        ArrayList arrayList = new ArrayList();
        List<wmc> list = this.r;
        synchronized (this) {
            int size = list.size();
            if (size == 0) {
                return new ArrayList();
            }
            if (size > 4) {
                size = 4;
            }
            for (int i = 0; i < size; i++) {
                List<qlc> s = list.get(i).s();
                Intrinsics.checkNotNull(s);
                if ((!s.isEmpty()) && (qlc = s.get(0)) != null) {
                    Intrinsics.checkNotNull(qlc);
                    arrayList.add(qlc);
                }
            }
            Unit unit = Unit.INSTANCE;
            return arrayList;
        }
    }
}
