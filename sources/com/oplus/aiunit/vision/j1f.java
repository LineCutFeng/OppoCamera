package com.oplus.aiunit.vision;

import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: PersonPetGroupAlbumSetFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment$startPersonPetSelectionFragment$2$1$1", f = "PersonPetGroupAlbumSetFragment.kt", i = {}, l = {568}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPersonPetGroupAlbumSetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetGroupAlbumSetFragment$startPersonPetSelectionFragment$2$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,696:1\n1855#2:697\n1856#2:712\n372#3,7:698\n372#3,7:705\n*S KotlinDebug\n*F\n+ 1 PersonPetGroupAlbumSetFragment.kt\ncom/oplus/gallery/albumsetpage/personpet/ui/PersonPetGroupAlbumSetFragment$startPersonPetSelectionFragment$2$1$1\n*L\n558#1:697\n558#1:712\n561#1:698,7\n562#1:705,7\n*E\n"})
/* loaded from: classes8.dex */
public final class j1f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ String[] $stringPathList;
    int label;

    /* compiled from: PersonPetGroupAlbumSetFragment.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.ui.PersonPetGroupAlbumSetFragment$startPersonPetSelectionFragment$2$1$1$2", f = "PersonPetGroupAlbumSetFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<Integer, Integer> $resultPair;
        int label;

        /* compiled from: PersonPetGroupAlbumSetFragment.kt */
        /* renamed from: com.oplus.aiunit.vision.j1f$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0260a extends Lambda implements Function0<String> {
            public static final C0260a INSTANCE = new C0260a();

            public C0260a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "create group fail.";
            }
        }

        /* compiled from: PersonPetGroupAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "create exist group success.";
            }
        }

        /* compiled from: PersonPetGroupAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "haven’t group photo.";
            }
        }

        /* compiled from: PersonPetGroupAlbumSetFragment.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "create new group.";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Pair<Integer, Integer> pair, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$resultPair = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$resultPair, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Integer num = (Integer) this.$resultPair.second;
                if (num != null && num.intValue() == -1) {
                    kg8.s("PersonPetGroupAlbumSetFragment", 3, null, C0260a.INSTANCE, 4);
                    kim.g(R$string.photo_group_created_fail);
                } else if (num != null && num.intValue() == 2) {
                    kg8.c("PersonPetGroupAlbumSetFragment", 3, b.INSTANCE);
                    kim.g(R$string.photo_group_created);
                } else if (num != null && num.intValue() == 1) {
                    kg8.s("PersonPetGroupAlbumSetFragment", 3, null, c.INSTANCE, 4);
                    kim.g(com.oplus.gallery.albumsetpage.R$string.person_pet_group_empty);
                } else if (num != null && num.intValue() == 0) {
                    kg8.s("PersonPetGroupAlbumSetFragment", 3, null, d.INSTANCE, 4);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j1f(String[] strArr, FragmentActivity fragmentActivity, Continuation<? super j1f> continuation) {
        super(2, continuation);
        this.$stringPathList = strArr;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j1f(this.$stringPathList, this.$activity, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = ArraysKt.toList(this.$stringPathList).iterator();
            while (true) {
                wmc wmc = null;
                if (!it.hasNext()) {
                    break;
                }
                fue b = fue.b((String) it.next());
                MediaObject f = b.f();
                if (f instanceof wmc) {
                    wmc = (wmc) f;
                }
                if (wmc instanceof uwe) {
                    Integer boxInt = Boxing.boxInt(0);
                    Object obj2 = linkedHashMap.get(boxInt);
                    if (obj2 == null) {
                        obj2 = new ArrayList();
                        linkedHashMap.put(boxInt, obj2);
                    }
                    ((ArrayList) obj2).add(b);
                } else if (wmc instanceof l3f) {
                    Integer boxInt2 = Boxing.boxInt(1);
                    Object obj3 = linkedHashMap.get(boxInt2);
                    if (obj3 == null) {
                        obj3 = new ArrayList();
                        linkedHashMap.put(boxInt2, obj3);
                    }
                    ((ArrayList) obj3).add(b);
                }
            }
            Pair B = e01.i().B(this.$activity, linkedHashMap);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(B, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fn0.h("manual", null, null, null, null, null, 62);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((j1f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
