package com.oplus.gallery.videoeditorpage.video.business.music.beat;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIRotatingDialogBuilder;
import com.meicam.sdk.NvsBeatDetection;
import com.meicam.sdk.NvsUtils;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lm6;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.mqc;
import com.oplus.aiunit.vision.t3a;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.WaveformDataCacheManager;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.waveform.ui.InternalWaveformView;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicTrackMenuBeatLayoutBinding;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

/* compiled from: EditorMusicTrackBeatState.kt */
@SourceDebugExtension({"SMAP\nEditorMusicTrackBeatState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorMusicTrackBeatState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/beat/EditorMusicTrackBeatState\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,377:1\n46#2,3:378\n1747#3,3:381\n1855#3,2:384\n1#4:386\n17#5,6:387\n*S KotlinDebug\n*F\n+ 1 EditorMusicTrackBeatState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/beat/EditorMusicTrackBeatState\n*L\n90#1:378,3\n127#1:381,3\n184#1:384,2\n308#1:387,6\n*E\n"})
/* loaded from: classes11.dex */
public final class a extends du6<EditorMusicTrackBeatUIController> implements EditorMusicTrackBeatUIController.a, EditorMusicTrackBeatUIController.b {
    public static final /* synthetic */ int E = 0;
    public ArrayList<Long> A;
    public ArrayList<Long> B;
    public int C;
    public Runnable D;
    public final t3a w;
    public final Handler x = new Handler(Looper.getMainLooper());
    public final Lazy y = LazyKt.lazy(C1040a.INSTANCE);
    public AlertDialog z;

    /* compiled from: EditorMusicTrackBeatState.kt */
    /* renamed from: com.oplus.gallery.videoeditorpage.video.business.music.beat.a$a  reason: collision with other inner class name */
    /* loaded from: classes11.dex */
    public static final class C1040a extends Lambda implements Function0<mqc> {
        public static final C1040a INSTANCE = new C1040a();

