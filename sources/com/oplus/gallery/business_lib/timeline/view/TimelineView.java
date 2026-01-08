package com.oplus.gallery.business_lib.timeline.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.animation.COUIPhysicalAnimationUtil;
import com.coui.appcompat.scroll.COUIIOverScroller;
import com.coui.appcompat.scroll.SpringOverScroller;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.avk;
import com.oplus.aiunit.vision.brh;
import com.oplus.aiunit.vision.cph;
import com.oplus.aiunit.vision.crh;
import com.oplus.aiunit.vision.ct;
import com.oplus.aiunit.vision.d73;
import com.oplus.aiunit.vision.eao;
import com.oplus.aiunit.vision.eph;
import com.oplus.aiunit.vision.fph;
import com.oplus.aiunit.vision.gph;
import com.oplus.aiunit.vision.hdm;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kph;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.m7l;
import com.oplus.aiunit.vision.mae;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.nol;
import com.oplus.aiunit.vision.okl;
import com.oplus.aiunit.vision.qna;
import com.oplus.aiunit.vision.rna;
import com.oplus.aiunit.vision.sfm;
import com.oplus.aiunit.vision.sok;
import com.oplus.aiunit.vision.t6i;
import com.oplus.aiunit.vision.tfm;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tna;
import com.oplus.aiunit.vision.u6i;
import com.oplus.aiunit.vision.vae;
import com.oplus.aiunit.vision.vfm;
import com.oplus.aiunit.vision.xbm;
import com.oplus.aiunit.vision.xc3;
import com.oplus.aiunit.vision.y9e;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.widget.scroller.FastScrollerButtonView;
import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import com.oplus.gallery.business_lib.timeline.presentation.ProgressManager;
import com.oplus.gallery.business_lib.timeline.presentation.b;
import com.oplus.gallery.business_lib.timeline.view.d;
import com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel;
import com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* compiled from: TimelineView.kt */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0011(/49AHN¸\u0001¹\u0001º\u0001»\u0001¼\u0001B.\b\u0007\u0012\b\u0010²\u0001\u001a\u00030±\u0001\u0012\f\b\u0002\u0010´\u0001\u001a\u0005\u0018\u00010³\u0001\u0012\t\b\u0002\u0010µ\u0001\u001a\u00020\u001d¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\r\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0012\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u001c\u0010\u0019\u001a\u00020\u00072\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0016J\u000e\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001dJ\u000e\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0005J\u0010\u0010%\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010$J\u0010\u0010'\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010&R\"\u0010.\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00102\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R*\u00107\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00058\u0006@FX\u000e¢\u0006\u0012\n\u0004\b4\u0010)\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R$\u0010?\u001a\u0004\u0018\u0001088\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010@8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010R\u001a\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001b\u0010W\u001a\u00020S8BX\u0002¢\u0006\f\n\u0004\bT\u0010I\u001a\u0004\bU\u0010VR\u001b\u0010Z\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010KR\"\u0010b\u001a\u00020[8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR+\u0010h\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00058F@FX\u0002¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010+\"\u0004\bg\u0010-R+\u0010l\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\u00058F@FX\u0002¢\u0006\u0012\n\u0004\bi\u0010e\u001a\u0004\bj\u0010+\"\u0004\bk\u0010-R\"\u0010p\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bm\u0010)\u001a\u0004\bn\u0010+\"\u0004\bo\u0010-R\"\u0010r\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bq\u0010)\u001a\u0004\br\u0010+\"\u0004\bs\u0010-R\u001b\u0010x\u001a\u00020t8BX\u0002¢\u0006\f\n\u0004\bu\u0010I\u001a\u0004\bv\u0010wR\u001b\u0010}\u001a\u00020y8BX\u0002¢\u0006\f\n\u0004\bz\u0010I\u001a\u0004\b{\u0010|R\u001e\u0010\u0001\u001a\u00020~8BX\u0002¢\u0006\u000e\n\u0004\b\u0010I\u001a\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001Rd\u0010\u0001\u001a=\u0012\u0017\u0012\u00150\u0001¢\u0006\u000f\b\u0001\u0012\n\b\u0001\u0012\u0005\b\b(\u0001\u0012\u0017\u0012\u00150\u0001¢\u0006\u000f\b\u0001\u0012\n\b\u0001\u0012\u0005\b\b(\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u00030\u00018\u0006@\u0006X.¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R*\u0010§\u0001\u001a\u00030 \u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R.\u0010©\u0001\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00058\u0006@FX\u000e¢\u0006\u0015\n\u0005\b¨\u0001\u0010)\u001a\u0005\b©\u0001\u0010+\"\u0005\bª\u0001\u0010-R0\u0010°\u0001\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001d8\u0006@BX\u000e¢\u0006\u0017\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0005\b­\u0001\u0010K\"\u0006\b®\u0001\u0010¯\u0001¨\u0006½\u0001"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/view/TimelineView;", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/jt1$a;", "Lcom/oplus/gallery/foundation/uikit/responsiveui/c;", "Lcom/oplus/aiunit/vision/mae;", "", "visible", "", "setMaskVisible", "Lcom/oplus/aiunit/vision/y9e;", "listener", "setOnElementClickListener", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$e;", "setOnItemLongClickListener", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$k;", "placeHolder", "setPlaceHolder", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$i;", "setOnViewStateListener", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$g;", "interceptor", "setOnTouchEventInterceptor", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/eao;", "zoomConfigUpdater", "setZoomConfigUpdater", "Lcom/oplus/aiunit/vision/tna;", "strategy", "setSyncScrollStrategy", "", "topOverScrollDistance", "setTopOverScrollDistance", "bottomOverScrollDistance", "setBottomOverScrollDistance", "touchEventEnabled", "setTouchEventEnabled", "Lcom/oplus/gallery/business_lib/timeline/view/d$a;", "setOnZoomListener", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$d;", "setOnHorizontalSlideListener", com.baidu.mapauto.auth.net.a.b, "Z", "getOverScrollEnable", "()Z", "setOverScrollEnable", "(Z)V", "overScrollEnable", "b", "getDownInScrolling", "setDownInScrolling", "downInScrolling", "value", "c", "getRevertLayoutDirection", "setRevertLayoutDirection", "revertLayoutDirection", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$j;", "d", "Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$j;", "getVisibleChangeListener", "()Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$j;", "setVisibleChangeListener", "(Lcom/oplus/gallery/business_lib/timeline/view/TimelineView$j;)V", "visibleChangeListener", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "getLayoutCompleteListener", "()Lkotlin/jvm/functions/Function0;", "setLayoutCompleteListener", "(Lkotlin/jvm/functions/Function0;)V", "layoutCompleteListener", "f", "Lkotlin/Lazy;", "getScrollBarMinHeight", "()I", "scrollBarMinHeight", "Lcom/coui/appcompat/scroll/SpringOverScroller;", "g", "Lcom/coui/appcompat/scroll/SpringOverScroller;", "getDefaultOverScroller", "()Lcom/coui/appcompat/scroll/SpringOverScroller;", "defaultOverScroller", "", "m", "getScaledVerticalScrollFactor", "()F", "scaledVerticalScrollFactor", "p", "getFastScrollerMinHeight", "fastScrollerMinHeight", "Lcom/coui/appcompat/scroll/COUIIOverScroller;", "x", "Lcom/coui/appcompat/scroll/COUIIOverScroller;", "getOverScroller", "()Lcom/coui/appcompat/scroll/COUIIOverScroller;", "setOverScroller", "(Lcom/coui/appcompat/scroll/COUIIOverScroller;)V", "overScroller", "<set-?>", "y", "Lkotlin/properties/ReadWriteProperty;", "w", "setSelectionMode", "isSelectionMode", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "getCanShowSelectionMode", "setCanShowSelectionMode", "canShowSelectionMode", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getCanShowZoomInMode", "setCanShowZoomInMode", "canShowZoomInMode", "B", "isShowZoomInMode", "setShowZoomInMode", "Lcom/oplus/aiunit/vision/xbm;", ExifInterface.LONGITUDE_EAST, "getGestureDetector", "()Lcom/oplus/aiunit/vision/xbm;", "gestureDetector", "Landroid/view/GestureDetector;", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getClickGestureDetector", "()Landroid/view/GestureDetector;", "clickGestureDetector", "Lcom/oplus/gallery/business_lib/timeline/view/d;", "G", "getPinchController", "()Lcom/oplus/gallery/business_lib/timeline/view/d;", "pinchController", "Lcom/oplus/aiunit/vision/nol;", "P", "Lcom/oplus/aiunit/vision/nol;", "getSynergyTouchInterceptor", "()Lcom/oplus/aiunit/vision/nol;", "setSynergyTouchInterceptor", "(Lcom/oplus/aiunit/vision/nol;)V", "synergyTouchInterceptor", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "oldType", "newType", "Q", "Lkotlin/jvm/functions/Function2;", "getSwitchCallback", "()Lkotlin/jvm/functions/Function2;", "setSwitchCallback", "(Lkotlin/jvm/functions/Function2;)V", "switchCallback", "Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel;", "R", "Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel;", "getTimelineViewModel", "()Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel;", "setTimelineViewModel", "(Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel;)V", "timelineViewModel", "Ljava/lang/Runnable;", ExifInterface.LONGITUDE_WEST, "Ljava/lang/Runnable;", "getLayoutRunnable", "()Ljava/lang/Runnable;", "setLayoutRunnable", "(Ljava/lang/Runnable;)V", "layoutRunnable", "a0", "isLayoutEnabled", "setLayoutEnabled", "f0", "I", "getScrollState", "setScrollState", "(I)V", "scrollState", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "h", "i", "j", "k", "l", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTimelineView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineView.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineView\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1795:1\n33#2,3:1796\n33#2,3:1799\n1#3:1802\n1549#4:1803\n1620#4,3:1804\n1855#4,2:1807\n1855#4,2:1809\n1855#4,2:1817\n1855#4,2:1819\n262#5,2:1811\n262#5,2:1813\n368#5:1815\n350#5:1816\n*S KotlinDebug\n*F\n+ 1 TimelineView.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineView\n*L\n168#1:1796,3\n174#1:1799,3\n383#1:1803\n383#1:1804,3\n390#1:1807,2\n805#1:1809,2\n889#1:1817,2\n1579#1:1819,2\n832#1:1811,2\n836#1:1813,2\n866#1:1815\n866#1:1816\n*E\n"})
/* loaded from: classes8.dex */
public final class TimelineView extends View implements jt1.a, com.oplus.gallery.foundation.uikit.responsiveui.c, mae {
    public static final /* synthetic */ KProperty<Object>[] i0 = {it1.a(TimelineView.class, "isSelectionMode", "isSelectionMode()Z", 0), it1.a(TimelineView.class, "canShowSelectionMode", "getCanShowSelectionMode()Z", 0)};
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public y9e H;
    public e O;
    public nol P;
    public Function2<? super String, ? super String, Unit> Q;
    public TimelineViewModel R;
    public hdm S;
    public final d73 T;
    public final TimelineAccessibilityTouchHelper U;
    public final sok V;
    public Runnable W;

    /* renamed from: a  reason: collision with root package name */
    public boolean f13662a;
    public boolean a0;
    public boolean b;
    public i b0;
    public boolean c;
    public g c0;
    public j d;
    public final ArrayList d0;
    public Function0<Unit> e;
    public final ArrayList e0;
    public final Lazy f;
    public int f0;
    public final SpringOverScroller g;
    public final ArrayList g0;
    public final l h;
    public d h0;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final Lazy m;
    public final cph n;
    public final com.oplus.gallery.business_lib.timeline.presentation.b o;
    public final Lazy p;
    public FastScrollerButtonView q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public boolean w;
    public COUIIOverScroller x;
    public final b0 y;
    public final c0 z;

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public final class a implements GestureDetector.OnGestureListener {

        /* compiled from: TimelineView.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.view.TimelineView$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0681a extends Lambda implements Function0<String> {
            public static final C0681a INSTANCE = new C0681a();

            public C0681a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "ClickGestureProcessor onDown";
            }
        }

        /* compiled from: TimelineView.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "ClickGestureProcessor onSingleTapUp";
            }
        }

        /* compiled from: TimelineView.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onSingleTapUp fastDoubleClick preview picture return";
            }
        }

        /* compiled from: TimelineView.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isPreview;
            final /* synthetic */ int $position;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(int i, boolean z) {
                super(0);
                this.$position = i;
                this.$isPreview = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onSingleTapUp position:" + this.$position + " isPreview:" + this.$isPreview;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "p0");
            kg8.i("TIMELINE.TimelineView", C0681a.INSTANCE, 2);
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "p1");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "p0");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "p1");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "p0");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0085, code lost:
            if (com.oplus.aiunit.vision.tp.a.a(r10, r11, r1, r13, com.oplus.aiunit.vision.zln.g(r0), r0.B) != false) goto L_0x0087;
         */
        @Override // android.view.GestureDetector.OnGestureListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onSingleTapUp(android.view.MotionEvent r18) {
            /*
            // Method dump skipped, instructions count: 237
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.view.TimelineView.a.onSingleTapUp(android.view.MotionEvent):boolean");
        }
    }

    /* compiled from: TimelineView.kt */
    @SourceDebugExtension({"SMAP\nTimelineView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineView.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineView$GestureProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1795:1\n1855#2,2:1796\n*S KotlinDebug\n*F\n+ 1 TimelineView.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineView$GestureProcessor\n*L\n1333#1:1796,2\n*E\n"})
    /* loaded from: classes8.dex */
    public final class b implements GestureDetector.OnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13664a;
        public boolean b;
        public boolean c;
        public boolean d;

        /* compiled from: TimelineView.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onShowPress";
            }
        }

        /* compiled from: TimelineView.kt */
        /* renamed from: com.oplus.gallery.business_lib.timeline.view.TimelineView$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0682b extends Lambda implements Function0<String> {
            public static final C0682b INSTANCE = new C0682b();

            public C0682b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "GestureProcessor onSingleTapUp";
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            l lVar = TimelineView.this.h;
            TimelineView timelineView = TimelineView.this;
            timelineView.h.f13668a = false;
            timelineView.removeCallbacks(lVar);
            timelineView.getOverScroller().abortAnimation();
            this.f13664a = false;
            this.b = false;
            this.c = false;
            this.d = false;
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "eventMove");
            TimelineView timelineView = TimelineView.this;
            if (timelineView.u() || !this.c) {
                return false;
            }
            int i = -((int) f2);
            l lVar = timelineView.h;
            lVar.f13668a = true;
            int abs = Math.abs(i);
            TimelineView timelineView2 = TimelineView.this;
            if (abs < timelineView2.j) {
                timelineView2.setScrollState(0);
            } else {
                Integer valueOf = Integer.valueOf(i);
                int i2 = timelineView2.k;
                int intValue = ((Number) tgc.f(valueOf, Integer.valueOf(-i2), Integer.valueOf(i2))).intValue();
                lVar.c = timelineView2.n.d.i().A;
                timelineView2.getOverScroller().setInterpolator(lVar.f);
                if (timelineView2.getDisplay() != null && (timelineView2.getOverScroller() instanceof SpringOverScroller)) {
                    COUIIOverScroller overScroller = timelineView2.getOverScroller();
                    Intrinsics.checkNotNull(overScroller, "null cannot be cast to non-null type com.coui.appcompat.scroll.SpringOverScroller");
                    ((SpringOverScroller) overScroller).setRefreshRate(timelineView2.getDisplay().getRefreshRate());
                }
                timelineView2.getOverScroller().fling(0, lVar.c, 0, intValue, 0, 0, 0, 0);
                if (lVar.d) {
                    lVar.e = true;
                } else {
                    timelineView2.removeCallbacks(lVar);
                    timelineView2.postOnAnimation(lVar);
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            boolean z;
            Intrinsics.checkNotNullParameter(motionEvent2, "eventMove");
            boolean z2 = this.f13664a;
            TimelineView timelineView = TimelineView.this;
            if (!z2 && motionEvent != null) {
                float abs = Math.abs(motionEvent2.getX() - motionEvent.getX());
                float abs2 = Math.abs(motionEvent2.getY() - motionEvent.getY());
                if (((float) Math.sqrt((double) ((abs2 * abs2) + (abs * abs)))) > ((float) timelineView.l)) {
                    this.f13664a = true;
                    boolean z3 = false;
                    if (abs < abs2) {
                        this.c = true;
                    } else if (this.d) {
                        d dVar = timelineView.h0;
                        if (dVar == null || !dVar.b(motionEvent)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z && abs > abs2) {
                            this.b = true;
                        }
                    }
                    ViewParent parent = timelineView.getParent();
                    if (this.c || this.b) {
                        z3 = true;
                    }
                    parent.requestDisallowInterceptTouchEvent(z3);
                }
            } else if (this.c) {
                timelineView.m((int) f2);
            } else if (this.b) {
                d dVar2 = timelineView.h0;
                if (dVar2 != null) {
                    dVar2.a(motionEvent2);
                }
                Iterator it = timelineView.g0.iterator();
                while (it.hasNext()) {
                    ((c) it.next()).a();
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            kg8.i("TIMELINE.TimelineView", a.INSTANCE, 2);
            this.d = true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            kg8.i("TIMELINE.TimelineView", C0682b.INSTANCE, 2);
            return false;
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 TimelineView.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineView\n*L\n1#1,73:1\n169#2,4:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b0 extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineView f13665a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(Boolean bool, TimelineView timelineView) {
            super(bool);
            this.f13665a = timelineView;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            boolean z;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            boolean booleanValue = bool2.booleanValue();
            if (bool.booleanValue() != booleanValue) {
                TimelineView timelineView = this.f13665a;
                if (!timelineView.getCanShowZoomInMode() || !booleanValue) {
                    z = false;
                } else {
                    z = true;
                }
                timelineView.setShowZoomInMode(z);
                TimelineView.e(timelineView);
            }
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public interface c {
        void a();
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 TimelineView.kt\ncom/oplus/gallery/business_lib/timeline/view/TimelineView\n*L\n1#1,73:1\n175#2,3:74\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class c0 extends ObservableProperty<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TimelineView f13666a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(Boolean bool, TimelineView timelineView) {
            super(bool);
            this.f13666a = timelineView;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            Intrinsics.checkNotNullParameter(kProperty, "property");
            if (bool.booleanValue() != bool2.booleanValue()) {
                TimelineView.e(this.f13666a);
            }
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public interface d {
        void a(MotionEvent motionEvent);

        boolean b(MotionEvent motionEvent);
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $focusIndex;
        final /* synthetic */ String $targetPresentationType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(int i, String str) {
            super(0);
            this.$focusIndex = i;
            this.$targetPresentationType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startSwitchAnimation focusIndex:" + this.$focusIndex + " type:" + this.$targetPresentationType;
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public interface e {
        boolean h0(int i, MotionEvent motionEvent);
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public interface f {
        void b(int i);

        void c(int i, int i2);
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public interface g {
        boolean a(MotionEvent motionEvent);
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public interface h {
        void onTouchEvent(MotionEvent motionEvent);
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public interface i {
        boolean a(int i, boolean z);
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public interface j {
        void T0(String str, IntRange intRange, IntRange intRange2, IntRange intRange3);
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class k {

        /* renamed from: a  reason: collision with root package name */
        public final int f13667a;
        public final boolean b;

        public k(int i, boolean z) {
            this.f13667a = i;
            this.b = z;
        }

        public final boolean equals(Object obj) {
            k kVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof k) && this.f13667a == (kVar = (k) obj).f13667a && this.b == kVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (Integer.hashCode(this.f13667a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaceHolder(index=");
            sb.append(this.f13667a);
            sb.append(", decorationVisible=");
            return lg2.c(sb, this.b, ')');
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public final class l implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public boolean f13668a;
        public boolean b;
        public int c;
        public boolean d;
        public boolean e;
        public final tfm f = new tfm();

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public l() {
        }

        public final void a(int i, int i2) {
            this.c = 0;
            TimelineView timelineView = TimelineView.this;
            timelineView.getOverScroller().startScroll(0, 0, 0, i, i2);
            if (this.d) {
                this.e = true;
                return;
            }
            timelineView.removeCallbacks(this);
            timelineView.postOnAnimation(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            TimelineView timelineView = TimelineView.this;
            timelineView.setScrollState(2);
            this.e = false;
            this.d = true;
            if (timelineView.getOverScroller().computeScrollOffset()) {
                int cOUICurrY = timelineView.getOverScroller().getCOUICurrY();
                this.c = cOUICurrY;
                timelineView.A(cOUICurrY - this.c, true);
                int scrollY = timelineView.getScrollY();
                if (scrollY != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.b = z;
                if (z) {
                    timelineView.getOverScroller().springBack(0, scrollY, 0, 0, 0, 0);
                }
                if (!timelineView.v()) {
                    if (this.d) {
                        this.e = true;
                    } else {
                        timelineView.removeCallbacks(this);
                        timelineView.postOnAnimation(this);
                    }
                }
            }
            this.d = false;
            if (this.e) {
                timelineView.removeCallbacks(this);
                timelineView.postOnAnimation(this);
            } else if (!timelineView.getOverScrollEnable() || !this.b) {
                kg8.e("TIMELINE.TimelineView", "[run]:ViewFlinger onListStopScrolling", null);
                timelineView.getOverScroller().abortAnimation();
                this.f13668a = false;
                timelineView.setScrollState(0);
            }
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function1<jt1<?>, Unit> {
        public static final m INSTANCE = new m();

        public m() {
            super(1);
        }

        public final void invoke(jt1<?> jt1) {
            Intrinsics.checkNotNullParameter(jt1, "it");
            jt1.A = -1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
            invoke(jt1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<GestureDetector> {
        final /* synthetic */ Context $context;
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Context context, TimelineView timelineView) {
            super(0);
            this.$context = context;
            this.this$0 = timelineView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GestureDetector invoke() {
            return new GestureDetector(this.$context, new a());
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(TimelineView timelineView) {
            super(0);
            this.this$0 = timelineView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.common_full_screen_scroller_min_height));
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<xbm> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xbm invoke() {
            return new xbm(this.$context);
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ jt1<?> $presentation;
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(jt1<?> jt1, TimelineView timelineView) {
            super(0);
            this.$presentation = jt1;
            this.this$0 = timelineView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLayoutComplete. requestType=" + this.$presentation.i.f4628a + "， visibleItemRange = " + this.this$0.n.d.i().p;
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLayoutComplete: Fragment is in background, skip";
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $itemRange;
        final /* synthetic */ String $type;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(String str, IntRange intRange) {
            super(0);
            this.$type = str;
            this.$itemRange = intRange;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onVisibleRangeChanged, type[" + this.$type + "], itemRange: " + this.$itemRange + " invalid, return.";
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ IntRange $blockRange;
        final /* synthetic */ IntRange $itemRange;
        final /* synthetic */ boolean $newLayout;
        final /* synthetic */ IntRange $nodeRange;
        final /* synthetic */ String $type;
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(TimelineView timelineView, String str, IntRange intRange, IntRange intRange2, IntRange intRange3, boolean z) {
            super(0);
            this.this$0 = timelineView;
            this.$type = str;
            this.$nodeRange = intRange;
            this.$blockRange = intRange2;
            this.$itemRange = intRange3;
            this.$newLayout = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onVisibleRangeChanged. isFling:" + this.this$0.h.f13668a + ", type[" + this.$type + "],node[" + this.$nodeRange + "],block[" + this.$blockRange + "],item[" + this.$itemRange + "],newLayout=" + this.$newLayout;
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<d> {
        final /* synthetic */ Context $context;
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(Context context, TimelineView timelineView) {
            super(0);
            this.$context = context;
            this.this$0 = timelineView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final d invoke() {
            return new d(this.$context, this.this$0.o.l);
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class w implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f13669a;

        public w(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f13669a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f13669a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f13669a;
        }

        public final int hashCode() {
            return this.f13669a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f13669a.invoke(obj);
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<Float> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(ViewConfigurationCompat.getScaledVerticalScrollFactor(ViewConfiguration.get(this.$context), this.$context));
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<Integer> {
        final /* synthetic */ TimelineView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(TimelineView timelineView) {
            super(0);
            this.this$0 = timelineView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.this$0.getResources().getDimensionPixelSize(R$dimen.common_toolbar_height));
        }
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function1<jt1<?>, Unit> {
        final /* synthetic */ boolean $visible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(boolean z) {
            super(1);
            this.$visible = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
            invoke(jt1);
            return Unit.INSTANCE;
        }

        public final void invoke(jt1<?> jt1) {
            Intrinsics.checkNotNullParameter(jt1, "it");
            boolean z = this.$visible;
            jt1.getClass();
            jt1.x.setValue(jt1, jt1.C[2], Boolean.valueOf(z));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void M(TimelineView timelineView, int i2, int i3, Interpolator interpolator) {
        timelineView.setScrollState(2);
        timelineView.t = true;
        timelineView.x.setInterpolator(interpolator);
        timelineView.x.startScroll(0, i2, 0, i3, 250);
        timelineView.invalidate();
    }

    public static /* synthetic */ void O(TimelineView timelineView, int i2, String str, long j2, rna rna, int i3) {
        if ((i3 & 4) != 0) {
            j2 = 500;
        }
        timelineView.N(i2, str, j2, rna, false);
    }

    public static final void e(TimelineView timelineView) {
        timelineView.getClass();
        timelineView.n.c(new vfm(timelineView));
        if (timelineView.w()) {
            hdm hdm = timelineView.S;
            if (hdm != null) {
                hdm.j(timelineView.getCanShowSelectionMode(), timelineView.getCanShowSelectionMode());
            }
        } else {
            hdm hdm2 = timelineView.S;
            if (hdm2 != null) {
                hdm2.k();
            }
        }
        timelineView.invalidate();
    }

    private final GestureDetector getClickGestureDetector() {
        return (GestureDetector) this.F.getValue();
    }

    private final int getFastScrollerMinHeight() {
        return ((Number) this.p.getValue()).intValue();
    }

    private final xbm getGestureDetector() {
        return (xbm) this.E.getValue();
    }

    private final d getPinchController() {
        return (d) this.G.getValue();
    }

    private final float getScaledVerticalScrollFactor() {
        return ((Number) this.m.getValue()).floatValue();
    }

    private final int getScrollBarMinHeight() {
        return ((Number) this.f.getValue()).intValue();
    }

    /* access modifiers changed from: private */
    public final void setScrollState(int i2) {
        if (this.f0 != i2) {
            this.f0 = i2;
            Iterator it = this.e0.iterator();
            while (it.hasNext()) {
                ((f) it.next()).c(this.f0, getScrollY() + G());
            }
            int i3 = this.f0;
            if (i3 == 0) {
                boolean z2 = OplusJankWrapper.f13292a;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                OplusJankWrapper.c(context, 1, "timeline_scroll", OplusJankWrapper.ScrollState.Idle);
                if (getScrollY() == 0) {
                    this.n.d.b();
                }
            } else if (i3 == 1) {
                boolean z3 = OplusJankWrapper.f13292a;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                OplusJankWrapper.c(context2, 1, "timeline_scroll", OplusJankWrapper.ScrollState.Drag);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(int r5, boolean r6) {
        /*
            r4 = this;
            int r0 = r4.getScrollY()
            r1 = 0
            if (r0 >= 0) goto L_0x0015
            int r0 = r4.getScrollY()
            int r0 = r0 + r5
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            int r2 = r4.getScrollY()
            goto L_0x0028
        L_0x0015:
            int r0 = r4.getScrollY()
            if (r0 <= 0) goto L_0x002a
            int r0 = r4.getScrollY()
            int r0 = r0 + r5
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            int r2 = r4.getScrollY()
        L_0x0028:
            int r0 = r0 - r2
            goto L_0x002b
        L_0x002a:
            r0 = r1
        L_0x002b:
            boolean r2 = r4.f13662a
            if (r2 == 0) goto L_0x0032
            super.scrollBy(r1, r0)
        L_0x0032:
            int r0 = r5 - r0
            com.oplus.aiunit.vision.cph r2 = r4.n
            com.oplus.aiunit.vision.jt1<?> r3 = r2.d
            com.oplus.gallery.business_lib.timeline.layout.BaseLayouter r3 = r3.i()
            int r3 = com.oplus.gallery.business_lib.timeline.layout.BaseLayouter.Q(r3, r0)
            if (r6 == 0) goto L_0x0047
            if (r0 == 0) goto L_0x0047
            r2.g()
        L_0x0047:
            int r0 = r0 - r3
            boolean r6 = r4.f13662a
            if (r6 == 0) goto L_0x004f
            super.scrollBy(r1, r0)
        L_0x004f:
            if (r5 == 0) goto L_0x0054
            r4.D()
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.view.TimelineView.A(int, boolean):void");
    }

    public final void B(long j2) {
        Boolean bool;
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.W);
        }
        Handler handler2 = getHandler();
        if (handler2 != null) {
            bool = Boolean.valueOf(handler2.postDelayed(this.W, j2));
        } else {
            bool = null;
        }
        kg8.e("TIMELINE.TimelineView", "postLayoutDelay, result = " + bool, null);
    }

    public final void C() {
        boolean z2 = true;
        if (getResources().getConfiguration().getLayoutDirection() != 1) {
            z2 = false;
        }
        cph cph = this.n;
        cph.getClass();
        cph.c(new fph(z2));
    }

    public final void D() {
        boolean z2;
        Handler handler;
        cph cph = this.n;
        boolean z3 = true;
        if (cph.d.h()) {
            if (getVerticalScrollbarThumbDrawable() == null) {
                setVerticalScrollbarThumbDrawable(getContext().getDrawable(R$drawable.base_internal_scroller_bar));
                setScrollbarFadingEnabled(true);
            }
            awakenScrollBars();
            return;
        }
        boolean j2 = j();
        if (((float) cph.d.i().F()) > ((float) getHeight()) * 5.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && j2) {
            FastScrollerButtonView fastScrollerButtonView = this.q;
            if (fastScrollerButtonView != null) {
                fastScrollerButtonView.setVisibility(0);
            }
            Handler handler2 = getHandler();
            d73 d73 = this.T;
            if (handler2 != null) {
                handler2.removeCallbacks(d73);
            }
            FastScrollerButtonView fastScrollerButtonView2 = this.q;
            if (fastScrollerButtonView2 == null || fastScrollerButtonView2.isPressed()) {
                z3 = false;
            }
            if (z3 && (handler = getHandler()) != null) {
                handler.postDelayed(d73, 2000);
            }
        } else if (!j2) {
            FastScrollerButtonView fastScrollerButtonView3 = this.q;
            if (fastScrollerButtonView3 != null) {
                fastScrollerButtonView3.setVisibilityWithoutAnimation(8);
            }
        } else {
            FastScrollerButtonView fastScrollerButtonView4 = this.q;
            if (fastScrollerButtonView4 != null) {
                fastScrollerButtonView4.setVisibility(8);
            }
        }
    }

    public final void E(int i2) {
        if (i2 != -1) {
            cph cph = this.n;
            BaseLayouter i3 = cph.d.i();
            i3.N(false, i2, i3.F);
            Rect rect = i3.F;
            if (!rect.isEmpty()) {
                int height = rect.height();
                int i4 = i3.i;
                int i5 = i3.j;
                if (height >= (i4 - i5) - i3.k) {
                    i3.R(i2);
                } else {
                    if (rect.top < i3.t() + i3.A + i5) {
                        BaseLayouter.U(i3, (rect.top - i3.j) - i3.t());
                    } else if (rect.bottom > ((i3.A + i3.i) - i3.k) - i3.t()) {
                        BaseLayouter.U(i3, (i3.t() + (rect.bottom + i3.k)) - i3.i);
                    }
                }
            }
            cph.g();
        }
    }

    public final int F() {
        return this.n.d.i().S() - H();
    }

    public final int G() {
        return this.n.d.i().A - H();
    }

    public final int H() {
        return this.n.d.i().T();
    }

    public final void I(int i2) {
        hdm hdm = this.S;
        boolean z2 = false;
        if (hdm != null && hdm.b) {
            z2 = true;
        }
        if (!z2 && !this.o.c() && !u()) {
            this.h.a(-G(), i2);
        }
    }

    public final void J(int i2) {
        Intrinsics.checkNotNullParameter("DAY", "pType");
        cph cph = this.n;
        cph.getClass();
        Intrinsics.checkNotNullParameter("DAY", "type");
        jt1<?> f2 = cph.f("DAY");
        if (f2 != null) {
            BaseLayouter i3 = f2.i();
            if (i3.C != i2) {
                boolean z2 = i3.z();
                i3.C = i2;
                i3.a(i3.T(), z2);
            }
        }
    }

    public final void K(int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(str, "presentationType");
        jt1<?> d2 = this.n.d(str);
        if (d2 != null) {
            d2.I(i2, i3);
        }
    }

    public final void L() {
        if (!this.o.c()) {
            int G = this.n.d.G();
            if (!u() && G > 0) {
                this.h.a(G, 300);
            }
        }
    }

    public final void N(int i2, String str, long j2, rna rna, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "targetPresentationType");
        Intrinsics.checkNotNullParameter(rna, "switchStrategy");
        kg8.i("TIMELINE.TimelineView", new d0(i2, str), 2);
        com.oplus.gallery.business_lib.timeline.presentation.b bVar = this.o;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(str, "targetPresentationType");
        Intrinsics.checkNotNullParameter(rna, "switchStrategy");
        cph cph = bVar.b;
        if (Intrinsics.areEqual(str, cph.d.i.f4628a)) {
            kg8.o("PresentationSwitchProcessor", "startSwitchAnimation. Current presentation is already " + str + ". skip...", null);
            return;
        }
        Function1<? super eao, Unit> function1 = bVar.k;
        eao eao = bVar.d;
        if (function1 != null) {
            function1.invoke(eao);
        }
        if (!cph.e(eao.d) && !z2) {
            kg8.i("PresentationSwitchProcessor", brh.INSTANCE, 2);
        } else if (eao.d.isEmpty()) {
            kg8.i("PresentationSwitchProcessor", crh.INSTANCE, 2);
        } else {
            bVar.d();
            bVar.h = rna;
            ProgressManager progressManager = bVar.j;
            if (progressManager.f().a() || Intrinsics.areEqual(cph.d.i.f4628a, str)) {
                LinkedHashMap linkedHashMap = bVar.g;
                if (i2 != -1) {
                    linkedHashMap.clear();
                } else {
                    Integer num = (Integer) linkedHashMap.get(cph.d.i.f4628a);
                    if (num != null) {
                        i2 = num.intValue();
                    } else {
                        i2 = -1;
                    }
                }
                progressManager.i(cph.d.i.f4628a, CollectionsKt.listOf((Object[]) new String[]{cph.d.i.f4628a, str}));
                linkedHashMap.put(cph.d.i.f4628a, Integer.valueOf(i2));
                if (!Intrinsics.areEqual(cph.d.i.f4628a, str)) {
                    progressManager.a(str, j2, eao.b);
                    return;
                }
                return;
            }
            Intrinsics.checkNotNullParameter(str, RequestParamConstant.PARAM_KEY_FLAG);
            kg8.c("ProgressManager", 3, new t6i(str));
            ArrayList arrayList = progressManager.g;
            int indexOf = arrayList.indexOf(progressManager.e);
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    arrayList.add(str);
                    break;
                }
                if (!(StringsKt__StringsKt.contains$default((CharSequence) arrayList.get(i3), "PLACE_HOLDER_FLAG", false, 2, (Object) null))) {
                    if (i3 < indexOf) {
                        arrayList.set(i3, "PLACE_HOLDER_FLAG" + i3);
                    } else if (Intrinsics.areEqual(arrayList.get(i3), str)) {
                        kg8.c("ProgressManager", 3, new u6i(str, progressManager));
                        break;
                    }
                }
                i3++;
            }
            progressManager.a(str, j2, eao.b);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:83:0x0148 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00a7 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void P(java.util.List<? extends com.oplus.aiunit.vision.jt1<?>> r17, boolean r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 746
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.view.TimelineView.P(java.util.List, boolean, boolean):void");
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        if (bVar.j.b()) {
            this.n.c(q.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.jt1.a
    public final void b(jt1<?> jt1) {
        FastScrollerButtonView fastScrollerButtonView;
        Pair<Integer, Integer> pair;
        Intrinsics.checkNotNullParameter(jt1, "presentation");
        kg8.c("TIMELINE.TimelineView", 3, new r(jt1, this));
        boolean areEqual = Intrinsics.areEqual(jt1, this.n.d);
        if (areEqual && !xc3.f12048a && (!jt1.i().m.isEmpty() || jt1.j == 0)) {
            post(new sfm());
        }
        if (!this.s) {
            kg8.c("TIMELINE.TimelineView", 3, s.INSTANCE);
            return;
        }
        BaseLayouter i2 = jt1.i();
        if (i2.c() > 0 && (pair = i2.g) != null) {
            int intValue = pair.getFirst().intValue();
            int intValue2 = pair.getSecond().intValue();
            Rect rect = i2.F;
            i2.N(false, intValue, rect);
            BaseLayouter.U(i2, rect.top - intValue2);
            i2.g = null;
            jt1.y = false;
        }
        if (areEqual) {
            onScrollChanged(getScrollX(), getScrollY(), getScrollX(), getScrollY());
            invalidate();
            if (!j() && (fastScrollerButtonView = this.q) != null) {
                fastScrollerButtonView.setVisibilityWithoutAnimation(8);
            }
        }
        Function0<Unit> function0 = this.e;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.mae
    public final void c(String str, IntRange intRange, IntRange intRange2, IntRange intRange3, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        if (intRange3.isEmpty()) {
            kg8.P("TIMELINE.TimelineView", null, new t(str, intRange3), 2);
            return;
        }
        kg8.i("TIMELINE.TimelineView", new u(this, str, intRange, intRange2, intRange3, z2), 2);
        TimelineViewModel timelineViewModel = getTimelineViewModel();
        timelineViewModel.getClass();
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = timelineViewModel.p;
        if (eVar != null) {
            eVar.c(str, intRange3, intRange2, intRange);
        }
        timelineViewModel.w.put(str, intRange);
        timelineViewModel.b0(str, intRange, "setVisibleRange");
        j jVar = this.d;
        if (jVar != null) {
            jVar.T0(str, intRange, intRange2, intRange3);
        }
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        if ((i2 <= 0 || this.n.d.i().y()) && (i2 >= 0 || t())) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void computeScroll() {
        boolean z2;
        com.oplus.gallery.business_lib.timeline.presentation.b bVar = this.o;
        if (bVar.c()) {
            ProgressManager progressManager = bVar.j;
            if (!progressManager.f().a()) {
                if (progressManager.g.size() > 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !progressManager.f().a()) {
                    boolean computeScrollOffset = progressManager.f().computeScrollOffset();
                    vae vae = progressManager.f13651a;
                    if (computeScrollOffset) {
                        if (progressManager.f().b.b != progressManager.c) {
                            progressManager.j(progressManager.f().b.b);
                        }
                        vae.onUpdate();
                        if (progressManager.f().a()) {
                            progressManager.f().abortAnimation();
                            kg8.b("ProgressManager", 3, "computeScroll isFinished before end ");
                            vae.a();
                            progressManager.f = ProgressManager.ZoomState.NORMAL;
                        }
                    } else {
                        progressManager.f().abortAnimation();
                        kg8.b("ProgressManager", 3, "computeScroll computeScrollOffset false");
                        vae.a();
                        progressManager.f = ProgressManager.ZoomState.NORMAL;
                    }
                }
            }
        }
        boolean u2 = u();
        boolean z3 = this.f13662a;
        if ((!z3 || !u2) && !this.t) {
            if (z3 && this.w && !u2) {
                this.x.abortAnimation();
                kg8.e("TIMELINE.TimelineView", "[computeScroll]: else overScroller", null);
                z();
            }
        } else if (this.x.computeScrollOffset()) {
            int cOUICurrY = this.x.getCOUICurrY() - getScrollY();
            if (cOUICurrY != 0) {
                A(cOUICurrY, true);
            }
            if (this.x.isCOUIFinished()) {
                this.x.abortAnimation();
                kg8.e("TIMELINE.TimelineView", "[computeScroll]: overScroller.isCOUIFinished", null);
                z();
            } else {
                setScrollState(2);
            }
            if (!awakenScrollBars()) {
                postInvalidateOnAnimation();
            }
        }
        this.w = u2;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        int computeVerticalScrollRange = computeVerticalScrollRange();
        return RangesKt.coerceAtLeast((computeVerticalScrollRange * computeVerticalScrollRange) / RangesKt.coerceAtLeast(this.n.d.i().F(), 1), getScrollBarMinHeight());
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        int F = this.n.d.i().F();
        int computeVerticalScrollRange = computeVerticalScrollRange();
        int computeVerticalScrollExtent = computeVerticalScrollExtent();
        return (int) ((((float) (computeVerticalScrollRange - computeVerticalScrollExtent)) / ((float) RangesKt.coerceAtLeast(getHeight(), 1))) * (((float) ((G() * computeVerticalScrollRange) + ((-H()) * F))) / ((float) RangesKt.coerceAtLeast(F - computeVerticalScrollRange, 1))));
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        return this.n.d.i().T() + getHeight();
    }

    @Override // com.oplus.aiunit.vision.mae
    public final void d(String str, IntRange intRange, IntRange intRange2, IntRange intRange3) {
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        TimelineViewModel timelineViewModel = getTimelineViewModel();
        timelineViewModel.getClass();
        Intrinsics.checkNotNullParameter(str, "type");
        Intrinsics.checkNotNullParameter(intRange3, "itemRange");
        Intrinsics.checkNotNullParameter(intRange2, "blockRange");
        Intrinsics.checkNotNullParameter(intRange, "nodeRange");
        com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = timelineViewModel.p;
        if (eVar != null) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(intRange3, "itemRange");
            Intrinsics.checkNotNullParameter(intRange2, "blockRange");
            Intrinsics.checkNotNullParameter(intRange, "nodeRange");
            com.oplus.gallery.business_lib.timeline.viewmodel.a d2 = eVar.d(str);
            if (d2 != null) {
                d2.K(intRange3, intRange2, intRange);
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.U.dispatchHoverEvent(motionEvent);
    }

    public final void g(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "listener");
        ArrayList arrayList = this.e0;
        if (!arrayList.contains(fVar)) {
            arrayList.add(fVar);
        }
    }

    public final boolean getCanShowSelectionMode() {
        return this.z.getValue(this, i0[1]).booleanValue();
    }

    public final boolean getCanShowZoomInMode() {
        return this.A;
    }

    public final SpringOverScroller getDefaultOverScroller() {
        return this.g;
    }

    public final boolean getDownInScrolling() {
        return this.b;
    }

    public final Function0<Unit> getLayoutCompleteListener() {
        return this.e;
    }

    public final Runnable getLayoutRunnable() {
        return this.W;
    }

    public final boolean getOverScrollEnable() {
        return this.f13662a;
    }

    public final COUIIOverScroller getOverScroller() {
        return this.x;
    }

    public final boolean getRevertLayoutDirection() {
        return this.c;
    }

    public final int getScrollState() {
        return this.f0;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, kotlin.Unit>, kotlin.jvm.functions.Function2<java.lang.String, java.lang.String, kotlin.Unit> */
    public final Function2<String, String, Unit> getSwitchCallback() {
        return this.Q;
    }

    public final nol getSynergyTouchInterceptor() {
        return this.P;
    }

    public final TimelineViewModel getTimelineViewModel() {
        TimelineViewModel timelineViewModel = this.R;
        if (timelineViewModel != null) {
            return timelineViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timelineViewModel");
        return null;
    }

    public final j getVisibleChangeListener() {
        return this.d;
    }

    public final void h(h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "listener");
        ArrayList arrayList = this.d0;
        if (!arrayList.contains(hVar)) {
            arrayList.add(hVar);
        }
    }

    public final void i(okl okl) {
        Intrinsics.checkNotNullParameter(okl, "listener");
        com.oplus.gallery.business_lib.timeline.presentation.b bVar = this.o;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(okl, "listener");
        ArrayList<okl> arrayList = bVar.e;
        if (!arrayList.contains(okl)) {
            arrayList.add(okl);
        }
    }

    public final boolean j() {
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        FastScrollerButtonView fastScrollerButtonView = this.q;
        if (fastScrollerButtonView != null) {
            int height = getHeight();
            ViewGroup.LayoutParams layoutParams = fastScrollerButtonView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                i3 = marginLayoutParams.bottomMargin;
            } else {
                i3 = 0;
            }
            int i5 = height - i3;
            ViewGroup.LayoutParams layoutParams2 = fastScrollerButtonView.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            }
            if (marginLayoutParams2 != null) {
                i4 = marginLayoutParams2.topMargin;
            } else {
                i4 = 0;
            }
            i2 = i5 - i4;
        } else {
            i2 = 0;
        }
        if (i2 > getFastScrollerMinHeight() && this.q != null) {
            getFastScrollerMinHeight();
        }
        if (i2 > getFastScrollerMinHeight()) {
            return true;
        }
        return false;
    }

    public final void k() {
        this.o.g.clear();
        this.n.c(m.INSTANCE);
    }

    public final String l() {
        return this.n.d.i.f4628a;
    }

    public final void m(int i2) {
        setScrollState(1);
        boolean z2 = false;
        this.w = false;
        int scrollY = getScrollY();
        if (scrollY > this.v || scrollY < (-this.u)) {
            z2 = true;
        }
        if (z2) {
            i2 = COUIPhysicalAnimationUtil.calcRealOverScrollDist(i2, scrollY, this.i);
        }
        A(i2, true);
    }

    public final void n(PrintWriter printWriter) {
        Object obj;
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        try {
            Result.Companion companion = Result.Companion;
            printWriter.println("\n\n\n");
            TimelineViewModel timelineViewModel = getTimelineViewModel();
            timelineViewModel.getClass();
            Intrinsics.checkNotNullParameter(printWriter, "writer");
            com.oplus.gallery.business_lib.timeline.viewmodel.e eVar = timelineViewModel.p;
            if (eVar != null) {
                Intrinsics.checkNotNullParameter(printWriter, "writer");
                eVar.a(new avk(printWriter));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(printWriter, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.o("TIMELINE.TimelineView", "dump fail, error message: ", r2);
        }
    }

    public final int o(int i2, int i3) {
        return jt1.g(this.n.d, i2, getScrollY() + i3, false, 60);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xbm gestureDetector = getGestureDetector();
        gestureDetector.f12044a = new b();
        gestureDetector.b = this;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.T);
        }
        xbm gestureDetector = getGestureDetector();
        gestureDetector.g = false;
        gestureDetector.h = false;
        gestureDetector.f12044a = null;
        gestureDetector.b = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.translate((float) getPaddingStart(), 0.0f);
        cph cph = this.n;
        cph.getClass();
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LinkedHashMap linkedHashMap = cph.c;
        Iterator it = linkedHashMap.entrySet().iterator();
        boolean z2 = false;
        while (true) {
            qna qna = null;
            if (!it.hasNext()) {
                break;
            }
            jt1 jt1 = (jt1) ((Map.Entry) it.next()).getValue();
            qna qna2 = jt1.n;
            if (qna2 != null) {
                if (!qna2.c()) {
                    qna = qna2;
                }
                if (qna != null) {
                    jt1.f(canvas);
                    z2 = true;
                }
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            jt1 jt12 = (jt1) entry.getValue();
            qna qna3 = jt12.n;
            if (qna3 != null) {
                if (!qna3.c()) {
                    qna3 = null;
                }
                if (qna3 != null) {
                    jt12.f(canvas);
                    z2 = true;
                }
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            jt1 jt13 = (jt1) entry2.getValue();
            if (jt13.n != null) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                if (jt13.n != null) {
                    jt13.x(canvas);
                }
                z2 = true;
            }
        }
        if (!z2) {
            cph.d.f(canvas);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getAction() == 8 && (motionEvent.getSource() & 2) != 0) {
            scrollBy(0, (int) ((-motionEvent.getAxisValue(9)) * getScaledVerticalScrollFactor()));
        }
        return false;
    }

    @Override // android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        if (this.a0 && z2) {
            kg8.e("TIMELINE.TimelineView", "onLayout. width=" + getWidth() + ", height=" + getHeight() + ", paddingStart=" + getPaddingStart() + ", paddingEnd=" + getPaddingEnd(), null);
            Handler handler = getHandler();
            if (handler != null) {
                handler.removeCallbacks(this.W);
            }
            cph cph = this.n;
            cph.d.e();
            cph.c(new eph((getWidth() - getPaddingStart()) - getPaddingEnd(), getHeight()));
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        int scrollY = getScrollY() + G();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((f) it.next()).b(scrollY);
        }
        super.onScrollChanged(i2, i3, i4, i5);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:148:0x02b2, code lost:
        if (r6 != 3) goto L_0x0356;
     */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0259  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0269  */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
        // Method dump skipped, instructions count: 990
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.timeline.view.TimelineView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i2) {
        Intrinsics.checkNotNullParameter(view, "changedView");
        super.onVisibilityChanged(view, i2);
        if (i2 != 0) {
            this.o.a();
            l lVar = this.h;
            TimelineView timelineView = TimelineView.this;
            timelineView.h.f13668a = false;
            timelineView.removeCallbacks(lVar);
            timelineView.getOverScroller().abortAnimation();
            z();
            FastScrollerButtonView fastScrollerButtonView = this.q;
            if (fastScrollerButtonView != null) {
                fastScrollerButtonView.setVisibility(8);
            }
        }
    }

    public final Rect p(int i2) {
        Rect rect = new Rect();
        this.n.d.i().N(true, i2, rect);
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        rect.offset(iArr[0], iArr[1] - getScrollY());
        return rect;
    }

    public final String q(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        Rect rect = new Rect();
        int M = getTimelineViewModel().M(l(), str);
        BaseLayouter i2 = this.n.d.i();
        Lazy<ExecutorCoroutineDispatcher> lazy = BaseLayouter.Q;
        i2.N(false, M, rect);
        CropRatio.Companion.getClass();
        return CropRatio.b.a(((float) rect.width()) / ((float) rect.height())).getTypeName();
    }

    public final int r(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        return this.n.d.i().m(getTimelineViewModel().M(l(), str));
    }

    public final jt1<?> s(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        return this.n.d(str);
    }

    @Override // android.view.View
    public final void scrollBy(int i2, int i3) {
        boolean z2;
        boolean z3 = false;
        if (this.u <= 0 || getScrollY() >= 0 || i3 <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.v > 0 && getScrollY() > 0 && i3 < 0) {
            z3 = true;
        }
        if (z2 || z3) {
            A(i3, true);
            return;
        }
        cph cph = this.n;
        BaseLayouter.Q(cph.d.i(), i3);
        if (i3 != 0) {
            cph.g();
        }
        if (i3 != 0) {
            D();
        }
    }

    public final void setBottomOverScrollDistance(int i2) {
        this.v = i2;
    }

    public final void setCanShowSelectionMode(boolean z2) {
        this.z.setValue(this, i0[1], Boolean.valueOf(z2));
    }

    public final void setCanShowZoomInMode(boolean z2) {
        this.A = z2;
    }

    public final void setDownInScrolling(boolean z2) {
        this.b = z2;
    }

    public final void setLayoutCompleteListener(Function0<Unit> function0) {
        this.e = function0;
    }

    public final void setLayoutEnabled(boolean z2) {
        if (z2 != this.a0 && z2) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.removeCallbacks(this.W);
            }
            int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
            int height = getHeight();
            cph cph = this.n;
            cph.getClass();
            cph.c(new eph(width, height));
        }
        this.a0 = z2;
    }

    public final void setLayoutRunnable(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "<set-?>");
        this.W = runnable;
    }

    public final void setMaskVisible(boolean z2) {
        this.n.c(new z(z2));
    }

    public final void setOnElementClickListener(y9e y9e) {
        this.H = y9e;
    }

    public final void setOnHorizontalSlideListener(d dVar) {
        this.h0 = dVar;
    }

    public final void setOnItemLongClickListener(e eVar) {
        this.O = eVar;
    }

    public final void setOnTouchEventInterceptor(g gVar) {
        this.c0 = gVar;
    }

    public final void setOnViewStateListener(i iVar) {
        this.b0 = iVar;
    }

    public final void setOnZoomListener(d.a aVar) {
        if (aVar != null) {
            d pinchController = getPinchController();
            pinchController.getClass();
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            pinchController.f13673a = aVar;
            return;
        }
        d pinchController2 = getPinchController();
        b.d dVar = this.o.l;
        pinchController2.getClass();
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        pinchController2.f13673a = dVar;
    }

    public final void setOverScrollEnable(boolean z2) {
        this.f13662a = z2;
    }

    public final void setOverScroller(COUIIOverScroller cOUIIOverScroller) {
        Intrinsics.checkNotNullParameter(cOUIIOverScroller, "<set-?>");
        this.x = cOUIIOverScroller;
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
        cph cph = this.n;
        cph.getClass();
        kg8.e("TIMELINE.PresentationManager", "setPadding. paddingTop=" + i3 + ", paddingBottom=" + i5, null);
        cph.c(new kph(i3, i5));
    }

    public final void setPlaceHolder(k kVar) {
        cph cph = this.n;
        if (kVar == null) {
            cph.c(a0.INSTANCE);
            return;
        }
        jt1<?> jt1 = cph.d;
        if (!Intrinsics.areEqual(jt1.o, kVar)) {
            jt1.o = kVar;
            jt1.B(kVar);
            jt1.o().invalidate();
        }
    }

    public final void setRevertLayoutDirection(boolean z2) {
        if (this.c != z2) {
            this.c = z2;
            nl.f("setRevertLayoutDirection. ", z2, "TIMELINE.TimelineView", null);
            cph cph = this.n;
            if (cph.h != z2) {
                cph.h = z2;
                cph.c(new gph(z2));
            }
        }
    }

    public final void setSelectionMode(boolean z2) {
        this.y.setValue(this, i0[0], Boolean.valueOf(z2));
    }

    public final void setShowZoomInMode(boolean z2) {
        this.B = z2;
    }

    public final void setSwitchCallback(Function2<? super String, ? super String, Unit> function2) {
        this.Q = function2;
    }

    public final void setSyncScrollStrategy(tna tna) {
        Intrinsics.checkNotNullParameter(tna, "strategy");
        cph cph = this.n;
        cph.getClass();
        Intrinsics.checkNotNullParameter(tna, "<set-?>");
        cph.g = tna;
    }

    public final void setSynergyTouchInterceptor(nol nol) {
        this.P = nol;
    }

    public final void setTimelineViewModel(TimelineViewModel timelineViewModel) {
        Intrinsics.checkNotNullParameter(timelineViewModel, "<set-?>");
        this.R = timelineViewModel;
    }

    public final void setTopOverScrollDistance(int i2) {
        this.u = i2;
    }

    public final void setTouchEventEnabled(boolean z2) {
        nl.f("[setTouchEventEnable]: touchEventEnabled->", z2, "TIMELINE.TimelineView", null);
        this.r = z2;
    }

    public final void setVisibleChangeListener(j jVar) {
        this.d = jVar;
    }

    public final void setZoomConfigUpdater(Function1<? super eao, Unit> function1) {
        this.o.k = function1;
    }

    public final boolean t() {
        return this.n.d.i().z();
    }

    public final boolean u() {
        boolean z2;
        int scrollY = getScrollY();
        if (scrollY != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        i iVar = this.b0;
        if (iVar != null) {
            return iVar.a(scrollY, z2);
        }
        return z2;
    }

    public final boolean v() {
        if (this.x.isCOUIFinished() || this.x.getCOUICurrY() == this.x.getCOUIFinalY() || this.h.b) {
            return true;
        }
        return false;
    }

    public final boolean w() {
        return this.y.getValue(this, i0[0]).booleanValue();
    }

    public final boolean x() {
        return this.o.c();
    }

    public final boolean y() {
        int i2 = getPinchController().e;
        if (i2 == 1 || i2 == 2) {
            return true;
        }
        return false;
    }

    public final void z() {
        this.h.f13668a = false;
        this.t = false;
        kg8.e("TIMELINE.TimelineView", "[notifyOverScrollEnd]:isFling->false " + this.f0 + "->SCROLL_STATE_IDLE", null);
        setScrollState(0);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function1<jt1<?>, Unit> {
        public static final q INSTANCE = new q();

        public q() {
            super(1);
        }

        public final void invoke(jt1<?> jt1) {
            Intrinsics.checkNotNullParameter(jt1, "it");
            Iterator it = jt1.d.iterator();
            while (it.hasNext()) {
                ((m7l) it.next()).b();
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
            invoke(jt1);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ TimelineView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TimelineView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13662a = true;
        this.c = true;
        this.f = LazyKt.lazy(new y(this));
        SpringOverScroller springOverScroller = new SpringOverScroller(context);
        springOverScroller.setSpringBackTensionMultiple(2.15f);
        this.g = springOverScroller;
        this.h = new l();
        this.i = context.getResources().getDisplayMetrics().heightPixels;
        this.j = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.k = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.l = context.getResources().getDimensionPixelSize(R$dimen.base_timeline_scroll_slop);
        this.m = LazyKt.lazy(new x(context));
        cph cph = new cph(this, this);
        this.n = cph;
        this.o = new com.oplus.gallery.business_lib.timeline.presentation.b(this, cph);
        this.p = LazyKt.lazy(new o(this));
        this.r = true;
        this.x = springOverScroller;
        Delegates delegates = Delegates.INSTANCE;
        this.y = new b0(Boolean.FALSE, this);
        this.z = new c0(Boolean.TRUE, this);
        this.E = LazyKt.lazy(new p(context));
        this.F = LazyKt.lazy(new n(context, this));
        this.G = LazyKt.lazy(new v(context, this));
        this.T = new d73(this, 3);
        this.U = new TimelineAccessibilityTouchHelper(this);
        this.V = new sok(this);
        this.W = new ct(this, 5);
        this.a0 = true;
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new ArrayList();
    }

    /* compiled from: TimelineView.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function1<jt1<?>, Unit> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(1);
        }

        public final void invoke(jt1<?> jt1) {
            Intrinsics.checkNotNullParameter(jt1, "it");
            if (!Intrinsics.areEqual(jt1.o, (Object) null)) {
                jt1.o = null;
                jt1.B(null);
                jt1.o().invalidate();
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
            invoke(jt1);
            return Unit.INSTANCE;
        }
    }
}
