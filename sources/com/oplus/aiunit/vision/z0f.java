package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.u1f;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PersonPetGroupAlbumSet.kt */
@SourceDebugExtension({"SMAP\nPersonPetGroupAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/personpetgroup/set/PersonPetGroupAlbumSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,297:1\n819#2:298\n847#2,2:299\n1864#2,2:301\n1866#2:304\n1855#2:305\n1856#2:320\n1#3:303\n372#4,7:306\n372#4,7:313\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/personpetgroup/set/PersonPetGroupAlbumSet\n*L\n85#1:298\n85#1:299,2\n208#1:301,2\n208#1:304\n273#1:305\n273#1:320\n275#1:306,7\n276#1:313,7\n*E\n"})
/* loaded from: classes8.dex */
public final class z0f extends uhc implements vd8<List<? extends wmc>> {
    public static final Uri[] t = {jt8.b, Uri.parse("content://com.oplus.gallery.database.provider.gallery/pet"), ot8.a(), Uri.parse("content://com.oplus.gallery.database.provider.gallery/person_pet_group"), j45.f5743a};
    public volatile List<wmc> r = new ArrayList();
    public Deferred<? extends List<? extends wmc>> s;

    /* compiled from: PersonPetGroupAlbumSet.kt */
    @SourceDebugExtension({"SMAP\nPersonPetGroupAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/personpetgroup/set/PersonPetGroupAlbumSet$AlbumsLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,297:1\n1855#2,2:298\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/personpetgroup/set/PersonPetGroupAlbumSet$AlbumsLoader\n*L\n157#1:298,2\n*E\n"})
    /* loaded from: classes8.dex */
    public final class a implements r0m.b<List<? extends wmc>> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final List<? extends wmc> a(r0m.c cVar) {
            Object obj;
            n0f n0f;
            boolean z;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            qi8.d("PersonPetGroupAlbumSet:Loader");
            z0f z0f = z0f.this;
            try {
                Result.Companion companion = Result.Companion;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (cVar.isCancelled()) {
                z0f.getClass();
                kg8.c("PersonPetGroupAlbumSet", 3, s0f.INSTANCE);
                qi8.g();
            } else {
                z0f.getClass();
                kg8.c("PersonPetGroupAlbumSet", 3, t0f.INSTANCE);
                long currentTimeMillis = System.currentTimeMillis();
                LinkedHashMap f = u1f.f(6);
                if (cVar.isCancelled()) {
                    kg8.c("PersonPetGroupAlbumSet", 3, u0f.INSTANCE);
                    qi8.g();
                } else {
                    LinkedHashMap f2 = u1f.f(42);
                    if (cVar.isCancelled()) {
                        kg8.c("PersonPetGroupAlbumSet", 3, v0f.INSTANCE);
                        qi8.g();
                    } else {
                        ArrayList d = u1f.d(f, f2);
                        if (cVar.isCancelled()) {
                            kg8.c("PersonPetGroupAlbumSet", 3, w0f.INSTANCE);
                            qi8.g();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            fue fue = w1l.c;
                            Iterator it = d.iterator();
                            while (it.hasNext()) {
                                u1f.b bVar = (u1f.b) it.next();
                                fue d2 = fue.d(bVar.f10618a);
                                Intrinsics.checkNotNull(d2);
                                MediaObject g = j45.g(d2);
                                if (g instanceof n0f) {
                                    n0f = (n0f) g;
                                } else {
                                    n0f = null;
                                }
                                if (n0f == null) {
                                    kg8.H("PersonPetGroupAlbumSet", 3, new c1f(d2));
                                    n0f = null;
                                } else {
                                    n0f.D0(n0f.u(z0f.q));
                                }
                                if (n0f != null) {
                                    n0f.a0();
                                    n0f.E = z0f.i0(z0f, bVar);
                                    if (bVar.e == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    n0f.D = z;
                                    arrayList.add(n0f);
                                }
                            }
                            z0f.r = arrayList;
                            kg8.c("PersonPetGroupAlbumSet", 3, new x0f(d, arrayList, currentTimeMillis));
                            z0f.f13572a = MediaObject.k();
                            qi8.g();
                            obj = Result.m99constructorimpl(Unit.INSTANCE);
                            z0f z0f2 = z0f.this;
                            Throwable r14 = Result.m102exceptionOrNullimpl(obj);
                            if (r14 != null) {
                                z0f2.getClass();
                                kg8.m("PersonPetGroupAlbumSet", 3, r14, y0f.INSTANCE);
                                qi8.g();
                            }
                        }
                    }
                }
            }
            return null;
        }
    }

