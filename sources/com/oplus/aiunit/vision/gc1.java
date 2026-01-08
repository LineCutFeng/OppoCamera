package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ehm;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.afx.AudioFrameBuffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AudioMixSystem.kt */
@SourceDebugExtension({"SMAP\nAudioMixSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioMixSystem.kt\ncom/oplus/gallery/cobox/systems/audiomix/AudioMixSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n41#2,5:241\n191#3,2:246\n193#3,2:251\n195#3,2:257\n243#3,8:259\n198#3:268\n372#4,3:248\n375#4,4:253\n1#5:267\n1855#6,2:269\n*S KotlinDebug\n*F\n+ 1 AudioMixSystem.kt\ncom/oplus/gallery/cobox/systems/audiomix/AudioMixSystem\n*L\n114#1:241,5\n135#1:246,2\n135#1:251,2\n135#1:257,2\n135#1:259,8\n135#1:268\n135#1:248,3\n135#1:253,4\n135#1:267\n147#1:269,2\n*E\n"})
/* loaded from: classes8.dex */
public final class gc1 extends e6l {
    public int g;
    public int h;
    public int i;
    public byte[] j;
    public gch o;
    public final Lazy k = LazyKt.lazy(new hc1(this));
    public final e54 l = c(dc1.INSTANCE);
    public final e54 m = c(fc1.INSTANCE);
    public final e54 n = c(kc1.INSTANCE);
    public final Lazy p = LazyKt.lazy(new ec1(this));
    public final Lazy q = LazyKt.lazy(new lc1(this));

    /* compiled from: AudioMixSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkMixConfigIfNeed] create audio sink";
        }
    }

    /* compiled from: AudioMixSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ gc1 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gc1 gc1) {
            super(1);
            this.this$0 = gc1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(m9i m9i) {
            invoke(m9i);
            return Unit.INSTANCE;
        }

        public final void invoke(m9i m9i) {
            Intrinsics.checkNotNullParameter(m9i, AIAskManager.KEY_QUERY);
            this.this$0.o = (gch) mh5.a(m9i, gch.g);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gc1() {
        super("audiomix", cc1.INSTANCE);
        Intrinsics.checkNotNullParameter("audiomix", "name");
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void e(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.e(y06, uol);
        this.l.c(n9i.INSTANCE);
        this.m.c(n9i.INSTANCE);
        this.n.c(new b(this));
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void f() {
        super.f();
        this.l.d();
        this.m.d();
        this.n.d();
        bc1 bc1 = (bc1) this.p.getValue();
        if (bc1 != null) {
            bc1.release();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0069 A[Catch: all -> 0x0145, TryCatch #2 {all -> 0x0145, blocks: (B:3:0x0013, B:5:0x002a, B:8:0x0036, B:13:0x0047, B:15:0x0055, B:17:0x005b, B:19:0x0060, B:24:0x0069, B:26:0x007d, B:31:0x0086, B:32:0x0089, B:34:0x008f, B:37:0x009e, B:38:0x00bc, B:40:0x00c9, B:42:0x00cf, B:60:0x0134, B:61:0x013f, B:43:0x00d4, B:46:0x00de, B:47:0x00ed, B:49:0x00f7, B:51:0x0101, B:53:0x0109, B:56:0x010e, B:58:0x0112, B:59:0x012a), top: B:67:0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00de A[Catch: all -> 0x0128, TRY_ENTER, TryCatch #2 {all -> 0x0145, blocks: (B:3:0x0013, B:5:0x002a, B:8:0x0036, B:13:0x0047, B:15:0x0055, B:17:0x005b, B:19:0x0060, B:24:0x0069, B:26:0x007d, B:31:0x0086, B:32:0x0089, B:34:0x008f, B:37:0x009e, B:38:0x00bc, B:40:0x00c9, B:42:0x00cf, B:60:0x0134, B:61:0x013f, B:43:0x00d4, B:46:0x00de, B:47:0x00ed, B:49:0x00f7, B:51:0x0101, B:53:0x0109, B:56:0x010e, B:58:0x0112, B:59:0x012a), top: B:67:0x0013 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00f7 A[Catch: all -> 0x0128, TryCatch #2 {all -> 0x0145, blocks: (B:3:0x0013, B:5:0x002a, B:8:0x0036, B:13:0x0047, B:15:0x0055, B:17:0x005b, B:19:0x0060, B:24:0x0069, B:26:0x007d, B:31:0x0086, B:32:0x0089, B:34:0x008f, B:37:0x009e, B:38:0x00bc, B:40:0x00c9, B:42:0x00cf, B:60:0x0134, B:61:0x013f, B:43:0x00d4, B:46:0x00de, B:47:0x00ed, B:49:0x00f7, B:51:0x0101, B:53:0x0109, B:56:0x010e, B:58:0x0112, B:59:0x012a), top: B:67:0x0013 }] */
    @Override // com.oplus.aiunit.vision.e6l
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(com.oplus.aiunit.vision.e54 r19, long r20) {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gc1.h(com.oplus.aiunit.vision.e54, long):void");
    }

