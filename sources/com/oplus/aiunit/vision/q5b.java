package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntelliFuncSwitchHelper.kt */
@SourceDebugExtension({"SMAP\nIntelliFuncSwitchHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelliFuncSwitchHelper.kt\ncom/oplus/gallery/settingpage/IntelliFuncSwitchHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,273:1\n29#2:274\n81#3:275\n*S KotlinDebug\n*F\n+ 1 IntelliFuncSwitchHelper.kt\ncom/oplus/gallery/settingpage/IntelliFuncSwitchHelper\n*L\n151#1:274\n151#1:275\n*E\n"})
/* loaded from: classes10.dex */
public final class q5b {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f8814a;
    public boolean d;
    public Function1<? super Boolean, Unit> h;
    public final Lazy b = LazyKt.lazy(new o5b(this));
    public final Lazy c = LazyKt.lazy(new f5b(this));
    public final Lazy e = LazyKt.lazy(k5b.INSTANCE);
    public final Lazy f = LazyKt.lazy(j5b.INSTANCE);
    public final Lazy g = LazyKt.lazy(n5b.INSTANCE);

    /* compiled from: IntelliFuncSwitchHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ q5b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(q5b q5b, boolean z) {
            super(0);
            this.this$0 = q5b;
            this.$enable = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Function1<? super Boolean, Unit> function1 = this.this$0.h;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(this.$enable));
            }
        }
    }

    /* compiled from: IntelliFuncSwitchHelper.kt */
    @SourceDebugExtension({"SMAP\nIntelliFuncSwitchHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntelliFuncSwitchHelper.kt\ncom/oplus/gallery/settingpage/IntelliFuncSwitchHelper$setIntelliFuncEnable$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,273:1\n29#2:274\n81#3:275\n*S KotlinDebug\n*F\n+ 1 IntelliFuncSwitchHelper.kt\ncom/oplus/gallery/settingpage/IntelliFuncSwitchHelper$setIntelliFuncEnable$2\n*L\n233#1:274\n233#1:275\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $enable;
        final /* synthetic */ q5b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(q5b q5b, boolean z) {
            super(0);
            this.this$0 = q5b;
            this.$enable = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r0v8 */
        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Context applicationContext = this.this$0.f8814a.getApplicationContext();
            Throwable th = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            yla yla = (yla) (galleryApplication != 0 ? galleryApplication.a(yla.class) : th);
            if (yla != null) {
                try {
                    yla.l4(this.$enable);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(yla, th2);
                    }
                }
            }
        }
    }

    public q5b(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        this.f8814a = fragmentActivity;
    }

    public final bi a() {
        return (bi) this.e.getValue();
    }

    public final void b(boolean z) {
        fw4.b(y41.f12395a, new a(this, z));
        fw4.g(null, new b(this, z), 3);
    }
}
