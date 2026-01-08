package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.photo_page.R$drawable;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.GlobalScope;

/* compiled from: PhotoIsolationTopMenu.kt */
@SourceDebugExtension({"SMAP\nPhotoIsolationTopMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoIsolationTopMenu.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/TopMenuPreloader\n+ 2 -JvmPlatform.kt\nokio/_JvmPlatformKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,457:1\n33#2:458\n33#2:459\n33#2:460\n33#2:461\n33#2:462\n766#3:463\n857#3,2:464\n1855#3,2:466\n*S KotlinDebug\n*F\n+ 1 PhotoIsolationTopMenu.kt\ncom/oplus/gallery/photo_page/ui/isolatedlayer/TopMenuPreloader\n*L\n297#1:458\n309#1:459\n346#1:460\n363#1:461\n380#1:462\n450#1:463\n450#1:464,2\n451#1:466,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ekm {

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f3731a = new ReentrantLock();
    public Pair<? extends List<Integer>, oa1<COUIToolbar>> b;
    public oa1<Drawable> c;
    public oa1<Drawable> d;

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ekm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ekm ekm) {
            super(0);
            this.this$0 = ekm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getNavDarkIconAsyncObj]use cache , navDarkIconAsyncObj : " + this.this$0.d;
        }
    }

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Drawable> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return AppCompatResources.getDrawable(this.$context, R$drawable.photopage_ic_menu_back_selector);
        }
    }

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ekm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ekm ekm) {
            super(0);
            this.this$0 = ekm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getNavLightIconAsyncObj]use cache , navLightIconAsyncObj : " + this.this$0.c;
        }
    }

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Drawable> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return AppCompatResources.getDrawable(this.$context, R$drawable.photopage_ic_menu_back_selector_light);
        }
    }

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ oa1<COUIToolbar> $asyncObj;
        final /* synthetic */ List<Integer> $menuResId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(oa1<COUIToolbar> oa1, List<Integer> list) {
            super(0);
            this.$asyncObj = oa1;
            this.$menuResId = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getToolbarAsyncObj]cache is null , create asyncObj : " + this.$asyncObj + " , menuResId : " + this.$menuResId;
        }
    }

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ oa1<COUIToolbar> $asyncObj;
        final /* synthetic */ Pair<List<Integer>, oa1<COUIToolbar>> $cache;
        final /* synthetic */ List<Integer> $menuResId;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.Pair<? extends java.util.List<java.lang.Integer>, com.oplus.aiunit.vision.oa1<com.coui.appcompat.toolbar.COUIToolbar>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(oa1<COUIToolbar> oa1, List<Integer> list, Pair<? extends List<Integer>, oa1<COUIToolbar>> pair) {
            super(0);
            this.$asyncObj = oa1;
            this.$menuResId = list;
            this.$cache = pair;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getToolbarAsyncObj]cache not match , create asyncObj : " + this.$asyncObj + " , menuResId : " + this.$menuResId + " , destroy last : " + this.$cache.getSecond();
        }
    }

    /* compiled from: PhotoIsolationTopMenu.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Pair<List<Integer>, oa1<COUIToolbar>> $cache;
        final /* synthetic */ List<Integer> $menuResId;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.Pair<? extends java.util.List<java.lang.Integer>, com.oplus.aiunit.vision.oa1<com.coui.appcompat.toolbar.COUIToolbar>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Pair<? extends List<Integer>, oa1<COUIToolbar>> pair, List<Integer> list) {
            super(0);
            this.$cache = pair;
            this.$menuResId = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getToolbarAsyncObj]cache match , use asyncObj : " + this.$cache.getSecond() + " , menuResId : " + this.$menuResId;
        }
    }

    public final oa1<Drawable> a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ReentrantLock reentrantLock = this.f3731a;
        reentrantLock.lock();
        try {
            oa1<Drawable> oa1 = this.d;
            if (oa1 != null) {
                kg8.z("TopMenuPreloader", null, new a(this));
                return oa1;
            }
            oa1<Drawable> oa12 = new oa1<>(GlobalScope.INSTANCE, null, true, new b(context), 2);
            this.d = oa12;
            return oa12;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final oa1<Drawable> b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ReentrantLock reentrantLock = this.f3731a;
        reentrantLock.lock();
        try {
            oa1<Drawable> oa1 = this.c;
            if (oa1 != null) {
                kg8.z("TopMenuPreloader", null, new c(this));
                return oa1;
            }
            oa1<Drawable> oa12 = new oa1<>(GlobalScope.INSTANCE, null, true, new d(context), 2);
            this.c = oa12;
            return oa12;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final oa1<COUIToolbar> c(Context context, List<Integer> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "menuResId");
        ReentrantLock reentrantLock = this.f3731a;
        reentrantLock.lock();
        try {
            Pair<? extends List<Integer>, oa1<COUIToolbar>> pair = this.b;
            if (pair == null) {
                oa1<COUIToolbar> oa1 = new oa1<>(GlobalScope.INSTANCE, null, true, new dkm(context, this, list), 2);
                this.b = new Pair<>(list, oa1);
                kg8.z("TopMenuPreloader", null, new e(oa1, list));
                return oa1;
            } else if (!Intrinsics.areEqual(pair.getFirst(), list)) {
                pair.getSecond().a();
                oa1<COUIToolbar> oa12 = new oa1<>(GlobalScope.INSTANCE, null, true, new dkm(context, this, list), 2);
                this.b = new Pair<>(list, oa12);
                kg8.z("TopMenuPreloader", null, new f(oa12, list, pair));
                return oa12;
            } else {
                kg8.z("TopMenuPreloader", null, new g(pair, list));
                return pair.getSecond();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
