package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.zol;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StorageChain.kt */
/* loaded from: classes9.dex */
public final class kcl {
    public static final ConcurrentHashMap<int[], kcl> b = new ConcurrentHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6259a = new ArrayList();

    /* compiled from: StorageChain.kt */
    @SourceDebugExtension({"SMAP\nStorageChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageChain.kt\ncom/oplus/gallery/framework/abilities/config/interceptor/StorageChain$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n13330#2,2:94\n*S KotlinDebug\n*F\n+ 1 StorageChain.kt\ncom/oplus/gallery/framework/abilities/config/interceptor/StorageChain$Companion\n*L\n76#1:94,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* compiled from: StorageChain.kt */
        /* renamed from: com.oplus.aiunit.vision.kcl$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0289a extends Lambda implements Function1<int[], kcl> {
            final /* synthetic */ m7a $configAbility;
            final /* synthetic */ rq4 $configNode;
            final /* synthetic */ Context $context;
            final /* synthetic */ mkd $nodeData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0289a(Context context, mkd mkd, rq4 rq4, m7a m7a) {
                super(1);
                this.$context = context;
                this.$nodeData = mkd;
                this.$configNode = rq4;
                this.$configAbility = m7a;
            }

            public final kcl invoke(int[] iArr) {
                zol zol;
                zol zol2;
                jle jle;
                jle jle2;
                Intrinsics.checkNotNullParameter(iArr, "it");
                ConcurrentHashMap<int[], kcl> concurrentHashMap = kcl.b;
                Context context = this.$context;
                int[] iArr2 = this.$nodeData.b;
                String b = this.$configNode.b();
                m7a m7a = this.$configAbility;
                kcl kcl = new kcl();
                int i = 0;
                for (int i2 : iArr2) {
                    if (i2 == 1) {
                        kcl.f6259a.add(new dwc());
                    } else if (i2 == 2) {
                        kcl.f6259a.add(new fvb(k2l.d.a(context, b)));
                    } else if (i2 == 4) {
                        ArrayList arrayList = kcl.f6259a;
                        zol.c cVar = zol.b;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (zol.c != null) {
                            zol = zol.c;
                            Intrinsics.checkNotNull(zol, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.config.storage.SystemPropStorage");
                        } else {
                            synchronized (cVar) {
                                if (zol.c == null) {
                                    zol.c = new zol(context);
                                }
                                zol2 = zol.c;
                                Intrinsics.checkNotNull(zol2, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.config.storage.SystemPropStorage");
                            }
                            zol = zol2;
                        }
                        arrayList.add(new fvb(zol));
                    } else if (i2 != 10) {
                        kcl.f6259a.add(new dwc());
                    } else {
                        ArrayList arrayList2 = kcl.f6259a;
                        jle.a aVar = jle.O3;
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(m7a, "configAbility");
                        if (jle.P3 != null) {
                            jle = jle.P3;
                            Intrinsics.checkNotNull(jle, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.config.storage.OtherSystemStorage");
                        } else {
                            synchronized (aVar) {
                                if (jle.P3 == null) {
                                    jle.P3 = new jle(context, m7a);
                                }
                                jle2 = jle.P3;
                                Intrinsics.checkNotNull(jle2, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.config.storage.OtherSystemStorage");
                            }
                            jle = jle2;
                        }
                        arrayList2.add(new fvb(jle));
                    }
                }
                int size = kcl.f6259a.size() - 1;
                while (i < size) {
                    i++;
                    ((hl) kcl.f6259a.get(i)).f5125a = (hl) kcl.f6259a.get(i);
                }
                return kcl;
            }
        }

        public static kcl a(Context context, m7a m7a, rq4 rq4) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(m7a, "configAbility");
            Intrinsics.checkNotNullParameter(rq4, "configNode");
            mkd mkd = rq4.c;
            if (mkd != null) {
                kcl computeIfAbsent = kcl.b.computeIfAbsent(mkd.b, new t35(new C0289a(context, mkd, rq4, m7a), 1));
                Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
                return computeIfAbsent;
            }
            throw new IllegalArgumentException("Not yet supported config group request");
        }
    }

    public final hl a() {
        return (hl) this.f6259a.get(0);
    }
}
