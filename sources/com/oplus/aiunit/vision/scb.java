package com.oplus.aiunit.vision;

import android.os.Handler;
import android.util.SparseArray;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.BaseTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.trim.OperatorType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: JointHelper.kt */
/* loaded from: classes11.dex */
public final class scb implements xza {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ee6<?> f9845a;
    public final /* synthetic */ EditorActivity b;

    /* compiled from: JointHelper.kt */
    @SourceDebugExtension({"SMAP\nJointHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JointHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/joint/JointHelper$showImportDialog$1$1$onFinished$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,581:1\n1855#2,2:582\n*S KotlinDebug\n*F\n+ 1 JointHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/joint/JointHelper$showImportDialog$1$1$onFinished$2$1\n*L\n505#1:582,2\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ ee6<?> $state;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ee6<?> ee6) {
            super(1);
            this.$state = ee6;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            List<i9a> T = this.$state.T();
            if (T != null) {
                ee6<?> ee6 = this.$state;
                for (i9a i9a : T) {
                    i9a.a(ee6.f.t(), OperatorType.ADD);
                }
            }
        }
    }

    /* compiled from: JointHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function1<o7h, CharSequence> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final CharSequence invoke(o7h o7h) {
            Intrinsics.checkNotNullParameter(o7h, "it");
            String str = o7h.f9582a;
            Intrinsics.checkNotNullExpressionValue(str, "srcUri");
            return str;
        }
    }

    public scb(EditorActivity editorActivity, ee6 ee6) {
        this.f9845a = ee6;
        this.b = editorActivity;
    }

    @Override // com.oplus.aiunit.vision.xza
    public final void a() {
        ocb.f7983a.getClass();
        ocb.a();
        ocb.b.clear();
    }

    @Override // com.oplus.aiunit.vision.xza
    public final void onFinished() {
        ArrayList arrayList;
        ee6<?> ee6;
        ch6 ch6;
        boolean z;
        boolean z2;
        brc brc;
        SparseArray sparseArray;
        a aVar;
        EditorActivity editorActivity;
        boolean z3;
        boolean z4;
        EditorControlView editorControlView;
        ch6 ch62;
        int i;
        Throwable th;
        boolean z5;
        int i2;
        boolean z6;
        int i3;
        brc brc2;
        SparseArray sparseArray2;
        a aVar2;
        EditorActivity editorActivity2;
        boolean z7;
        boolean z8;
        EditorControlView editorControlView2;
        ch6 ch63;
        ArrayList arrayList2;
        ee6<?> ee62;
        o7h o7h;
        brc brc3;
        int i4;
        int i5;
        int i6;
        int i7;
        ee6<?> ee63 = this.f9845a;
        if (ee63.f.t() == null) {
            kg8.l("JointHelper", 3, "[showImportDialog] currentTimeline is null", null);
            ocb.f7983a.getClass();
            ocb.a();
            return;
        }
        ArrayList arrayList3 = ocb.b;
        ch6 ch64 = ee63.f;
        long B = ch64.B();
        Intrinsics.checkNotNullExpressionValue(ch64, "getEditorEngine(...)");
        EditorControlView editorControlView3 = ee63.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView3, "getEditorControlView(...)");
        a aVar3 = new a(ee63);
        EditorActivity editorActivity3 = this.b;
        Intrinsics.checkNotNullParameter(editorActivity3, "editorActivity");
        Intrinsics.checkNotNullParameter(arrayList3, "itemInfoList");
        Intrinsics.checkNotNullParameter(ch64, "editorEngine");
        Intrinsics.checkNotNullParameter(editorControlView3, "controlView");
        Intrinsics.checkNotNullParameter(aVar3, "trackCallback");
        MeicamTimeline t = ch64.t();
        if (t == null) {
            kg8.l("JointHelper", 3, "[importVideoClips] currentTimeline is null", null);
        } else {
            spa videoTrack = t.getVideoTrack(0);
            if (videoTrack == null) {
                kg8.l("JointHelper", 3, "[importVideoClips] video track is null", null);
            } else {
                brc q3 = videoTrack.q3(B);
                if (q3 == null) {
                    kg8.l("JointHelper", 3, "[importVideoClips] current video clip is null", null);
                } else {
                    xmm.f12190a.getClass();
                    long j = 1000000 / ((long) 30);
                    long inPoint = q3.getInPoint();
                    if (B > q3.getInPoint() + j || inPoint > B) {
                        z = false;
                    } else {
                        z = true;
                    }
                    long outPoint = q3.getOutPoint() - j;
                    if (B > q3.getOutPoint() || outPoint > B) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    kg8.b("JointHelper", 3, x8b.a("[importVideoClips] isFirstFPS = ", z, ", isLastFPS = ", z2));
                    ocb.f7983a.getClass();
                    int size = arrayList3.size();
                    int i62 = videoTrack.i6(q3);
                    if (!z) {
                        i62++;
                    }
                    int transitionCount = videoTrack.getTransitionCount();
                    SparseArray sparseArray3 = new SparseArray();
                    brc brc4 = q3;
                    int i8 = 0;
                    while (i8 < transitionCount) {
                        if (i8 < i62) {
                            i5 = size;
                            i6 = transitionCount;
                            i7 = i8;
                        } else {
                            i5 = size;
                            i7 = i8 + size;
                            i6 = transitionCount;
                        }
                        sparseArray3.put(i7, videoTrack.t0(i8));
                        i8++;
                        transitionCount = i6;
                        size = i5;
                    }
                    mq.b("[insertVideoClipsToTrack] startClipIndex = ", i62, "JointHelper", 3);
                    if (i62 < 0 || i62 > videoTrack.u2()) {
                        brc = brc4;
                        editorActivity = editorActivity3;
                        ee6 = ee63;
                        arrayList = arrayList3;
                        z3 = z;
                        z4 = z2;
                        ch62 = ch64;
                        editorControlView = editorControlView3;
                        aVar = aVar3;
                        sparseArray = sparseArray3;
                        i2 = 0;
                        th = null;
                        i = 3;
                        kg8.l("JointHelper", 3, "[insertVideoClipsToTrack] startClipIndex is out of range", null);
                        z5 = false;
                    } else {
                        int size2 = arrayList3.size();
                        int i9 = i62;
                        int i10 = 0;
                        while (i10 < size2) {
                            o7h o7h2 = (o7h) arrayList3.get(i10);
                            int i11 = o7h2.d;
                            if (i11 == 0) {
                                ee62 = ee63;
                                arrayList2 = arrayList3;
                                ch63 = ch64;
                                editorControlView2 = editorControlView3;
                                z8 = z2;
                                z7 = z;
                                editorActivity2 = editorActivity3;
                                aVar2 = aVar3;
                                o7h = o7h2;
                                sparseArray2 = sparseArray3;
                                brc2 = brc4;
                                i3 = i10;
                                brc3 = videoTrack.G0(i9, o7h2.b, o7h2.f9582a, i11, o7h2.e, o7h2.f, o7h2.g, o7h2.h, o7h2.c);
                            } else {
                                brc2 = brc4;
                                editorActivity2 = editorActivity3;
                                ee62 = ee63;
                                arrayList2 = arrayList3;
                                z7 = z;
                                z8 = z2;
                                ch63 = ch64;
                                editorControlView2 = editorControlView3;
                                aVar2 = aVar3;
                                o7h = o7h2;
                                sparseArray2 = sparseArray3;
                                i3 = i10;
                                long j2 = o7h.f;
                                if (j2 <= 0) {
                                    j2 = 3000000;
                                }
                                brc3 = videoTrack.G0(i9, o7h.b, o7h.f9582a, i11, o7h.e, j2, o7h.g, o7h.h, o7h.c);
                            }
                            if (brc3 != null) {
                                brc3.t1();
                                if (brc3.g == 1) {
                                    i4 = 0;
                                    brc3.u1(false);
                                } else {
                                    i4 = 0;
                                }
                                brc3.s1();
                                brc3.B(o7h.l);
                                brc3.V = o7h.m;
                            } else {
                                i4 = 0;
                            }
                            int i12 = o7h.d;
                            if (brc3 == null) {
                                kg8.l("JointHelper", 3, "[changeCaptionPosition] newAddVideoClip is null", null);
                            } else {
                                List<BaseCaption> captionList = t.getCaptionList();
                                if (captionList == null) {
                                    kg8.l("JointHelper", 3, "[changeCaptionPosition] captions is null", null);
                                } else {
                                    long outPoint2 = brc2.getOutPoint();
                                    int size3 = captionList.size();
                                    while (true) {
                                        if (i4 >= size3) {
                                            i4 = -1;
                                            break;
                                        } else if (captionList.get(i4).getInTime() >= outPoint2) {
                                            break;
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (i4 != -1) {
                                        if (i12 == 0) {
                                            t.addCaptionInAndOutTime(i4, brc3.getDuration());
                                        } else {
                                            t.addCaptionInAndOutTime(i4, 3000000);
                                        }
                                    }
                                }
                            }
                            if (brc3 != null) {
                                i9++;
                            }
                            i10 = i3 + 1;
                            size2 = size2;
                            ee63 = ee62;
                            arrayList3 = arrayList2;
                            ch64 = ch63;
                            editorControlView3 = editorControlView2;
                            z2 = z8;
                            z = z7;
                            editorActivity3 = editorActivity2;
                            aVar3 = aVar2;
                            sparseArray3 = sparseArray2;
                            brc4 = brc2;
                        }
                        brc = brc4;
                        editorActivity = editorActivity3;
                        ee6 = ee63;
                        arrayList = arrayList3;
                        z3 = z;
                        z4 = z2;
                        ch62 = ch64;
                        editorControlView = editorControlView3;
                        aVar = aVar3;
                        sparseArray = sparseArray3;
                        i2 = 0;
                        z5 = true;
                        th = null;
                        i = 3;
                    }
                    if (!z5) {
                        kg8.l("JointHelper", i, "[prepareToInsertVideoClips] Insert video clips to track has failed", th);
                    } else {
                        aVar.invoke((a) Integer.valueOf(i62));
                        int transitionCount2 = videoTrack.getTransitionCount();
                        while (i2 < transitionCount2) {
                            videoTrack.I6(i2, (BaseTransition) sparseArray.get(i2));
                            i2++;
                        }
                        i2 = 1;
                    }
                    if (i2 == 0) {
                        kg8.l("JointHelper", 3, "[importVideoClips] Prepare to insert video clips has failed", null);
                        ch6 = ch62;
                    } else {
                        ocb.f7983a.getClass();
                        Lazy lazy = ocb.d;
                        ((Handler) lazy.getValue()).removeCallbacksAndMessages("video_brightness_delay_time");
                        ((Handler) lazy.getValue()).postDelayed(new zy2(editorActivity, 5), "video_brightness_delay_time", ((Number) ocb.e.getValue()).longValue());
                        editorActivity.s0(editorActivity.A.J());
                        editorActivity.A.h();
                        xmm.f12190a.getClass();
                        long j3 = j / ((long) 2);
                        if (z3) {
                            z6 = true;
                            editorControlView.b(brc.getInPoint() + j3, true);
                        } else {
                            z6 = true;
                            if (z4) {
                                editorControlView.b(brc.getOutPoint() + j3, true);
                            } else {
                                editorControlView.b(brc.getOutPoint() - j3, true);
                            }
                        }
                        ch6 = ch62;
                        ch6.O(z6);
                    }
                    ee6.g.d(OperationType.IMPORT_CLIP, CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, b.INSTANCE, 30, null));
                    ocb.b.clear();
                    ch6.f0();
                    ocb.f7983a.getClass();
                    ocb.a();
                }
            }
        }
        ee6 = ee63;
        arrayList = arrayList3;
        ch6 = ch64;
        ee6.g.d(OperationType.IMPORT_CLIP, CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, b.INSTANCE, 30, null));
        ocb.b.clear();
        ch6.f0();
        ocb.f7983a.getClass();
        ocb.a();
    }
}