    /* compiled from: PersonPetGroupAlbumSet.kt */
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

    /* compiled from: PersonPetGroupAlbumSet.kt */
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

    /* compiled from: PersonPetGroupAlbumSet.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ qd8<List<wmc>> $future;
        final /* synthetic */ z0f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(z0f z0f, qd8<List<wmc>> qd8) {
            super(0);
            this.this$0 = z0f;
            this.$future = qd8;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onFutureDone ! mLoadTask=" + this.this$0.s + " future.getJob()=" + this.$future.b();
        }
    }

    /* compiled from: PersonPetGroupAlbumSet.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.model.data.personpetgroup.set.PersonPetGroupAlbumSet$onFutureDone$2", f = "PersonPetGroupAlbumSet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ z0f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(z0f z0f, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = z0f;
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
    public z0f(fue fue) {
        super(MediaObject.k());
        Intrinsics.checkNotNullParameter(fue, "path");
        Z(t);
        fue.j(this);
        this.b = fue;
    }

    public static final String i0(z0f z0f, u1f.b bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        boolean z5;
        String str2 = bVar.b;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return str2;
        }
        List plus = CollectionsKt.plus((Collection) bVar.c, (Iterable) bVar.d);
        if (!plus.isEmpty()) {
            if (plus.size() == 1) {
                String str3 = (String) CollectionsKt.first((List<? extends Object>) plus);
                if (str3 != null) {
                    return str3;
                }
            } else {
                StringBuilder sb = new StringBuilder();
                Context context = null;
                if (plus.contains("") || plus.contains(null)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                int i = 0;
                for (Object obj : plus) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str4 = (String) obj;
                    if (i == CollectionsKt.getLastIndex(plus)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z2) {
                        if (str4 != null) {
                            if (!StringsKt.isBlank(str4)) {
                                str = str4;
                            } else {
                                str = null;
                            }
                            if (str != null) {
                                Context context2 = zt4.f13129a;
                                if (context2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context2 = null;
                                }
                                String string = context2.getResources().getString(R$string.name_separator);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                if (sb.length() > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    sb.append(string);
                                }
                                sb.append(str4);
                            }
                        }
                        if (z3 && (!StringsKt.isBlank(sb))) {
                            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                            Context context3 = zt4.f13129a;
                            if (context3 != null) {
                                context = context3;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            }
                            String string2 = context.getResources().getString(R$string.name_and_other_roles);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            return gg8.b(new Object[]{sb.toString()}, 1, string2, "format(...)");
                        }
                    } else if (z3) {
                        Context context4 = zt4.f13129a;
                        if (context4 != null) {
                            context = context4;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        sb.append(context.getResources().getString(R$string.and));
                        sb.append(str4);
                        String sb2 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                        return sb2;
                    } else {
                        Context context5 = zt4.f13129a;
                        if (context5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context5 = null;
                        }
                        String string3 = context5.getResources().getString(R$string.name_separator);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        if (sb.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            sb.append(string3);
                        }
                        sb.append(str4);
                    }
                    i = i2;
                }
                String sb3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                return sb3;
            }
        }
        return "";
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
            kg8.H("PersonPetGroupAlbumSet", 3, b.INSTANCE);
            return new ArrayList();
        }
        int size = list.size();
        if (i >= 0 && i2 >= 1 && (i3 = i + i2) <= size) {
            return new ArrayList(list.subList(i, i3));
        }
        kg8.H("PersonPetGroupAlbumSet", 3, new c(i, i2));
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int P() {
        return this.r.size();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "PersonPetGroupAlbumSet";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.qd8<java.util.List<com.oplus.aiunit.vision.wmc>>] */
    @Override // com.oplus.aiunit.vision.vd8
    public final synchronized void c(qd8<List<? extends wmc>> qd8) {
        Intrinsics.checkNotNullParameter(qd8, "future");
        if (this.s != qd8.b()) {
            kg8.m("PersonPetGroupAlbumSet", 3, null, new d(this, qd8));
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
}
