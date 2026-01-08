package com.oplus.aiunit.vision;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ResourceKeyFactory.kt */
@SourceDebugExtension({"SMAP\nResourceKeyFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceKeyFactory.kt\ncom/oplus/gallery/framework/abilities/resourcing/key/ResourceKeyFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
/* loaded from: classes9.dex */
public final class txi {

    /* compiled from: ResourceKeyFactory.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createHdrResourceKey]cannot create key , cause mediaItem not original or contentUri is null , mediaItem : " + this.$mediaItem + " , localFileStatus : " + this.$mediaItem.D();
        }
    }

    @JvmStatic
    public static final sxi a(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        if (qlc.D() == 8 && qlc.e() != null) {
            return b(vlc.z(qlc));
        }
        kg8.H("ResourceKeyFactory", 3, new a(qlc));
        return null;
    }

    @JvmStatic
    public static final sxi b(qlc qlc) {
        sxi swb;
        if (qlc == null) {
            return null;
        }
        try {
            if (qlc instanceof uvb) {
                swb = new swb((qwb) qlc);
            } else if (qlc instanceof lxb) {
                swb = new swb((qwb) qlc);
            } else if (qlc instanceof pad) {
                swb = new rad((pad) qlc);
            } else if (qlc instanceof i7n) {
                swb = new s7n((cy1) qlc);
            } else if (qlc instanceof x7n) {
                swb = new s7n((cy1) qlc);
            } else if (qlc instanceof nik) {
                swb = new qik((nik) qlc);
            } else if (qlc instanceof djk) {
                swb = new fjk((djk) qlc);
            } else if (qlc instanceof co7) {
                swb = new ho7((co7) qlc);
            } else if (qlc instanceof a0n) {
                swb = new swb((qwb) qlc);
            } else {
                kg8.o("ResourceKeyFactory", "createResourceKey ".concat(qlc.getClass().getName()), null);
                return null;
            }
            return swb;
        } catch (IllegalArgumentException e) {
            kg8.o("ResourceKeyFactory", "Exception when create resource key " + e.getMessage(), null);
            return null;
        }
    }

    public static uwb c(qlc qlc, String str, int i, int i2) {
        boolean z;
        qwb qwb = null;
        if ((i2 & 1) != 0) {
            qlc = null;
        }
        if ((i2 & 2) != 0) {
            str = "default";
        }
        if ((i2 & 4) != 0) {
            i = -1;
        }
        Intrinsics.checkNotNullParameter(str, "uniqueScopeToken");
        boolean z2 = true;
        if (qlc instanceof uvb) {
            z = true;
        } else {
            z = qlc instanceof lxb;
        }
        if (!z && qlc != null) {
            z2 = false;
        }
        if (z2) {
            if (qlc instanceof qwb) {
                qwb = (qwb) qlc;
            }
            return new uwb(str, i, qwb);
        }
        kg8.o("ResourceKeyFactory", "createXqipResourceKey ".concat(qlc.getClass().getName()), null);
        return null;
    }
}
