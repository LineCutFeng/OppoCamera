package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;

/* compiled from: Starter.kt */
/* loaded from: classes10.dex */
public abstract class a7l<R> {
    public static WeakReference<Object> b = new WeakReference<>(null);

    /* renamed from: a  reason: collision with root package name */
    public final pkh f1820a;

    /* compiled from: Starter.kt */
    /* loaded from: classes10.dex */
    public static final class b<T extends DialogFragment> extends a7l<T> {
        public final FragmentManager c;
        public final Bundle d;
        public final String e;

        public /* synthetic */ b(FragmentManager fragmentManager, Bundle bundle, pkh pkh, int i) {
            this(fragmentManager, (i & 2) != 0 ? null : bundle, pkh, (String) null);
        }

        public final T a() {
            Class<?> a2;
            T t;
            StringBuilder sb = new StringBuilder("start: ");
            pkh pkh = this.f1820a;
            sb.append(pkh);
            kg8.e("Starter", sb.toString(), null);
            FragmentManager fragmentManager = this.c;
            if (fragmentManager == null || fragmentManager.isStateSaved()) {
                kg8.o("DialogFragmentStarter", "start: postCard<" + pkh + "> , fm is null or isStateSaved, return null", null);
                return null;
            }
            v6j b = u6j.f10683a.b(pkh);
            if (b == null || (a2 = b.a()) == null) {
                kg8.o("DialogFragmentStarter", "start: postCard not found class<" + pkh + Typography.greater, null);
                return null;
            }
            Object create = ga5.f4494a.create(a2);
            if (create instanceof DialogFragment) {
                t = (T) ((DialogFragment) create);
            } else {
                t = null;
            }
            if (t != null) {
                t.setArguments(this.d);
                String str = this.e;
                if (str == null) {
                    str = t.getClass().getName();
                }
                CpuFrequencyManager.a(CpuFrequencyManager.Action.GAME_BOOST_L3, 120);
                s6o.a();
                t.show(fragmentManager, str);
                return t;
            }
            kg8.o("DialogFragmentStarter", "start: postCard<" + pkh + "> class is not DialogFragment", null);
            return null;
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(FragmentManager fragmentManager, Bundle bundle, pkh pkh, String str) {
            super(pkh);
            Intrinsics.checkNotNullParameter(pkh, "postCard");
            this.c = fragmentManager;
            this.d = bundle;
            this.e = str;
        }
    }

    public a7l(pkh pkh) {
        this.f1820a = pkh;
    }