    public final void i(yc1 yc1) {
        if (this.g != yc1.b || this.h != yc1.d || this.i != yc1.c) {
            cj.g("AudioMixSystem", null, a.INSTANCE);
            this.g = yc1.b;
            this.h = yc1.d;
            this.i = yc1.c;
            bc1 bc1 = (bc1) this.p.getValue();
            if (bc1 != null) {
                bc1.z0(this.g, this.h, this.i);
            }
        }
    }

    public final ArrayList j(yc1 yc1) {
        xam xam;
        ArrayList<lc3> a2;
        b71 b71;
        yhc yhc;
        xa8 h;
        hb1 hb1;
        ByteBuffer duplicate;
        ArrayList arrayList = new ArrayList();
        if (!(((tch) this.q.getValue()) == null || (xam = yc1.g) == null || (a2 = xam.a()) == null)) {
            for (lc3 lc3 : a2) {
                ra7 ra7 = (ra7) CollectionsKt___CollectionsKt.elementAtOrNull(this.l.b, lc3.b());
                if (ra7 != null) {
                    b71 b712 = ((jcc) pz9.b(ra7, jcc.l)).b;
                    AudioFrameBuffer audioFrameBuffer = null;
                    if (b712 != null) {
                        b71 = c71.c(b712);
                    } else {
                        b71 = null;
                    }
                    if (b71 instanceof yhc) {
                        yhc = (yhc) b71;
                    } else {
                        yhc = null;
                    }
                    if (!(yhc == null || (h = yhc.h()) == null)) {
                        w58<?> a3 = h.a(ehm.c.f3696a);
                        if (a3 instanceof hb1) {
                            hb1 = (hb1) a3;
                        } else {
                            hb1 = null;
                        }
                        if (hb1 != null) {
                            int size = hb1.getSize();
                            if (size <= 0) {
                                cj.g("AudioMixSystem", null, new ic1(size));
                            } else {
                                ByteBuffer allocateDirect = ByteBuffer.allocateDirect(size);
                                ByteBuffer content = hb1.mo83getContent();
                                if (!(content == null || (duplicate = content.duplicate()) == null)) {
                                    Intrinsics.checkNotNull(duplicate);
                                    duplicate.position(0);
                                    allocateDirect.put(duplicate);
                                }
                                allocateDirect.flip();
                                int i = this.g;
                                int i2 = this.i;
                                int i3 = this.h;
                                Intrinsics.checkNotNull(allocateDirect);
                                audioFrameBuffer = new AudioFrameBuffer(i, i2, i3, 0, allocateDirect, false, 32, null);
                            }
                        }
                        if (audioFrameBuffer != null) {
                            arrayList.add(audioFrameBuffer);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