        public C1040a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final mqc invoke() {
            return new mqc();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, EditorControlView editorControlView, t3a t3a) {
        super("EditorMusicTrackBeatState", context, editorControlView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.w = t3a;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController.a
    public final void B(int i, boolean z) {
        boolean z2;
        AlertDialog alertDialog;
        AlertDialog alertDialog2 = this.z;
        if (alertDialog2 == null || !alertDialog2.isShowing()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            AlertDialog alertDialog3 = null;
            t3a t3a = this.w;
            if (t3a == null) {
                kg8.l("EditorMusicTrackBeatState", 3, "onBeatTypeChanged: current clip is null", null);
                return;
            }
            this.f.n0();
            if (i == 0) {
                ArrayList<Long> y = t3a.y(i);
                if (z && y != null) {
                    y.clear();
                }
                t3a.l(i, y);
                EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) this.f3646a;
                if (editorMusicTrackBeatUIController != null) {
                    editorMusicTrackBeatUIController.o0(i, y);
                }
            } else if (i == 1 || i == 2) {
                if (this.z == null) {
                    Context context = this.b;
                    if (context != null) {
                        COUIRotatingDialogBuilder cOUIRotatingDialogBuilder = new COUIRotatingDialogBuilder(context, context.getString(R$string.common_msg_loading));
                        cOUIRotatingDialogBuilder.setBlurBackgroundWindow(false);
                        alertDialog = cOUIRotatingDialogBuilder.show();
                        alertDialog.setCanceledOnTouchOutside(false);
                        alertDialog.setCancelable(false);
                    } else {
                        alertDialog = null;
                    }
                    if (alertDialog != null) {
                        this.z = alertDialog;
                    }
                }
                Lazy lazy = this.y;
                mqc mqc = (mqc) lazy.getValue();
                b bVar = new b(t3a, i, this);
                mqc.getClass();
                Intrinsics.checkNotNullParameter(bVar, Constants.METHOD_CALLBACK);
                mqc.c = bVar;
                long currentTimeMillis = System.currentTimeMillis();
                mqc mqc2 = (mqc) lazy.getValue();
                String filePath = t3a.getFilePath();
                Intrinsics.checkNotNullExpressionValue(filePath, "getFilePath(...)");
                mqc2.getClass();
                Intrinsics.checkNotNullParameter(filePath, "inputFilePath");
                if (((NvsBeatDetection) mqc2.b.getValue()).startDetect(filePath, 200)) {
                    AlertDialog alertDialog4 = this.z;
                    if (alertDialog4 != null) {
                        if (!alertDialog4.isShowing()) {
                            alertDialog3 = alertDialog4;
                        }
                        if (alertDialog3 != null) {
                            alertDialog3.show();
                        }
                    }
                } else {
                    kg8.l("EditorMusicTrackBeatState", 3, "[onBeatTypeChanged] startDetect: fail", null);
                }
                kg8.b("EditorMusicTrackBeatState", 3, "[onBeatTypeChanged] cost= " + (System.currentTimeMillis() - currentTimeMillis) + " , beatType=" + i);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        Integer num;
        super.N();
        StringBuilder sb = new StringBuilder("[clickCancel] ");
        sb.append(this.C);
        sb.append(", rhythmBeatArray.size=");
        ArrayList<Long> arrayList = this.A;
        Integer num2 = null;
        if (arrayList != null) {
            num = Integer.valueOf(arrayList.size());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", closeBeatArray.size=");
        ArrayList<Long> arrayList2 = this.B;
        if (arrayList2 != null) {
            num2 = Integer.valueOf(arrayList2.size());
        }
        sb.append(num2);
        kg8.b("EditorMusicTrackBeatState", 3, sb.toString());
        t3a t3a = this.w;
        if (t3a == null) {
            return;
        }
        if (this.C == 0) {
            t3a.l(1, this.A);
            t3a.l(this.C, this.B);
            return;
        }
        t3a.l(0, this.B);
        t3a.l(this.C, this.A);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        Boolean bool;
        boolean z;
        super.O();
        t3a t3a = this.w;
        if (t3a != null) {
            ArrayList<Long> l0 = t3a.l0();
            if (l0 != null) {
                Intrinsics.checkNotNull(l0);
                boolean z2 = false;
                if (!l0.isEmpty()) {
                    Iterator<T> it = l0.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            if (l != null && l.longValue() == 0) {
                                z = false;
                                continue;
                            } else {
                                z = true;
                                continue;
                            }
                            if (z) {
                                z2 = true;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                bool = Boolean.valueOf(z2);
            } else {
                bool = null;
            }
            kg8.b("EditorMusicTrackBeatState", 3, "[clickDone] hasNonZeroBeat= " + bool);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                t3a.C();
                jge jge = this.g;
                if (jge != null) {
                    jge.d(OperationType.MUSIC_BEAT, t3a.q());
                }
            }
        }
        this.f.O(true);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        t3a t3a;
        ArrayList<Long> arrayList;
        boolean z;
        super.P();
        if (this.f.t() == null) {
            kg8.l("EditorMusicTrackBeatState", 3, "create: timeline is null", null);
            return;
        }
        t3a t3a2 = this.w;
        if (t3a2 == null) {
            kg8.K("EditorMusicTrackBeatState", "getOrLog: [create] curAudioClip is null is null.", null);
            t3a = null;
        } else {
            t3a = t3a2;
        }
        if (t3a != null) {
            EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) this.f3646a;
            if (editorMusicTrackBeatUIController != null) {
                Intrinsics.checkNotNull(editorMusicTrackBeatUIController);
                if (t3a2 == null) {
                    kg8.l("EditorMusicTrackBeatUIController", 3, "initWaveform: audio clip is null", null);
                } else {
                    editorMusicTrackBeatUIController.H = t3a2;
                    VideoeditorMusicTrackMenuBeatLayoutBinding videoeditorMusicTrackMenuBeatLayoutBinding = editorMusicTrackBeatUIController.O;
                    if (videoeditorMusicTrackMenuBeatLayoutBinding != null) {
                        xmm xmm = xmm.f12190a;
                        long E2 = t3a2.E() - t3a2.s();
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        xmm.getClass();
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) xmm.g(E2, context), -1);
                        InternalWaveformView internalWaveformView = videoeditorMusicTrackMenuBeatLayoutBinding.b;
                        internalWaveformView.setLayoutParams(layoutParams);
                        internalWaveformView.C = t3a2.l0();
                        internalWaveformView.invalidate();
                        internalWaveformView.setInPoint(t3a2.getInPoint());
                        internalWaveformView.setOutPoint(t3a2.getOutPoint());
                        String filePath = t3a2.getFilePath();
                        long E3 = t3a2.E();
                        long s = t3a2.s();
                        NvsUtils.checkFunctionInMainThread();
                        String str = internalWaveformView.h;
                        if (str == null || !str.equals(filePath)) {
                            if (filePath == null) {
                                internalWaveformView.h = null;
                                internalWaveformView.j = 0;
                                internalWaveformView.b();
                                internalWaveformView.invalidate();
                            } else if (internalWaveformView.r != null) {
                                WaveformDataCacheManager.a b2 = WaveformDataCacheManager.b(filePath);
                                if (b2 != null) {
                                    internalWaveformView.j = b2.d;
                                    internalWaveformView.u = b2.b;
                                    internalWaveformView.v = b2.c;
                                } else {
                                    internalWaveformView.j = internalWaveformView.r.getAudioFileSampleCount(filePath);
                                }
                                internalWaveformView.i = internalWaveformView.r.getAudioFileDuration(filePath);
                                internalWaveformView.h = filePath;
                                if (E3 > 0 && internalWaveformView.j > 0) {
                                    StringBuilder sb = new StringBuilder("[setAudioFilePath] mAudioFileDuration=");
                                    sb.append(internalWaveformView.i);
                                    kg8.b("InternalWaveformView", 3, lp6.b(sb, ", trimOut=", E3));
                                    internalWaveformView.k = s;
                                    internalWaveformView.l = E3;
                                    z = true;
                                    internalWaveformView.s = true;
                                    internalWaveformView.b();
                                    internalWaveformView.invalidate();
                                    internalWaveformView.setSingleChannelMode(z);
                                    videoeditorMusicTrackMenuBeatLayoutBinding.g.addOnLayoutChangeListener((View.OnLayoutChangeListener) editorMusicTrackBeatUIController.D.getValue());
                                }
                            }
                        }
                        z = true;
                        internalWaveformView.setSingleChannelMode(z);
                        videoeditorMusicTrackMenuBeatLayoutBinding.g.addOnLayoutChangeListener((View.OnLayoutChangeListener) editorMusicTrackBeatUIController.D.getValue());
                    }
                    ImageView imageView = editorMusicTrackBeatUIController.n;
                    if (imageView != null) {
                        t3a t3a3 = editorMusicTrackBeatUIController.H;
                        if (t3a3 != null) {
                            arrayList = t3a3.l0();
                        } else {
                            arrayList = null;
                        }
                        imageView.setEnabled(!t65.b(arrayList));
                    }
                    ee6 ee6 = editorMusicTrackBeatUIController.e;
                    long coerceIn = RangesKt.coerceIn(ee6.f.B(), t3a2.getInPoint(), t3a2.getOutPoint());
                    ee6.f.a0(0, coerceIn);
                    editorMusicTrackBeatUIController.k.post(new Runnable(coerceIn) { // from class: com.oplus.aiunit.vision.nm6
                        public final /* synthetic */ long b;

                        {
                            this.b = r2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            EditorMusicTrackBeatUIController editorMusicTrackBeatUIController2 = EditorMusicTrackBeatUIController.this;
                            Intrinsics.checkNotNullParameter(editorMusicTrackBeatUIController2, "this$0");
                            editorMusicTrackBeatUIController2.p0(this.b);
                        }
                    });
                }
                editorMusicTrackBeatUIController.n0(t3a.t());
            }
            this.C = t3a.t();
            ArrayList<Long> y = t3a.y(1);
            if (y == null) {
                y = new ArrayList<>();
            }
            this.A = new ArrayList<>(y);
            ArrayList<Long> y2 = t3a.y(0);
            if (y2 == null) {
                y2 = new ArrayList<>();
            }
            this.B = new ArrayList<>(y2);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "mEditorControlView");
        EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = new EditorMusicTrackBeatUIController(context, editorControlView, this);
        editorMusicTrackBeatUIController.C = this;
        editorMusicTrackBeatUIController.E = this;
        return editorMusicTrackBeatUIController;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
        Runnable runnable = this.D;
        if (runnable != null) {
            this.x.removeCallbacks(runnable);
        }
        this.D = null;
        ((mqc) this.y.getValue()).release();
        AlertDialog alertDialog = this.z;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.z = null;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final d6a Z() {
        return this.w;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final VideoClipPlaybackMode b0() {
        return VideoClipPlaybackMode.SINGLE_VIDEO_CLIP;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean g0() {
        N();
        return true;
    }

    @Override // com.oplus.aiunit.vision.du6, com.oplus.aiunit.vision.ee6
    public final void j0(long j) {
        EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) this.f3646a;
        if (editorMusicTrackBeatUIController != null) {
            editorMusicTrackBeatUIController.F = false;
            editorMusicTrackBeatUIController.p0(j);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController.a
    public final void k(long j) {
        t3a t3a = this.w;
        if (t3a == null) {
            kg8.b("EditorMusicTrackBeatState", 3, "[onAddPoint]: audio clip is null");
            return;
        }
        ArrayList<Long> l0 = t3a.l0();
        if (l0 == null) {
            l0 = new ArrayList<>();
            t3a.l(t3a.t(), l0);
        }
        long s = t3a.s() + (j - t3a.getInPoint());
        for (Long l : l0) {
            Intrinsics.checkNotNull(l);
            if (l.longValue() > t3a.E()) {
                kg8.b("EditorMusicTrackBeatState", 3, "[onAddPoint]: pos= " + l + ", trimOut=" + t3a.E());
            } else {
                long j2 = 100000 + s;
                long longValue = l.longValue();
                boolean z = false;
                if (s - 100000 <= longValue && longValue <= j2) {
                    z = true;
                }
                if (z) {
                    kg8.b("EditorMusicTrackBeatState", 3, "[onAddPoint]: current time position already has a beat point");
                    return;
                }
            }
        }
        t3a.g(s);
        EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) this.f3646a;
        if (editorMusicTrackBeatUIController != null) {
            editorMusicTrackBeatUIController.o0(t3a.t(), t3a.l0());
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController.a
    public final void n(long j) {
        boolean z;
        t3a t3a = this.w;
        if (t3a == null) {
            kg8.l("EditorMusicTrackBeatState", 3, "[onDelPoint]: audio clip is null", null);
            return;
        }
        ArrayList<Long> l0 = t3a.l0();
        if (l0 == null) {
            kg8.l("EditorMusicTrackBeatState", 3, "[onDelPoint]: current beat array is null", null);
        } else if (l0.isEmpty()) {
            kg8.l("EditorMusicTrackBeatState", 3, "[onDelPoint]: beat array is empty", null);
        } else {
            for (Long l : l0) {
                long longValue = l.longValue();
                if (longValue > t3a.E()) {
                    StringBuilder a2 = gq.a("[onDelPoint]: pos= ", longValue, ", trimOut=");
                    a2.append(t3a.E());
                    kg8.b("EditorMusicTrackBeatState", 3, a2.toString());
                    return;
                }
                long s = t3a.s() + (j - t3a.getInPoint());
                long j2 = s - 100000;
                long j3 = s + 100000;
                if (j2 > longValue || longValue > j3) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    t3a.f(longValue);
                    EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) this.f3646a;
                    if (editorMusicTrackBeatUIController != null) {
                        editorMusicTrackBeatUIController.o0(t3a.t(), t3a.l0());
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void o0() {
        ch6 ch6 = this.f;
        long B = ch6.B();
        t3a t3a = this.w;
        if (t3a == null) {
            kg8.b("EditorMusicTrackBeatState", 3, "playCurAudioClip: current clip is null");
            return;
        }
        long inPoint = t3a.getInPoint();
        boolean z = false;
        if (B < t3a.getOutPoint() - 40000 && inPoint <= B) {
            z = true;
        }
        if (!z) {
            B = t3a.getInPoint();
        }
        ch6.m0(B, t3a.getOutPoint());
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController.b
    public final void p(long j) {
        this.c.b(j, false);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }

    /* compiled from: EditorMusicTrackBeatState.kt */
    @SourceDebugExtension({"SMAP\nEditorMusicTrackBeatState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorMusicTrackBeatState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/beat/EditorMusicTrackBeatState$onBeatTypeChanged$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,377:1\n766#2:378\n857#2,2:379\n1#3:381\n*S KotlinDebug\n*F\n+ 1 EditorMusicTrackBeatState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/beat/EditorMusicTrackBeatState$onBeatTypeChanged$2\n*L\n292#1:378\n292#1:379,2\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class b implements mqc.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ t3a f15750a;
        public final /* synthetic */ int b;
        public final /* synthetic */ a c;

        public b(t3a t3a, int i, a aVar) {
            this.f15750a = t3a;
            this.b = i;
            this.c = aVar;
        }

        @Override // com.oplus.aiunit.vision.mqc.a
        public final void a(ArrayList arrayList, ArrayList arrayList2) {
            ArrayList arrayList3;
            ArrayList arrayList4;
            List distinct;
            boolean z;
            t3a t3a = this.f15750a;
            LongRange longRange = new LongRange(t3a.s(), t3a.E());
            int i = this.b;
            if (1 != i) {
                arrayList = arrayList2;
            }
            if (arrayList == null || (distinct = CollectionsKt.distinct(arrayList)) == null) {
                arrayList3 = null;
            } else {
                arrayList3 = new ArrayList();
                for (Object obj : distinct) {
                    Long l = (Long) obj;
                    if (l == null) {
                        z = false;
                    } else {
                        z = longRange.contains(l.longValue());
                    }
                    if (z) {
                        arrayList3.add(obj);
                    }
                }
            }
            if (arrayList3 != null) {
                arrayList4 = new ArrayList(arrayList3);
            } else {
                arrayList4 = new ArrayList();
            }
            a aVar = this.c;
            lm6 lm6 = new lm6(t3a, i, arrayList4, aVar);
            aVar.x.postDelayed(lm6, 1000);
            aVar.D = lm6;
        }

        @Override // com.oplus.aiunit.vision.mqc.a
        public final void b() {
        }
    }
}