    /* compiled from: Starter.kt */
    @SourceDebugExtension({"SMAP\nStarter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Starter.kt\ncom/oplus/gallery/router_lib/Starter$ActivityStarter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,255:1\n1#2:256\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends a7l<Unit> {
        public final Object c;
        public final Bundle d;
        public final Integer e;
        public Bundle f;
        public final boolean g;
        public final boolean h;
        public final boolean i;
        public final Function1<Intent, Unit> j;

        /* compiled from: Starter.kt */
        /* renamed from: com.oplus.aiunit.vision.a7l$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0082a extends Lambda implements Function0<String> {
            final /* synthetic */ a $this_runCatching;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0082a(a aVar) {
                super(0);
                this.$this_runCatching = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[Starter] isFlexibleStart =" + this.$this_runCatching.g + ", startContext =" + this.$this_runCatching.c + ", requestCode =" + this.$this_runCatching.e;
            }
        }

        public /* synthetic */ a(Object obj, Bundle bundle, pkh pkh, Integer num, Bundle bundle2, boolean z, boolean z2, Function1 function1, int i) {
            this(obj, (i & 2) != 0 ? new Bundle() : bundle, pkh, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : bundle2, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (i & 128) != 0, (i & 256) != 0 ? null : function1);
        }

        public final void a() {
            Object obj;
            Class<?> a2;
            int i;
            StringBuilder sb = new StringBuilder("start: ");
            pkh pkh = this.f1820a;
            sb.append(pkh);
            kg8.e("Starter", sb.toString(), null);
            try {
                Result.Companion companion = Result.Companion;
                Object obj2 = this.c;
                if (obj2 != null) {
                    a7l.b.clear();
                    a7l.b = new WeakReference<>(obj2);
                }
                v6j b = u6j.f10683a.b(pkh);
                if (!(b == null || (a2 = b.a()) == null)) {
                    kg8.i("ActivityStarter", new C0082a(this), 2);
                    if (csd.b(29) && this.g) {
                        ActivityOptions makeBasic = ActivityOptions.makeBasic();
                        Intrinsics.checkNotNullExpressionValue(makeBasic, "makeBasic(...)");
                        Bundle bundle = this.f;
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putBoolean((String) v28.f11074a.getValue(), true);
                        String str = (String) v28.c.getValue();
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        if (ResourceUtils.e(context)) {
                            i = ((Number) v28.d.getValue()).intValue();
                        } else {
                            i = ((Number) v28.e.getValue()).intValue();
                        }
                        bundle.putInt(str, i);
                        bundle.putBoolean((String) v28.f.getValue(), this.h);
                        Unit unit = Unit.INSTANCE;
                        this.f = v28.c(makeBasic, bundle);
                    }
                    boolean z = obj2 instanceof Activity;
                    Integer num = this.e;
                    Function1<Intent, Unit> function1 = this.j;
                    Bundle bundle2 = this.d;
                    if (z) {
                        Intent putExtras = new Intent((Context) obj2, a2).putExtras(bundle2);
                        Intrinsics.checkNotNullExpressionValue(putExtras, "putExtras(...)");
                        if (function1 != null) {
                            function1.invoke(putExtras);
                        }
                        if (num != null) {
                            int intValue = num.intValue();
                            putExtras.putExtra("extraRequestCode", intValue);
                            ((Activity) obj2).startActivityForResult(putExtras, intValue, this.f);
                            num.intValue();
                        } else {
                            ((Activity) obj2).startActivity(putExtras, this.f);
                        }
                        if (!this.i) {
                            ((Activity) obj2).overridePendingTransition(0, 0);
                        }
                    } else if (obj2 instanceof Fragment) {
                        Intent putExtras2 = new Intent(((Fragment) obj2).requireContext(), a2).putExtras(bundle2);
                        Intrinsics.checkNotNullExpressionValue(putExtras2, "putExtras(...)");
                        if (function1 != null) {
                            function1.invoke(putExtras2);
                        }
                        if (num != null) {
                            int intValue2 = num.intValue();
                            putExtras2.putExtra("extraRequestCode", intValue2);
                            ((Fragment) obj2).startActivityForResult(putExtras2, intValue2, this.f);
                            num.intValue();
                        } else {
                            ((Fragment) obj2).startActivity(putExtras2, this.f);
                        }
                    } else if (obj2 instanceof Application) {
                        Intent putExtras3 = new Intent((Context) obj2, a2).putExtras(bundle2);
                        Intrinsics.checkNotNullExpressionValue(putExtras3, "putExtras(...)");
                        putExtras3.setFlags(268435456);
                        if (function1 != null) {
                            function1.invoke(putExtras3);
                        }
                        ((Application) obj2).startActivity(putExtras3);
                    } else {
                        kg8.o("ActivityStarter", "start: startContext<" + obj2 + "> is not one of Activity, Fragment, Application.", null);
                    }
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r11 = Result.m102exceptionOrNullimpl(obj);
            if (r11 != null) {
                kg8.o("ActivityStarter", "[Starter] start failed.", r11);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, Bundle bundle, pkh pkh, Integer num, Bundle bundle2, boolean z, boolean z2, boolean z3, Function1<? super Intent, Unit> function1) {
            super(pkh);
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(pkh, "postCard");
            this.c = obj;
            this.d = bundle;
            this.e = num;
            this.f = bundle2;
            this.g = z;
            this.h = z2;
            this.i = z3;
            this.j = function1;
        }
    }
}
