package com.oplus.gallery.business_lib.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.a65;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bu1;
import com.oplus.aiunit.vision.byb;
import com.oplus.aiunit.vision.cl4;
import com.oplus.aiunit.vision.cu1;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.fle;
import com.oplus.aiunit.vision.foa;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.igl;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.jpi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.ntk;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.po1;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qo1;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.ssc;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.uwe;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vm0;
import com.oplus.aiunit.vision.w4m;
import com.oplus.aiunit.vision.wi0;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.x2n;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.zh0;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AlbumSetAllViewModel.kt */
@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 É\u0001*\u000e\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00042\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u00020\b2\u00020\t:\u0002Ê\u0001B\u0013\u0012\b\u0010Æ\u0001\u001a\u00030Å\u0001¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001J\t\u0010\u0010\u001a\u00020\u000eH\u0001J\u0011\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001J\u001b\u0010\u0014\u001a\u0004\u0018\u00018\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H$¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u00020\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u001e\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004J(\u0010\u001d\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0018\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH\u0014J\b\u0010\"\u001a\u00020\u000eH\u0016J\b\u0010#\u001a\u00020\u000eH\u0016J\b\u0010$\u001a\u00020\u000eH\u0016J\b\u0010%\u001a\u00020\u000eH\u0016J\b\u0010&\u001a\u00020\u000eH\u0016J\b\u0010'\u001a\u00020\u000eH\u0014J\b\u0010(\u001a\u00020\u000eH\u0016J.\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\f2\u0012\b\u0002\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+H\u0014J0\u00105\u001a\u00020\u000e2\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001002\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00060+2\u0006\u00104\u001a\u00020\u001fH\u0004J.\u00108\u001a\u0002072\u0006\u00104\u001a\u00020\u001f2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060+2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0014J\u0018\u0010;\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001fH\u0016J\u0012\u0010<\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0006H\u0004J\u001a\u0010=\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+2\u0006\u0010)\u001a\u00020\u0006H\u0014J$\u0010A\u001a\u0004\u0018\u00010\u00062\b\u0010>\u001a\u0004\u0018\u00010\u00062\u0006\u0010?\u001a\u00020\u001f2\b\u0010@\u001a\u0004\u0018\u00010\u0002J6\u0010E\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u00072\u0014\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010C2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0016J,\u0010G\u001a\u00020\u000e2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060C2\u000e\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0014J\u0010\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010+H\u0014J\u001a\u0010I\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J\u0014\u0010K\u001a\u00020\u00172\n\u0010B\u001a\u0006\u0012\u0002\b\u00030JH\u0002J\u001a\u0010L\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010>\u001a\u0004\u0018\u00010\u0006H\u0002J(\u0010M\u001a\u0004\u0018\u00010\u00062\b\u0010>\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002H\u0002J\"\u0010O\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u00062\b\u0010>\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u001fH\u0002J\b\u0010Q\u001a\u00020PH\u0002J\u0018\u0010R\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\"\u0010V\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010S\u001a\u00020\u001f2\b\u0010U\u001a\u0004\u0018\u00010TH\u0002J\u0018\u0010X\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020P2\u0006\u00104\u001a\u00020\u001fH\u0002J(\u0010]\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u001f2\u0006\u0010Z\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020\u001f2\u0006\u0010\\\u001a\u00020\u001fH\u0002J\u0018\u0010^\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\u001f2\u0006\u0010Z\u001a\u00020\u001fH\u0002J\u0010\u0010_\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002R\"\u0010a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010`8\u0016X\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\"\u0010e\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010`8\u0016X\u0004¢\u0006\f\n\u0004\be\u0010b\u001a\u0004\bf\u0010dR\u001c\u0010g\u001a\u0004\u0018\u00010\u00198\u0016X\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001d\u0010p\u001a\u0004\u0018\u00010k8BX\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001b\u0010s\u001a\u00020\u00198TX\u0002¢\u0006\f\n\u0004\bq\u0010m\u001a\u0004\br\u0010jR\u001b\u0010x\u001a\u00020t8VX\u0002¢\u0006\f\n\u0004\bu\u0010m\u001a\u0004\bv\u0010wR!\u0010}\u001a\b\u0012\u0004\u0012\u00020.0y8DX\u0002¢\u0006\f\n\u0004\bz\u0010m\u001a\u0004\b{\u0010|R\u001e\u0010\u0001\u001a\u00020~8DX\u0002¢\u0006\u000e\n\u0004\b\u0010m\u001a\u0006\b\u0001\u0010\u0001R\u001e\u0010\u0001\u001a\t\u0012\u0004\u0012\u0002070\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R'\u00104\u001a\u00020\u001f8\u0004@\u0004X\u000e¢\u0006\u0017\n\u0005\b4\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u0012\u0012\r\u0012\u000b \u0001*\u0004\u0018\u00010\u001f0\u001f0\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R#\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020\u001f0\u00018\u0006¢\u0006\u0010\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u0019\u0010\u0001\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010\u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R8\u0010\u0001\u001a\u0011\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010\u001c\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R\u001a\u0010¦\u0001\u001a\u00030¥\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010¨\u0001\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0001R\u0018\u0010©\u0001\u001a\u00030¥\u00018\u0002XD¢\u0006\b\n\u0006\b©\u0001\u0010§\u0001R)\u0010ª\u0001\u001a\u00020\u00178\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\bª\u0001\u0010\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b­\u0001\u0010®\u0001R2\u0010°\u0001\u001a\u00020\u00172\u0007\u0010¯\u0001\u001a\u00020\u00178\u0006@FX\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010\u0001\u001a\u0006\b±\u0001\u0010¬\u0001\"\u0006\b²\u0001\u0010®\u0001R\u0017\u0010³\u0001\u001a\u00020\u001f8\u0002XD¢\u0006\b\n\u0006\b³\u0001\u0010\u0001R \u0010¸\u0001\u001a\u00030´\u00018BX\u0002¢\u0006\u000f\n\u0005\bµ\u0001\u0010m\u001a\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010º\u0001\u001a\u00030¹\u00018\u0002X\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0018\u0010¿\u0001\u001a\u00030¼\u00018VX\u0004¢\u0006\b\u001a\u0006\b½\u0001\u0010¾\u0001R\u001b\u0010Á\u0001\u001a\t\u0012\u0004\u0012\u0002070\u00018F¢\u0006\b\u001a\u0006\bÀ\u0001\u0010\u0001R#\u0010Ä\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060C8$X¤\u0004¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001¨\u0006Ë\u0001"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel;", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "Lcom/oplus/aiunit/vision/wmc;", "MODEL", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/jpi;", "Lcom/oplus/gallery/basebiz/uikit/AlbumViewData;", "Lcom/oplus/aiunit/vision/wi0;", "Lcom/oplus/aiunit/vision/ina;", "Lcom/oplus/aiunit/vision/yca;", "Lcom/oplus/gallery/business_lib/viewmodel/style/StyleType;", "type", "Lcom/oplus/gallery/standard_lib/graphics/StyleData;", "styleData", "", "addStyle", "clearAllStyle", "getStyle", "Landroid/os/Bundle;", "argument", "onCreateModel", "(Landroid/os/Bundle;)Lcom/oplus/gallery/framework/abilities/data/model/a;", "init", "", "needDiff", "", "entrance", "refresh", RequestData.TYPE_MODEL, "createReloadTask", "mediaSet", "", "index", "onCreateViewData", "onCreate", "onStart", "onPause", "onStop", "onDestroy", "onCleared", "onResume", "viewData", "thumbStyle", "", "Lcom/oplus/aiunit/vision/qlc;", "coverItems", "Lcom/oplus/aiunit/vision/ax1;", "createThumbnailTask", "Lcom/oplus/aiunit/vision/po1;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffUpdateEventCallback;", "differ", "dataList", "totalSize", "postUIData", "viewDataList", "Lcom/oplus/aiunit/vision/x2n;", "createUIDataInfo", "layoutStart", "layoutEnd", "setVisibleRange", "buildThumbnailTask", "getAlbumCoverItems", "oldViewData", "position", "data", "onReloadViewData", "task", "Lcom/oplus/aiunit/vision/bu1;", "result", "onReloadFinish", "it", "doReloadFinishResult", "generateFinalViewDataList", "reloadIfNeed", "Lcom/oplus/gallery/framework/abilities/taskmanage/task/AbsLoadTask;", "submitTask", "freeViewDataThumbnail", "buildViewDataIfNeed", "newViewData", "prepareThumbnail", "Lcom/oplus/aiunit/vision/vei;", "getAvailableRange", "setMoreSupportedAbilities", "layoutPosition", "Landroid/graphics/drawable/Drawable;", "oldDrawable", "addThumbnailTask", "visibleRange", "setActiveRange", "activeStart", "activeEnd", "oldStart", "oldEnd", "removeThumbnailTaskIfNeed", "buildThumbnailTaskIfNeed", "removeThumbnail", "", "linkages", "Ljava/util/Set;", "getLinkages", "()Ljava/util/Set;", "affinities", "getAffinities", TtmlNode.RUBY_CONTAINER, "Ljava/lang/String;", "getContainer", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/eoa;", "taskManagerAbility$delegate", "Lkotlin/Lazy;", "getTaskManagerAbility", "()Lcom/oplus/aiunit/vision/eoa;", "taskManagerAbility", "albumSetTaskName$delegate", "getAlbumSetTaskName", "albumSetTaskName", "Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy$delegate", "getTaskConfigStrategy", "()Lcom/oplus/aiunit/vision/xsl;", "taskConfigStrategy", "Lcom/oplus/aiunit/vision/w4m;", "thumbTaskManager$delegate", "getThumbTaskManager", "()Lcom/oplus/aiunit/vision/w4m;", "thumbTaskManager", "Lcom/oplus/aiunit/vision/vm0;", "thumbnailDispatcher$delegate", "getThumbnailDispatcher", "()Lcom/oplus/aiunit/vision/vm0;", "thumbnailDispatcher", "Landroidx/lifecycle/MutableLiveData;", "_resultLiveData", "Landroidx/lifecycle/MutableLiveData;", "I", "getTotalSize", "()I", "setTotalSize", "(I)V", "Landroidx/lifecycle/MediatorLiveData;", "kotlin.jvm.PlatformType", "internalTotalCountLiveData", "Landroidx/lifecycle/MediatorLiveData;", "Landroidx/lifecycle/LiveData;", "totalCountLiveData", "Landroidx/lifecycle/LiveData;", "getTotalCountLiveData", "()Landroidx/lifecycle/LiveData;", "isActive", "Z", "Lcom/oplus/gallery/framework/abilities/taskmanage/task/AbsLoadTask$PendingTaskState;", "pendingTaskState", "Lcom/oplus/gallery/framework/abilities/taskmanage/task/AbsLoadTask$PendingTaskState;", "Lcom/oplus/aiunit/vision/cu1;", "currentTask", "Lcom/oplus/aiunit/vision/cu1;", "getCurrentTask", "()Lcom/oplus/aiunit/vision/cu1;", "setCurrentTask", "(Lcom/oplus/aiunit/vision/cu1;)V", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "getModel", "()Lcom/oplus/gallery/framework/abilities/data/model/a;", "setModel", "(Lcom/oplus/gallery/framework/abilities/data/model/a;)V", "", "contentChangedRefreshLastTime", "J", "isContentDirty", "contentChangedRefreshMinTimeInterval", "diffEnable", "getDiffEnable", "()Z", "setDiffEnable", "(Z)V", "value", "needSkipRefreshData", "getNeedSkipRefreshData", "setNeedSkipRefreshData", "initVisibleCount", "Landroid/os/Handler;", "asyncHandler$delegate", "getAsyncHandler", "()Landroid/os/Handler;", "asyncHandler", "Lcom/oplus/aiunit/vision/o9e;", "contentChangedListener", "Lcom/oplus/aiunit/vision/o9e;", "Landroidx/lifecycle/Lifecycle$Event;", "getLifeCycleEvent", "()Landroidx/lifecycle/Lifecycle$Event;", "lifeCycleEvent", "getResultLiveData", "resultLiveData", "getReloadInfo", "()Lcom/oplus/aiunit/vision/bu1;", "reloadInfo", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", "b", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumSetAllViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetAllViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,800:1\n29#2:801\n81#3:802\n1#4:803\n1864#5,3:804\n*S KotlinDebug\n*F\n+ 1 AlbumSetAllViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel\n*L\n273#1:801\n273#1:802\n525#1:804,3\n*E\n"})
/* loaded from: classes8.dex */
public abstract class AlbumSetAllViewModel<MODEL extends com.oplus.gallery.framework.abilities.data.model.a<wmc>> extends BaseViewModel implements jpi<wmc, AlbumViewData, wi0>, ina, yca {
    private static final long CONTENT_CHANGED_REFRESH_MIN_TIME_INTERVAL = 800;
    private static final long DIFF_CLEAR_DELAY = 1000;
    private static final int MSG_CONTENT_CHANGED_REFRESH = 101;
    private static final String TAG = "AlbumSetAllViewModel";
    private final Set<String> affinities;
    private final String container;
    private long contentChangedRefreshLastTime;
    private cu1<?, ?, ?> currentTask;
    private final MediatorLiveData<Integer> internalTotalCountLiveData;
    private boolean isContentDirty;
    private final Set<String> linkages;
    private MODEL model;
    private boolean needSkipRefreshData;
    private final LiveData<Integer> totalCountLiveData;
    public static final b Companion = new b();
    private static final Lazy<HandlerThread> handlerThread$delegate = LazyKt.lazy(a.INSTANCE);
    private final /* synthetic */ igl $$delegate_0 = new igl();
    private final Lazy taskManagerAbility$delegate = LazyKt.lazy(new p0(this));
    private final Lazy albumSetTaskName$delegate = LazyKt.lazy(new d(this));
    private final Lazy taskConfigStrategy$delegate = LazyKt.lazy(new o0(this));
    private final Lazy thumbTaskManager$delegate = LazyKt.lazy(new q0(this));
    private final Lazy thumbnailDispatcher$delegate = LazyKt.lazy(new r0(this));
    private final MutableLiveData<x2n> _resultLiveData = new MutableLiveData<>();
    private int totalSize = -1;
    private boolean isActive = true;
    private AbsLoadTask.PendingTaskState pendingTaskState = AbsLoadTask.PendingTaskState.NONE;
    private final long contentChangedRefreshMinTimeInterval = CONTENT_CHANGED_REFRESH_MIN_TIME_INTERVAL;
    private boolean diffEnable = true;
    private final int initVisibleCount = 50;
    private final Lazy asyncHandler$delegate = LazyKt.lazy(new e(this));
    private final o9e contentChangedListener = new o9e() { // from class: com.oplus.aiunit.vision.yh0
        @Override // com.oplus.aiunit.vision.o9e
        public final void onContentChanged(a aVar, Uri uri) {
            AlbumSetAllViewModel.contentChangedListener$lambda$0(AlbumSetAllViewModel.this, aVar, uri);
        }
    };

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<HandlerThread> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a(AlbumSetAllViewModel.TAG);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel$onResume$1", f = "AlbumSetAllViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, Continuation<? super a0> continuation) {
            super(2, continuation);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a0(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.buildThumbnailTaskIfNeed(this.this$0.getReloadInfo().f.f11210a, this.this$0.getReloadInfo().f.b);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(1);
            this.this$0 = albumSetAllViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            List<AlbumViewData> generateFinalViewDataList = this.this$0.generateFinalViewDataList();
            if (generateFinalViewDataList != null) {
                AlbumSetAllViewModel<MODEL> albumSetAllViewModel = this.this$0;
                AlbumSetAllViewModel.postUIData$default(albumSetAllViewModel, null, generateFinalViewDataList, albumSetAllViewModel.getTotalSize(), 1, null);
            }
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<ax1, Unit> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> $this_run;
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, AlbumViewData albumViewData) {
            super(1);
            this.$this_run = albumSetAllViewModel;
            this.$viewData = albumViewData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ax1 ax1) {
            invoke(ax1);
            return Unit.INSTANCE;
        }

        public final void invoke(ax1 ax1) {
            Intrinsics.checkNotNullParameter(ax1, "it");
            this.$this_run.getThumbTaskManager().a(this.$viewData.getPosition(), ax1);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel$postUIData$1", f = "AlbumSetAllViewModel.kt", i = {}, l = {591}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ po1<BaseDiffUpdateEventCallback> $differ;
        final /* synthetic */ x2n $info;
        final /* synthetic */ int $totalSize;
        int label;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* compiled from: AlbumSetAllViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel$postUIData$1$1", f = "AlbumSetAllViewModel.kt", i = {}, l = {ModuleType.TYPE_CONTACTS_BLACKLIST}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ po1<BaseDiffUpdateEventCallback> $differ;
            int label;
            final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

            /* compiled from: AlbumSetAllViewModel.kt */
            /* renamed from: com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel$c0$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0699a extends Lambda implements Function0<String> {
                final /* synthetic */ po1<BaseDiffUpdateEventCallback> $differ;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0699a(po1<BaseDiffUpdateEventCallback> po1) {
                    super(0);
                    this.$differ = po1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "postActiveData clear sectionDiffer=" + this.$differ;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, po1<BaseDiffUpdateEventCallback> po1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = albumSetAllViewModel;
                this.$differ = po1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$differ, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(1000, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kg8.c(this.this$0.getTag(), 3, new C0699a(this.$differ));
                po1<BaseDiffUpdateEventCallback> po1 = this.$differ;
                kg8.c(po1.d(), 3, qo1.INSTANCE);
                po1.c().f13731a.clear();
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, x2n x2n, int i, po1<BaseDiffUpdateEventCallback> po1, Continuation<? super c0> continuation) {
            super(2, continuation);
            this.this$0 = albumSetAllViewModel;
            this.$info = x2n;
            this.$totalSize = i;
            this.$differ = po1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c0(this.this$0, this.$info, this.$totalSize, this.$differ, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ((AlbumSetAllViewModel) this.this$0)._resultLiveData.setValue(this.$info);
                ((AlbumSetAllViewModel) this.this$0).internalTotalCountLiveData.setValue(Boxing.boxInt(this.$totalSize));
                po1<BaseDiffUpdateEventCallback> po1 = this.$differ;
                boolean z = false;
                if (po1 != null && po1.e()) {
                    z = true;
                }
                if (z) {
                    CoroutineDispatcher b = tfj.b(Dispatchers.INSTANCE);
                    a aVar = new a(this.this$0, this.$differ, null);
                    this.label = 1;
                    if (BuildersKt.withContext(b, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.getTag() + "Load";
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ vei $range;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(int i, vei vei) {
            super(0);
            this.$index = i;
            this.$range = vei;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "prepareThumbnail fail, i:" + this.$index + ",r:" + this.$range;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Handler> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* compiled from: AlbumSetAllViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
                super(0);
                this.this$0 = albumSetAllViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.getTag() + ".MSG_CONTENT_CHANGED_REFRESH";
            }
        }

        /* compiled from: AlbumSetAllViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
                super(0);
                this.this$0 = albumSetAllViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                AlbumSetAllViewModel<MODEL> albumSetAllViewModel = this.this$0;
                albumSetAllViewModel.refresh(albumSetAllViewModel.getDiffEnable(), "onContentChanged");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        /* access modifiers changed from: private */
        public static final boolean invoke$lambda$0(AlbumSetAllViewModel albumSetAllViewModel, Message message) {
            Intrinsics.checkNotNullParameter(albumSetAllViewModel, "this$0");
            Intrinsics.checkNotNullParameter(message, "message");
            if (message.what != 101) {
                return true;
            }
            albumSetAllViewModel.contentChangedRefreshLastTime = SystemClock.elapsedRealtime();
            qi8.c(new a(albumSetAllViewModel), new b(albumSetAllViewModel));
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            AlbumSetAllViewModel.Companion.getClass();
            return new Handler(((HandlerThread) AlbumSetAllViewModel.handlerThread$delegate.getValue()).getLooper(), new zh0(this.this$0));
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canRefresh;
        final /* synthetic */ String $entrance;
        final /* synthetic */ boolean $needDiff;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(boolean z, boolean z2, AlbumSetAllViewModel<MODEL> albumSetAllViewModel, String str) {
            super(0);
            this.$needDiff = z;
            this.$canRefresh = z2;
            this.this$0 = albumSetAllViewModel;
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("refresh, diff=");
            sb.append(this.$needDiff);
            sb.append(", canRefresh=");
            sb.append(this.$canRefresh);
            sb.append(", isActive=");
            sb.append(((AlbumSetAllViewModel) this.this$0).isActive);
            sb.append(",entrance=");
            sb.append(this.$entrance);
            sb.append(",state=");
            cu1<?, ?, ?> currentTask = this.this$0.getCurrentTask();
            sb.append(currentTask != null ? currentTask.d : null);
            return sb.toString();
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(AlbumViewData albumViewData) {
            super(0);
            this.$viewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildThumbnailTask fail, data=" + this.$viewData;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel$refresh$2", f = "AlbumSetAllViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $currentTaskNeedDiff;
        final /* synthetic */ String $entrance;
        final /* synthetic */ boolean $needDiff;
        int label;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* compiled from: AlbumSetAllViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[refresh] no task submit";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, boolean z, boolean z2, String str, Continuation<? super f0> continuation) {
            super(2, continuation);
            this.this$0 = albumSetAllViewModel;
            this.$needDiff = z;
            this.$currentTaskNeedDiff = z2;
            this.$entrance = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f0(this.this$0, this.$needDiff, this.$currentTaskNeedDiff, this.$entrance, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbsLoadTask.RunningState runningState;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                cu1<?, ?, ?> currentTask = this.this$0.getCurrentTask();
                if (currentTask != null) {
                    runningState = currentTask.d;
                } else {
                    runningState = null;
                }
                if (runningState != AbsLoadTask.RunningState.CREATED) {
                    AlbumSetAllViewModel<MODEL> albumSetAllViewModel = this.this$0;
                    if (this.$needDiff || this.$currentTaskNeedDiff) {
                        z = true;
                    } else {
                        z = false;
                    }
                    albumSetAllViewModel.reloadIfNeed(z, this.$entrance);
                } else {
                    kg8.c(this.this$0.getTag(), 3, a.INSTANCE);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ int $activeEnd;
        final /* synthetic */ int $activeStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(int i, int i2) {
            super(0);
            this.$activeStart = i;
            this.$activeEnd = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("buildThumbnailTaskIfNeed list null, r:(");
            sb.append(this.$activeStart);
            sb.append(", ");
            return kj1.a(sb, this.$activeEnd, ')');
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeThumbnail list null, index=" + this.$index;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ int $activeEnd;
        final /* synthetic */ int $activeStart;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i, int i2) {
            super(0);
            this.$activeStart = i;
            this.$activeEnd = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("buildThumbnailTaskIfNeed range error, r:(");
            sb.append(this.$activeStart);
            sb.append(", ");
            return kj1.a(sb, this.$activeEnd, ')');
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeThumbnail data null, index=" + this.$index;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildThumbnailTaskIfNeed fail, index=" + this.$index;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChanged;
        final /* synthetic */ vei $newActiveRange;
        final /* synthetic */ int $totalSize;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, vei vei, int i, boolean z) {
            super(0);
            this.this$0 = albumSetAllViewModel;
            this.$newActiveRange = vei;
            this.$totalSize = i;
            this.$isChanged = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setActiveRange," + this.this$0.getReloadInfo().f + "->" + this.$newActiveRange + ", s:" + this.$totalSize + ", c:" + this.$isChanged;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed invalid index, index: " + this.$index;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel$setActiveRange$2", f = "AlbumSetAllViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ vei $newActiveRange;
        final /* synthetic */ int $oldEnd;
        final /* synthetic */ int $oldStart;
        int label;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, vei vei, int i, int i2, Continuation<? super j0> continuation) {
            super(2, continuation);
            this.this$0 = albumSetAllViewModel;
            this.$newActiveRange = vei;
            this.$oldStart = i;
            this.$oldEnd = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j0(this.this$0, this.$newActiveRange, this.$oldStart, this.$oldEnd, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AlbumSetAllViewModel<MODEL> albumSetAllViewModel = this.this$0;
                vei vei = this.$newActiveRange;
                albumSetAllViewModel.removeThumbnailTaskIfNeed(vei.f11210a, vei.b, this.$oldStart, this.$oldEnd);
                AlbumSetAllViewModel<MODEL> albumSetAllViewModel2 = this.this$0;
                vei vei2 = this.$newActiveRange;
                albumSetAllViewModel2.buildThumbnailTaskIfNeed(vei2.f11210a, vei2.b);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed mediaSet is null, index: " + this.$index;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $layoutEnd;
        final /* synthetic */ int $layoutStart;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(int i, int i2, AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.$layoutStart = i;
            this.$layoutEnd = i2;
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setVisibleRange, layoutPos[" + this.$layoutStart + FileHighlighter.PARAMS_DIVIDER + this.$layoutEnd + "], " + this.this$0.getReloadInfo();
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumViewData $newViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(AlbumViewData albumViewData) {
            super(0);
            this.$newViewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed version equals viewData.title=" + this.$newViewData.getTitle();
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChanged;
        final /* synthetic */ int $newEnd;
        final /* synthetic */ int $newStart;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, int i, int i2, boolean z) {
            super(0);
            this.this$0 = albumSetAllViewModel;
            this.$newStart = i;
            this.$newEnd = i2;
            this.$isChanged = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setVisibleRange," + this.this$0.getReloadInfo().e + "->[" + this.$newStart + FileHighlighter.PARAMS_DIVIDER + this.$newEnd + "],isChanged: " + this.$isChanged;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "buildViewDataIfNeed version equals but position is different";
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel$setVisibleRange$3", f = "AlbumSetAllViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class m0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, Continuation<? super m0> continuation) {
            super(2, continuation);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m0(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<AlbumViewData> list;
            List filterNotNull;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                x2n value = this.this$0.getResultLiveData().getValue();
                if (!(value == null || (list = value.b) == null || (filterNotNull = CollectionsKt.filterNotNull(list)) == null)) {
                    AlbumSetAllViewModel.postUIData$default(this.this$0, null, filterNotNull, filterNotNull.size(), 1, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((m0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onContentChanged] skip dirty VM=" + this.this$0;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n0 extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "submitTask, model:" + this.this$0.getModel();
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ long $delay;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(long j) {
            super(0);
            this.$delay = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return tmc.a(new StringBuilder("[onContentChanged] refresh after "), this.$delay, "ms");
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class o0 extends Lambda implements Function0 {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* compiled from: AlbumSetAllViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ AlbumSetAllViewModel<MODEL> f13725a;

            public a(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
                this.f13725a = albumSetAllViewModel;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return this.f13725a.getAlbumSetTaskName();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends wi0 {
        public final String q;
        public final AlbumSetAllViewModel r;
        public final String s;

        public p(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, String str, boolean z, bu1<wmc, AlbumViewData> bu1) {
            super(aVar, bu1, z, albumSetAllViewModel);
            this.q = albumSetAllViewModel.getTaskConfigStrategy().e(aVar.getModelType());
            this.r = albumSetAllViewModel;
            this.s = str;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String a() {
            return this.s;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final yca e() {
            return this.r;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final String getName() {
            return this.q;
        }

        @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
        public final void i() {
            super.i();
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    @SourceDebugExtension({"SMAP\nAlbumSetAllViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetAllViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel$taskManagerAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,800:1\n29#2:801\n81#3:802\n*S KotlinDebug\n*F\n+ 1 AlbumSetAllViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel$taskManagerAbility$2\n*L\n104#1:801\n104#1:802\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class p0 extends Lambda implements Function0<eoa> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final eoa invoke() {
            Context applicationContext = this.this$0.getContext().getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(eoa.class);
            }
            return (eoa) autoCloseable;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ po1<BaseDiffUpdateEventCallback> $differ;
        final /* synthetic */ bu1<wmc, AlbumViewData> $it;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(bu1<wmc, AlbumViewData> bu1, AlbumSetAllViewModel<MODEL> albumSetAllViewModel, po1<BaseDiffUpdateEventCallback> po1) {
            super(0);
            this.$it = bu1;
            this.this$0 = albumSetAllViewModel;
            this.$differ = po1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onReloadFinish] " + this.$it.d + "!=" + this.this$0.getTotalSize() + ' ' + this.$differ;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q0 extends Lambda implements Function0 {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* compiled from: AlbumSetAllViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends w4m<ax1> {
            public final /* synthetic */ AlbumSetAllViewModel<MODEL> l;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, String str) {
                super(str);
                this.l = albumSetAllViewModel;
            }

            @Override // com.oplus.aiunit.vision.w4m
            public final void h(int i, IThumbTask iThumbTask) {
                ax1 ax1 = (ax1) iThumbTask;
                if (ax1 != null) {
                    ax1.k = this.l.isResumed();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0, this.this$0.getTag());
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeViewDataThumbnail is null, index: " + this.$index;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r0 extends Lambda implements Function0<vm0> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r0(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final vm0 invoke() {
            return new vm0(this.this$0.getContext(), this.this$0.getDecodeSession(), this.this$0.getThumbTaskManager(), "AlbumThumbDispatcher");
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ AlbumViewData $oldViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(int i, AlbumViewData albumViewData) {
            super(0);
            this.$index = i;
            this.$oldViewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "freeViewDataThumbnail index: " + this.$index + ", position: " + this.$oldViewData.getPosition() + ", index: " + this.$index;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<Unit> {
        final /* synthetic */ AlbumViewData $oldViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(AlbumViewData albumViewData) {
            super(0);
            this.$oldViewData = albumViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ax1 thumbnail = this.$oldViewData.getThumbnail();
            if (thumbnail != null) {
                thumbnail.i();
            }
            this.$oldViewData.setThumbnail(null);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        public static final u INSTANCE = new u();

        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return " init: return ";
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $value;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(boolean z, AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.$value = z;
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "needSkipReloadTask, value: " + this.$value + ", field: " + ((AlbumSetAllViewModel) this.this$0).needSkipRefreshData;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(AlbumSetAllViewModel<MODEL> albumSetAllViewModel) {
            super(0);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCleared,model: " + this.this$0.getModel() + " vm=" + this.this$0;
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel$onPause$1", f = "AlbumSetAllViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAlbumSetAllViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumSetAllViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel$onPause$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,800:1\n1855#2,2:801\n*S KotlinDebug\n*F\n+ 1 AlbumSetAllViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/AlbumSetAllViewModel$onPause$1\n*L\n361#1:801,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class x extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AlbumSetAllViewModel<MODEL> this$0;

        /* compiled from: AlbumSetAllViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $end;
            final /* synthetic */ int $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2) {
                super(0);
                this.$start = i;
                this.$end = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onPause start=" + this.$start + " end=" + this.$end;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(AlbumSetAllViewModel<MODEL> albumSetAllViewModel, Continuation<? super x> continuation) {
            super(2, continuation);
            this.this$0 = albumSetAllViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new x(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                vei vei = this.this$0.getReloadInfo().f;
                AlbumSetAllViewModel<MODEL> albumSetAllViewModel = this.this$0;
                if (!vei.c()) {
                    int i = vei.f11210a;
                    int i2 = vei.b;
                    kg8.c(albumSetAllViewModel.getTag(), 3, new a(i, i2));
                    Iterator<Integer> it = new IntRange(i, i2).iterator();
                    while (it.hasNext()) {
                        int nextInt = ((IntIterator) it).nextInt();
                        if (!albumSetAllViewModel.getReloadInfo().e.b(nextInt)) {
                            albumSetAllViewModel.removeThumbnail(nextInt);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((x) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<String> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onReloadFinish] result is null";
        }
    }

    /* compiled from: AlbumSetAllViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onReloadFinish] has waiting task,reloading continue";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSetAllViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        MediatorLiveData<Integer> mediatorLiveData = new MediatorLiveData<>(-1);
        this.internalTotalCountLiveData = mediatorLiveData;
        this.totalCountLiveData = mediatorLiveData;
    }

    private final void addThumbnailTask(AlbumViewData albumViewData, int i2, Drawable drawable) {
        List<qlc> list;
        List<qlc> list2;
        wmc a2 = getReloadInfo().a(i2);
        if (albumViewData.getThumbnail() == null) {
            ax1 ax1 = null;
            if (bi8.g()) {
                String tag = getTag();
                StringBuilder sb = new StringBuilder("prepareThumbnail, index: ");
                sb.append(i2);
                sb.append(", mediaSet: ");
                sb.append(a2);
                sb.append(", coverItems: ");
                if (a2 != null) {
                    list2 = a2.s();
                } else {
                    list2 = null;
                }
                sb.append(list2);
                kg8.b(tag, 3, sb.toString());
            }
            StyleData style = getStyle(StyleType.TYPE_THUMB_STYLE);
            if (a2 != null) {
                list = a2.s();
            } else {
                list = null;
            }
            ax1 createThumbnailTask = createThumbnailTask(albumViewData, style, list);
            if (createThumbnailTask != null) {
                createThumbnailTask.g = drawable;
                c cVar = new c(this, albumViewData);
                Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                createThumbnailTask.i = cVar;
                ax1 = createThumbnailTask;
            }
            albumViewData.setThumbnail(ax1);
            Unit unit = Unit.INSTANCE;
        }
        ax1 thumbnail = albumViewData.getThumbnail();
        if (thumbnail != null) {
            getThumbTaskManager().a(albumViewData.getPosition(), thumbnail);
        }
    }

    /* access modifiers changed from: private */
    public final void buildThumbnailTaskIfNeed(int i2, int i3) {
        List<AlbumViewData> list;
        boolean z2;
        Unit unit;
        x2n value = getResultLiveData().getValue();
        if (value != null) {
            list = value.b;
        } else {
            list = null;
        }
        List<AlbumViewData> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            kg8.c(getTag(), 3, new g(i2, i3));
        } else if (i2 > i3 || i2 < 0) {
            kg8.c(getTag(), 3, new h(i2, i3));
        } else if (i2 <= i3) {
            while (true) {
                AlbumViewData albumViewData = (AlbumViewData) CollectionsKt.getOrNull(list, i2);
                if (albumViewData == null) {
                    kg8.c(getTag(), 3, new i(i2));
                } else {
                    foa.a.a(getThumbTaskManager(), i2, null, 2);
                    ax1 thumbnail = albumViewData.getThumbnail();
                    if (thumbnail != null) {
                        getThumbTaskManager().a(i2, thumbnail);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        buildThumbnailTask(albumViewData);
                    }
                }
                if (i2 != i3) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    private final AlbumViewData buildViewDataIfNeed(AlbumViewData albumViewData, int i2, wmc wmc) {
        if (i2 <= -1) {
            kg8.H(getTag(), 3, new j(i2));
            return null;
        } else if (wmc == null) {
            kg8.H(getTag(), 3, new k(i2));
            freeViewDataThumbnail(i2, albumViewData);
            return null;
        } else {
            AlbumViewData onCreateViewData = onCreateViewData(wmc, i2);
            boolean z2 = false;
            if (albumViewData != null && onCreateViewData.getVersion() == albumViewData.getVersion()) {
                z2 = true;
            }
            if (z2) {
                if (bi8.g()) {
                    kg8.c(getTag(), 3, new l(onCreateViewData));
                }
                if (onCreateViewData.getPosition() != albumViewData.getPosition()) {
                    kg8.c(getTag(), 3, m.INSTANCE);
                    albumViewData.setPosition(onCreateViewData.getPosition());
                    return albumViewData;
                } else if (Intrinsics.areEqual(onCreateViewData, albumViewData)) {
                    return albumViewData;
                } else {
                    setMoreSupportedAbilities(onCreateViewData, wmc);
                    prepareThumbnail(onCreateViewData, albumViewData, i2);
                    return onCreateViewData;
                }
            } else {
                setMoreSupportedAbilities(onCreateViewData, wmc);
                if (!onCreateViewData.needUpdateUI(albumViewData)) {
                    if (albumViewData != null) {
                        a65.b(albumViewData, onCreateViewData);
                    }
                    return albumViewData;
                }
                prepareThumbnail(onCreateViewData, albumViewData, i2);
                return onCreateViewData;
            }
        }
    }

    public static /* synthetic */ AlbumViewData buildViewDataIfNeed$default(AlbumSetAllViewModel albumSetAllViewModel, AlbumViewData albumViewData, int i2, wmc wmc, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 4) != 0) {
                wmc = albumSetAllViewModel.getReloadInfo().a(i2);
            }
            return albumSetAllViewModel.buildViewDataIfNeed(albumViewData, i2, wmc);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildViewDataIfNeed");
    }

    /* access modifiers changed from: private */
    public static final void contentChangedListener$lambda$0(AlbumSetAllViewModel albumSetAllViewModel, com.oplus.gallery.framework.abilities.data.model.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(albumSetAllViewModel, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
        albumSetAllViewModel.isContentDirty = true;
        if (albumSetAllViewModel.needSkipRefreshData) {
            kg8.c(albumSetAllViewModel.getTag(), 3, new n(albumSetAllViewModel));
        } else if (!albumSetAllViewModel.getAsyncHandler().hasMessages(101)) {
            long coerceAtLeast = RangesKt.coerceAtLeast(albumSetAllViewModel.contentChangedRefreshMinTimeInterval - (SystemClock.elapsedRealtime() - albumSetAllViewModel.contentChangedRefreshLastTime), 0L);
            kg8.c(albumSetAllViewModel.getTag(), 3, new o(coerceAtLeast));
            albumSetAllViewModel.getAsyncHandler().sendEmptyMessageDelayed(101, coerceAtLeast);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ax1 createThumbnailTask$default(AlbumSetAllViewModel albumSetAllViewModel, AlbumViewData albumViewData, StyleData styleData, List list, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                list = null;
            }
            return albumSetAllViewModel.createThumbnailTask(albumViewData, styleData, list);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createThumbnailTask");
    }

    private final int freeViewDataThumbnail(int i2, AlbumViewData albumViewData) {
        if (albumViewData == null) {
            kg8.c(getTag(), 3, new r(i2));
            return -1;
        }
        if (bi8.g()) {
            kg8.c(getTag(), 3, new s(i2, albumViewData));
        }
        if (albumViewData.getThumbnail() != null) {
            foa.a.a(getThumbTaskManager(), albumViewData.getPosition(), null, 2);
        }
        fw4.f(this, getReloadTask(Dispatchers.INSTANCE), new t(albumViewData));
        return i2;
    }

    private final Handler getAsyncHandler() {
        return (Handler) this.asyncHandler$delegate.getValue();
    }

    private final vei getAvailableRange() {
        vei vei;
        if (!isResumed()) {
            vei = getReloadInfo().e;
        } else {
            vei = getReloadInfo().f;
        }
        if (vei.c()) {
            return new vei(0, Math.min(getReloadInfo().d, this.initVisibleCount));
        }
        return vei;
    }

    private final eoa getTaskManagerAbility() {
        return (eoa) this.taskManagerAbility$delegate.getValue();
    }

    public static /* synthetic */ void init$default(AlbumSetAllViewModel albumSetAllViewModel, Bundle bundle, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                bundle = null;
            }
            albumSetAllViewModel.init(bundle);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: init");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void postUIData$default(AlbumSetAllViewModel albumSetAllViewModel, po1 po1, List list, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 1) != 0) {
                po1 = null;
            }
            albumSetAllViewModel.postUIData(po1, list, i2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postUIData");
    }

    private final void prepareThumbnail(AlbumViewData albumViewData, AlbumViewData albumViewData2, int i2) {
        String str;
        ax1 thumbnail;
        vei availableRange = getAvailableRange();
        if (!availableRange.b(i2)) {
            kg8.c(getTag(), 3, new d0(i2, availableRange));
            return;
        }
        Drawable drawable = null;
        if (albumViewData2 != null) {
            albumViewData2.getPosition();
            foa.a.a(getThumbTaskManager(), i2, null, 2);
        }
        if (albumViewData2 != null) {
            str = albumViewData2.getId();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, albumViewData.getId()) && (thumbnail = albumViewData2.getThumbnail()) != null) {
            drawable = thumbnail.d();
        }
        addThumbnailTask(albumViewData, i2, drawable);
    }

    public static /* synthetic */ void refresh$default(AlbumSetAllViewModel albumSetAllViewModel, boolean z2, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            if ((i2 & 2) != 0) {
                str = null;
            }
            albumSetAllViewModel.refresh(z2, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
    }

    /* access modifiers changed from: private */
    public final void reloadIfNeed(boolean z2, String str) {
        String tag = getTag();
        kg8.b(tag, 3, "reloadIfNeed, model:" + this.model + ", needDiff:" + z2 + ", reloadInfo:" + getReloadInfo());
        com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar = this.model;
        if (aVar != null) {
            wi0 createReloadTask = createReloadTask(aVar, z2, str);
            if (submitTask(createReloadTask)) {
                this.currentTask = createReloadTask;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void removeThumbnail(int i2) {
        List<AlbumViewData> list;
        boolean z2;
        x2n value = getResultLiveData().getValue();
        if (value != null) {
            list = value.b;
        } else {
            list = null;
        }
        List<AlbumViewData> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            kg8.c(getTag(), 3, new g0(i2));
            return;
        }
        AlbumViewData albumViewData = (AlbumViewData) CollectionsKt.getOrNull(list, i2);
        if (albumViewData == null) {
            kg8.c(getTag(), 3, new h0(i2));
            return;
        }
        ax1 thumbnail = albumViewData.getThumbnail();
        if (thumbnail != null) {
            foa.a.a(getThumbTaskManager(), i2, null, 2);
            thumbnail.i();
        }
    }

    /* access modifiers changed from: private */
    public final void removeThumbnailTaskIfNeed(int i2, int i3, int i4, int i5) {
        if (i2 < i5 && i4 < i3) {
            if (i4 <= i2) {
                while (true) {
                    removeThumbnail(i4);
                    if (i4 == i2) {
                        break;
                    }
                    i4++;
                }
            }
            if (i3 <= i5) {
                while (true) {
                    removeThumbnail(i3);
                    if (i3 != i5) {
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        } else if (i4 <= i5) {
            while (true) {
                removeThumbnail(i4);
                if (i4 != i5) {
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    private final void setActiveRange(vei vei, int i2) {
        int coerceAtMost = RangesKt.coerceAtMost(vei.d() * 2, i2);
        Intrinsics.checkNotNullParameter(vei, "visibleRange");
        IntRange a2 = ntk.a(vei.e(), coerceAtMost, i2);
        vei vei2 = new vei(a2.getFirst(), a2.getLast());
        boolean z2 = !getReloadInfo().f.a(vei2);
        kg8.c(getTag(), 3, new i0(this, vei2, i2, z2));
        getThumbTaskManager().f(getReloadInfo().e.e(), vei2.e());
        if (z2) {
            int i3 = getReloadInfo().f.f11210a;
            int i4 = getReloadInfo().f.b;
            vei vei3 = getReloadInfo().f;
            int i5 = vei2.f11210a;
            int i6 = vei2.b;
            vei3.f11210a = i5;
            vei3.b = i6;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new j0(this, vei2, i3, i4, null), 2, null);
        }
    }

    private final void setMoreSupportedAbilities(AlbumViewData albumViewData, wmc wmc) {
        qlc qlc;
        Bundle supportedAbilities;
        fue fue;
        String str;
        String str2;
        long j2;
        long j3;
        int i2;
        String str3;
        String str4;
        long j4;
        long j5;
        fue fue2;
        List<qlc> s2 = wmc.s();
        boolean z2 = wmc instanceof fle;
        String str5 = AlbumViewData.SUPPORT_COVER_FILE_SIZE;
        String str6 = AlbumViewData.SUPPORT_COVER_DATE_MODIFIED_IN_SEC;
        int i3 = 0;
        if (z2) {
            StringBuilder sb = new StringBuilder();
            String str7 = "";
            if (s2 != null) {
                int i4 = 0;
                int i5 = 0;
                long j6 = 0;
                long j7 = 0;
                for (Object obj : s2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    qlc qlc2 = (qlc) obj;
                    if (qlc2 != null) {
                        i2 = qlc2.K();
                    } else {
                        i2 = 0;
                    }
                    i4 = (i2 * ((int) Math.pow(10.0d, (double) i5))) + i4;
                    if (qlc2 != null) {
                        str3 = qlc2.o();
                    } else {
                        str3 = null;
                    }
                    sb.append(str3);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str7);
                    if (qlc2 == null || (fue2 = qlc2.b) == null || (str4 = fue2.toString()) == null) {
                        str4 = "null";
                    }
                    sb2.append(str4);
                    str7 = sb2.toString();
                    if (qlc2 != null) {
                        j4 = qlc2.p();
                    } else {
                        j4 = 0;
                    }
                    j6 += j4;
                    if (qlc2 != null) {
                        j5 = qlc2.x();
                    } else {
                        j5 = 0;
                    }
                    j7 += j5;
                    i5 = i6;
                    str5 = str5;
                    str6 = str6;
                }
                str2 = str5;
                str = str6;
                i3 = i4;
                j2 = j6;
                j3 = j7;
            } else {
                str2 = str5;
                str = str6;
                j3 = 0;
                j2 = 0;
            }
            Bundle supportedAbilities2 = albumViewData.getSupportedAbilities();
            if (supportedAbilities2 != null) {
                supportedAbilities2.putInt(AlbumViewData.SUPPORT_COVER_ROTATION, i3);
            }
            Bundle supportedAbilities3 = albumViewData.getSupportedAbilities();
            if (supportedAbilities3 != null) {
                supportedAbilities3.putString(AlbumViewData.SUPPORT_COVER_CROP_RECT, sb.toString());
            }
            Bundle supportedAbilities4 = albumViewData.getSupportedAbilities();
            if (supportedAbilities4 != null) {
                supportedAbilities4.putString(AlbumViewData.SUPPORT_COVER_ID, str7);
            }
            Bundle supportedAbilities5 = albumViewData.getSupportedAbilities();
            if (supportedAbilities5 != null) {
                supportedAbilities5.putLong(str, j2);
            }
            Bundle supportedAbilities6 = albumViewData.getSupportedAbilities();
            if (supportedAbilities6 != null) {
                supportedAbilities6.putLong(str2, j3);
                return;
            }
            return;
        }
        if (uwe.class.getName().equals(wmc.g()) && (supportedAbilities = albumViewData.getSupportedAbilities()) != null) {
            Intrinsics.checkNotNull(s2);
            qlc qlc3 = (qlc) CollectionsKt.getOrNull(s2, 0);
            if (qlc3 != null) {
                fue = qlc3.b;
            } else {
                fue = null;
            }
            supportedAbilities.putString(AlbumViewData.SUPPORT_COVER_ID, String.valueOf(fue));
        }
        if (!(s2 == null || (qlc = (qlc) CollectionsKt.getOrNull(s2, 0)) == null)) {
            Bundle supportedAbilities7 = albumViewData.getSupportedAbilities();
            if (supportedAbilities7 != null) {
                supportedAbilities7.putInt(AlbumViewData.SUPPORT_COVER_ROTATION, qlc.K());
            }
            String o2 = qlc.o();
            if (o2 != null) {
                Intrinsics.checkNotNull(o2);
                Bundle supportedAbilities8 = albumViewData.getSupportedAbilities();
                if (supportedAbilities8 != null) {
                    supportedAbilities8.putString(AlbumViewData.SUPPORT_COVER_CROP_RECT, o2);
                }
            }
            Bundle supportedAbilities9 = albumViewData.getSupportedAbilities();
            if (supportedAbilities9 != null) {
                supportedAbilities9.putLong(str6, qlc.p());
            }
            Bundle supportedAbilities10 = albumViewData.getSupportedAbilities();
            if (supportedAbilities10 != null) {
                supportedAbilities10.putLong(str5, qlc.x());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v7 */
    private final boolean submitTask(AbsLoadTask<?> absLoadTask) {
        GalleryApplication galleryApplication;
        Object obj;
        Context applicationContext = getContext().getApplicationContext();
        Throwable th = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(eoa.class);
        } else {
            obj = th;
        }
        eoa eoa = (eoa) obj;
        if (eoa != null) {
            try {
                Boolean D2 = eoa.D2(absLoadTask);
                if (bi8.g()) {
                    kg8.c(getTag(), 3, new n0(this));
                }
                if (D2 != null) {
                    return D2.booleanValue();
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th2);
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ina
    public void addStyle(StyleType styleType, StyleData styleData) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        Intrinsics.checkNotNullParameter(styleData, "styleData");
        this.$$delegate_0.addStyle(styleType, styleData);
    }

    public final void buildThumbnailTask(AlbumViewData albumViewData) {
        if (albumViewData != null) {
            List<qlc> albumCoverItems = getAlbumCoverItems(albumViewData);
            if (albumCoverItems == null) {
                albumCoverItems = CollectionsKt.emptyList();
            }
            ax1 createThumbnailTask = createThumbnailTask(albumViewData, getStyle(StyleType.TYPE_THUMB_STYLE), albumCoverItems);
            if (createThumbnailTask == null) {
                kg8.c(getTag(), 3, new f(albumViewData));
                return;
            }
            albumViewData.setThumbnail(createThumbnailTask);
            getThumbTaskManager().a(albumViewData.getPosition(), createThumbnailTask);
        }
    }

    public void clearAllStyle() {
        this.$$delegate_0.a();
    }

    public wi0 createReloadTask(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        p pVar = new p(this, aVar, str, z2, getReloadInfo());
        pVar.b = getTaskConfigStrategy().d(this, null);
        return pVar;
    }

    public ax1 createThumbnailTask(AlbumViewData albumViewData, StyleData styleData, List<? extends qlc> list) {
        boolean z2;
        qlc qlc;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        List<? extends qlc> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && (qlc = (qlc) list.get(0)) != null) {
            return getThumbnailDispatcher().k(qlc, styleData);
        }
        return null;
    }

    public x2n createUIDataInfo(int i2, List<? extends AlbumViewData> list, po1<BaseDiffUpdateEventCallback> po1) {
        Intrinsics.checkNotNullParameter(list, "viewDataList");
        return new x2n(i2, list, po1);
    }

    public void doReloadFinishResult(bu1<wmc, AlbumViewData> bu1, po1<BaseDiffUpdateEventCallback> po1) {
        boolean z2;
        Intrinsics.checkNotNullParameter(bu1, "it");
        kg8.c(getTag(), 3, new q(bu1, this, po1));
        int i2 = bu1.d;
        if (i2 != this.totalSize) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.totalSize = i2;
        }
        List<AlbumViewData> generateFinalViewDataList = generateFinalViewDataList();
        if (generateFinalViewDataList != null) {
            postUIData(po1, generateFinalViewDataList, this.totalSize);
        }
    }

    public List<AlbumViewData> generateFinalViewDataList() {
        return CollectionsKt.filterNotNull(getReloadInfo().c);
    }

    @Override // com.oplus.aiunit.vision.yca
    public Set<String> getAffinities() {
        return this.affinities;
    }

    public List<qlc> getAlbumCoverItems(AlbumViewData albumViewData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        wmc a2 = getReloadInfo().a(albumViewData.getPosition());
        if (a2 != null) {
            return a2.s();
        }
        return null;
    }

    public String getAlbumSetTaskName() {
        return (String) this.albumSetTaskName$delegate.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public String getContainer() {
        return this.container;
    }

    public final cu1<?, ?, ?> getCurrentTask() {
        return this.currentTask;
    }

    public final boolean getDiffEnable() {
        return this.diffEnable;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, com.oplus.aiunit.vision.yca
    public Lifecycle.Event getLifeCycleEvent() {
        return getLifeEvent();
    }

    @Override // com.oplus.aiunit.vision.yca
    public Set<String> getLinkages() {
        return this.linkages;
    }

    public final MODEL getModel() {
        return this.model;
    }

    public final boolean getNeedSkipRefreshData() {
        return this.needSkipRefreshData;
    }

    public abstract bu1<wmc, AlbumViewData> getReloadInfo();

    public final LiveData<x2n> getResultLiveData() {
        return this._resultLiveData;
    }

    @Override // com.oplus.aiunit.vision.ina
    public StyleData getStyle(StyleType styleType) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        return this.$$delegate_0.getStyle(styleType);
    }

    @Override // com.oplus.aiunit.vision.yca
    public xsl getTaskConfigStrategy() {
        return (xsl) this.taskConfigStrategy$delegate.getValue();
    }

    public final w4m<ax1> getThumbTaskManager() {
        return (w4m) this.thumbTaskManager$delegate.getValue();
    }

    public final vm0 getThumbnailDispatcher() {
        return (vm0) this.thumbnailDispatcher$delegate.getValue();
    }

    public final LiveData<Integer> getTotalCountLiveData() {
        return this.totalCountLiveData;
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    public boolean hasAffinity() {
        return yca.a.a(this);
    }

    public boolean hasLinkages() {
        return yca.a.b(this);
    }

    public final void init(Bundle bundle) {
        MODEL model = this.model;
        if (model != null) {
            kg8.c(getTag(), 3, u.INSTANCE);
            return;
        }
        if (model != null) {
            model.unregisterContentChangedListener(this.contentChangedListener);
        }
        MODEL onCreateModel = onCreateModel(bundle);
        this.model = onCreateModel;
        if (onCreateModel != null) {
            onCreateModel.registerContentChangedListener(this.contentChangedListener);
        }
        refresh(false, "LoadTask");
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isChild() {
        if (getContainer() != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isInBackground() {
        return yca.a.c(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isInForeground() {
        return yca.a.d(this);
    }

    public boolean isOnCreate() {
        if (getLifeCycleEvent() == Lifecycle.Event.ON_CREATE) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isOnDestroy() {
        return yca.a.e(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isOnPause() {
        return yca.a.f(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isOnPreload() {
        return yca.a.g(this);
    }

    @Override // com.oplus.aiunit.vision.yca
    public boolean isOnStart() {
        return yca.a.h(this);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        kg8.c(getTag(), 3, new w(this));
        MODEL model = this.model;
        if (model != null) {
            model.unregisterContentChangedListener(this.contentChangedListener);
        }
        this.model = null;
        bu1<wmc, AlbumViewData> reloadInfo = getReloadInfo();
        reloadInfo.b.clear();
        reloadInfo.c.clear();
        super.onCleared();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onCreate() {
        eoa taskManagerAbility = getTaskManagerAbility();
        if (taskManagerAbility != null) {
            taskManagerAbility.S4(this);
        }
        super.onCreate();
    }

    public abstract MODEL onCreateModel(Bundle bundle);

    public AlbumViewData onCreateViewData(wmc wmc, int i2) {
        boolean z2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        String fue = wmc.b.toString();
        long j2 = wmc.f13572a;
        int q2 = wmc.q();
        String E = wmc.E();
        String G = wmc.G();
        y45.f12397a.getClass();
        String e2 = y45.e(wmc);
        boolean T = wmc.T();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isSupportDelete", MediaSetUtils.f(wmc));
        bundle.putBoolean("isSupportRename", MediaSetUtils.g(wmc));
        int i3 = 1;
        if ((268435456 & wmc.h()) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bundle.putBoolean("isSupportCreateMemory", z2);
        bundle.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, wmc.U());
        if (wmc.T()) {
            str = ((shc) wmc).k0();
        } else {
            str = "";
        }
        bundle.putString("bucketPath", str);
        if (wmc instanceof com.oplus.gallery.business_lib.model.data.local.set.r) {
            r.a aVar = ((com.oplus.gallery.business_lib.model.data.local.set.r) wmc).C;
            if (!(aVar instanceof r.a)) {
                aVar = null;
            }
            if (!(aVar == null || (str2 = aVar.e) == null)) {
                Intrinsics.checkNotNull(str2);
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase = str2.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String str3 = oj5.e.f8082a;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase2 = str3.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!(StringsKt__StringsJVMKt.startsWith$default(lowerCase, lowerCase2, false, 2, null))) {
                    bundle.putBoolean(AlbumViewData.SUPPORT_IS_THIRD_APP_ALBUM, true);
                }
            }
        }
        if (wmc instanceof ssc) {
            ssc.a aVar2 = ((ssc) wmc).y;
            if (aVar2 != null) {
                i3 = aVar2.c;
            }
            bundle.putInt("memoryType", i3);
        }
        if (wmc instanceof byb) {
            bundle.putString(AlbumViewData.SUPPORT_EXTRA_NAMES, ((byb.a) ((byb) wmc).C).i);
        }
        int b2 = MediaSetUtils.b(wmc);
        Intrinsics.checkNotNull(fue);
        return new AlbumViewData(fue, i2, e2, T, j2, q2, E, G, null, null, null, bundle, b2, 1792, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onDestroy() {
        super.onDestroy();
        eoa taskManagerAbility = getTaskManagerAbility();
        if (taskManagerAbility != null) {
            taskManagerAbility.W3(this);
        }
        getThumbnailDispatcher().i();
        clearAllStyle();
        yfa.b(getTaskManagerAbility());
        ColorSpace colorSpace = cl4.f2835a;
        String valueOf = String.valueOf(hashCode());
        Intrinsics.checkNotNullParameter(valueOf, "key");
        cl4.c.remove(valueOf);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onPause() {
        super.onPause();
        eoa taskManagerAbility = getTaskManagerAbility();
        if (taskManagerAbility != null) {
            taskManagerAbility.O6(this);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new x(this, null), 2, null);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.cu1, com.oplus.aiunit.vision.bu1, com.oplus.aiunit.vision.po1] */
    @Override // com.oplus.aiunit.vision.jpi
    public /* bridge */ /* synthetic */ void onReloadFinish(wi0 wi0, bu1<wmc, AlbumViewData> bu1, po1 po1) {
        onReloadFinish(wi0, bu1, (po1<BaseDiffUpdateEventCallback>) po1);
    }

    public void onReloadStart(wi0 wi0) {
        Intrinsics.checkNotNullParameter(wi0, "task");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onResume() {
        super.onResume();
        eoa taskManagerAbility = getTaskManagerAbility();
        if (taskManagerAbility != null) {
            taskManagerAbility.L6(this);
        }
        getThumbnailDispatcher().h();
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new a0(this, null), 2, null);
        if (this.isContentDirty) {
            this.isContentDirty = false;
            refresh(this.diffEnable, "onResume");
        }
        ColorSpace colorSpace = cl4.f2835a;
        cl4.a(String.valueOf(hashCode()), getReloadInfo().c, this, new b0(this));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onStart() {
        super.onStart();
        this.isActive = true;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onStop() {
        super.onStop();
        this.isActive = false;
        getThumbnailDispatcher().d();
        this.currentTask = null;
    }

    public final void postUIData(po1<BaseDiffUpdateEventCallback> po1, List<? extends AlbumViewData> list, int i2) {
        Intrinsics.checkNotNullParameter(list, "dataList");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new c0(this, createUIDataInfo(i2, list, po1), i2, po1, null), 2, null);
    }

    public final void refresh(boolean z2, String str) {
        boolean z3;
        AbsLoadTask.RunningState runningState;
        boolean z4;
        boolean z5;
        boolean z6;
        AbsLoadTask.PendingTaskState pendingTaskState;
        boolean z7 = true;
        if (getSession().i || !this.isActive) {
            z3 = false;
        } else {
            z3 = true;
        }
        kg8.c(getTag(), 3, new e0(z2, z3, this, str));
        if (z3) {
            cu1<?, ?, ?> cu1 = this.currentTask;
            if (cu1 != null) {
                runningState = cu1.d;
            } else {
                runningState = null;
            }
            if (runningState == AbsLoadTask.RunningState.RUNNING) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                AbsLoadTask.PendingTaskState.a aVar = AbsLoadTask.PendingTaskState.Companion;
                if (!z2 && !this.pendingTaskState.getNeedDiff()) {
                    z7 = false;
                }
                aVar.getClass();
                if (z7) {
                    pendingTaskState = AbsLoadTask.PendingTaskState.TASK_WITH_DIFF;
                } else {
                    pendingTaskState = AbsLoadTask.PendingTaskState.TASK_WITHOUT_DIFF;
                }
                this.pendingTaskState = pendingTaskState;
                return;
            }
            if (cu1 != null) {
                z5 = cu1.l;
            } else {
                z5 = false;
            }
            if (z5 || this.pendingTaskState.getNeedDiff()) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.pendingTaskState = AbsLoadTask.PendingTaskState.NONE;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new f0(this, z2, z6, str, null), 2, null);
        }
    }

    public final void setCurrentTask(cu1<?, ?, ?> cu1) {
        this.currentTask = cu1;
    }

    public final void setDiffEnable(boolean z2) {
        this.diffEnable = z2;
    }

    public final void setModel(MODEL model) {
        this.model = model;
    }

    public final void setNeedSkipRefreshData(boolean z2) {
        kg8.c(getTag(), 3, new v(z2, this));
        if (!z2 && this.needSkipRefreshData && this.isContentDirty) {
            this.isContentDirty = false;
            refresh(this.diffEnable, "needSkipRefreshData");
        }
        this.needSkipRefreshData = z2;
    }

    public final void setTotalSize(int i2) {
        this.totalSize = i2;
    }

    public void setVisibleRange(int i2, int i3) {
        if ((i2 > -1 || i3 > -1) && i2 <= i3 && i3 <= this.totalSize - 1) {
            int intValue = ((Number) tgc.f(Integer.valueOf(i2), 0, Integer.valueOf(i3))).intValue();
            int intValue2 = ((Number) tgc.f(Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(this.totalSize - 1))).intValue();
            boolean z2 = !getReloadInfo().e.a(new vei(intValue, intValue2));
            kg8.c(getTag(), 3, new l0(this, intValue, intValue2, z2));
            vei vei = getReloadInfo().e;
            vei.f11210a = intValue;
            vei.b = intValue2;
            setActiveRange(new vei(intValue, intValue2), this.totalSize);
            if (z2) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new m0(this, null), 2, null);
                return;
            }
            return;
        }
        kg8.c(getTag(), 3, new k0(i2, i3, this));
    }

    public void onReloadFinish(wi0 wi0, bu1<wmc, AlbumViewData> bu1, po1<BaseDiffUpdateEventCallback> po1) {
        Unit unit;
        Intrinsics.checkNotNullParameter(wi0, "task");
        if (bu1 != null) {
            doReloadFinishResult(bu1, po1);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.H(getTag(), 3, y.INSTANCE);
        }
        if (this.pendingTaskState.getNeedRefresh()) {
            kg8.c(getTag(), 3, z.INSTANCE);
            refresh(wi0.l, "onReloadFinish");
        }
        this.currentTask = null;
        this.isContentDirty = false;
    }

    public final AlbumViewData onReloadViewData(AlbumViewData albumViewData, int i2, wmc wmc) {
        return buildViewDataIfNeed(albumViewData, i2, wmc);
    }
}
