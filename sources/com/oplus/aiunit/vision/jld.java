package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.aiunit.vision.a3a;
import com.oplus.aiunit.vision.ofi;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NormalEliminateEntranceHelper.kt */
/* loaded from: classes10.dex */
public final class jld {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5944a;
    public rb7 d;
    public boolean e;
    public wn0<Bundle> g;
    public boolean h;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public final vn0<Bundle> c = new vn0<>(new Bundle());
    public final lt5 f = new lt5();
    public final a i = new a(this);

    /* compiled from: NormalEliminateEntranceHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a implements z2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ jld f5945a;

        public a(jld jld) {
            this.f5945a = jld;
        }

        @Override // com.oplus.aiunit.vision.z2a
        public final void a(int i) {
            boolean z;
            boolean z2;
            jld jld = this.f5945a;
            if (jld.e) {
                kg8.e("NormalEliminateEntranceHelper", "[finish]:isDestoryed", null);
                return;
            }
            sum.a("[finish]:alertType->", i, "NormalEliminateEntranceHelper", null);
            boolean z3 = false;
            vn0<Bundle> vn0 = jld.c;
            if (i != 200) {
                switch (i) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        boolean c = jld.b().c();
                        if (i == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Pair<Boolean, Boolean> a2 = jld.b().a(z2);
                        boolean booleanValue = a2.component1().booleanValue();
                        if (!a2.component2().booleanValue() || jld.h) {
                            if (c && booleanValue) {
                                z3 = true;
                            }
                            if (!z3) {
                                rb7 rb7 = jld.d;
                                if (rb7 != null) {
                                    rb7.a(null);
                                    break;
                                }
                            } else {
                                rb7 rb72 = jld.d;
                                if (rb72 != null) {
                                    rb72.b();
                                    break;
                                }
                            }
                        } else {
                            jld.h = true;
                            rb7 rb73 = jld.d;
                            if (rb73 != null) {
                                rb73.c();
                                return;
                            }
                            return;
                        }
                        break;
                    default:
                        rb7 rb74 = jld.d;
                        if (rb74 != null) {
                            rb74.a(null);
                            break;
                        }
                        break;
                }
            } else {
                if (vn0.b == 7) {
                    z = true;
                } else {
                    z = false;
                }
                kg8.e("NormalEliminateEntranceHelper", "[finish]:alertType->" + i + ",isUpgradeModel->" + z, null);
                if (z || jld.b().a(false).getFirst().booleanValue()) {
                    rb7 rb75 = jld.d;
                    if (rb75 != null) {
                        rb75.b();
                    }
                } else {
                    rb7 rb76 = jld.d;
                    if (rb76 != null) {
                        rb76.a(null);
                    }
                }
            }
            k3c.a(new StringBuilder("[destroy]:isDestroyed->"), jld.e, "NormalEliminateEntranceHelper", null);
            if (!jld.e) {
                wn0<Bundle> wn0 = jld.g;
                if (wn0 != null) {
                    a3a.a<Bundle> aVar = wn0.b;
                    if (aVar != null) {
                        aVar.destroy();
                    }
                    wn0.b = null;
                }
                jld.b().g(jld.f);
                y2a y2a = vn0.c;
                if (y2a != null) {
                    y2a.dismiss();
                }
                vn0.c = null;
                jld.e = true;
            }
        }
    }

    /* compiled from: NormalEliminateEntranceHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<s2c> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final s2c invoke() {
            return new s2c();
        }
    }

    public jld(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5944a = context;
    }

    public final void a(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        ofi.a aVar = new ofi.a();
        Intrinsics.checkNotNullParameter(aVar, "alertChainBuilder");
        wn0<Bundle> wn0 = new wn0<>(aVar);
        Context context = this.f5944a;
        wn0.a(new sxa(context, size));
        wn0.a(new cnh(context, b()));
        wn0.a(new wwh(context, R$string.authorizing_request_server_update_and_download_statement));
        wn0.a(new bid(this.f5944a, com.oplus.gallery.photoeditor.R$string.picture3d_authorizing_request_network_eliminate_pen, 0, null, 12));
        wn0.a(new fkd(context));
        wn0.a(new d47(context, b()));
        wn0.a(new j1d(context, com.oplus.gallery.photoeditor.R$string.picture3d_eliminate_pen_mobile_dialog_title, com.oplus.gallery.photoeditor.R$string.picture3d_ai_filter_mobile_dialog_negative, com.oplus.gallery.photoeditor.R$string.picture3d_ai_filter_mobile_dialog_positive));
        o9a b2 = b();
        kld kld = new kld(this, size);
        lt5 lt5 = this.f;
        wn0.a(new q17(context, b2, lt5, kld));
        wn0.a(new s17(context, b(), lt5));
        this.g = wn0;
        wn0.c(this.i);
        this.e = false;
        wn0.b(this.c);
    }

    public final o9a b() {
        return (o9a) this.b.getValue();
    }
}
