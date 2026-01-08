package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsBeatDetection;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MeicamMusicBeatDetection.kt */
@SourceDebugExtension({"SMAP\nMeicamMusicBeatDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeicamMusicBeatDetection.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/beat/MeicamMusicBeatDetection\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,126:1\n17#2,6:127\n*S KotlinDebug\n*F\n+ 1 MeicamMusicBeatDetection.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/beat/MeicamMusicBeatDetection\n*L\n93#1:127,6\n*E\n"})
/* loaded from: classes11.dex */
public final class mqc implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f7284a = LazyKt.lazy(new c(this));
    public final Lazy b = LazyKt.lazy(new b(this));
    public a c;

    /* compiled from: MeicamMusicBeatDetection.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void a(ArrayList arrayList, ArrayList arrayList2);

        void b();
    }

    /* compiled from: MeicamMusicBeatDetection.kt */
    @SourceDebugExtension({"SMAP\nMeicamMusicBeatDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeicamMusicBeatDetection.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/beat/MeicamMusicBeatDetection$beatDetection$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<NvsBeatDetection> {
        final /* synthetic */ mqc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mqc mqc) {
            super(0);
            this.this$0 = mqc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final NvsBeatDetection invoke() {
            NvsBeatDetection init = NvsBeatDetection.init(0);
            init.setBeatDetectionCallback((c.a) this.this$0.f7284a.getValue());
            return init;
        }
    }

    /* compiled from: MeicamMusicBeatDetection.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<a> {
        final /* synthetic */ mqc this$0;

        /* compiled from: MeicamMusicBeatDetection.kt */
        @SourceDebugExtension({"SMAP\nMeicamMusicBeatDetection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeicamMusicBeatDetection.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/beat/MeicamMusicBeatDetection$nvsBeatCallback$2$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,126:1\n46#2,3:127\n46#2,3:130\n*S KotlinDebug\n*F\n+ 1 MeicamMusicBeatDetection.kt\ncom/oplus/gallery/videoeditorpage/abilities/editengine/meicam/beat/MeicamMusicBeatDetection$nvsBeatCallback$2$1\n*L\n39#1:127,3\n46#1:130,3\n*E\n"})
        /* loaded from: classes11.dex */
        public static final class a implements NvsBeatDetection.BeatDetectionCallback {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ mqc f7285a;

            public a(mqc mqc) {
                this.f7285a = mqc;
            }

            @Override // com.meicam.sdk.NvsBeatDetection.BeatDetectionCallback
            public final void onBeatDetectionFinished(ArrayList<Long> arrayList, ArrayList<Long> arrayList2, int i) {
                Integer num;
                a aVar = this.f7285a.c;
                Integer num2 = null;
                if (aVar == null) {
                    kg8.K("MeicamMusicBeatDetection", "getOrLog: [onBeatDetectionFinished],beatCallback is null.", null);
                    aVar = null;
                }
                if (aVar != null) {
                    aVar.a(arrayList, arrayList2);
                }
                StringBuilder a2 = be8.a("[onBeatDetectionFinished], errorType=", i, ", rhythmPoints=");
                if (arrayList != null) {
                    num = Integer.valueOf(arrayList.size());
                } else {
                    num = null;
                }
                a2.append(num);
                a2.append(", beats=");
                if (arrayList2 != null) {
                    num2 = Integer.valueOf(arrayList2.size());
                }
                a2.append(num2);
                kg8.b("MeicamMusicBeatDetection", 3, a2.toString());
            }

            @Override // com.meicam.sdk.NvsBeatDetection.BeatDetectionCallback
            public final void onBeatDetectionProgress(float f) {
                a aVar = this.f7285a.c;
                if (aVar == null) {
                    kg8.K("MeicamMusicBeatDetection", "getOrLog: [onBeatDetectionProgress],beatCallback is null.", null);
                    aVar = null;
                }
                if (aVar != null) {
                    aVar.b();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(mqc mqc) {
            super(0);
            this.this$0 = mqc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        release();
    }

    public final void release() {
        long currentTimeMillis = System.currentTimeMillis();
        ((NvsBeatDetection) this.b.getValue()).setBeatDetectionCallback(null);
        NvsBeatDetection.close();
        this.c = null;
        vp1.d("release, costTime=", System.currentTimeMillis() - currentTimeMillis, "MeicamMusicBeatDetection", 3);
    }
}
