package com.oplus.gallery.business_lib.viewmodel.base;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.bgi;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.cl4;
import com.oplus.aiunit.vision.cob;
import com.oplus.aiunit.vision.cq;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.dh0;
import com.oplus.aiunit.vision.eoa;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.igl;
import com.oplus.aiunit.vision.ina;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.ntk;
import com.oplus.aiunit.vision.o9e;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.pzk;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qo1;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.tqj;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.vm0;
import com.oplus.aiunit.vision.w4m;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.z1n;
import com.oplus.aiunit.vision.zt4;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.business_lib.model.selection.NotifyState;
import com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ListViewModel.kt */
@Metadata(d1 = {"\u0000Ð\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 »\u0002*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u00052\b\u0012\u0004\u0012\u00020\u00070\u00062\u00020\b2\u00020\t:\u0004¼\u0002½\u0002B\u0013\u0012\b\u0010¸\u0002\u001a\u00030·\u0002¢\u0006\u0006\b¹\u0002\u0010º\u0002J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001J\t\u0010\u0010\u001a\u00020\u000eH\u0001J\u0011\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001J\u0016\u0010\u0013\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u001a\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014J1\u0010\u001a\u001a\u00020\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001c\u0010\u001e\u001a\u00020\u000e2\u0012\b\u0002\u0010\u001d\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001cH\u0017J \u0010!\u001a\u00020\u000e2\u0016\u0010 \u001a\u00120\u001fR\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0015JB\u0010%\u001a\u00020\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00142\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\"2\u0010\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001cJ\b\u0010'\u001a\u00020&H\u0016J\u001a\u0010,\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*H\u0016J\u0010\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-H\u0016J\u0010\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0017H\u0016J+\u00105\u001a\u00020\u000e2\u0010\u00103\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u0001022\b\u00104\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b5\u00106J\u0014\u00109\u001a\u00020\u000e2\f\u00108\u001a\b\u0012\u0004\u0012\u00028\u000007J\b\u0010:\u001a\u00020\u000eH\u0014J\u001e\u0010<\u001a\u00020\u000e2\b\b\u0002\u0010.\u001a\u00020-2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010&H\u0004J\b\u0010=\u001a\u00020\u000eH\u0016J\b\u0010>\u001a\u00020\u000eH\u0016J\u0006\u0010?\u001a\u00020\u000eJ\b\u0010@\u001a\u00020\u000eH\u0016J\b\u0010A\u001a\u00020\u000eH\u0016J\b\u0010B\u001a\u00020\u000eH\u0016J\b\u0010C\u001a\u00020\u000eH\u0016J\b\u0010D\u001a\u00020\u000eH\u0014J\u0006\u0010E\u001a\u00020\u000eJ\u001a\u0010F\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\b\u0010;\u001a\u0004\u0018\u00010&H\u0017J\u0014\u0010I\u001a\u00020-2\n\u0010H\u001a\u0006\u0012\u0002\b\u00030GH\u0004J(\u0010K\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"H\u0016J\u0018\u0010N\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020\u00172\u0006\u0010M\u001a\u00020\u0017H\u0016J\u0010\u0010Q\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020OH\u0007J\u0010\u0010S\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020OH\u0007J\u0010\u0010T\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0017H\u0007JL\u0010W\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010V2\f\u0010U\u001a\b\u0012\u0004\u0012\u00028\u0000072\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"2\b\b\u0002\u0010.\u001a\u00020-2\b\u0010;\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010X\u001a\u00020-2\u0006\u00100\u001a\u00020\u0017H\u0016J\u0010\u0010Y\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0017H\u0016J+\u0010]\u001a\u00020\u000e2\u0006\u0010)\u001a\u00028\u00012\u0006\u0010Z\u001a\u00020\u00172\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u000e\u0010`\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020-J-\u0010d\u001a\u0004\u0018\u00010c2\n\b\u0002\u0010a\u001a\u0004\u0018\u00018\u00002\u0006\u0010)\u001a\u00028\u00012\u0006\u0010b\u001a\u00020\fH\u0014¢\u0006\u0004\bd\u0010eJ\b\u0010f\u001a\u00020\u0017H\u0016J\u0010\u0010f\u001a\u00020\u000e2\u0006\u0010g\u001a\u00020\u0017H\u0016J\b\u0010h\u001a\u00020\u000eH\u0016J\u0010\u0010i\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0018\u0010k\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010j\u001a\u00020-H\u0016J\u0018\u0010l\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010j\u001a\u00020-H\u0016J\u0018\u0010n\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010m\u001a\u00020-H\u0016J(\u0010s\u001a\u00020\u000e2\u0006\u0010o\u001a\u00020\u00172\u0006\u0010p\u001a\u00020\u00172\u0006\u0010q\u001a\u00020\u00172\u0006\u0010r\u001a\u00020-H\u0016J\b\u0010t\u001a\u00020\u000eH\u0016J\b\u0010u\u001a\u00020*H\u0016J\b\u0010v\u001a\u00020\u000eH\u0016J\b\u0010w\u001a\u00020\u000eH\u0016J\u0010\u0010x\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u001e\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00070z2\u0006\u0010o\u001a\u00020\u00172\u0006\u0010y\u001a\u00020\u0017H\u0016J\u000e\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00070zH\u0016J\u000e\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00070|H\u0016J\b\u0010~\u001a\u00020\u0017H\u0016J\u000e\u0010~\u001a\u00020\u00172\u0006\u0010\u001a\u00020-J\t\u0010\u0001\u001a\u00020-H\u0016J\u001f\u0010\u0001\u001a\u00020\u000e2\u0014\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u000e0\u0001H\u0016J/\u0010\u0001\u001a\u00020\u000e2\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020&0\u00012\u0014\u0010\u0001\u001a\u000f\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u000e0\u0001H\u0016J#\u0010\u0001\u001a\u00020*2\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00020&0\u0001H@¢\u0006\u0006\b\u0001\u0010\u0001J\u0013\u0010\u0001\u001a\u00020*H@¢\u0006\u0006\b\u0001\u0010\u0001J\u001a\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0007\u0010\u0001\u001a\u00020-H\u0016J!\u0010\u0001\u001a\u00020\u000e2\r\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170z2\u0007\u0010\u0001\u001a\u00020-H\u0016J\u001e\u0010\u0001\u001a\u00020\u000e2\t\u0010\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u00030\u0001H\u0016J%\u0010\u0001\u001a\u00020\u000e2\u001a\u0010\u0001\u001a\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070z\u0012\u0004\u0012\u00020\u000e0\u0001H\u0016J\u0013\u0010\u0001\u001a\u00020\u000e2\b\u0010\u0001\u001a\u00030\u0001H\u0005J\u0012\u0010\u0001\u001a\u00020-2\u0007\u0010\u0001\u001a\u00020\u0007H\u0004J\u0013\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u0007H\u0014J\u0012\u0010\u0001\u001a\u00020-2\u0007\u0010\u0001\u001a\u00020\u0007H\u0004J\u001a\u0010\u0001\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0006\b\u0001\u0010\u0001J\u001a\u0010\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\b\u0010 \u0001\u001a\u00030\u0001J\u0016\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000¡\u00012\u0006\u0010\u0018\u001a\u00020\u0017J\t\u0010£\u0001\u001a\u00020-H\u0014J\t\u0010¤\u0001\u001a\u00020-H\u0016J\u0012\u0010¦\u0001\u001a\u00020\u000e2\u0007\u0010¥\u0001\u001a\u00020\u0017H\u0002J\t\u0010§\u0001\u001a\u00020\u000eH\u0002J\u001b\u0010ª\u0001\u001a\u00020\u000e2\u0007\u0010¨\u0001\u001a\u00020\u00172\u0007\u0010©\u0001\u001a\u00020\u0017H\u0002J\u001b\u0010­\u0001\u001a\u00020\u000e2\u0007\u0010«\u0001\u001a\u00020\u00172\u0007\u0010¬\u0001\u001a\u00020\u0017H\u0002J\u001b\u0010°\u0001\u001a\u00020\u000e2\u0007\u0010®\u0001\u001a\u00020\u00172\u0007\u0010¯\u0001\u001a\u00020\u0017H\u0002J\u0018\u0010X\u001a\u00020-2\u0006\u0010o\u001a\u00020\u00172\u0006\u0010p\u001a\u00020\u0017H\u0002J\t\u0010±\u0001\u001a\u00020\u000eH\u0002J\t\u0010²\u0001\u001a\u00020\u000eH\u0002J\t\u0010³\u0001\u001a\u00020\u000eH\u0002R\u001c\u0010´\u0001\u001a\u00020&8\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R'\u0010¸\u0001\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010z8\u0016X\u0004¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R'\u0010¼\u0001\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010z8\u0016X\u0004¢\u0006\u0010\n\u0006\b¼\u0001\u0010¹\u0001\u001a\u0006\b½\u0001\u0010»\u0001R!\u0010¾\u0001\u001a\u0004\u0018\u00010&8\u0016X\u0004¢\u0006\u0010\n\u0006\b¾\u0001\u0010µ\u0001\u001a\u0006\b¿\u0001\u0010·\u0001R)\u0010À\u0001\u001a\u00020\u00178\u0016@\u0016X\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R/\u0010U\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001078\u0016@\u0016X\u000e¢\u0006\u0017\n\u0005\bU\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R3\u0010J\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"8\u0016@\u0016X.¢\u0006\u0017\n\u0005\bJ\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R)\u0010Ð\u0001\u001a\u00020-8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R'\u0010g\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bg\u0010Á\u0001\u001a\u0006\bÖ\u0001\u0010Ã\u0001\"\u0006\b×\u0001\u0010Å\u0001R6\u0010Ù\u0001\u001a\u0019\u0012\u0014\u0012\u00120\u001fR\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00000Ø\u00018\u0004X\u0004¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001R&\u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020-0Ø\u00018\u0004X\u0004¢\u0006\u0010\n\u0006\bÝ\u0001\u0010Ú\u0001\u001a\u0006\bÞ\u0001\u0010Ü\u0001R2\u0010à\u0001\u001a\u00020-2\u0007\u0010ß\u0001\u001a\u00020-8\u0006@FX\u000e¢\u0006\u0018\n\u0006\bà\u0001\u0010Ñ\u0001\u001a\u0006\bá\u0001\u0010Ó\u0001\"\u0006\bâ\u0001\u0010Õ\u0001R&\u0010ä\u0001\u001a\t\u0012\u0004\u0012\u00020c0ã\u00018\u0004X\u0004¢\u0006\u0010\n\u0006\bä\u0001\u0010å\u0001\u001a\u0006\bæ\u0001\u0010ç\u0001R!\u0010í\u0001\u001a\u00030è\u00018FX\u0002¢\u0006\u0010\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R\"\u0010ð\u0001\u001a\u0004\u0018\u00010&8VX\u0002¢\u0006\u0010\n\u0006\bî\u0001\u0010ê\u0001\u001a\u0006\bï\u0001\u0010·\u0001R\u001a\u0010ò\u0001\u001a\u00030ñ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R'\u0010ô\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0019\u0010ö\u0001\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bö\u0001\u0010Ñ\u0001R)\u0010÷\u0001\u001a\u00020-8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b÷\u0001\u0010Ñ\u0001\u001a\u0006\bø\u0001\u0010Ó\u0001\"\u0006\bù\u0001\u0010Õ\u0001R\u0019\u0010ú\u0001\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bú\u0001\u0010Ñ\u0001R)\u0010û\u0001\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bû\u0001\u0010Á\u0001\u001a\u0006\bü\u0001\u0010Ã\u0001\"\u0006\bý\u0001\u0010Å\u0001R\u0019\u0010þ\u0001\u001a\u00020-8\u0006@\u0006X\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010Ñ\u0001R \u0010ÿ\u0001\u001a\t\u0012\u0004\u0012\u00020-0Ø\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010Ú\u0001R#\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020-0\u00028\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002R/\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0004@\u0004X\u000e¢\u0006\u0017\n\u0005\b\u0012\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002\"\u0006\b\u0002\u0010\u0002R0\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020-0Ø\u00018\u0004@\u0004X\u000e¢\u0006\u0018\n\u0006\b\u0002\u0010Ú\u0001\u001a\u0006\b\u0002\u0010Ü\u0001\"\u0006\b\u0002\u0010\u0002R#\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020-0\u00028\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ñ\u0001R\u001f\u0010\u0002\u001a\n\u0012\u0005\u0012\u00030\u00010Ø\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010Ú\u0001R$\u0010\u0002\u001a\n\u0012\u0005\u0012\u00030\u00010\u00028\u0006¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002R\u001e\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020-0Ø\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010Ú\u0001R0\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020-0\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002\"\u0006\b\u0002\u0010\u0002R\u001e\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020\u00170Ø\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010Ú\u0001R0\u0010\u0002\u001a\t\u0012\u0004\u0012\u00020\u00170\u00028\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002\"\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ñ\u0001R!\u0010¡\u0002\u001a\u00030\u00028BX\u0002¢\u0006\u0010\n\u0006\b\u0002\u0010ê\u0001\u001a\u0006\b\u0002\u0010 \u0002R\u001a\u0010£\u0002\u001a\u00030¢\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R \u0010¥\u0002\u001a\u00030¢\u00028\u0014XD¢\u0006\u0010\n\u0006\b¥\u0002\u0010¤\u0002\u001a\u0006\b¦\u0002\u0010§\u0002R\u0018\u0010©\u0002\u001a\u00030¨\u00028\u0002X\u0004¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u0018\u0010®\u0002\u001a\u00030«\u00028VX\u0004¢\u0006\b\u001a\u0006\b¬\u0002\u0010­\u0002R+\u0010°\u0002\u001a\u0019\u0012\u0014\u0012\u00120\u001fR\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00000\u00028F¢\u0006\b\u001a\u0006\b¯\u0002\u0010\u0002R\u001b\u0010²\u0002\u001a\t\u0012\u0004\u0012\u00020-0\u00028F¢\u0006\b\u001a\u0006\b±\u0002\u0010\u0002R\u001e\u0010¶\u0002\u001a\t\u0012\u0004\u0012\u00020\u00070³\u00028&X¦\u0004¢\u0006\b\u001a\u0006\b´\u0002\u0010µ\u0002¨\u0006¾\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/ListViewModel;", "TData", "TViewData", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseReloadTask$a;", "Lcom/oplus/aiunit/vision/nrj;", "Lcom/oplus/aiunit/vision/hbe;", "Lcom/oplus/aiunit/vision/fue;", "Lcom/oplus/aiunit/vision/ina;", "Lcom/oplus/aiunit/vision/yca;", "Lcom/oplus/gallery/business_lib/viewmodel/style/StyleType;", "type", "Lcom/oplus/gallery/standard_lib/graphics/StyleData;", "styleData", "", "addStyle", "clearAllStyle", "getStyle", "onSelectionListener", "registerOnSelectionListener", "Lcom/oplus/aiunit/vision/cq;", "reloadTask", "onReloadStart", "", "position", "data", "onDataLoaded", "(Lcom/oplus/aiunit/vision/cq;ILjava/lang/Object;)V", "Lcom/oplus/gallery/business_lib/viewmodel/base/SectionDiffer;", "sectionDiffer", "postActiveData", "Lcom/oplus/gallery/business_lib/viewmodel/base/ListViewModel$a;", "activeInfo", "onActiveDataInfoUpdated", "Lcom/oplus/aiunit/vision/fu1;", "result", "differ", "onReloadFinish", "", "getTag", "Lcom/oplus/aiunit/vision/uln;", "viewData", "Landroid/os/Bundle;", "modelBundle", "setViewData", "", "needDiff", "onLoadingStart", "index", "onContentChanged", "", "activeViewDataArray", "totalCount", "onLoadingFinished", "([Ljava/lang/Object;Ljava/lang/Integer;)V", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "baseModel", "setDataModel", "onSetDataModel", "entrance", "refresh", "onCreate", "onStart", "dealOnStartActionWithoutRefresh", "onResume", "onPause", "onStop", "onDestroy", "onCleared", "releaseViewDataAndRange", "reloadIfNeed", "Lcom/oplus/gallery/framework/abilities/taskmanage/task/AbsLoadTask;", "task", "submitTask", "reloadInfo", "prepareReloadInfo", "layoutStart", "layoutEnd", "setVisibleRange", "Lcom/oplus/aiunit/vision/vei;", "visibleRange", "setActiveRange", "activeRange", "setCacheRange", "clearSlot", RequestData.TYPE_MODEL, "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseReloadTask;", "createReloadTask", "buildViewDataIfNeed", "freeViewDataIfNeed", "layoutPosition", "Landroid/graphics/drawable/Drawable;", "oldDrawable", "prepareThumbnail", "(Ljava/lang/Object;ILandroid/graphics/drawable/Drawable;)V", "isDirty", "setContentDirty", "mediaObject", "thumbStyle", "Lcom/oplus/aiunit/vision/ax1;", "createThumbnailTask", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/oplus/gallery/standard_lib/graphics/StyleData;)Lcom/oplus/aiunit/vision/ax1;", "enterSelectionMode", "selectionDataId", "exitSelectionMode", "toggleItemSelection", "needNotify", "selectItem", "unselectItem", "needToggle", "onSlidingSelectStart", "start", "end", "lastEnd", "isTargetSelected", "onSlidingSelectRangeChanged", "onSlidingSelectEnd", "getSpecifiedCount", "selectAll", "unselectAll", "isItemSelected", GalleryOpenProvider.COLUMN_COUNT, "", "getSelectedItems", "Lcom/oplus/aiunit/vision/tqj;", "getSegmentSelectedItems", "getSelectedItemCount", "immutable", "isSelectAll", "Lkotlin/Function1;", "handleFun", "getSelectedItemImageAndVideoCount", "", "infoKeys", "getSelectedItemSpecifiedInfo", "getSelectedItemSpecifiedInfoAsync", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedItemImageAndVideoCountAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selected", "onSelectItemChange", "positions", "onSelectItemsChange", MapController.ITEM_LAYER_TAG, "Lcom/oplus/gallery/business_lib/model/selection/NotifyState;", "state", "onSelectionChange", "completedHandle", "submitSelection", "Landroid/net/Uri;", "uri", "notifyUri", "path", "isItemSelectionEnable", "Lcom/oplus/gallery/business_lib/viewmodel/limit/SelectLimitType;", "getItemSelectLimitType", "checkItemSelectable", "getCacheData", "(I)Ljava/lang/Object;", "Lkotlin/ranges/IntRange;", "range", "Lcom/oplus/aiunit/vision/pzk;", "getSnapshot", "isLimitFirstLoadRange", "isLimitFirstLoadRangeEnabled", "size", "onSizeChanged", "refreshOrder", "visibleStart", "visibleEnd", "onVisibleRangeChanged", "activeStart", "activeEnd", "onActiveRangeChanged", "cacheStart", "cacheEnd", "onCacheRangeChanged", "releaseViewData", "releaseInvisibleViewData", "rebuildInvisibleViewData", "uniqueInstanceId", "Ljava/lang/String;", "getUniqueInstanceId", "()Ljava/lang/String;", "linkages", "Ljava/util/Set;", "getLinkages", "()Ljava/util/Set;", "affinities", "getAffinities", TtmlNode.RUBY_CONTAINER, "getContainer", "spanCount", "I", "getSpanCount", "()I", "setSpanCount", "(I)V", "Lcom/oplus/gallery/framework/abilities/data/model/a;", "getModel", "()Lcom/oplus/gallery/framework/abilities/data/model/a;", "setModel", "(Lcom/oplus/gallery/framework/abilities/data/model/a;)V", "Lcom/oplus/aiunit/vision/fu1;", "getReloadInfo", "()Lcom/oplus/aiunit/vision/fu1;", "setReloadInfo", "(Lcom/oplus/aiunit/vision/fu1;)V", "releaseInvisibleViewDataWhenPause", "Z", "getReleaseInvisibleViewDataWhenPause", "()Z", "setReleaseInvisibleViewDataWhenPause", "(Z)V", "getSelectionDataId", "setSelectionDataId", "Landroidx/lifecycle/MutableLiveData;", "internalActiveInfoLiveData", "Landroidx/lifecycle/MutableLiveData;", "getInternalActiveInfoLiveData", "()Landroidx/lifecycle/MutableLiveData;", "internalForceRefreshDataSetLiveData", "getInternalForceRefreshDataSetLiveData", "value", "needSkipRefreshData", "getNeedSkipRefreshData", "setNeedSkipRefreshData", "Lcom/oplus/aiunit/vision/w4m;", "thumbTaskManager", "Lcom/oplus/aiunit/vision/w4m;", "getThumbTaskManager", "()Lcom/oplus/aiunit/vision/w4m;", "Lcom/oplus/aiunit/vision/vm0;", "thumbnailDispatcher$delegate", "Lkotlin/Lazy;", "getThumbnailDispatcher", "()Lcom/oplus/aiunit/vision/vm0;", "thumbnailDispatcher", "trackPath$delegate", "getTrackPath", "trackPath", "Lcom/oplus/gallery/framework/abilities/taskmanage/task/AbsLoadTask$PendingTaskState;", "pendingTaskState", "Lcom/oplus/gallery/framework/abilities/taskmanage/task/AbsLoadTask$PendingTaskState;", "currentTask", "Lcom/oplus/aiunit/vision/cq;", "isContentDirty", "diffEnable", "getDiffEnable", "setDiffEnable", "needDiffWhenOnStart", "totalSize", "getTotalSize", "setTotalSize", "isActive", "internalPositiveOrderLiveData", "Landroidx/lifecycle/LiveData;", "positiveOrderLiveData", "Landroidx/lifecycle/LiveData;", "getPositiveOrderLiveData", "()Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/hbe;", "getOnSelectionListener", "()Lcom/oplus/aiunit/vision/hbe;", "setOnSelectionListener", "(Lcom/oplus/aiunit/vision/hbe;)V", "isSelectionMode", "setSelectionMode", "(Landroidx/lifecycle/MutableLiveData;)V", "selectionMode", "getSelectionMode", "currentOrder", "internalSelectLimitLiveData", "selectLimitLiveData", "getSelectLimitLiveData", "_shouldExit", "shouldExit", "getShouldExit", "setShouldExit", "(Landroidx/lifecycle/LiveData;)V", "_totalSizeLiveData", "totalSizeLiveData", "getTotalSizeLiveData", "setTotalSizeLiveData", "isFirstLoadUse", "Landroid/os/Handler;", "asyncHandler$delegate", "getAsyncHandler", "()Landroid/os/Handler;", "asyncHandler", "", "contentChangedRefreshLastTime", "J", "contentChangedRefreshMinTimeInterval", "getContentChangedRefreshMinTimeInterval", "()J", "Lcom/oplus/aiunit/vision/o9e;", "contentChangedListener", "Lcom/oplus/aiunit/vision/o9e;", "Landroidx/lifecycle/Lifecycle$Event;", "getLifeCycleEvent", "()Landroidx/lifecycle/Lifecycle$Event;", "lifeCycleEvent", "getActiveInfoLiveData", "activeInfoLiveData", "getForceRefreshDataSetLiveData", "forceRefreshDataSetLiveData", "Lcom/oplus/aiunit/vision/sla;", "getSelectionModel", "()Lcom/oplus/aiunit/vision/sla;", "selectionModel", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "c", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/base/ListViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1058:1\n29#2:1059\n29#2:1061\n29#2:1063\n29#2:1065\n29#2:1067\n81#3:1060\n81#3:1062\n81#3:1064\n81#3:1066\n81#3:1068\n1855#4,2:1069\n1855#4,2:1071\n1855#4,2:1073\n1549#4:1075\n1620#4,3:1076\n*S KotlinDebug\n*F\n+ 1 ListViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/base/ListViewModel\n*L\n499#1:1059\n528#1:1061\n545#1:1063\n569#1:1065\n612#1:1067\n499#1:1060\n528#1:1062\n545#1:1064\n569#1:1066\n612#1:1068\n776#1:1069,2\n789#1:1071,2\n801#1:1073,2\n1014#1:1075\n1014#1:1076,3\n*E\n"})
/* loaded from: classes8.dex */
public abstract class ListViewModel<TData, TViewData> extends BaseViewModel implements BaseReloadTask.a<TData, TViewData>, nrj, hbe<fue>, ina, yca {
    private static final long CONTENT_CHANGED_REFRESH_MIN_TIME_INTERVAL;
    private static final long DIFF_CLEAR_DELAY;
    private static final int MSG_CONTENT_CHANGED_REFRESH;
    private static final int NOTIFY_NO_DELAY;
    private static final String TAG;
    private final MutableLiveData<Boolean> _shouldExit;
    private final MutableLiveData<Integer> _totalSizeLiveData;
    private final Set<String> affinities;
    private final String container;
    private long contentChangedRefreshLastTime;
    private boolean currentOrder;
    private cq<TData, TViewData> currentTask;
    private MutableLiveData<Boolean> internalPositiveOrderLiveData;
    private final MutableLiveData<SelectLimitType> internalSelectLimitLiveData;
    private boolean isContentDirty;
    private MutableLiveData<Boolean> isSelectionMode;
    private final Set<String> linkages;
    private com.oplus.gallery.framework.abilities.data.model.a<TData> model;
    private boolean needDiffWhenOnStart;
    private boolean needSkipRefreshData;
    private hbe<fue> onSelectionListener;
    private final LiveData<Boolean> positiveOrderLiveData;
    public fu1<TData, TViewData> reloadInfo;
    private final LiveData<SelectLimitType> selectLimitLiveData;
    private final LiveData<Boolean> selectionMode;
    private LiveData<Boolean> shouldExit;
    private int spanCount;
    private final w4m<ax1> thumbTaskManager;
    private LiveData<Integer> totalSizeLiveData;
    private final String uniqueInstanceId;
    public static final c Companion = new c();
    private static final Lazy<HandlerThread> handlerThread$delegate = LazyKt.lazy(b.INSTANCE);
    private final /* synthetic */ igl $$delegate_0 = new igl();
    private boolean releaseInvisibleViewDataWhenPause = true;
    private int selectionDataId = -1;
    private final MutableLiveData<ListViewModel<TData, TViewData>.a> internalActiveInfoLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> internalForceRefreshDataSetLiveData = new MutableLiveData<>();
    private final Lazy thumbnailDispatcher$delegate = LazyKt.lazy(new m0(this));
    private final Lazy trackPath$delegate = LazyKt.lazy(new n0(this));
    private AbsLoadTask.PendingTaskState pendingTaskState = AbsLoadTask.PendingTaskState.NONE;
    private boolean diffEnable = true;
    private int totalSize = -1;
    @JvmField
    public boolean isActive = true;
    private boolean isFirstLoadUse = true;
    private final Lazy asyncHandler$delegate = LazyKt.lazy(new d(this));
    private final long contentChangedRefreshMinTimeInterval = CONTENT_CHANGED_REFRESH_MIN_TIME_INTERVAL;
    private final o9e contentChangedListener = new e(this);

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public final class a {

        /* renamed from: a */
        public TViewData[] f13734a;
        public final SectionDiffer<TData> b;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object[] */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Object[] objArr, SectionDiffer sectionDiffer) {
            Intrinsics.checkNotNullParameter(objArr, "activeViewDataArray");
            this.f13734a = objArr;
            this.b = sectionDiffer;
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        public static final a0 INSTANCE = new a0();

        public a0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "releaseViewDataAndRange";
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<HandlerThread> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerThread invoke() {
            return de3.a(ListViewModel.TAG);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $needDiff;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(ListViewModel<TData, TViewData> listViewModel, boolean z) {
            super(0);
            this.this$0 = listViewModel;
            this.$needDiff = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "reloadIfNeed, model:" + this.this$0.getModel() + ", needDiff:" + this.$needDiff + ", reloadInfo:" + this.this$0.getReloadInfo();
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c {
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$selectAll$1", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c0 extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c0(ListViewModel<TData, TViewData> listViewModel, Continuation<? super c0> continuation) {
            super(1, continuation);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c0(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
            return invoke((Continuation<? super Set<fue>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<fue> allPath;
            Set set;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.framework.abilities.data.model.a<TData> model = this.this$0.getModel();
                if (model == null || (allPath = model.getAllPath()) == null || (set = CollectionsKt.toSet(allPath)) == null) {
                    return SetsKt.emptySet();
                }
                return set;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Set<fue>> continuation) {
            return ((c0) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Handler> {
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* compiled from: ListViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ListViewModel<TData, TViewData> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ListViewModel<TData, TViewData> listViewModel) {
                super(0);
                this.this$0 = listViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.getTag() + ".MSG_CONTENT_CHANGED_REFRESH";
            }
        }

        /* compiled from: ListViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ ListViewModel<TData, TViewData> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ListViewModel<TData, TViewData> listViewModel) {
                super(0);
                this.this$0 = listViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.refreshOrder();
                ListViewModel<TData, TViewData> listViewModel = this.this$0;
                ((ListViewModel) listViewModel).needDiffWhenOnStart = listViewModel.getDiffEnable();
                ListViewModel<TData, TViewData> listViewModel2 = this.this$0;
                listViewModel2.refresh(listViewModel2.getDiffEnable(), "onContentChanged");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.this$0 = listViewModel;
        }

        public static final boolean invoke$lambda$0(ListViewModel listViewModel, Message message) {
            Intrinsics.checkNotNullParameter(listViewModel, "this$0");
            Intrinsics.checkNotNullParameter(message, "message");
            if (message.what != 101) {
                return true;
            }
            listViewModel.contentChangedRefreshLastTime = SystemClock.elapsedRealtime();
            qi8.c(new a(listViewModel), new b(listViewModel));
            return true;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            ListViewModel.Companion.getClass();
            return new Handler(((HandlerThread) ListViewModel.handlerThread$delegate.getValue()).getLooper(), new cob(this.this$0));
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChanged;
        final /* synthetic */ vei $newActiveRange;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(vei vei, ListViewModel<TData, TViewData> listViewModel, boolean z) {
            super(0);
            this.$newActiveRange = vei;
            this.this$0 = listViewModel;
            this.$isChanged = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setActiveRange, newActive" + this.$newActiveRange + ", active" + this.this$0.getReloadInfo().j + ", isChanged: " + this.$isChanged;
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e implements o9e {

        /* renamed from: a */
        public final /* synthetic */ ListViewModel<TData, TViewData> f13735a;

        /* compiled from: ListViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ListViewModel<TData, TViewData> this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ListViewModel<TData, TViewData> listViewModel) {
                super(0);
                this.this$0 = listViewModel;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onContentChanged] VM=" + this.this$0 + ", needSkipRefreshData";
            }
        }

        /* compiled from: ListViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ long $delay;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j) {
                super(0);
                this.$delay = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return tmc.a(new StringBuilder("[onContentChanged] refresh after "), this.$delay, "ms");
            }
        }

        public e(ListViewModel<TData, TViewData> listViewModel) {
            this.f13735a = listViewModel;
        }

        @Override // com.oplus.aiunit.vision.o9e
        public final void onContentChanged(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, Uri uri) {
            Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
            ListViewModel<TData, TViewData> listViewModel = this.f13735a;
            if (listViewModel.getNeedSkipRefreshData()) {
                kg8.c(listViewModel.getTag(), 3, new a(listViewModel));
                return;
            }
            ((ListViewModel) listViewModel).isContentDirty = true;
            if (!listViewModel.getAsyncHandler().hasMessages(101)) {
                long coerceAtLeast = RangesKt.coerceAtLeast(listViewModel.getContentChangedRefreshMinTimeInterval() - (SystemClock.elapsedRealtime() - ((ListViewModel) listViewModel).contentChangedRefreshLastTime), 0L);
                kg8.c(listViewModel.getTag(), 3, new b(coerceAtLeast));
                listViewModel.getAsyncHandler().sendEmptyMessageDelayed(101, coerceAtLeast);
            }
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChanged;
        final /* synthetic */ vei $newCacheRange;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(vei vei, ListViewModel<TData, TViewData> listViewModel, boolean z) {
            super(0);
            this.$newCacheRange = vei;
            this.this$0 = listViewModel;
            this.$isChanged = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setCacheRange, newCache" + this.$newCacheRange + ", cache" + this.this$0.getReloadInfo().k + ", isChanged: " + this.$isChanged;
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$getSelectedItemImageAndVideoCountAsync$2", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bundle>, Object> {
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ListViewModel<TData, TViewData> listViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bundle bundle = new Bundle();
                Set<fue> p = this.this$0.getSelectionModel().p(false);
                int h = z1n.h(p);
                bundle.putInt("key_image_count", p.size() - h);
                bundle.putInt("key_video_count", h);
                return bundle;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bundle> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f0 extends Lambda implements Function0<String> {
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDataModel, model register listener: " + this.this$0.getModel();
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$getSelectedItemSpecifiedInfo$1", f = "ListViewModel.kt", i = {}, l = {902}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Bundle, Unit> $handleFun;
        final /* synthetic */ List<String> $infoKeys;
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ListViewModel<TData, TViewData> listViewModel, List<String> list, Function1<? super Bundle, Unit> function1, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
            this.$infoKeys = list;
            this.$handleFun = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, this.$infoKeys, this.$handleFun, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ListViewModel<TData, TViewData> listViewModel = this.this$0;
                List<String> list = this.$infoKeys;
                this.label = 1;
                obj = listViewModel.getSelectedItemSpecifiedInfoAsync(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.$handleFun.invoke((Bundle) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g0 extends Lambda implements Function0<String> {
        final /* synthetic */ int $layoutEnd;
        final /* synthetic */ int $layoutStart;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(int i, int i2, ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.$layoutStart = i;
            this.$layoutEnd = i2;
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setVisibleRange, layoutPos[" + this.$layoutStart + FileHighlighter.PARAMS_DIVIDER + this.$layoutEnd + "], " + this.this$0.getReloadInfo();
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$getSelectedItemSpecifiedInfoAsync$2", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/base/ListViewModel$getSelectedItemSpecifiedInfoAsync$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1058:1\n1855#2,2:1059\n*S KotlinDebug\n*F\n+ 1 ListViewModel.kt\ncom/oplus/gallery/business_lib/viewmodel/base/ListViewModel$getSelectedItemSpecifiedInfoAsync$2\n*L\n913#1:1059,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bundle>, Object> {
        final /* synthetic */ List<String> $infoKeys;
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ListViewModel<TData, TViewData> listViewModel, List<String> list, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
            this.$infoKeys = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$infoKeys, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Bundle bundle = new Bundle();
                ListViewModel<TData, TViewData> listViewModel = this.this$0;
                List<String> list = this.$infoKeys;
                Set<fue> p = listViewModel.getSelectionModel().p(false);
                if (p != null) {
                    int h = z1n.h(p);
                    for (String str : list) {
                        switch (str.hashCode()) {
                            case -1815894421:
                                if (!str.equals("key_video_count")) {
                                    break;
                                } else {
                                    bundle.putInt("key_video_count", h);
                                    break;
                                }
                            case -683470005:
                                if (!str.equals("key_image_count")) {
                                    break;
                                } else {
                                    bundle.putInt("key_image_count", p.size() - h);
                                    break;
                                }
                            case 672195772:
                                if (!str.equals("key_olive_image_duration")) {
                                    break;
                                } else {
                                    bundle.putIntegerArrayList("key_olive_image_duration", z1n.g(p));
                                    break;
                                }
                            case 1924025063:
                                if (!str.equals("key_olive_image_count")) {
                                    break;
                                } else {
                                    bundle.putInt("key_olive_image_count", z1n.f(p));
                                    break;
                                }
                        }
                    }
                }
                return bundle;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bundle> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChanged;
        final /* synthetic */ int $newEnd;
        final /* synthetic */ int $newStart;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h0(int i, int i2, ListViewModel<TData, TViewData> listViewModel, boolean z) {
            super(0);
            this.$newStart = i;
            this.$newEnd = i2;
            this.this$0 = listViewModel;
            this.$isChanged = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setVisibleRange, newRange[" + this.$newStart + FileHighlighter.PARAMS_DIVIDER + this.$newEnd + "], old" + this.this$0.getReloadInfo().i + ", isChanged: " + this.$isChanged;
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(Uri uri, Throwable th) {
            super(0);
            this.$uri = uri;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "notifyUri uri: " + this.$uri + ", e: " + this.$it;
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$setVisibleRange$3", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class i0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $newEnd;
        final /* synthetic */ int $newStart;
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(ListViewModel<TData, TViewData> listViewModel, int i, int i2, Continuation<? super i0> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
            this.$newStart = i;
            this.$newEnd = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i0(this.this$0, this.$newStart, this.$newEnd, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.onVisibleRangeChanged(this.$newStart, this.$newEnd);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((i0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$onActiveRangeChanged$1", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $activeEnd;
        final /* synthetic */ int $activeStart;
        final /* synthetic */ int $oldEnd;
        final /* synthetic */ int $oldStart;
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(int i, int i2, int i3, int i4, ListViewModel<TData, TViewData> listViewModel, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$activeStart = i;
            this.$oldEnd = i2;
            this.$oldStart = i3;
            this.$activeEnd = i4;
            this.this$0 = listViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.$activeStart, this.$oldEnd, this.$oldStart, this.$activeEnd, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            int i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$activeStart >= this.$oldEnd || (i = this.$oldStart) >= this.$activeEnd) {
                    for (int i2 = this.$oldStart; i2 < this.$oldEnd; i2++) {
                        this.this$0.freeViewDataIfNeed(i2);
                    }
                    z = this.this$0.buildViewDataIfNeed(this.$activeStart, this.$activeEnd);
                } else {
                    for (i = this.$oldStart; i < this.$activeStart; i++) {
                        this.this$0.freeViewDataIfNeed(i);
                    }
                    for (int i3 = this.$activeEnd; i3 < this.$oldEnd; i3++) {
                        this.this$0.freeViewDataIfNeed(i3);
                    }
                    z = this.this$0.buildViewDataIfNeed(this.$activeStart, this.$oldStart) | false | this.this$0.buildViewDataIfNeed(this.$oldEnd, this.$activeEnd);
                }
                if (z) {
                    ListViewModel.postActiveData$default(this.this$0, null, 1, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class j0 extends Lambda implements Function0<String> {
        public static final j0 INSTANCE = new j0();

        public j0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "selectionManager, submit";
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCleared, model unregister listener: " + this.this$0.getModel() + " view model=" + this.this$0;
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k0 extends Lambda implements Function0<String> {
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "submitTask, model:" + this.this$0.getModel() + ", reloadInfo:" + this.this$0.getReloadInfo();
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$onCleared$2", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(ListViewModel<TData, TViewData> listViewModel, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.releaseViewData();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class l0 extends w4m<ax1> {
        public final /* synthetic */ ListViewModel<TData, TViewData> l;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l0(ListViewModel<TData, TViewData> listViewModel, String str) {
            super(str);
            this.l = listViewModel;
        }

        @Override // com.oplus.aiunit.vision.w4m
        public final void h(int i, IThumbTask iThumbTask) {
            boolean z;
            ax1 ax1 = (ax1) iThumbTask;
            if (ax1 != null) {
                ListViewModel<TData, TViewData> listViewModel = this.l;
                if (!listViewModel.isResumed() || !listViewModel.getReloadInfo().i.b(i)) {
                    z = false;
                } else {
                    z = true;
                }
                ax1.k = z;
            }
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreate call register taskOwner";
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m0 extends Lambda implements Function0<vm0> {
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final vm0 invoke() {
            Context context = this.this$0.getContext();
            iwh decodeSession = this.this$0.getDecodeSession();
            w4m<ax1> thumbTaskManager = this.this$0.getThumbTaskManager();
            return new vm0(context, decodeSession, thumbTaskManager, "AlbumThumbDispatcher-" + this.this$0.getTag());
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ TData $data;
        final /* synthetic */ int $position;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i, TData tdata, ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.$position = i;
            this.$data = tdata;
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onDataLoaded, position: " + this.$position + ", data: " + this.$data + ", active" + this.this$0.getReloadInfo().j;
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n0 extends Lambda implements Function0<String> {
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n0(ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            wmc packedMediaSet;
            fue fue;
            wmc packedMediaSet2;
            fue fue2;
            String fue3;
            com.oplus.gallery.framework.abilities.data.model.a<TData> model = this.this$0.getModel();
            dh0 dh0 = model instanceof dh0 ? (dh0) model : null;
            if (dh0 != null && (packedMediaSet2 = dh0.getPackedMediaSet()) != null && (fue2 = packedMediaSet2.b) != null && (fue3 = fue2.toString()) != null) {
                return fue3;
            }
            com.oplus.gallery.framework.abilities.data.model.a<TData> model2 = this.this$0.getModel();
            vi0 vi0 = model2 instanceof vi0 ? (vi0) model2 : null;
            if (vi0 == null || (packedMediaSet = vi0.getPackedMediaSet()) == null || (fue = packedMediaSet.b) == null) {
                return null;
            }
            return fue.toString();
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$onPause$2", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(ListViewModel<TData, TViewData> listViewModel, Continuation<? super o> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.releaseInvisibleViewData();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$unselectAll$1", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class o0 extends SuspendLambda implements Function1<Continuation<? super Set<? extends fue>>, Object> {
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o0(ListViewModel<TData, TViewData> listViewModel, Continuation<? super o0> continuation) {
            super(1, continuation);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new o0(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends fue>> continuation) {
            return invoke((Continuation<? super Set<fue>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<fue> allPath;
            Set set;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                com.oplus.gallery.framework.abilities.data.model.a<TData> model = this.this$0.getModel();
                if (model == null || (allPath = model.getAllPath()) == null || (set = CollectionsKt.toSet(allPath)) == null) {
                    return SetsKt.emptySet();
                }
                return set;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Set<fue>> continuation) {
            return ((o0) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onReloadFinish] hasMoreData, need to continue loading";
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onReloadFinish] loading finish! have no more data";
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onReloadStart " + this.this$0.getModel() + ", reloadInfo: " + this.this$0.getReloadInfo();
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$onResume$2", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class s extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(ListViewModel<TData, TViewData> listViewModel, Continuation<? super s> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.rebuildInvisibleViewData();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((s) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(ListViewModel<TData, TViewData> listViewModel) {
            super(1);
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.this$0.getInternalForceRefreshDataSetLiveData().postValue(Boolean.TRUE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ int $activeLength;
        final /* synthetic */ int $cacheLength;
        final /* synthetic */ int $size;
        final /* synthetic */ int $visibleLength;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(int i, int i2, int i3, int i4, ListViewModel<TData, TViewData> listViewModel) {
            super(0);
            this.$size = i;
            this.$visibleLength = i2;
            this.$activeLength = i3;
            this.$cacheLength = i4;
            this.this$0 = listViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onSizeChanged:size=" + this.$size + ",rangeSizeBeforeChanged:" + this.$visibleLength + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$activeLength + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + this.$cacheLength + FileHighlighter.PARAMS_DIVIDER + this.this$0.getReloadInfo();
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$postActiveData$1", f = "ListViewModel.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class v extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ListViewModel<TData, TViewData>.a $info;
        final /* synthetic */ SectionDiffer<TData> $sectionDiffer;
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* compiled from: ListViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$postActiveData$1$1", f = "ListViewModel.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ SectionDiffer<TData> $sectionDiffer;
            int label;
            final /* synthetic */ ListViewModel<TData, TViewData> this$0;

            /* compiled from: ListViewModel.kt */
            /* renamed from: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$v$a$a */
            /* loaded from: classes8.dex */
            public static final class C0700a extends Lambda implements Function0<String> {
                final /* synthetic */ SectionDiffer<TData> $sectionDiffer;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0700a(SectionDiffer<TData> sectionDiffer) {
                    super(0);
                    this.$sectionDiffer = sectionDiffer;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "postActiveData clear sectionDiffer=" + this.$sectionDiffer;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ListViewModel<TData, TViewData> listViewModel, SectionDiffer<TData> sectionDiffer, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = listViewModel;
                this.$sectionDiffer = sectionDiffer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$sectionDiffer, continuation);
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
                kg8.c(this.this$0.getTag(), 3, new C0700a(this.$sectionDiffer));
                SectionDiffer<TData> sectionDiffer = this.$sectionDiffer;
                sectionDiffer.getClass();
                kg8.c("SectionDiffer", 3, qo1.INSTANCE);
                sectionDiffer.c().f13731a.clear();
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(ListViewModel<TData, TViewData> listViewModel, ListViewModel<TData, TViewData>.a aVar, SectionDiffer<TData> sectionDiffer, Continuation<? super v> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
            this.$info = aVar;
            this.$sectionDiffer = sectionDiffer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new v(this.this$0, this.$info, this.$sectionDiffer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.onActiveDataInfoUpdated(this.$info);
                SectionDiffer<TData> sectionDiffer = this.$sectionDiffer;
                boolean z = false;
                if (sectionDiffer != null && sectionDiffer.e()) {
                    z = true;
                }
                if (z) {
                    CoroutineDispatcher b = tfj.b(Dispatchers.INSTANCE);
                    a aVar = new a(this.this$0, this.$sectionDiffer, null);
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
            return ((v) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ int $end;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(int i, int i2) {
            super(0);
            this.$start = i;
            this.$end = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "rebuildInvisibleViewData start=" + this.$start + " end=" + this.$end;
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canRefresh;
        final /* synthetic */ String $entrance;
        final /* synthetic */ boolean $needDiff;
        final /* synthetic */ boolean $needForceRefresh;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(boolean z, boolean z2, ListViewModel<TData, TViewData> listViewModel, boolean z3, String str) {
            super(0);
            this.$needDiff = z;
            this.$canRefresh = z2;
            this.this$0 = listViewModel;
            this.$needForceRefresh = z3;
            this.$entrance = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("refresh, needDiff=");
            sb.append(this.$needDiff);
            sb.append(", canRefresh=");
            sb.append(this.$canRefresh);
            sb.append(", isActive=");
            sb.append(this.this$0.isActive);
            sb.append(", needForceRefresh=");
            sb.append(this.$needForceRefresh);
            sb.append(", refreshEntrance=");
            sb.append(this.$entrance);
            sb.append(", isTerminated=");
            sb.append(this.this$0.getSession().i);
            sb.append(", model=");
            sb.append(this.this$0.getModel());
            sb.append(" runningState=");
            cq cqVar = ((ListViewModel) this.this$0).currentTask;
            sb.append(cqVar != null ? cqVar.d : null);
            return sb.toString();
        }
    }

    /* compiled from: ListViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.base.ListViewModel$refresh$2", f = "ListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class y extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $currentTaskNeedDiff;
        final /* synthetic */ String $entrance;
        final /* synthetic */ boolean $needDiff;
        int label;
        final /* synthetic */ ListViewModel<TData, TViewData> this$0;

        /* compiled from: ListViewModel.kt */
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
        public y(ListViewModel<TData, TViewData> listViewModel, boolean z, boolean z2, String str, Continuation<? super y> continuation) {
            super(2, continuation);
            this.this$0 = listViewModel;
            this.$needDiff = z;
            this.$currentTaskNeedDiff = z2;
            this.$entrance = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new y(this.this$0, this.$needDiff, this.$currentTaskNeedDiff, this.$entrance, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbsLoadTask.RunningState runningState;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                cq cqVar = ((ListViewModel) this.this$0).currentTask;
                if (cqVar != null) {
                    runningState = cqVar.d;
                } else {
                    runningState = null;
                }
                if (runningState != AbsLoadTask.RunningState.CREATED) {
                    ListViewModel<TData, TViewData> listViewModel = this.this$0;
                    if (this.$needDiff || this.$currentTaskNeedDiff) {
                        z = true;
                    } else {
                        z = false;
                    }
                    listViewModel.reloadIfNeed(z, this.$entrance);
                } else {
                    kg8.c(this.this$0.getTag(), 3, a.INSTANCE);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((y) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ListViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class z extends Lambda implements Function0<String> {
        final /* synthetic */ int $end;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public z(int i, int i2) {
            super(0);
            this.$start = i;
            this.$end = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "releaseInvisibleViewData start=" + this.$start + " end=" + this.$end;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ListViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.uniqueInstanceId = uuid;
        l0 l0Var = new l0(this, "ThumbTaskMapManager-" + getTag());
        l0Var.h = false;
        this.thumbTaskManager = l0Var;
        getSession().f7848a = getTag();
        getSession().e(4);
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.internalPositiveOrderLiveData = mutableLiveData;
        this.positiveOrderLiveData = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.isSelectionMode = mutableLiveData2;
        this.selectionMode = mutableLiveData2;
        MutableLiveData<SelectLimitType> mutableLiveData3 = new MutableLiveData<>();
        this.internalSelectLimitLiveData = mutableLiveData3;
        this.selectLimitLiveData = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this._shouldExit = mutableLiveData4;
        this.shouldExit = mutableLiveData4;
        MutableLiveData<Integer> mutableLiveData5 = new MutableLiveData<>();
        this._totalSizeLiveData = mutableLiveData5;
        this.totalSizeLiveData = mutableLiveData5;
    }

    public static /* synthetic */ BaseReloadTask createReloadTask$default(ListViewModel listViewModel, com.oplus.gallery.framework.abilities.data.model.a aVar, fu1 fu1, boolean z2, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return listViewModel.createReloadTask(aVar, fu1, z2, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createReloadTask");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ax1 createThumbnailTask$default(ListViewModel listViewModel, Object obj, Object obj2, StyleData styleData, int i2, Object obj3) {
        if (obj3 == null) {
            if ((i2 & 1) != 0) {
                obj = null;
            }
            return listViewModel.createThumbnailTask(obj, obj2, styleData);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createThumbnailTask");
    }

    public final Handler getAsyncHandler() {
        return (Handler) this.asyncHandler$delegate.getValue();
    }

    private final void onActiveRangeChanged(int i2, int i3) {
        int i4 = getReloadInfo().j.f11210a;
        int i5 = getReloadInfo().j.b;
        vei vei = getReloadInfo().j;
        vei.f11210a = i2;
        vei.b = i3;
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new j(i2, i5, i4, i3, this, null), 2, null);
    }

    private final void onCacheRangeChanged(int i2, int i3) {
        int i4 = getReloadInfo().k.f11210a;
        int i5 = getReloadInfo().k.b;
        vei vei = getReloadInfo().k;
        vei.f11210a = i2;
        vei.b = i3;
        if (i2 >= i5 || i4 >= i3) {
            while (i4 < i5) {
                clearSlot(i4 % getReloadInfo().m);
                i4++;
            }
        } else {
            while (i4 < i2) {
                clearSlot(i4 % getReloadInfo().m);
                i4++;
            }
            int i6 = i3 + 1;
            if (i6 <= i5) {
                while (true) {
                    clearSlot(i6 % getReloadInfo().m);
                    if (i6 == i5) {
                        break;
                    }
                    i6++;
                }
            }
        }
        refresh$default(this, false, "onCacheRangeChanged", 1, null);
    }

    private final void onSizeChanged(int i2) {
        int d2 = getReloadInfo().i.d();
        int d3 = getReloadInfo().j.d();
        int d4 = getReloadInfo().k.d();
        int i3 = i2 - 1;
        if (getReloadInfo().i.b > i3) {
            getReloadInfo().i.b = Math.max(-1, i3);
        }
        if (getReloadInfo().j.b > i3) {
            getReloadInfo().j.b = Math.max(-1, i3);
        }
        if (getReloadInfo().k.b > i3) {
            getReloadInfo().k.b = Math.max(-1, i3);
        }
        if (getReloadInfo().i.f11210a > getReloadInfo().i.b) {
            getReloadInfo().i.f11210a = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((getReloadInfo().i.b - d2) + 1, 0), getReloadInfo().i.b);
        }
        if (getReloadInfo().j.f11210a > getReloadInfo().j.b) {
            getReloadInfo().j.f11210a = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((getReloadInfo().j.b - d3) + 1, 0), getReloadInfo().j.b);
        }
        if (getReloadInfo().k.f11210a > getReloadInfo().k.b) {
            getReloadInfo().k.f11210a = RangesKt.coerceAtMost(RangesKt.coerceAtLeast((getReloadInfo().k.b - d4) + 1, 0), getReloadInfo().k.b);
        }
        kg8.c(getTag(), 3, new u(i2, d2, d3, d4, this));
    }

    public final void onVisibleRangeChanged(int i2, int i3) {
        buildViewDataIfNeed(i2, i3);
        postActiveData$default(this, null, 1, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.gallery.business_lib.viewmodel.base.ListViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void postActiveData$default(ListViewModel listViewModel, SectionDiffer sectionDiffer, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                sectionDiffer = null;
            }
            listViewModel.postActiveData(sectionDiffer);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postActiveData");
    }

    public static /* synthetic */ void prepareThumbnail$default(ListViewModel listViewModel, Object obj, int i2, Drawable drawable, int i3, Object obj2) {
        if (obj2 == null) {
            if ((i3 & 4) != 0) {
                drawable = null;
            }
            listViewModel.prepareThumbnail(obj, i2, drawable);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: prepareThumbnail");
    }

    public final void rebuildInvisibleViewData() {
        int i2 = getReloadInfo().j.f11210a;
        int i3 = getReloadInfo().j.b;
        kg8.c(getTag(), 3, new w(i2, i3));
        Iterator<Integer> it = new IntRange(i2, i3).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            if (!getReloadInfo().i.b(nextInt)) {
                buildViewDataIfNeed(nextInt);
            }
        }
    }

    public static /* synthetic */ void refresh$default(ListViewModel listViewModel, boolean z2, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                z2 = false;
            }
            if ((i2 & 2) != 0) {
                str = null;
            }
            listViewModel.refresh(z2, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refresh");
    }

    public final void refreshOrder() {
        boolean isPositiveOrderFromSetting = isPositiveOrderFromSetting();
        if (this.currentOrder != isPositiveOrderFromSetting) {
            this.currentOrder = isPositiveOrderFromSetting;
            com.oplus.gallery.framework.abilities.data.model.a<TData> model = getModel();
            if (model != null) {
                model.setPositiveOrder(isPositiveOrderFromSetting);
            }
            bd2.f(this.internalPositiveOrderLiveData, Boolean.valueOf(this.currentOrder));
        }
    }

    public final void releaseInvisibleViewData() {
        int i2 = getReloadInfo().j.f11210a;
        int i3 = getReloadInfo().j.b;
        kg8.c(getTag(), 3, new z(i2, i3));
        Iterator<Integer> it = new IntRange(i2, i3).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            if (!getReloadInfo().i.b(nextInt)) {
                freeViewDataIfNeed(nextInt);
            }
        }
    }

    public final void releaseViewData() {
        Iterator<Integer> it = new IntRange(getReloadInfo().j.f11210a, getReloadInfo().j.b).iterator();
        while (it.hasNext()) {
            freeViewDataIfNeed(((IntIterator) it).nextInt());
        }
    }

    public static /* synthetic */ void setViewData$default(ListViewModel listViewModel, uln uln, Bundle bundle, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                bundle = new Bundle();
            }
            listViewModel.setViewData(uln, bundle);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setViewData");
    }

    @Override // com.oplus.aiunit.vision.ina
    public void addStyle(StyleType styleType, StyleData styleData) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        Intrinsics.checkNotNullParameter(styleData, "styleData");
        this.$$delegate_0.addStyle(styleType, styleData);
    }

    public boolean buildViewDataIfNeed(int i2) {
        return false;
    }

    public final boolean checkItemSelectable(fue fue) {
        boolean z2;
        Intrinsics.checkNotNullParameter(fue, "path");
        SelectLimitType itemSelectLimitType = getItemSelectLimitType(fue);
        if (itemSelectLimitType == SelectLimitType.NO_LIMIT) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            this.internalSelectLimitLiveData.postValue(itemSelectLimitType);
        }
        return z2;
    }

    public void clearAllStyle() {
        this.$$delegate_0.a();
    }

    @VisibleForTesting
    public final void clearSlot(int i2) {
        getReloadInfo().c[i2] = null;
    }

    public BaseReloadTask<TData, TViewData> createReloadTask(com.oplus.gallery.framework.abilities.data.model.a<TData> aVar, fu1<TData, TViewData> fu1, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        return null;
    }

    public ax1 createThumbnailTask(TData tdata, TViewData tviewdata, StyleData styleData) {
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        return null;
    }

    public final void dealOnStartActionWithoutRefresh() {
        super.onStart();
        this.isActive = true;
        refreshOrder();
        getThumbnailDispatcher().h();
    }

    @Override // com.oplus.aiunit.vision.nrj
    public int enterSelectionMode() {
        int y2 = getSelectionModel().y(-1);
        this.selectionDataId = y2;
        return y2;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public void exitSelectionMode() {
        getSelectionModel().j();
    }

    public final LiveData<ListViewModel<TData, TViewData>.a> getActiveInfoLiveData() {
        return this.internalActiveInfoLiveData;
    }

    @Override // com.oplus.aiunit.vision.yca
    public Set<String> getAffinities() {
        return this.affinities;
    }

    public final TData getCacheData(int i2) {
        obb<TData> b2 = getReloadInfo().b(i2);
        if (b2 != null) {
            return b2.b;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.yca
    public String getContainer() {
        return this.container;
    }

    public long getContentChangedRefreshMinTimeInterval() {
        return this.contentChangedRefreshMinTimeInterval;
    }

    public final boolean getDiffEnable() {
        return this.diffEnable;
    }

    public final LiveData<Boolean> getForceRefreshDataSetLiveData() {
        return this.internalForceRefreshDataSetLiveData;
    }

    public final MutableLiveData<ListViewModel<TData, TViewData>.a> getInternalActiveInfoLiveData() {
        return this.internalActiveInfoLiveData;
    }

    public final MutableLiveData<Boolean> getInternalForceRefreshDataSetLiveData() {
        return this.internalForceRefreshDataSetLiveData;
    }

    public SelectLimitType getItemSelectLimitType(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        return SelectLimitType.NO_LIMIT;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, com.oplus.aiunit.vision.yca
    public Lifecycle.Event getLifeCycleEvent() {
        return getLifeEvent();
    }

    @Override // com.oplus.aiunit.vision.yca
    public Set<String> getLinkages() {
        return this.linkages;
    }

    public com.oplus.gallery.framework.abilities.data.model.a<TData> getModel() {
        return this.model;
    }

    public final boolean getNeedSkipRefreshData() {
        return this.needSkipRefreshData;
    }

    public final hbe<fue> getOnSelectionListener() {
        return this.onSelectionListener;
    }

    public final LiveData<Boolean> getPositiveOrderLiveData() {
        return this.positiveOrderLiveData;
    }

    public final boolean getReleaseInvisibleViewDataWhenPause() {
        return this.releaseInvisibleViewDataWhenPause;
    }

    public fu1<TData, TViewData> getReloadInfo() {
        fu1<TData, TViewData> fu1 = this.reloadInfo;
        if (fu1 != null) {
            return fu1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reloadInfo");
        return null;
    }

    public tqj<fue> getSegmentSelectedItems() {
        return new tqj<>(null);
    }

    public final LiveData<SelectLimitType> getSelectLimitLiveData() {
        return this.selectLimitLiveData;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public int getSelectedItemCount() {
        return sla.a.b(getSelectionModel(), getReloadInfo().l, false, 2);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public void getSelectedItemImageAndVideoCount(Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "handleFun");
        getSelectedItemSpecifiedInfo(CollectionsKt.listOf((Object[]) new String[]{"key_image_count", "key_video_count", "key_olive_image_count"}), function1);
    }

    @WorkerThread
    public final Object getSelectedItemImageAndVideoCountAsync(Continuation<? super Bundle> continuation) {
        return BuildersKt.withContext(tfj.b(Dispatchers.INSTANCE), new f(this, null), continuation);
    }

    @Override // com.oplus.aiunit.vision.nrj
    public void getSelectedItemSpecifiedInfo(List<String> list, Function1<? super Bundle, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "infoKeys");
        Intrinsics.checkNotNullParameter(function1, "handleFun");
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new g(this, list, function1, null), 2, null);
    }

    @WorkerThread
    public final Object getSelectedItemSpecifiedInfoAsync(List<String> list, Continuation<? super Bundle> continuation) {
        return BuildersKt.withContext(tfj.b(Dispatchers.INSTANCE), new h(this, list, null), continuation);
    }

    public Set<fue> getSelectedItems(int i2, int i3) {
        return getSelectionModel().l(i2, i3, false);
    }

    public final int getSelectionDataId() {
        return this.selectionDataId;
    }

    public final LiveData<Boolean> getSelectionMode() {
        return this.selectionMode;
    }

    public abstract sla<fue> getSelectionModel();

    public final LiveData<Boolean> getShouldExit() {
        return this.shouldExit;
    }

    public final pzk<TData> getSnapshot(int i2) {
        IntRange intRange = new IntRange(i2, i2);
        TData cacheData = getCacheData(i2);
        if (cacheData != null) {
            return new pzk<>(0, this.totalSize, intRange, CollectionsKt.listOf(cacheData));
        }
        pzk<Object> pzk = pzk.e;
        pzk<TData> pzk2 = (pzk<TData>) pzk.e;
        Intrinsics.checkNotNull(pzk2, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.Snapshot<TData of com.oplus.gallery.business_lib.viewmodel.base.ListViewModel>");
        return pzk2;
    }

    public int getSpanCount() {
        return this.spanCount;
    }

    public Bundle getSpecifiedCount() {
        return new Bundle();
    }

    @Override // com.oplus.aiunit.vision.ina
    public StyleData getStyle(StyleType styleType) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        return this.$$delegate_0.getStyle(styleType);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return TAG;
    }

    public final w4m<ax1> getThumbTaskManager() {
        return this.thumbTaskManager;
    }

    public final vm0 getThumbnailDispatcher() {
        return (vm0) this.thumbnailDispatcher$delegate.getValue();
    }

    public final int getTotalSize() {
        return this.totalSize;
    }

    public final LiveData<Integer> getTotalSizeLiveData() {
        return this.totalSizeLiveData;
    }

    public String getTrackPath() {
        return (String) this.trackPath$delegate.getValue();
    }

    public final String getUniqueInstanceId() {
        return this.uniqueInstanceId;
    }

    public boolean hasAffinity() {
        return yca.a.a(this);
    }

    public boolean hasLinkages() {
        return yca.a.b(this);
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

    @Override // com.oplus.aiunit.vision.nrj
    public boolean isItemSelected(int i2) {
        return false;
    }

    public final boolean isItemSelectionEnable(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        return !getItemSelectLimitType(fue).isFixedLimit();
    }

    public boolean isLimitFirstLoadRange() {
        boolean z2;
        boolean z3;
        if (!getReloadInfo().i.c() && getReloadInfo().l > 0) {
            int d2 = getReloadInfo().i.d();
            vei vei = getReloadInfo().i;
            Intrinsics.checkNotNullParameter(vei, "range");
            if (vei.c() || (vei.f11210a >= 0 && d2 >= vei.b)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && this.isFirstLoadUse) {
                this.isFirstLoadUse = false;
                z2 = true;
                if (isLimitFirstLoadRangeEnabled() || !z2) {
                    return false;
                }
                return true;
            }
        }
        z2 = false;
        if (isLimitFirstLoadRangeEnabled()) {
        }
        return false;
    }

    public boolean isLimitFirstLoadRangeEnabled() {
        return false;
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

    public boolean isSelectAll() {
        if (getSelectedItemCount() == getReloadInfo().l) {
            return true;
        }
        return false;
    }

    public final MutableLiveData<Boolean> isSelectionMode() {
        return this.isSelectionMode;
    }

    @SuppressLint({"WrongConstant"})
    public final void notifyUri(Uri uri) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.Companion;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver != null) {
                contentResolver.notifyChange(uri, (ContentObserver) null, 32768);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.s(getTag(), 3, null, new i(uri, r1), 4);
        }
    }

    @CallSuper
    @MainThread
    public void onActiveDataInfoUpdated(ListViewModel<TData, TViewData>.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "activeInfo");
        this.internalActiveInfoLiveData.setValue(aVar);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        kg8.c(getTag(), 3, new k(this));
        getThumbnailDispatcher().i();
        com.oplus.gallery.framework.abilities.data.model.a<TData> model = getModel();
        if (model != null) {
            model.unregisterContentChangedListener(this.contentChangedListener);
        }
        setModel(null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new l(this, null), 2, null);
        super.onCleared();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onCreate() {
        GalleryApplication galleryApplication;
        Object obj;
        kg8.c(TAG, 3, m.INSTANCE);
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
                eoa.S4(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        super.onCreate();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask.a
    public final void onDataLoaded(cq<TData, TViewData> cqVar, int i2, TData tdata) {
        Intrinsics.checkNotNullParameter(cqVar, "reloadTask");
        if (bi8.j0()) {
            kg8.c(getTag(), 3, new n(i2, tdata, this));
        }
        if (getReloadInfo().j.b(i2)) {
            buildViewDataIfNeed(i2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.hbe<com.oplus.aiunit.vision.fue>] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onDestroy() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        super.onDestroy();
        Context applicationContext = getContext().getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        } else {
            autoCloseable = th;
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            try {
                eoa.W3(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        getSelectionModel().w(this);
        this.onSelectionListener = th;
        clearAllStyle();
        ColorSpace colorSpace = cl4.f2835a;
        String valueOf = String.valueOf(hashCode());
        Intrinsics.checkNotNullParameter(valueOf, "key");
        cl4.c.remove(valueOf);
    }

    public void onLoadingFinished(TViewData[] tviewdataArr, Integer num) {
        getSelectionModel().f();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onPause() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        super.onPause();
        Context applicationContext = getContext().getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        } else {
            autoCloseable = th;
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            try {
                eoa.O6(this);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(eoa, th);
                }
            }
        }
        if (this.releaseInvisibleViewDataWhenPause) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new o(this, th), 2, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask.a
    public final void onReloadFinish(cq<TData, TViewData> cqVar, fu1<TData, TViewData> fu1, SectionDiffer<TData> sectionDiffer) {
        boolean z2;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(cqVar, "reloadTask");
        kg8.b(getTag(), 3, "onReloadFinish, load finish, totalSize=" + this.totalSize + " reloadInfo: " + fu1 + " diff=" + sectionDiffer + ' ' + getModel());
        if (fu1 != null) {
            int i2 = fu1.l;
            int i3 = this.totalSize;
            z2 = true;
            if (i2 != i3) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z5 = bgi.f2359a;
            if (bgi.f2359a && i2 > 0 && i3 > 0 && i2 == i3 - 1) {
                bgi.a("PhotoRecycle");
            }
            if (z3) {
                int i4 = fu1.l;
                this.totalSize = i4;
                MutableLiveData<Boolean> mutableLiveData = this._shouldExit;
                if (i4 == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                mutableLiveData.postValue(Boolean.valueOf(z4));
                bd2.f(this._totalSizeLiveData, Integer.valueOf(this.totalSize));
                onSizeChanged(fu1.l);
            }
            if (getReloadInfo().d == -1) {
                z2 = false;
            }
            postActiveData(sectionDiffer);
        } else {
            z2 = false;
        }
        onLoadingFinished(getReloadInfo().b, Integer.valueOf(this.totalSize));
        this.currentTask = null;
        if (z2 || this.pendingTaskState.getNeedRefresh()) {
            kg8.c(getTag(), 3, p.INSTANCE);
            refresh(cqVar.l, "onReloadFinish");
        } else {
            kg8.c(getTag(), 3, q.INSTANCE);
        }
        this.isContentDirty = false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseReloadTask.a
    public final void onReloadStart(cq<TData, TViewData> cqVar) {
        Intrinsics.checkNotNullParameter(cqVar, "reloadTask");
        kg8.c(getTag(), 3, new r(this));
        onLoadingStart(cqVar.l);
        prepareReloadInfo(cqVar.k);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onResume() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        super.onResume();
        Context applicationContext = getContext().getApplicationContext();
        th = 0;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(eoa.class);
        } else {
            autoCloseable = th;
        }
        eoa eoa = (eoa) autoCloseable;
        if (eoa != null) {
            try {
                eoa.L6(this);
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new s(this, th), 2, null);
        if (this.isContentDirty) {
            this.isContentDirty = false;
            refresh(this.diffEnable, "onResume");
        }
        ColorSpace colorSpace = cl4.f2835a;
        cl4.a(String.valueOf(hashCode()), ArraysKt.toMutableList(getReloadInfo().b), this, new t(this));
    }

    @Override // com.oplus.aiunit.vision.hbe
    public void onSelectItemsChange(Set<Integer> set, boolean z2) {
        Intrinsics.checkNotNullParameter(set, "positions");
    }

    public boolean onSlidingSelectStart(int i2, boolean z2) {
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onStart() {
        super.onStart();
        this.isActive = true;
        refreshOrder();
        refresh(this.needDiffWhenOnStart, "onStart");
        getThumbnailDispatcher().h();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public void onStop() {
        super.onStop();
        this.isActive = false;
        this.needDiffWhenOnStart = false;
        getThumbnailDispatcher().d();
        this.currentTask = null;
    }

    @VisibleForTesting(otherwise = 4)
    public void postActiveData(SectionDiffer<TData> sectionDiffer) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new v(this, new a(getReloadInfo().b, sectionDiffer), sectionDiffer, null), 2, null);
    }

    public fu1<TData, TViewData> prepareReloadInfo(fu1<TData, TViewData> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        fu1.e = fu1.m;
        return fu1;
    }

    public final void refresh(boolean z2, String str) {
        boolean z3;
        boolean z4;
        AbsLoadTask.RunningState runningState;
        boolean z5;
        boolean z6;
        boolean z7;
        AbsLoadTask.PendingTaskState pendingTaskState;
        com.oplus.gallery.framework.abilities.data.model.a<TData> model = getModel();
        boolean z8 = false;
        if (model != null) {
            z3 = model.getNeedForceRefresh();
        } else {
            z3 = false;
        }
        if (getSession().i || (!this.isActive && !z3)) {
            z4 = false;
        } else {
            z4 = true;
        }
        kg8.c(getTag(), 3, new x(z2, z4, this, z3, str));
        if (z4) {
            cq<TData, TViewData> cqVar = this.currentTask;
            if (cqVar != null) {
                runningState = cqVar.d;
            } else {
                runningState = null;
            }
            if (runningState == AbsLoadTask.RunningState.RUNNING) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                AbsLoadTask.PendingTaskState.a aVar = AbsLoadTask.PendingTaskState.Companion;
                if (z2 || this.pendingTaskState.getNeedDiff()) {
                    z8 = true;
                }
                aVar.getClass();
                if (z8) {
                    pendingTaskState = AbsLoadTask.PendingTaskState.TASK_WITH_DIFF;
                } else {
                    pendingTaskState = AbsLoadTask.PendingTaskState.TASK_WITHOUT_DIFF;
                }
                this.pendingTaskState = pendingTaskState;
                return;
            }
            if (cqVar != null) {
                z6 = cqVar.l;
            } else {
                z6 = false;
            }
            if (z6 || this.pendingTaskState.getNeedDiff()) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.pendingTaskState = AbsLoadTask.PendingTaskState.NONE;
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new y(this, z2, z7, str, null), 2, null);
        }
    }

    public final void registerOnSelectionListener(hbe<fue> hbe) {
        this.onSelectionListener = hbe;
    }

    public final void releaseViewDataAndRange() {
        kg8.c(TAG, 3, a0.INSTANCE);
        releaseViewData();
        vei vei = getReloadInfo().i;
        vei.f11210a = -1;
        vei.b = -1;
        vei vei2 = getReloadInfo().j;
        vei2.f11210a = -1;
        vei2.b = -1;
    }

    @VisibleForTesting
    public void reloadIfNeed(boolean z2, String str) {
        BaseReloadTask<TData, TViewData> createReloadTask;
        kg8.c(getTag(), 3, new b0(this, z2));
        com.oplus.gallery.framework.abilities.data.model.a<TData> model = getModel();
        if (model != null && (createReloadTask = createReloadTask(model, getReloadInfo(), z2, str)) != null && submitTask(createReloadTask)) {
            this.currentTask = createReloadTask;
        }
    }

    public void selectAll() {
        getSelectionModel().t(new c0(this, null));
    }

    @Override // com.oplus.aiunit.vision.nrj
    public boolean selectItem(int i2, boolean z2) {
        return false;
    }

    @VisibleForTesting
    public final void setActiveRange(vei vei) {
        int i2;
        Intrinsics.checkNotNullParameter(vei, "visibleRange");
        if (isLimitFirstLoadRange()) {
            i2 = RangesKt.coerceAtMost(vei.d() * 2, getReloadInfo().n);
        } else {
            i2 = getReloadInfo().n;
        }
        int i3 = this.totalSize;
        Intrinsics.checkNotNullParameter(vei, "visibleRange");
        IntRange a2 = ntk.a(vei.e(), i2, i3);
        vei vei2 = new vei(a2.getFirst(), a2.getLast());
        boolean z2 = !getReloadInfo().j.a(vei2);
        kg8.c(getTag(), 3, new d0(vei2, this, z2));
        this.thumbTaskManager.f(getReloadInfo().i.e(), vei2.e());
        if (z2) {
            onActiveRangeChanged(vei2.f11210a, vei2.b);
        }
        setCacheRange(vei2);
    }

    @VisibleForTesting
    public final void setCacheRange(vei vei) {
        boolean z2;
        Intrinsics.checkNotNullParameter(vei, "activeRange");
        vei vei2 = getReloadInfo().k;
        int i2 = getReloadInfo().m;
        int i3 = this.totalSize;
        Intrinsics.checkNotNullParameter(vei, "activeRange");
        Intrinsics.checkNotNullParameter(vei2, "cacheRange");
        IntRange b2 = ntk.b(vei.e(), vei2.e(), i2, i3);
        vei vei3 = new vei(b2.getFirst(), b2.getLast());
        if (!getReloadInfo().k.a(vei3) || Math.abs(vei3.f11210a - getReloadInfo().k.f11210a) > getReloadInfo().f) {
            z2 = true;
        } else {
            z2 = false;
        }
        kg8.c(getTag(), 3, new e0(vei3, this, z2));
        if (z2) {
            onCacheRangeChanged(vei3.f11210a, vei3.b);
        }
    }

    public final void setContentDirty(boolean z2) {
        this.isContentDirty = z2;
    }

    public final void setDataModel(com.oplus.gallery.framework.abilities.data.model.a<TData> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "baseModel");
        com.oplus.gallery.framework.abilities.data.model.a<TData> model = getModel();
        if (model != null) {
            model.unregisterContentChangedListener(this.contentChangedListener);
        }
        setModel(aVar);
        kg8.c(getTag(), 3, new f0(this));
        com.oplus.gallery.framework.abilities.data.model.a<TData> model2 = getModel();
        if (model2 != null) {
            model2.registerContentChangedListener(this.contentChangedListener);
        }
        getSelectionModel().h(this);
        this.currentOrder = isPositiveOrderFromSetting();
        onSetDataModel();
        refresh$default(this, false, "setDataModel", 1, null);
    }

    public final void setDiffEnable(boolean z2) {
        this.diffEnable = z2;
    }

    public void setModel(com.oplus.gallery.framework.abilities.data.model.a<TData> aVar) {
        this.model = aVar;
    }

    public final void setNeedSkipRefreshData(boolean z2) {
        al2.b(ddo.a("needSkipReloadTask, value: ", z2, ", field: "), this.needSkipRefreshData, TAG, 3);
        if (!z2 && this.needSkipRefreshData) {
            refresh(this.diffEnable, "needSkipRefreshData");
        }
        this.needSkipRefreshData = z2;
    }

    public final void setOnSelectionListener(hbe<fue> hbe) {
        this.onSelectionListener = hbe;
    }

    public final void setReleaseInvisibleViewDataWhenPause(boolean z2) {
        this.releaseInvisibleViewDataWhenPause = z2;
    }

    public void setReloadInfo(fu1<TData, TViewData> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "<set-?>");
        this.reloadInfo = fu1;
    }

    public final void setSelectionDataId(int i2) {
        this.selectionDataId = i2;
    }

    public final void setSelectionMode(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isSelectionMode = mutableLiveData;
    }

    public final void setShouldExit(LiveData<Boolean> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.shouldExit = liveData;
    }

    public void setSpanCount(int i2) {
        this.spanCount = i2;
    }

    public final void setTotalSize(int i2) {
        this.totalSize = i2;
    }

    public final void setTotalSizeLiveData(LiveData<Integer> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.totalSizeLiveData = liveData;
    }

    public void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
    }

    public void setVisibleRange(int i2, int i3) {
        if ((i2 > -1 || i3 > -1) && i2 <= i3 && i3 - i2 <= getReloadInfo().n && i3 <= this.totalSize - 1) {
            int intValue = ((Number) tgc.f(Integer.valueOf(i2), 0, Integer.valueOf(i3))).intValue();
            int intValue2 = ((Number) tgc.f(Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(this.totalSize - 1))).intValue();
            boolean z2 = !getReloadInfo().i.a(new vei(intValue, intValue2));
            kg8.c(getTag(), 3, new h0(intValue, intValue2, this, z2));
            vei vei = getReloadInfo().i;
            vei.f11210a = intValue;
            vei.b = intValue2;
            setActiveRange(new vei(intValue, intValue2));
            if (z2) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(this, getReloadTask(Dispatchers.INSTANCE), null, new i0(this, intValue, intValue2, null), 2, null);
                return;
            }
            return;
        }
        kg8.c(getTag(), 3, new g0(i2, i3, this));
    }

    @Override // com.oplus.aiunit.vision.nrj
    public void submitSelection(Function1<? super Set<fue>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "completedHandle");
        kg8.c(getTag(), 3, j0.INSTANCE);
        getSelectionModel().b(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final boolean submitTask(AbsLoadTask<?> absLoadTask) {
        GalleryApplication galleryApplication;
        Object obj;
        Intrinsics.checkNotNullParameter(absLoadTask, "task");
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
                if (bi8.F()) {
                    kg8.c(getTag(), 3, new k0(this));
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

    @Override // com.oplus.aiunit.vision.nrj
    public boolean toggleItemSelection(int i2) {
        return false;
    }

    public void unselectAll() {
        getSelectionModel().A(new o0(this, null));
    }

    @Override // com.oplus.aiunit.vision.nrj
    public boolean unselectItem(int i2, boolean z2) {
        return false;
    }

    public final boolean buildViewDataIfNeed(int i2, int i3) {
        boolean z2 = false;
        if (i2 <= i3) {
            while (true) {
                z2 |= buildViewDataIfNeed(i2);
                if (i2 == i3) {
                    break;
                }
                i2++;
            }
        }
        return z2;
    }

    public void onSelectionChange(fue fue, NotifyState notifyState) {
        Intrinsics.checkNotNullParameter(notifyState, "state");
        hbe<fue> hbe = this.onSelectionListener;
        if (hbe != null) {
            hbe.onSelectionChange(fue, notifyState);
        }
    }

    public final List<TData> getCacheData(IntRange intRange) {
        Intrinsics.checkNotNullParameter(intRange, "range");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            arrayList.add(getCacheData(((IntIterator) it).nextInt()));
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.nrj
    public Set<fue> getSelectedItems() {
        return getSelectionModel().p(false);
    }

    public void enterSelectionMode(int i2) {
        this.selectionDataId = getSelectionModel().y(i2);
    }

    public final int getSelectedItemCount(boolean z2) {
        return sla.a.b(getSelectionModel(), 0, z2, 1);
    }

    public void onSetDataModel() {
    }

    public void onSlidingSelectEnd() {
    }

    public void freeViewDataIfNeed(int i2) {
    }

    public void onContentChanged(int i2) {
    }

    public void onLoadingStart(boolean z2) {
    }

    @Override // com.oplus.aiunit.vision.hbe
    public void onSelectItemChange(int i2, boolean z2) {
    }

    public void prepareThumbnail(TViewData tviewdata, int i2, Drawable drawable) {
    }

    public void onSlidingSelectRangeChanged(int i2, int i3, int i4, boolean z2) {
    }
}
