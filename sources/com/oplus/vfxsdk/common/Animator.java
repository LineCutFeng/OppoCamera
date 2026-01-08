package com.oplus.vfxsdk.common;

import android.animation.TimeInterpolator;
import android.view.Choreographer;
import android.view.animation.PathInterpolator;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.iv0;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.oca;
import com.oplus.aiunit.vision.uca;
import com.oplus.aiunit.vision.ui2;
import com.oplus.aiunit.vision.uia;
import com.oplus.aiunit.vision.wia;
import com.oplus.aiunit.vision.zoa;
import com.oplus.channel.client.data.Action;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.log.consts.BusinessType;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Animator.kt */
@Keep
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 |2\u00020\u00012\u00020\u0002:\u0007}~\u0001\u0001B#\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010A\u001a\u00020@\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bz\u0010{J\u0006\u0010\u0004\u001a\u00020\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0010J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0003H\u0016J\u0014\u0010\u001d\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bJ\u0014\u0010\u001e\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bJ\u000e\u0010 \u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001fJ\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001fJ\u001a\u0010#\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\"J\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010%\u001a\u00020\u0010J\u001e\u0010*\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0003J\u0018\u0010.\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,J\u0018\u00101\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/J\u0010\u00102\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u000203H\u0002J \u00108\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0007H\u0002J\b\u00109\u001a\u00020\u0005H\u0002J\u0010\u0010:\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002R\u0017\u0010<\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010A\u001a\u00020@8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010F\u001a\u0004\u0018\u00010E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010KR\u0016\u0010M\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bM\u0010KR.\u0010Q\u001a\u001a\u0012\b\u0012\u00060OR\u00020\u00000Nj\f\u0012\b\u0012\u00060OR\u00020\u0000`P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010KR\u0016\u0010V\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010X\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010KR\u0016\u0010[\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010YR\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010d\u001a\u00020c8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010j\u001a\u00020\u00108\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bj\u0010Y\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010YR\u0014\u0010p\u001a\u00020o8\u0002X\u0004¢\u0006\u0006\n\u0004\bp\u0010qR \u0010r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\br\u0010sR \u0010t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010sR\u001c\u0010v\u001a\b\u0012\u0004\u0012\u00020\u001f0u8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bv\u0010wR&\u0010x\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006\u0001"}, d2 = {"Lcom/oplus/vfxsdk/common/Animator;", "Lcom/oplus/aiunit/vision/uia;", "", "", "getEndTime", "", "init", "", "time", "seekTo", "", "index", "switchAnimIndex", "seekToEnd", "seekNext", "playTo", "", "isMainLooper", "restart", BusinessType.PLAY, Action.LIFE_CIRCLE_VALUE_STOP, "needReset", Action.LIFE_CIRCLE_VALUE_PAUSE, "loop", "setLoop", "speed", "setSpeed", "Lkotlin/Function0;", "cb", "setAnimStartListener", "setAnimEndListener", "Lcom/oplus/aiunit/vision/iv0;", "addAnimEndListener", "removeAnimEndListener", "Lkotlin/Function1;", "setAnimUpdateListener", "isPlay", "isPause", "", "lineName", "key", "value", "setAnimKeyValue", "hasCode", "Lcom/oplus/aiunit/vision/zoa;", IndexProtocol.METHOD_UPDATE, "setAnimLineUpdate", "Lcom/oplus/aiunit/vision/wia;", "pop", "setAnimLinePop", "onUpdate", "Lcom/oplus/vfxsdk/common/AnimLine;", "line", "addAnimLine", "start", "end", "clampValue", "reset", "frameUpdate", "Lcom/oplus/vfxsdk/common/AnimatorValue;", "data", "Lcom/oplus/vfxsdk/common/AnimatorValue;", "getData", "()Lcom/oplus/vfxsdk/common/AnimatorValue;", "Lcom/oplus/aiunit/vision/ui2;", "coeExpressions", "Lcom/oplus/aiunit/vision/ui2;", "getCoeExpressions", "()Lcom/oplus/aiunit/vision/ui2;", "Lcom/oplus/aiunit/vision/uca;", "iLinkProxy", "Lcom/oplus/aiunit/vision/uca;", "getILinkProxy", "()Lcom/oplus/aiunit/vision/uca;", "mCurrTime", "D", "mStartTime", "mEndTime", "Ljava/util/ArrayList;", "Lcom/oplus/vfxsdk/common/Animator$a;", "Lkotlin/collections/ArrayList;", "mAnimLines", "Ljava/util/ArrayList;", "mAnimSpeed", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "mSyncPreTime", "mDirection", "I", "mPlayToDirty", "Z", "mPlayToTime", "isAnimEnd", "Lcom/oplus/vfxsdk/common/Animator$AnimMode;", "mAnimMode", "Lcom/oplus/vfxsdk/common/Animator$AnimMode;", "getMAnimMode", "()Lcom/oplus/vfxsdk/common/Animator$AnimMode;", "setMAnimMode", "(Lcom/oplus/vfxsdk/common/Animator$AnimMode;)V", "Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;", "mAnimStatus", "Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;", "getMAnimStatus", "()Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;", "setMAnimStatus", "(Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;)V", "isPlayMainLooper", "()Z", "setPlayMainLooper", "(Z)V", "mAnimStatusChanged", "Lcom/oplus/vfxsdk/common/Animator$c;", "frameCb", "Lcom/oplus/vfxsdk/common/Animator$c;", "mAnimStartListener", "Lkotlin/jvm/functions/Function0;", "mAnimEndListener", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mAnimEndListenerList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "mAnimUpdateListener", "Lkotlin/jvm/functions/Function1;", "<init>", "(Lcom/oplus/vfxsdk/common/AnimatorValue;Lcom/oplus/aiunit/vision/ui2;Lcom/oplus/aiunit/vision/uca;)V", "Companion", "AnimMode", "AnimaStatus", com.baidu.mapauto.auth.net.a.b, "b", "c", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class Animator implements uia {
    public static final b Companion = new b();
    public static final String TAG = "VFX:Animator";
    private final ui2 coeExpressions;
    private final AnimatorValue data;
    private final c frameCb;
    private final uca iLinkProxy;
    private boolean isAnimEnd;
    private boolean isPlayMainLooper;
    private Function0<Unit> mAnimEndListener;
    private CopyOnWriteArrayList<iv0> mAnimEndListenerList;
    private ArrayList<a> mAnimLines;
    private AnimMode mAnimMode;
    private float mAnimSpeed;
    private Function0<Unit> mAnimStartListener;
    private AnimaStatus mAnimStatus;
    private boolean mAnimStatusChanged;
    private Function1<? super Float, Unit> mAnimUpdateListener;
    private double mCurrTime;
    private int mDirection;
    private double mEndTime;
    private boolean mPlayToDirty;
    private double mPlayToTime;
    private double mStartTime;
    private double mSyncPreTime;

    /* compiled from: Animator.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/vfxsdk/common/Animator$AnimMode;", "", "(Ljava/lang/String;I)V", "LOOP", "REVERSE_LOOP", "ONCE", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class AnimMode extends Enum<AnimMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimMode[] $VALUES;
        public static final AnimMode LOOP = new AnimMode("LOOP", 0);
        public static final AnimMode REVERSE_LOOP = new AnimMode("REVERSE_LOOP", 1);
        public static final AnimMode ONCE = new AnimMode("ONCE", 2);

        private static final /* synthetic */ AnimMode[] $values() {
            return new AnimMode[]{LOOP, REVERSE_LOOP, ONCE};
        }

        static {
            AnimMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AnimMode(String str, int i) {
        }

        public static EnumEntries<AnimMode> getEntries() {
            return $ENTRIES;
        }

        public static AnimMode valueOf(String str) {
            return (AnimMode) Enum.valueOf(AnimMode.class, str);
        }

        public static AnimMode[] values() {
            return (AnimMode[]) $VALUES.clone();
        }
    }

    /* compiled from: Animator.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/vfxsdk/common/Animator$AnimaStatus;", "", "(Ljava/lang/String;I)V", "Play", "Pause", "Stop", "coecommon.1.2.2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class AnimaStatus extends Enum<AnimaStatus> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimaStatus[] $VALUES;
        public static final AnimaStatus Play = new AnimaStatus("Play", 0);
        public static final AnimaStatus Pause = new AnimaStatus("Pause", 1);
        public static final AnimaStatus Stop = new AnimaStatus("Stop", 2);

        private static final /* synthetic */ AnimaStatus[] $values() {
            return new AnimaStatus[]{Play, Pause, Stop};
        }

        static {
            AnimaStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AnimaStatus(String str, int i) {
        }

        public static EnumEntries<AnimaStatus> getEntries() {
            return $ENTRIES;
        }

        public static AnimaStatus valueOf(String str) {
            return (AnimaStatus) Enum.valueOf(AnimaStatus.class, str);
        }

        public static AnimaStatus[] values() {
            return (AnimaStatus[]) $VALUES.clone();
        }
    }

    /* compiled from: Animator.kt */
    @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\ncom/oplus/vfxsdk/common/Animator$AnimatorLine\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,575:1\n6143#2,2:576\n13309#2,2:578\n13309#2,2:582\n1855#3,2:580\n*S KotlinDebug\n*F\n+ 1 Animator.kt\ncom/oplus/vfxsdk/common/Animator$AnimatorLine\n*L\n85#1:576,2\n120#1:578,2\n152#1:582,2\n126#1:580,2\n*E\n"})
    /* loaded from: classes4.dex */
    public final class a {

        /* renamed from: a  reason: collision with root package name */
        public final AnimLine f16211a;
        public float b = -1.0f;
        public float c = -1.0f;
        public float d;
        public final String e;
        public zoa f;
        public wia g;
        public final oca[] h;
        public Float i;
        public final float j;
        public final float k;
        public final /* synthetic */ Animator l;

        /* compiled from: Comparisons.kt */
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 Animator.kt\ncom/oplus/vfxsdk/common/Animator$AnimatorLine\n*L\n1#1,328:1\n85#2:329\n*E\n"})
        /* renamed from: com.oplus.vfxsdk.common.Animator$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C1061a<T> implements Comparator {
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((oca) t).getTime()), Float.valueOf(((oca) t2).getTime()));
            }
        }

        public a(Animator animator, AnimLine animLine) {
            Intrinsics.checkNotNullParameter(animLine, "mAnimLine");
            this.l = animator;
            this.f16211a = animLine;
            this.e = animLine.getName();
            this.f = animLine.getUpdate();
            this.g = animLine.getPop();
            oca[] animKeys = animLine.getAnimKeys();
            this.h = animKeys;
            if (animKeys.length > 1) {
                ArraysKt.sortWith(animKeys, new C1061a());
            }
            this.j = ((oca) ArraysKt.first(animKeys)).getTime();
            this.k = ((oca) ArraysKt.last(animKeys)).getTime();
            this.d = ((oca) ArraysKt.first(animKeys)).getValue();
        }

        public final void a(double d, boolean z) {
            boolean z2;
            boolean z3;
            Object obj;
            uca iLinkProxy;
            boolean z4;
            boolean z5;
            float f;
            boolean z6;
            float f2;
            float f3 = (float) d;
            boolean z7 = false;
            if (this.b == f3) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 || z) {
                this.b = f3;
                Float valueOf = Float.valueOf(f3);
                c cVar = c.INSTANCE;
                oca[] ocaArr = this.h;
                Intrinsics.checkNotNullParameter(ocaArr, "<this>");
                Intrinsics.checkNotNullParameter(valueOf, "key");
                Intrinsics.checkNotNullParameter(cVar, "selector");
                int length = ocaArr.length - 1;
                int i = 0;
                while (true) {
                    if (i > length) {
                        break;
                    }
                    int i2 = (i + length) >>> 0;
                    int compareTo = valueOf.compareTo(cVar.invoke((c) ocaArr[i2]));
                    if (compareTo >= 0) {
                        if (compareTo <= 0) {
                            i = i2;
                            break;
                        }
                        i = i2 + 1;
                    } else {
                        length = i2 - 1;
                    }
                }
                float f4 = 0.0f;
                if (this.b == 0.0f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    this.c = 0.0f;
                }
                wia wia = this.g;
                String str = this.e;
                AnimLine animLine = this.f16211a;
                if (wia != null) {
                    obj = wia.a(animLine.getChannelData(), str, animLine.getIndex());
                } else {
                    obj = null;
                }
                Animator animator = this.l;
                if ((z || i <= 0) && (obj instanceof Float)) {
                    this.i = Float.valueOf(((Number) obj).floatValue());
                    for (oca oca : ocaArr) {
                        Intrinsics.checkNotNullParameter(oca, "animKey");
                        if (oca instanceof AnimKey) {
                            AnimKey animKey = (AnimKey) oca;
                            String expr = animKey.getExpr();
                            if (expr == null || expr.length() == 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (!z6) {
                                Float f5 = this.i;
                                if (f5 != null) {
                                    Intrinsics.checkNotNull(f5, "null cannot be cast to non-null type kotlin.Float");
                                    f2 = f5.floatValue();
                                } else {
                                    f2 = 0.0f;
                                }
                                ui2 coeExpressions = animator.getCoeExpressions();
                                String expr2 = animKey.getExpr();
                                Intrinsics.checkNotNull(expr2);
                                oca.getValue();
                                f = coeExpressions.a(expr2, f2).floatValue();
                                oca.setCacheValue(f);
                            }
                        }
                        f = oca.getValue();
                        oca.setCacheValue(f);
                    }
                }
                if (animLine.getType() == UniformType.Event) {
                    if (i > 0) {
                        oca oca2 = ocaArr[i - 1];
                        if ((oca2 instanceof EventKey) && oca2.getTime() >= this.c && oca2.getTime() <= this.b) {
                            EventKey eventKey = (EventKey) oca2;
                            if (Intrinsics.areEqual(eventKey.getEventType(), "anim")) {
                                ArrayList arrayList = new ArrayList();
                                if (animator.getILinkProxy() != null) {
                                    Integer[] linkIds = eventKey.getLinkIds();
                                    if (linkIds != null) {
                                        for (Integer num : linkIds) {
                                            uia b = animator.getILinkProxy().b(num.intValue());
                                            if (b != null) {
                                                arrayList.add(b);
                                            }
                                        }
                                    }
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        uia uia = (uia) it.next();
                                        String action = eventKey.getAction();
                                        if (action != null) {
                                            switch (action.hashCode()) {
                                                case -906224877:
                                                    if (action.equals("seekTo")) {
                                                        String custom = eventKey.getCustom();
                                                        if (custom == null || custom.length() == 0) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        if (!z4) {
                                                            uia.seekTo(Double.parseDouble(eventKey.getCustom()));
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                    break;
                                                case 3443508:
                                                    if (action.equals(BusinessType.PLAY)) {
                                                        uia.play();
                                                        break;
                                                    } else {
                                                        continue;
                                                    }
                                                case 3540994:
                                                    if (action.equals(Action.LIFE_CIRCLE_VALUE_STOP)) {
                                                        uia.stop();
                                                        break;
                                                    } else {
                                                        continue;
                                                    }
                                                case 106440182:
                                                    if (action.equals(Action.LIFE_CIRCLE_VALUE_PAUSE)) {
                                                        uia.pause();
                                                        break;
                                                    } else {
                                                        continue;
                                                    }
                                                case 109641799:
                                                    if (action.equals("speed")) {
                                                        String custom2 = eventKey.getCustom();
                                                        if (custom2 == null || custom2.length() == 0) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        if (!z5) {
                                                            uia.setSpeed(Float.parseFloat(eventKey.getCustom()));
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                    break;
                                            }
                                        }
                                    }
                                }
                            } else if (!(!Intrinsics.areEqual(eventKey.getEventType(), "notify") || eventKey.getAction() == null || (iLinkProxy = animator.getILinkProxy()) == null)) {
                                iLinkProxy.a(eventKey.getAction(), eventKey.getCustom());
                            }
                        }
                    }
                    this.c = this.b;
                } else if (i >= ocaArr.length || this.b >= this.k - 0.001f) {
                    oca oca3 = (oca) ArraysKt.last(ocaArr);
                    if (oca3 instanceof AnimKey) {
                        this.d = oca3.getCacheValue();
                        zoa zoa = this.f;
                        if (zoa != null) {
                            zoa.b(animLine.getChannelData(), str, Float.valueOf(this.d), animLine.getIndex());
                        }
                    }
                } else {
                    oca oca4 = ocaArr[i];
                    if (i == 0) {
                        this.d = ocaArr[0].getCacheValue();
                        zoa zoa2 = this.f;
                        if (zoa2 != null) {
                            zoa2.b(animLine.getChannelData(), str, Float.valueOf(this.d), animLine.getIndex());
                            return;
                        }
                        return;
                    }
                    if ((oca4 instanceof AnimKey) && Intrinsics.areEqual(((AnimKey) oca4).getExpr(), "origin") && this.i != null && !Intrinsics.areEqual((Object) Float.valueOf(oca4.getValue()), (Object) this.i)) {
                        Float f6 = this.i;
                        Intrinsics.checkNotNull(f6, "null cannot be cast to non-null type kotlin.Float");
                        oca4.setValue(f6.floatValue());
                    }
                    float cacheValue = oca4.getCacheValue();
                    oca oca5 = ocaArr[i - 1];
                    Intrinsics.checkNotNull(oca5, "null cannot be cast to non-null type com.oplus.vfxsdk.common.AnimKey");
                    AnimKey animKey2 = (AnimKey) oca5;
                    float time = animKey2.getTime();
                    float cacheValue2 = animKey2.getCacheValue();
                    float time2 = oca4.getTime() - time;
                    String ipol = animKey2.getIpol();
                    if (Intrinsics.areEqual(ipol, "bezier")) {
                        if (animKey2.getInterpolator() == null) {
                            animKey2.setInterpolator(new PathInterpolator(animKey2.getBezier()[0], animKey2.getBezier()[1], animKey2.getBezier()[2], animKey2.getBezier()[3]));
                        }
                        TimeInterpolator interpolator = animKey2.getInterpolator();
                        Intrinsics.checkNotNull(interpolator);
                        f4 = interpolator.getInterpolation((this.b - time) / time2);
                    } else if (Intrinsics.areEqual(ipol, "spring")) {
                        if (animKey2.getInterpolator() == null) {
                            animKey2.setInterpolator(hel.a(animKey2.getSpring()[0], animKey2.getSpring()[1], animKey2.getSpring()[2]));
                        }
                        TimeInterpolator interpolator2 = animKey2.getInterpolator();
                        Intrinsics.checkNotNull(interpolator2, "null cannot be cast to non-null type <root>.COUISpringAnimation");
                        defpackage.a aVar = (defpackage.a) interpolator2;
                        if (aVar.c == 100.0f) {
                            z7 = true;
                        }
                        if (z7) {
                            aVar.c = 0.0f;
                            float f7 = aVar.h;
                            aVar.d = f7;
                            aVar.h = f7;
                            aVar.a();
                        }
                        float time3 = this.b - animKey2.getTime();
                        TimeInterpolator interpolator3 = animKey2.getInterpolator();
                        Intrinsics.checkNotNull(interpolator3);
                        f4 = interpolator3.getInterpolation(time3 * 1000.0f);
                    }
                    this.d = kw5.a(cacheValue, cacheValue2, f4, cacheValue2);
                    zoa zoa3 = this.f;
                    if (zoa3 != null) {
                        zoa3.b(animLine.getChannelData(), str, Float.valueOf(this.d), animLine.getIndex());
                    }
                }
            }
        }
    }

    /* compiled from: Animator.kt */
    /* loaded from: classes4.dex */
    public static final class b {
    }

    /* compiled from: Animator.kt */
    /* loaded from: classes4.dex */
    public static final class c implements Choreographer.FrameCallback {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<Animator> f16212a;

        public c(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.f16212a = new WeakReference<>(animator);
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            Animator animator = this.f16212a.get();
            if (animator != null) {
                animator.frameUpdate(((double) j) / 1.0E9d);
                if (animator.isPlay()) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        }
    }

    public Animator(AnimatorValue animatorValue, ui2 ui2, uca uca) {
        Intrinsics.checkNotNullParameter(animatorValue, "data");
        Intrinsics.checkNotNullParameter(ui2, "coeExpressions");
        this.data = animatorValue;
        this.coeExpressions = ui2;
        this.iLinkProxy = uca;
        this.mStartTime = Double.MAX_VALUE;
        this.mEndTime = Double.MIN_VALUE;
        this.mAnimLines = new ArrayList<>();
        this.mAnimSpeed = 1.0f;
        this.mSyncPreTime = -1.0d;
        this.mDirection = 1;
        this.mAnimMode = AnimMode.ONCE;
        this.mAnimStatus = AnimaStatus.Pause;
        this.isPlayMainLooper = true;
        this.frameCb = new c(this);
        this.mAnimEndListenerList = new CopyOnWriteArrayList<>();
    }

    private final void addAnimLine(AnimLine animLine) {
        boolean z;
        if (animLine.getAnimKeys().length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            a aVar = new a(this, animLine);
            float f = aVar.j;
            if (((double) f) < this.mStartTime) {
                this.mStartTime = (double) f;
            }
            float f2 = aVar.k;
            if (((double) f2) > this.mEndTime) {
                this.mEndTime = (double) f2;
            }
            this.mAnimLines.add(aVar);
        }
    }

    private final double clampValue(double d, double d2, double d3) {
        if (d > d3) {
            return d3;
        }
        if (d < d2) {
            return d2;
        }
        return d;
    }

    /* access modifiers changed from: private */
    public final void frameUpdate(double d) {
        double d2;
        AnimaStatus animaStatus;
        Function1<? super Float, Unit> function1;
        double d3 = 0.0d;
        if (this.mSyncPreTime < 0.0d) {
            this.mSyncPreTime = d;
        }
        if (d - this.mSyncPreTime > 0.1d) {
            this.mSyncPreTime = d;
        }
        if (this.mAnimStatusChanged && this.mAnimStatus == AnimaStatus.Play) {
            this.mAnimStatusChanged = false;
            Function0<Unit> function0 = this.mAnimStartListener;
            if (function0 != null) {
                function0.invoke();
            }
        }
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            a next = it.next();
            Intrinsics.checkNotNull(next);
            next.a(this.mCurrTime, false);
        }
        AnimaStatus animaStatus2 = this.mAnimStatus;
        AnimaStatus animaStatus3 = AnimaStatus.Play;
        if (animaStatus2 == animaStatus3 && (function1 = this.mAnimUpdateListener) != null) {
            function1.invoke(Float.valueOf((float) this.mCurrTime));
        }
        if (this.mAnimStatus == animaStatus3) {
            d2 = d - this.mSyncPreTime;
        } else {
            d2 = 0.0d;
        }
        double d4 = this.mCurrTime;
        int i = this.mDirection;
        double d5 = (((double) this.mAnimSpeed) * d2 * ((double) i)) + d4;
        this.mCurrTime = d5;
        double d6 = this.mEndTime;
        int i2 = (d5 > d6 ? 1 : (d5 == d6 ? 0 : -1));
        if (i2 > 0 || d5 < 0.0d) {
            AnimMode animMode = this.mAnimMode;
            if (animMode == AnimMode.LOOP) {
                this.mCurrTime = 0.0d;
            } else if (animMode == AnimMode.REVERSE_LOOP) {
                this.mDirection = -i;
            } else if (animMode == AnimMode.ONCE) {
                if (i2 > 0) {
                    d3 = d6;
                }
                this.mCurrTime = d3;
                boolean z = this.mPlayToDirty;
                if (z) {
                    animaStatus = AnimaStatus.Pause;
                } else if (!z) {
                    animaStatus = AnimaStatus.Stop;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                this.mAnimStatus = animaStatus;
                this.isAnimEnd = true;
            }
        }
        if (this.mPlayToDirty && Math.abs(this.mCurrTime - this.mPlayToTime) < d2 * ((double) this.mAnimSpeed) * 2.0d) {
            this.mPlayToDirty = false;
            this.mDirection = 1;
            this.mAnimStatus = AnimaStatus.Pause;
            this.mCurrTime = this.mPlayToTime;
            this.isAnimEnd = true;
        }
        if (this.isAnimEnd) {
            Iterator<a> it2 = this.mAnimLines.iterator();
            while (it2.hasNext()) {
                a next2 = it2.next();
                Intrinsics.checkNotNull(next2);
                next2.a(this.mCurrTime, false);
            }
            Function0<Unit> function02 = this.mAnimEndListener;
            if (function02 != null) {
                function02.invoke();
            }
            Iterator<iv0> it3 = this.mAnimEndListenerList.iterator();
            while (it3.hasNext()) {
                it3.next().a();
            }
            this.isAnimEnd = false;
            if (this.mAnimMode == AnimMode.ONCE && this.mAnimStatus == AnimaStatus.Stop) {
                reset();
            }
        }
        this.mSyncPreTime = d;
    }

    private final void reset() {
        this.mCurrTime = 0.0d;
        this.mDirection = 1;
        this.mPlayToDirty = false;
    }

    public static /* synthetic */ void stop$default(Animator animator, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        animator.stop(z);
    }

    public final void addAnimEndListener(iv0 iv0) {
        Intrinsics.checkNotNullParameter(iv0, "cb");
        this.mAnimEndListenerList.add(iv0);
    }

    public final ui2 getCoeExpressions() {
        return this.coeExpressions;
    }

    public final AnimatorValue getData() {
        return this.data;
    }

    public final float getEndTime() {
        return (float) Math.max(0.0d, this.mEndTime);
    }

    public final uca getILinkProxy() {
        return this.iLinkProxy;
    }

    public final AnimMode getMAnimMode() {
        return this.mAnimMode;
    }

    public final AnimaStatus getMAnimStatus() {
        return this.mAnimStatus;
    }

    public final void init() {
        for (AnimLine animLine : this.data.getAnimLines()) {
            addAnimLine(animLine);
        }
        AnimLine eventLine = this.data.getEventLine();
        if (eventLine != null) {
            addAnimLine(eventLine);
        }
        this.mCurrTime = 0.0d;
    }

    public final boolean isPause() {
        if (this.mAnimStatus == AnimaStatus.Pause) {
            return true;
        }
        return false;
    }

    public final boolean isPlay() {
        if (this.mAnimStatus == AnimaStatus.Play) {
            return true;
        }
        return false;
    }

    public final boolean isPlayMainLooper() {
        return this.isPlayMainLooper;
    }

    public void onUpdate(double d) {
        frameUpdate(d);
    }

    @Override // com.oplus.aiunit.vision.uia
    public void pause() {
        this.mAnimStatus = AnimaStatus.Pause;
    }

    @Override // com.oplus.aiunit.vision.uia
    public void play() {
        AnimaStatus animaStatus = this.mAnimStatus;
        AnimaStatus animaStatus2 = AnimaStatus.Play;
        if (animaStatus != animaStatus2) {
            Choreographer.getInstance().postFrameCallback(this.frameCb);
            this.mAnimStatusChanged = true;
        }
        this.mAnimStatus = animaStatus2;
    }

    public final void playTo(double d) {
        int i;
        double clampValue = clampValue(d, 0.0d, this.mEndTime);
        play(this.isPlayMainLooper);
        if (this.mCurrTime < clampValue) {
            i = 1;
        } else {
            i = -1;
        }
        this.mDirection = i;
        this.mPlayToDirty = true;
        this.mPlayToTime = clampValue;
    }

    public final void removeAnimEndListener(iv0 iv0) {
        Intrinsics.checkNotNullParameter(iv0, "cb");
        this.mAnimEndListenerList.remove(iv0);
    }

    public final void restart(boolean z) {
        reset();
        play(z);
    }

    public final void seekNext() {
        pause();
        double d = this.mCurrTime + 0.016666666666666666d;
        this.mCurrTime = d;
        if (d > this.mEndTime) {
            this.mCurrTime = 0.0d;
        }
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            it.next().a(this.mCurrTime, true);
        }
    }

    @Override // com.oplus.aiunit.vision.uia
    public void seekTo(double d) {
        this.mAnimStatus = AnimaStatus.Play;
        this.mCurrTime = d;
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            it.next().a(d, true);
        }
        pause();
    }

    public final void seekToEnd() {
        Iterator<a> it = this.mAnimLines.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            f = Math.max(f, it.next().k);
        }
        seekTo((double) f);
    }

    public final void setAnimEndListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "cb");
        this.mAnimEndListener = function0;
    }

    public final void setAnimKeyValue(String str, int i, float f) {
        Intrinsics.checkNotNullParameter(str, "lineName");
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (Intrinsics.areEqual(next.f16211a.getName(), str)) {
                next.h[i].setValue(f);
            }
        }
    }

    public final void setAnimLinePop(int i, wia wia) {
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.f16211a.hashCode() == i) {
                next.g = wia;
            }
        }
    }

    public final void setAnimLineUpdate(int i, zoa zoa) {
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (next.f16211a.hashCode() == i) {
                next.f = zoa;
            }
        }
    }

    public final void setAnimStartListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "cb");
        this.mAnimStartListener = function0;
    }

    public final void setAnimUpdateListener(Function1<? super Float, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "cb");
        this.mAnimUpdateListener = function1;
    }

    public void setLoop(boolean z) {
        AnimMode animMode;
        if (z) {
            animMode = AnimMode.LOOP;
        } else {
            animMode = AnimMode.ONCE;
        }
        this.mAnimMode = animMode;
    }

    public final void setMAnimMode(AnimMode animMode) {
        Intrinsics.checkNotNullParameter(animMode, "<set-?>");
        this.mAnimMode = animMode;
    }

    public final void setMAnimStatus(AnimaStatus animaStatus) {
        Intrinsics.checkNotNullParameter(animaStatus, "<set-?>");
        this.mAnimStatus = animaStatus;
    }

    public final void setPlayMainLooper(boolean z) {
        this.isPlayMainLooper = z;
    }

    @Override // com.oplus.aiunit.vision.uia
    public void setSpeed(float f) {
        this.mAnimSpeed = f;
    }

    @Override // com.oplus.aiunit.vision.uia
    public void stop() {
        this.mAnimStatus = AnimaStatus.Stop;
        reset();
    }

    public final void switchAnimIndex(int i) {
        this.mAnimStatus = AnimaStatus.Play;
        Iterator<a> it = this.mAnimLines.iterator();
        while (it.hasNext()) {
            ui2 coeExpressions = it.next().l.getCoeExpressions();
            HashMap<String, String[]> hashMap = coeExpressions.f10819a;
            if (hashMap != null) {
                for (Map.Entry<String, String[]> entry : hashMap.entrySet()) {
                    String str = entry.getValue()[i];
                    coeExpressions.b.a(entry.getKey(), str);
                }
            }
        }
        pause();
    }

    public final void stop(boolean z) {
        this.mAnimStatus = AnimaStatus.Stop;
        if (z) {
            reset();
        }
    }

    public final void play(boolean z) {
        AnimaStatus animaStatus = this.mAnimStatus;
        AnimaStatus animaStatus2 = AnimaStatus.Play;
        if (animaStatus != animaStatus2) {
            if (z) {
                Choreographer.getInstance().postFrameCallback(this.frameCb);
            }
            this.mAnimStatusChanged = true;
        }
        this.mAnimStatus = animaStatus2;
    }

    public /* synthetic */ Animator(AnimatorValue animatorValue, ui2 ui2, uca uca, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(animatorValue, ui2, (i & 4) != 0 ? null : uca);
    }
}
