package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.rb7;
import com.oplus.gallery.business_lib.aiunitdownload.RefuseNextAction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateEntranceHelper.kt */
/* loaded from: classes10.dex */
public final class la extends sve {
    public final Context d;
    public rb7 e;
    public final a f = new a(this);

    /* compiled from: AIEliminateEntranceHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a implements z2a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ la f6677a;

        /* compiled from: AIEliminateEntranceHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.la$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0304a extends Lambda implements Function0<String> {
            public static final C0304a INSTANCE = new C0304a();

            public C0304a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[finish]:isDestroyed";
            }
        }

        /* compiled from: AIEliminateEntranceHelper.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[finish]:isUpdating";
            }
        }

        /* compiled from: AIEliminateEntranceHelper.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ int $alertType;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i) {
                super(0);
                this.$alertType = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[finish]:alertType->" + this.$alertType;
            }
        }

        public a(la laVar) {
            this.f6677a = laVar;
        }

        @Override // com.oplus.aiunit.vision.z2a
        public final void a(int i) {
            la laVar = this.f6677a;
            if (laVar.b) {
                kg8.i("AIEliminateEntranceHelper", C0304a.INSTANCE, 2);
            } else if (ab.g.f) {
                kg8.i("AIEliminateEntranceHelper", b.INSTANCE, 2);
            } else {
                kg8.i("AIEliminateEntranceHelper", new c(i), 2);
                if (i != 200) {
                    switch (i) {
                        case 10:
                        case 11:
                            rb7 rb7 = laVar.e;
                            if (rb7 != null) {
                                rb7.a(RefuseNextAction.ACTION_USE_MAGIC_ELIMINATE);
                                break;
                            }
                            break;
                        case 12:
                            break;
                        default:
                            rb7 rb72 = laVar.e;
                            if (rb72 != null) {
                                rb7.a.a(rb72);
                                break;
                            }
                            break;
                    }
                    laVar.a();
                }
                rb7 rb73 = laVar.e;
                if (rb73 != null) {
                    rb73.b();
                }
                laVar.a();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public la(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = context;
    }
}
