package com.oplus.gallery.standard_lib.baselist.view;

import android.view.View;
import com.oplus.aiunit.vision.bob;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.ulk;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.wpa;
import com.oplus.aiunit.vision.zln;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AdditionalViewHelper.kt */
@SourceDebugExtension({"SMAP\nAdditionalViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdditionalViewHelper.kt\ncom/oplus/gallery/standard_lib/baselist/view/AdditionalViewHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,150:1\n215#2,2:151\n*S KotlinDebug\n*F\n+ 1 AdditionalViewHelper.kt\ncom/oplus/gallery/standard_lib/baselist/view/AdditionalViewHelper\n*L\n64#1:151,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class a<TViewData extends uln, IViewBinding extends wpa<TViewData>> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15522a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final LinkedHashMap c = new LinkedHashMap();

    /* compiled from: AdditionalViewHelper.kt */
    /* renamed from: com.oplus.gallery.standard_lib.baselist.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C1011a<TViewData extends uln, IViewBinding extends wpa<TViewData>> extends a<TViewData, IViewBinding> {
        public final jlb d;

        /* compiled from: AdditionalViewHelper.kt */
        /* renamed from: com.oplus.gallery.standard_lib.baselist.view.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C1012a extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ C1011a<TViewData, IViewBinding> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1012a(C1011a<TViewData, IViewBinding> aVar) {
                super(1);
                this.this$0 = aVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                jlb jlb = this.this$0.d;
                jlb.e += i;
                jlb.getClass();
            }
        }

        public C1011a(jlb jlb) {
            Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
            this.d = jlb;
        }

        @Override // com.oplus.gallery.standard_lib.baselist.view.a
        public final void b(bob bob) {
            int i;
            Intrinsics.checkNotNullParameter(bob, "viewDataBinding");
            int size = this.b.size();
            jlb jlb = this.d;
            if (size < jlb.b) {
                int i2 = jlb.e;
                View view = bob.b;
                if (view != null) {
                    i = zln.j(view).getHeight();
                } else {
                    i = 0;
                }
                jlb.e = i2 + i;
                return;
            }
            throw new RuntimeException("addHeaderView headerViews.size >= layoutDetail.headerCount");
        }

        @Override // com.oplus.gallery.standard_lib.baselist.view.a
        public final void d() {
            this.d.e = 0;
        }

        @Override // com.oplus.gallery.standard_lib.baselist.view.a
        public final Function1<Integer, Unit> e() {
            return new C1012a(this);
        }
    }

    /* compiled from: AdditionalViewHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b<TViewData extends uln, IViewBinding extends wpa<TViewData>> extends a<TViewData, IViewBinding> {
        public final jlb d;

        /* compiled from: AdditionalViewHelper.kt */
        /* renamed from: com.oplus.gallery.standard_lib.baselist.view.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C1013a extends Lambda implements Function1<Integer, Unit> {
            final /* synthetic */ b<TViewData, IViewBinding> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C1013a(b<TViewData, IViewBinding> bVar) {
                super(1);
                this.this$0 = bVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                jlb jlb = this.this$0.d;
                jlb.d += i;
                jlb.f = true;
            }
        }

        public b(jlb jlb) {
            Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
            this.d = jlb;
        }

        @Override // com.oplus.gallery.standard_lib.baselist.view.a
        public final void b(bob bob) {
            int i;
            Intrinsics.checkNotNullParameter(bob, "viewDataBinding");
            int size = this.b.size();
            jlb jlb = this.d;
            if (size < jlb.f5942a) {
                int i2 = jlb.d;
                View view = bob.b;
                if (view != null) {
                    i = zln.j(view).getHeight();
                } else {
                    i = 0;
                }
                jlb.d = i2 + i;
                jlb.f = true;
                return;
            }
            throw new RuntimeException("addHeaderView headerViews.size >= layoutDetail.headerCount");
        }

        @Override // com.oplus.gallery.standard_lib.baselist.view.a
        public final void d() {
            this.d.d = 0;
        }

        @Override // com.oplus.gallery.standard_lib.baselist.view.a
        public final Function1<Integer, Unit> e() {
            return new C1013a(this);
        }
    }

    public final void a(int i, bob bob, AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(bob, "viewDataBinding");
        ArrayList arrayList = this.b;
        if (!arrayList.contains(bob)) {
            b(bob);
            LinkedHashMap linkedHashMap = this.c;
            ulk ulk = new ulk(e(), 1);
            View view = bob.b;
            if (view != null) {
                view.addOnLayoutChangeListener(ulk);
            }
            linkedHashMap.put(bob, ulk);
            ArrayList arrayList2 = this.f15522a;
            if (i < 0) {
                arrayList.add(0, bob);
                arrayList2.add(0, albumViewData);
            } else if (i < arrayList.size()) {
                arrayList.add(i, bob);
                arrayList2.add(i, albumViewData);
            } else {
                arrayList.add(bob);
                arrayList2.add(albumViewData);
            }
        }
    }

    public abstract void b(bob bob);

    public final void c() {
        this.b.clear();
        this.f15522a.clear();
        LinkedHashMap linkedHashMap = this.c;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            View a2 = ((wpa) entry.getKey()).a();
            if (a2 != null) {
                a2.removeOnLayoutChangeListener((View.OnLayoutChangeListener) entry.getValue());
            }
        }
        linkedHashMap.clear();
        d();
    }

    public abstract void d();

    public abstract Function1<Integer, Unit> e();
}
