package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ehm;
import com.oplus.aiunit.vision.syc;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.assets.LivePhotoAsset;
import com.oplus.gallery.cobox.assets.e;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.workflow.ExportMediaType;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.misc.IMediaFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* compiled from: PlaybackSystem.kt */
@SourceDebugExtension({"SMAP\nPlaybackSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackSystem.kt\ncom/oplus/gallery/cobox/systems/playback/PlaybackSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,349:1\n41#2,5:350\n41#2,5:355\n41#2,3:383\n45#2:390\n41#2,5:391\n191#3,2:360\n193#3,2:365\n195#3,2:371\n243#3,8:373\n198#3:382\n372#4,3:362\n375#4,4:367\n1#5:381\n1864#6,3:386\n1045#6:389\n*S KotlinDebug\n*F\n+ 1 PlaybackSystem.kt\ncom/oplus/gallery/cobox/systems/playback/PlaybackSystem\n*L\n183#1:350,5\n208#1:355,5\n236#1:383,3\n236#1:390\n314#1:391,5\n219#1:360,2\n219#1:365,2\n219#1:371,2\n219#1:373,8\n219#1:382\n219#1:362,3\n219#1:367,4\n219#1:381\n239#1:386,3\n280#1:389\n*E\n"})
/* loaded from: classes8.dex */
public final class hdh extends e6l {
    public static final /* synthetic */ KProperty<Object>[] r = {it1.a(hdh.class, "eventExportReply", "getEventExportReply()Lcom/oplus/gallery/cobox/workflow/ExportReply;", 0)};
    public long k;
    public yk7 p;
    public final e54 g = c(adh.INSTANCE);
    public final e54 h = c(odh.INSTANCE);
    public final e54 i = c(cdh.INSTANCE);
    public final e54 j = c(gdh.INSTANCE);
    public final Lazy l = LazyKt.lazy(new pdh(this));
    public final Lazy m = LazyKt.lazy(new bdh(this));
    public final Lazy n = LazyKt.lazy(new edh(this));
    public final Lazy o = LazyKt.lazy(new zch(this));
    public final yfb q = zfb.a(null, new Function1<xi7, Unit>(this) { // from class: com.oplus.aiunit.vision.fdh
        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xi7 xi7) {
            invoke(xi7);
            return Unit.INSTANCE;
        }

        public final void invoke(xi7 xi7) {
            KProperty<Object>[] kPropertyArr = hdh.r;
            uch uch = (uch) ((hdh) this.receiver).l.getValue();
            if (uch != null) {
                uch.reset();
            }
        }
    });

    /* compiled from: PlaybackSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<m9i, Unit> {
        final /* synthetic */ hdh this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(hdh hdh) {
            super(1);
            this.this$0 = hdh;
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
            this.this$0.p = (yk7) mh5.a(m9i, yk7.s);
        }
    }

    /* compiled from: PlaybackSystem.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<sbh, Unit> {
        final /* synthetic */ hdh this$0;

        /* compiled from: PlaybackSystem.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function3<Integer, PlaybackState, ehm, Unit> {
            final /* synthetic */ hdh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(hdh hdh) {
                super(3);
                this.this$0 = hdh;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, PlaybackState playbackState, ehm ehm) {
                invoke(num.intValue(), playbackState, ehm);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, PlaybackState playbackState, ehm ehm) {
                Intrinsics.checkNotNullParameter(playbackState, "state");
                Intrinsics.checkNotNullParameter(ehm, "time");
                ra7 ra7 = (ra7) CollectionsKt___CollectionsKt.elementAtOrNull(this.this$0.g.b, i);
                if (ra7 != null) {
                    hdh hdh = this.this$0;
                    jcc jcc = (jcc) pz9.b(ra7, jcc.l);
                    Intrinsics.checkNotNullParameter(playbackState, "<set-?>");
                    ((kbh) pz9.b(ra7, kbh.g)).b = playbackState;
                    hdh.i(hdh, jcc.b, playbackState, ehm);
                    hdh.i(hdh, jcc.c, playbackState, ehm);
                }
            }
        }

        /* compiled from: PlaybackSystem.kt */
        /* renamed from: com.oplus.aiunit.vision.hdh$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0233b extends Lambda implements Function0<Unit> {
            final /* synthetic */ hdh this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0233b(hdh hdh) {
                super(0);
                this.this$0 = hdh;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                ConcurrentLinkedQueue concurrentLinkedQueue;
                hdh hdh = this.this$0;
                KProperty<Object>[] kPropertyArr = hdh.r;
                xc1 xc1 = (xc1) hdh.m.getValue();
                if (xc1 != null) {
                    xc1.c0();
                }
                ra7 ra7 = (ra7) CollectionsKt.firstOrNull(this.this$0.i.b);
                yc1 yc1 = ra7 != null ? (yc1) pz9.b(ra7, yc1.i) : null;
                if (yc1 != null && (concurrentLinkedQueue = yc1.e) != null) {
                    concurrentLinkedQueue.clear();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hdh hdh) {
            super(1);
            this.this$0 = hdh;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(sbh sbh) {
            invoke(sbh);
            return Unit.INSTANCE;
        }

        public final void invoke(sbh sbh) {
            Intrinsics.checkNotNullParameter(sbh, "$this$config");
            sbh.a(new a(this.this$0));
            sbh.b(new C0233b(this.this$0));
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PlaybackSystem.kt\ncom/oplus/gallery/cobox/systems/playback/PlaybackSystem\n*L\n1#1,328:1\n281#2,4:329\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int i = ((ya8) t).d.e;
            int i2 = Integer.MAX_VALUE;
            if (i == -1) {
                i = Integer.MAX_VALUE;
            }
            Integer valueOf = Integer.valueOf(i);
            int i3 = ((ya8) t2).d.e;
            if (i3 != -1) {
                i2 = i3;
            }
            return ComparisonsKt.compareValues(valueOf, Integer.valueOf(i2));
        }
    }

    /* compiled from: PlaybackSystem.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ xc1 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(xc1 xc1) {
            super(0);
            this.$it = xc1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ehm position = this.$it.getPosition();
            return "[tryUpdateAudioPosition] audio pts:" + position;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hdh() {
        super("playback", ych.INSTANCE);
        Intrinsics.checkNotNullParameter("playback", "name");
    }

    public static final void i(hdh hdh, b71 b71, PlaybackState playbackState, ehm ehm) {
        b71 b712;
        hdh.getClass();
        if (b71 != null) {
            b712 = c71.c(b71);
        } else {
            b712 = null;
        }
        boolean z = b712 instanceof e;
        ehm.b bVar = ehm.b.f3695a;
        if (z) {
            if (playbackState == PlaybackState.Pause) {
                e eVar = (e) b712;
                xa8 c2 = eVar.c();
                if (c2 != null) {
                    jhm jhm = hhm.f5082a;
                    c2.e(new ghm(0));
                }
                xa8 h = eVar.h();
                if (h != null) {
                    jhm jhm2 = hhm.f5082a;
                    h.e(new ghm(0));
                }
            } else if (!Intrinsics.areEqual(ehm, bVar)) {
                e eVar2 = (e) b712;
                xa8 c3 = eVar2.c();
                if (c3 != null) {
                    c3.e(ehm);
                }
                xa8 h2 = eVar2.h();
                if (h2 != null) {
                    h2.e(ehm);
                }
            }
        } else if (!(b712 instanceof LivePhotoAsset)) {
        } else {
            if (playbackState == PlaybackState.Pause) {
                LivePhotoAsset livePhotoAsset = (LivePhotoAsset) b712;
                xa8 c4 = livePhotoAsset.c();
                if (c4 != null) {
                    jhm jhm3 = hhm.f5082a;
                    c4.e(new ghm(0));
                }
                xa8 h3 = livePhotoAsset.h();
                if (h3 != null) {
                    jhm jhm4 = hhm.f5082a;
                    h3.e(new ghm(0));
                }
                LivePhotoAsset.ContentBlock contentBlock = LivePhotoAsset.ContentBlock.Cover;
                Intrinsics.checkNotNullParameter(contentBlock, "<set-?>");
                livePhotoAsset.p = contentBlock;
                return;
            }
            LivePhotoAsset livePhotoAsset2 = (LivePhotoAsset) b712;
            LivePhotoAsset.ContentBlock contentBlock2 = LivePhotoAsset.ContentBlock.Content;
            livePhotoAsset2.getClass();
            Intrinsics.checkNotNullParameter(contentBlock2, "<set-?>");
            livePhotoAsset2.p = contentBlock2;
            if (!Intrinsics.areEqual(ehm, bVar)) {
                xa8 c5 = livePhotoAsset2.c();
                if (c5 != null) {
                    c5.e(ehm);
                }
                xa8 h4 = livePhotoAsset2.h();
                if (h4 != null) {
                    h4.e(ehm);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void e(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.e(y06, uol);
        this.g.c(n9i.INSTANCE);
        this.h.c(n9i.INSTANCE);
        this.i.c(n9i.INSTANCE);
        this.j.c(new a(this));
        uch uch = (uch) this.l.getValue();
        if (uch != null) {
            uch.V(new b(this));
        }
    }

    @Override // com.oplus.aiunit.vision.e6l, com.oplus.aiunit.vision.a16
    public final void f() {
        super.f();
        this.g.d();
        this.h.d();
        this.i.d();
        this.j.d();
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x0152 A[Catch: all -> 0x0161, TRY_LEAVE, TryCatch #2 {all -> 0x0161, blocks: (B:3:0x0017, B:5:0x0024, B:7:0x0028, B:9:0x003e, B:11:0x0048, B:14:0x0055, B:17:0x005e, B:19:0x0062, B:22:0x006b, B:24:0x0077, B:27:0x0084, B:30:0x008d, B:32:0x0097, B:35:0x00a4, B:38:0x00ad, B:40:0x00c6, B:42:0x00d3, B:44:0x00d9, B:62:0x013d, B:65:0x0152, B:68:0x015b, B:45:0x00de, B:48:0x00e8, B:49:0x00f7, B:51:0x0101, B:53:0x010b, B:55:0x0113, B:58:0x0118, B:60:0x011c, B:61:0x0133, B:39:0x00b9), top: B:74:0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x015b A[Catch: all -> 0x0161, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0161, blocks: (B:3:0x0017, B:5:0x0024, B:7:0x0028, B:9:0x003e, B:11:0x0048, B:14:0x0055, B:17:0x005e, B:19:0x0062, B:22:0x006b, B:24:0x0077, B:27:0x0084, B:30:0x008d, B:32:0x0097, B:35:0x00a4, B:38:0x00ad, B:40:0x00c6, B:42:0x00d3, B:44:0x00d9, B:62:0x013d, B:65:0x0152, B:68:0x015b, B:45:0x00de, B:48:0x00e8, B:49:0x00f7, B:51:0x0101, B:53:0x010b, B:55:0x0113, B:58:0x0118, B:60:0x011c, B:61:0x0133, B:39:0x00b9), top: B:74:0x0017 }] */
    @Override // com.oplus.aiunit.vision.e6l
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(com.oplus.aiunit.vision.e54 r20, long r21) {
        /*
        // Method dump skipped, instructions count: 358
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hdh.h(com.oplus.aiunit.vision.e54, long):void");
    }

    public final ya8 j(zhc zhc, kbh kbh, ExportMediaType exportMediaType, int i) {
        ghm ghm;
        MediaType mediaType;
        long j;
        Long l = null;
        if (zhc == null) {
            cj.a("PlaybackSystem", ddh.INSTANCE);
            return null;
        } else if (zhc.getOptions().b()) {
            return null;
        } else {
            Intrinsics.checkNotNullParameter(zhc, "<this>");
            qyc metadata = zhc.getMetadata();
            if (metadata != null) {
                Intrinsics.checkNotNullParameter(metadata, TtmlNode.TAG_METADATA);
                Object a2 = metadata.a("media-type");
                if (a2 instanceof MediaType) {
                    mediaType = (MediaType) a2;
                } else {
                    mediaType = null;
                }
                if (mediaType == null) {
                    mediaType = MediaType.UNKNOWN;
                }
                int i2 = syc.a.f10135a[mediaType.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    Object a3 = metadata.a(IMediaFormat.KEY_DURATION);
                    if (a3 instanceof Long) {
                        l = (Long) a3;
                    }
                    if (l != null) {
                        j = l.longValue();
                        jhm jhm = hhm.f5082a;
                        ghm = new ghm(j);
                    }
                    j = 0;
                    jhm jhm = hhm.f5082a;
                    ghm = new ghm(j);
                } else {
                    if (!(i2 == 3 || i2 == 4)) {
                        if (i2 == 5) {
                            jhm a4 = syc.a(metadata);
                            ehm ehm = a4.b;
                            ehm ehm2 = a4.f5505a;
                            if (ehm.q1(ehm2) > 0) {
                                j = ehm.u2() - ehm2.u2();
                                jhm jhm = hhm.f5082a;
                                ghm = new ghm(j);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    j = 0;
                    jhm jhm = hhm.f5082a;
                    ghm = new ghm(j);
                }
            } else {
                jhm jhm2 = hhm.f5082a;
                ghm = new ghm(0);
            }
            if (zhc.j() >= 0) {
                this.k = zhc.j() + this.k;
            }
            return new ya8(ghm, ghm, ghm, kbh, exportMediaType, i, zhc.hashCode());
        }
    }

    public final List<ya8> k() {
        b71 b71;
        gj.a("PlaybackSystem.playback.queryFrameProviders");
        try {
            ArrayList arrayList = new ArrayList();
            this.k = 0;
            int i = 0;
            for (Object obj : this.g.b) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ra7 ra7 = (ra7) obj;
                kbh kbh = (kbh) pz9.b(ra7, kbh.g);
                b71 b712 = ((jcc) pz9.b(ra7, jcc.l)).b;
                zhc zhc = null;
                if (b712 != null) {
                    b71 = c71.c(b712);
                } else {
                    b71 = null;
                }
                if (b71 instanceof e) {
                    b71 c2 = c71.c(b71);
                    if (c2 instanceof e) {
                        zhc = (e) c2;
                    }
                    ya8 j = j(zhc, kbh, ExportMediaType.AUTO, i);
                    if (j != null) {
                        arrayList.add(j);
                    }
                } else if (b71 instanceof LivePhotoAsset) {
                    b71 c3 = c71.c(b71);
                    if (c3 instanceof LivePhotoAsset) {
                        zhc = (LivePhotoAsset) c3;
                    }
                    ya8 j2 = j(zhc, kbh, ExportMediaType.LIVEPHOTO, i);
                    if (j2 != null) {
                        arrayList.add(j2);
                    }
                } else if (b71 instanceof com.oplus.gallery.cobox.assets.c) {
                    b71 c4 = c71.c(b71);
                    if (c4 instanceof com.oplus.gallery.cobox.assets.c) {
                        zhc = (com.oplus.gallery.cobox.assets.c) c4;
                    }
                    ya8 j3 = j(zhc, kbh, ExportMediaType.IMAGE, i);
                    if (j3 != null) {
                        arrayList.add(j3);
                    }
                }
                i = i2;
            }
            return CollectionsKt.sortedWith(arrayList, new c());
        } finally {
            gj.c();
        }
    }

    public final void l(yc1 yc1) {
        gj.a("PlaybackSystem.playback.updateAudioPosition");
        try {
            xc1 xc1 = (xc1) this.m.getValue();
            if (xc1 != null) {
                ehm position = xc1.getPosition();
                Intrinsics.checkNotNullParameter(position, "<set-?>");
                yc1.f = position;
                cj.a("PlaybackSystem", new d(xc1));
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }
}
