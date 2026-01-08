package com.heytap.nearx.cloudconfig;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.common.LogLevel;
import com.heytap.nearx.cloudconfig.anotation.AnnotationParser;
import com.heytap.nearx.cloudconfig.api.AreaCode;
import com.heytap.nearx.cloudconfig.api.AreaHost;
import com.heytap.nearx.cloudconfig.api.ConfigParser;
import com.heytap.nearx.cloudconfig.api.EntityAdapter;
import com.heytap.nearx.cloudconfig.api.EntityConverter;
import com.heytap.nearx.cloudconfig.api.EntityProvider;
import com.heytap.nearx.cloudconfig.api.ExceptionHandler;
import com.heytap.nearx.cloudconfig.api.ICloudConfig;
import com.heytap.nearx.cloudconfig.api.ICloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.IConfigStateListener;
import com.heytap.nearx.cloudconfig.api.IHardcodeSources;
import com.heytap.nearx.cloudconfig.api.StatisticHandler;
import com.heytap.nearx.cloudconfig.basekit.sp.SPUtils;
import com.heytap.nearx.cloudconfig.bean.ConfigData;
import com.heytap.nearx.cloudconfig.bean.ConfigTrace;
import com.heytap.nearx.cloudconfig.bean.ConfigTraceKt;
import com.heytap.nearx.cloudconfig.bean.CoreEntity;
import com.heytap.nearx.cloudconfig.bean.QueryBuilder;
import com.heytap.nearx.cloudconfig.datasource.DataSourceManager;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.datasource.DiscreteTimeManager;
import com.heytap.nearx.cloudconfig.device.ApkBuildInfo;
import com.heytap.nearx.cloudconfig.device.BuildKey;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import com.heytap.nearx.cloudconfig.device.MatchConditions;
import com.heytap.nearx.cloudconfig.impl.EntitiesAdapterImpl;
import com.heytap.nearx.cloudconfig.impl.EntityConverterImpl;
import com.heytap.nearx.cloudconfig.impl.EntityDBProvider;
import com.heytap.nearx.cloudconfig.impl.EntityFileProvider;
import com.heytap.nearx.cloudconfig.impl.EntityPluginFileProvider;
import com.heytap.nearx.cloudconfig.impl.FileServiceImpl;
import com.heytap.nearx.cloudconfig.impl.FixedAreaCodeHost;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.heytap.nearx.cloudconfig.proxy.ParameterHandler;
import com.heytap.nearx.cloudconfig.proxy.ProxyManager;
import com.heytap.nearx.cloudconfig.receiver.NetStateChangeReceiver;
import com.heytap.nearx.cloudconfig.retry.IRetryPolicy;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.heytap.nearx.cloudconfig.stat.TrackExceptionState;
import com.heytap.nearx.cloudconfig.util.LogUtils;
import com.heytap.nearx.cloudconfig.util.ProcessProperties;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.aiunit.vision.eea;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.p6a;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.sd5;
import com.oplus.aiunit.vision.vdo;
import com.oplus.channel.client.data.Action;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: CloudConfigCtrl.kt */
@Metadata(d1 = {"\u0000Þ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 ä\u00012\u00020\u00012\u00020\u0002:\u0006å\u0001ä\u0001æ\u0001BÍ\u0001\b\u0002\u0012\u0006\u0010s\u001a\u00020r\u0012\b\u0010À\u0001\u001a\u00030¿\u0001\u0012\b\u0010Ã\u0001\u001a\u00030Â\u0001\u0012\u0007\u0010ß\u0001\u001a\u00020\u0005\u0012\f\u0010È\u0001\u001a\u0007\u0012\u0002\b\u00030Ç\u0001\u0012\b\u0010Ë\u0001\u001a\u00030Ê\u0001\u0012\u000e\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020Q0Í\u0001\u0012\u000e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020f0Í\u0001\u0012\u0012\u0010Ð\u0001\u001a\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160Í\u0001\u0012\u0007\u0010Ñ\u0001\u001a\u00020\u0004\u0012\u0007\u0010à\u0001\u001a\u00020\u0004\u0012\b\u0010Ó\u0001\u001a\u00030Ò\u0001\u0012\t\b\u0002\u0010Õ\u0001\u001a\u00020\u000e\u0012\t\b\u0002\u0010×\u0001\u001a\u00020\u000e\u0012\u0007\u0010á\u0001\u001a\u00020\u0004\u0012\t\b\u0002\u0010Ù\u0001\u001a\u00020\u000e\u0012\t\b\u0002\u0010Ü\u0001\u001a\u00020\u000e¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0016J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0016J\u000e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eJ\u000f\u0010\u0013\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0014\u001a\u00020\u000eH\u0016J+\u0010\u0019\u001a\u00020\n\"\u0004\b\u0000\u0010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0004J3\u0010\u001e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010#J\b\u0010%\u001a\u00020$H\u0017J\u0014\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040&H\u0016J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0000¢\u0006\u0004\b)\u0010*J\b\u0010+\u001a\u00020\u000eH\u0016J\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040&J\u0006\u0010-\u001a\u00020\u0004J'\u00102\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000e2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040.H\u0007¢\u0006\u0004\b0\u00101J5\u0010:\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u000107\u0018\u0001062\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00052\b\b\u0002\u00105\u001a\u00020\u000eH\u0000¢\u0006\u0004\b8\u00109J9\u0010C\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00028\u0000\u0018\u00010?\"\u0004\b\u0000\u0010\u00152\u0006\u00104\u001a\u00020;2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<H\u0000¢\u0006\u0004\bA\u0010BJK\u0010L\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010I\"\u0004\b\u0000\u0010D2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\u00052\u0006\u00104\u001a\u00020;2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<2\u0006\u0010H\u001a\u00020=H\u0000¢\u0006\u0004\bJ\u0010KJ\u000e\u0010O\u001a\u00020\n2\u0006\u0010N\u001a\u00020MJ\u0016\u0010S\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u00052\u0006\u0010R\u001a\u00020QJ0\u0010X\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010?\"\u0004\b\u0000\u0010T\"\u0004\b\u0001\u0010U2\u0006\u0010V\u001a\u00020;2\u0006\u0010W\u001a\u00020;J+\u0010[\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030Z2\u0006\u0010Y\u001a\u00020;2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<¢\u0006\u0004\b[\u0010\\J\u000e\u0010^\u001a\u00020]2\u0006\u0010!\u001a\u00020\u0004J\u0006\u0010`\u001a\u00020_J\u0006\u0010a\u001a\u00020\u000eJ5\u0010d\u001a\u00020\n2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010b2\u001a\u0010\u0017\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00160<\"\u0006\u0012\u0002\b\u00030\u0016¢\u0006\u0004\bd\u0010eJ\u000e\u0010h\u001a\u00020\u00002\u0006\u0010g\u001a\u00020fJ7\u0010i\u001a\u00020\n2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010b2\u001a\u0010\u0017\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00160<\"\u0006\u0012\u0002\b\u00030\u0016H\u0007¢\u0006\u0004\bi\u0010eJ'\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0001¢\u0006\u0004\bj\u0010kJ\u0014\u0010m\u001a\u00020\u000e2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0007J \u0010n\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0017\u0010q\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u0004H\u0000¢\u0006\u0004\bo\u0010pJ4\u0010w\u001a\u00020\n2\u0006\u0010s\u001a\u00020r2\u0006\u0010t\u001a\u00020\u00042\u0006\u0010u\u001a\u00020\u00042\u0012\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040&H\u0016J\u0018\u0010{\u001a\u00020\n2\u0006\u0010x\u001a\u00020\u00042\u0006\u0010z\u001a\u00020yH\u0016J\b\u0010|\u001a\u00020\nH\u0016J\b\u0010}\u001a\u00020\nH\u0002J\b\u0010~\u001a\u00020\nH\u0002J\b\u0010\u001a\u00020\u000eH\u0002J\u0011\u0010\u0001\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002J\u0017\u0010\u0001\u001a\u00020\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040.H\u0002J?\u0010\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010?\"\u0004\b\u0000\u0010T\"\u0004\b\u0001\u0010U2\n\u0010\u0001\u001a\u0005\u0018\u00010\u00012\u0006\u0010V\u001a\u00020;2\u0006\u0010W\u001a\u00020;H\u0002J;\u0010\u0001\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030Z2\t\u0010\u0001\u001a\u0004\u0018\u00010Q2\u0006\u0010Y\u001a\u00020;2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J)\u0010\u0001\u001a\u00020\n2\u0015\u0010\u0001\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u0016\u0018\u00010<H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0018\u0010\u0001\u001a\u00020\n*\u0002072\t\b\u0002\u0010\u0001\u001a\u00020\u0004H\u0002J\u0018\u0010\u0001\u001a\u00020\n*\u0002072\t\b\u0002\u0010\u0001\u001a\u00020\u0004H\u0002J\u0012\u0010\u0001\u001a\u00020\n2\u0007\u0010\u0001\u001a\u00020\u0004H\u0002R \u0010\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0001\u0018\u00010.8\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R(\u0010\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u0003060\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u001a\u0010 \u0001\u001a\u00030\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010\u0013\u001a\u00030¥\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010¦\u0001R\u0019\u0010§\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010­\u0001\u001a\u0005\u0018\u00010¬\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b­\u0001\u0010®\u0001R\u0017\u0010¯\u0001\u001a\u00020\u00048\u0002X\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0017\u0010±\u0001\u001a\u00020\u00048\u0002X\u0004¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R \u0010³\u0001\u001a\u00030²\u00018\u0000X\u0004¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R*\u0010·\u0001\u001a\u00030¥\u00018\u0000@\u0000X\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010¦\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R\u001a\u0010s\u001a\u00020r8\u0006¢\u0006\u000f\n\u0005\bs\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R\u0018\u0010À\u0001\u001a\u00030¿\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001d\u0010Ã\u0001\u001a\u00030Â\u00018\u0006¢\u0006\u0010\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u001c\u0010È\u0001\u001a\u0007\u0012\u0002\b\u00030Ç\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0018\u0010Ë\u0001\u001a\u00030Ê\u00018\u0002X\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001e\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020Q0Í\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010\u0001R\u001e\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020f0Í\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010\u0001R\"\u0010Ð\u0001\u001a\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160Í\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010\u0001R\u0017\u0010Ñ\u0001\u001a\u00020\u00048\u0002X\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010°\u0001R\u0018\u0010Ó\u0001\u001a\u00030Ò\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001b\u0010Õ\u0001\u001a\u00020\u000e8\u0006¢\u0006\u000f\n\u0006\bÕ\u0001\u0010¨\u0001\u001a\u0005\bÖ\u0001\u0010\u0012R\u001b\u0010×\u0001\u001a\u00020\u000e8\u0006¢\u0006\u000f\n\u0006\b×\u0001\u0010¨\u0001\u001a\u0005\bØ\u0001\u0010\u0012R(\u0010Ù\u0001\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bÙ\u0001\u0010¨\u0001\u001a\u0005\bÙ\u0001\u0010\u0012\"\u0006\bÚ\u0001\u0010Û\u0001R(\u0010Ü\u0001\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0006\bÜ\u0001\u0010¨\u0001\u001a\u0005\bÝ\u0001\u0010\u0012\"\u0006\bÞ\u0001\u0010Û\u0001¨\u0006ç\u0001"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Lcom/heytap/nearx/cloudconfig/api/ICloudConfigCtrl;", "Lcom/heytap/nearx/cloudconfig/api/ICloudConfig;", "Lkotlin/Pair;", "", "", "productVersion", "configCode", "configCodeVersion", "version", "", "notifyProductUpdated", "dimen", "notifyConditionDimenChanged", "", "disable", "disableIntervalTime", "isInitialized$com_heytap_nearx_cloudconfig", "()Z", "isInitialized", "debuggable", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "clazz", "impl", "regComponent", "(Ljava/lang/Class;Ljava/lang/Object;)V", "getComponent", "(Ljava/lang/Class;)Ljava/lang/Object;", NotificationCompat.CATEGORY_SERVICE, Action.LIFE_CIRCLE_VALUE_CREATE, "Lcom/heytap/nearx/cloudconfig/bean/QueryBuilder;", TypedValues.TransitionType.S_FROM, "configId", "configType", "(Ljava/lang/Class;Ljava/lang/String;I)Ljava/lang/Object;", "Lcom/heytap/nearx/cloudconfig/impl/FileServiceImpl;", "fileService", "", "conditions", "retryState", "checkUpdate$com_heytap_nearx_cloudconfig", "(Z)Z", "checkUpdate", "getStatisticMap", "regionCode", "", "keyList", "innerForceUpdate", "(ZLjava/util/List;)Z", "forceUpdate", "moduleId", "type", "newEntity", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider;", "", "newEntityProvider$com_heytap_nearx_cloudconfig", "(Ljava/lang/String;IZ)Lcom/heytap/nearx/cloudconfig/api/EntityProvider;", "newEntityProvider", "Ljava/lang/reflect/Type;", "", "", "annotations", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter;", "Lcom/heytap/nearx/cloudconfig/bean/CoreEntity;", "newEntityConverter$com_heytap_nearx_cloudconfig", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/cloudconfig/api/EntityConverter;", "newEntityConverter", "H", "Ljava/lang/reflect/Method;", "method", "p", "annotation", "Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "parseParamsHandler$com_heytap_nearx_cloudconfig", "(Ljava/lang/reflect/Method;ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/cloudconfig/proxy/ParameterHandler;", "parseParamsHandler", "Lcom/heytap/nearx/cloudconfig/anotation/AnnotationParser;", "annotationParser", "registerAnnotationParser", "index", "Lcom/heytap/nearx/cloudconfig/api/EntityAdapter$Factory;", "entityAdapterFactory", "appendEntityAdapter", "In", "Out", "inType", "outType", "entityConverter", "returnType", "Lcom/heytap/nearx/cloudconfig/api/EntityAdapter;", "entityAdapter", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/cloudconfig/api/EntityAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;", "trace", "Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;", "configStateListener", "isNetworkAvailable", "Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "configParser", "registerConfigParser", "(Lcom/heytap/nearx/cloudconfig/api/ConfigParser;[Ljava/lang/Class;)V", "Lcom/heytap/nearx/cloudconfig/api/IHardcodeSources;", "iSource", "appendHardcodeSource", "registerModuleParser", "innerConfigInfo", "(Ljava/lang/Class;)Lkotlin/Pair;", "configInfo", "isModuleInitialized", "onConfigItemChecked", "preloadIfConfigUnExists$com_heytap_nearx_cloudconfig", "(Ljava/lang/String;)V", "preloadIfConfigUnExists", "Landroid/content/Context;", "context", "categoryId", "eventId", "map", "recordCustomEvent", NotificationCompat.CATEGORY_MESSAGE, "", "throwable", "onUnexpectedException", Action.LIFE_CIRCLE_VALUE_DESTROY, "init", "cloudInit", "isMinGatewayRequestInterval", "isMinCheckUpdateInterval", "dataCheckUpdate", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter$ConverterFactory;", "skipPast", "nextEntityConverter", "nextEntityAdapter", "(Lcom/heytap/nearx/cloudconfig/api/EntityAdapter$Factory;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lcom/heytap/nearx/cloudconfig/api/EntityAdapter;", "configs", "appendDefaultConfigs", "([Ljava/lang/Class;)V", TriggerEvent.NOTIFICATION_TAG, "print", "error", "message", "converterFactories", "Ljava/util/List;", "Lcom/heytap/nearx/cloudconfig/proxy/ProxyManager;", "proxyManager", "Lcom/heytap/nearx/cloudconfig/proxy/ProxyManager;", "Lcom/heytap/nearx/cloudconfig/NearXServiceManager;", "runtimeComponents", "Lcom/heytap/nearx/cloudconfig/NearXServiceManager;", "Ljava/util/concurrent/ConcurrentHashMap;", "configsCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "dataSourceManager", "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "", "lastCheckUpdateTime", "J", "Lcom/heytap/nearx/cloudconfig/receiver/NetStateChangeReceiver;", "mNetStateChangeReceiver", "Lcom/heytap/nearx/cloudconfig/receiver/NetStateChangeReceiver;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "disableInterval", "Z", "Landroid/os/Handler;", "mDelayHandler", "Landroid/os/Handler;", "Landroid/os/HandlerThread;", "discreteDelayThread", "Landroid/os/HandlerThread;", "intervalParamsKey", "Ljava/lang/String;", "lastCheckUpdateTimeKey", "Lcom/heytap/nearx/cloudconfig/datasource/DiscreteTimeManager;", "discreteTimeManager", "Lcom/heytap/nearx/cloudconfig/datasource/DiscreteTimeManager;", "getDiscreteTimeManager$com_heytap_nearx_cloudconfig", "()Lcom/heytap/nearx/cloudconfig/datasource/DiscreteTimeManager;", "isTaskRunning", "isTaskRunning$com_heytap_nearx_cloudconfig", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setTaskRunning$com_heytap_nearx_cloudconfig", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/heytap/nearx/cloudconfig/Env;", "apiEnv", "Lcom/heytap/nearx/cloudconfig/Env;", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "getLogger", "()Lcom/oplus/aiunit/vision/j0c;", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider$Factory;", "providerFactory", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider$Factory;", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter$Factory;", "entityConverterFactory", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter$Factory;", "", "adapterFactories", "localConfigs", "defaultConfigs", "productId", "Lcom/heytap/nearx/cloudconfig/device/MatchConditions;", "matchConditions", "Lcom/heytap/nearx/cloudconfig/device/MatchConditions;", "fireUntilFetched", "getFireUntilFetched", "networkChangeUpdateSwitch", "getNetworkChangeUpdateSwitch", "isGatewayUpdate", "setGatewayUpdate", "(Z)V", "enableRandomTimeRequest", "getEnableRandomTimeRequest", "setEnableRandomTimeRequest", "statisticRatio", "configRootDir", "processName", "<init>", "(Landroid/content/Context;Lcom/heytap/nearx/cloudconfig/Env;Lcom/oplus/aiunit/vision/j0c;ILcom/heytap/nearx/cloudconfig/api/EntityProvider$Factory;Lcom/heytap/nearx/cloudconfig/api/EntityConverter$Factory;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/nearx/cloudconfig/device/MatchConditions;ZZLjava/lang/String;ZZ)V", "Companion", "Builder", "DispatchCallBack", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CloudConfigCtrl implements ICloudConfigCtrl, ICloudConfig {
    public static final int CLOUD_HANDLER_WHAT_TAG = 1;
    public static final int MIN_UPDATE_INTERVAL = 120000;
    private final List<EntityAdapter.Factory> adapterFactories;
    private final Env apiEnv;
    private final ConcurrentHashMap<String, EntityProvider<?>> configsCache;
    private final Context context;
    private final List<EntityConverter.ConverterFactory> converterFactories;
    private final DataSourceManager dataSourceManager;
    private final List<Class<?>> defaultConfigs;
    private final DirConfig dirConfig;
    private boolean disableInterval;
    private HandlerThread discreteDelayThread;
    private final DiscreteTimeManager discreteTimeManager;
    private boolean enableRandomTimeRequest;
    private final EntityConverter.Factory entityConverterFactory;
    private final boolean fireUntilFetched;
    private final String intervalParamsKey;
    private boolean isGatewayUpdate;
    private final AtomicBoolean isInitialized;
    private AtomicBoolean isTaskRunning;
    private long lastCheckUpdateTime;
    private final String lastCheckUpdateTimeKey;
    private final List<IHardcodeSources> localConfigs;
    private final j0c logger;
    private Handler mDelayHandler;
    private NetStateChangeReceiver mNetStateChangeReceiver;
    private final MatchConditions matchConditions;
    private final boolean networkChangeUpdateSwitch;
    private final String productId;
    private final EntityProvider.Factory<?> providerFactory;
    private final ProxyManager proxyManager;
    private final NearXServiceManager runtimeComponents;
    public static final Companion Companion = new Companion(null);
    private static int MIN_REQUEST_INTERVAL_GATEWAY = 90000;
    private static final Lazy ccMap$delegate = LazyKt.lazy(CloudConfigCtrl$Companion$ccMap$2.INSTANCE);

    /* compiled from: CloudConfigCtrl.kt */
    @Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\br\u0010sJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\rJ!\u0010\u0013\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u0011\"\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00002\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0011\"\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020\u0000J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\rJ\u000e\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%J\u0006\u0010'\u001a\u00020\u0000J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0002J)\u0010,\u001a\u00020\u00002\u001a\u0010+\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030*0\u0011\"\u0006\u0012\u0002\b\u00030*¢\u0006\u0004\b,\u0010-J5\u0010,\u001a\u00020\u00002\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\u001a\u0010+\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030*0\u0011\"\u0006\u0012\u0002\b\u00030*¢\u0006\u0004\b,\u00100J\u0012\u00103\u001a\u00020\u00002\n\u00102\u001a\u0006\u0012\u0002\b\u000301J\u000e\u00105\u001a\u00020\u00002\u0006\u00102\u001a\u000204J\u000e\u00107\u001a\u00020\u00002\u0006\u00102\u001a\u000206J\u000e\u0010:\u001a\u00020\u00002\u0006\u00109\u001a\u000208J\u000e\u0010<\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;J\u001a\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020\u0002H\u0007J\u000e\u0010A\u001a\u00020\u00002\u0006\u0010A\u001a\u00020@J\u000e\u0010C\u001a\u00020\u00002\u0006\u0010C\u001a\u00020BJ\u000e\u0010F\u001a\u00020\u00002\u0006\u0010E\u001a\u00020DJ\u0006\u0010G\u001a\u00020\u0000J\u000e\u0010K\u001a\u00020J2\u0006\u0010I\u001a\u00020HJ\u0014\u0010M\u001a\u00020L*\u00020 2\u0006\u0010I\u001a\u00020HH\u0002J\u0010\u0010P\u001a\u00020O2\u0006\u0010N\u001a\u00020JH\u0002R\u0016\u0010\u0007\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010QR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010RR\u0018\u0010S\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010UR\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010VR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010WR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010WR \u0010X\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00150Z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010[R$\u0010\\\u001a\u0010\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030*\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010^R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010_R\u0016\u0010`\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010bR\u001a\u0010c\u001a\u0006\u0012\u0002\b\u0003018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u0002048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001c\u0010g\u001a\b\u0012\u0004\u0012\u0002060Z8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bg\u0010[R\u0016\u0010h\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u0002088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010lR\u0016\u0010\u001f\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010mR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010nR\u0016\u0010o\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bo\u0010mR\u0016\u0010p\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bp\u0010WR\u0016\u0010q\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010mR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010mR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010a¨\u0006t"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$Builder;", "", "", "version", "setVersion", "Lcom/heytap/nearx/cloudconfig/Env;", "env", "apiEnv", "Lcom/heytap/common/LogLevel;", "logLevel", "Lcom/oplus/aiunit/vision/j0c$a;", "hook", "logHook", "", "productId", MapBundleKey.MapObjKey.OBJ_DIR, "configDir", "", "localConfigs", "localAssetConfigs", "([Ljava/lang/String;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$Builder;", "Lcom/heytap/nearx/cloudconfig/api/IHardcodeSources;", "configs", "hardcodeConfigs", "([Lcom/heytap/nearx/cloudconfig/api/IHardcodeSources;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$Builder;", "Lcom/heytap/nearx/cloudconfig/api/AreaCode;", "areaCode", "Lcom/heytap/nearx/cloudconfig/api/AreaHost;", AreaHostServiceKt.AREA_HOST, MapBundleKey.MapObjKey.OBJ_URL, "configUpdateUrl", "fireUntilFetched", "Lcom/heytap/nearx/cloudconfig/device/ApkBuildInfo;", "params", "setBuildInfo", "processName", "setProcessName", "", "enableRandomTimeRequest", "setGatewayUpdate", "time", "setIntervalTime", "Ljava/lang/Class;", "clazz", "defaultConfigs", "([Ljava/lang/Class;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$Builder;", "Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "configParser", "(Lcom/heytap/nearx/cloudconfig/api/ConfigParser;[Ljava/lang/Class;)Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$Builder;", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider$Factory;", "factory", "entityProviderFactory", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter$Factory;", "convertFactory", "Lcom/heytap/nearx/cloudconfig/api/EntityAdapter$Factory;", "addAdapterFactory", "Lcom/oplus/aiunit/vision/p6a;", "client", "setHttpClient", "Lcom/heytap/nearx/cloudconfig/api/ExceptionHandler;", "exceptionHandler", "Lcom/heytap/nearx/cloudconfig/api/StatisticHandler;", "statisticHandler", "sampleRatio", "Lcom/oplus/aiunit/vision/eea;", "networkCallback", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lcom/heytap/nearx/cloudconfig/retry/IRetryPolicy;", "mIRetryPolicy", "setRetryPolicy", "setNetWorkChangeUpdate", "Landroid/content/Context;", "context", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "build", "Lcom/heytap/nearx/cloudconfig/device/MatchConditions;", "buildCustomParams", "ccfit", "", "mergeInstance", "Lcom/heytap/nearx/cloudconfig/Env;", "Lcom/heytap/common/LogLevel;", "logHooker", "Lcom/oplus/aiunit/vision/j0c$a;", "Lcom/heytap/nearx/cloudconfig/api/AreaHost;", "Lcom/heytap/nearx/cloudconfig/api/AreaCode;", "Ljava/lang/String;", "assetConfigs", "[Ljava/lang/String;", "", "Ljava/util/List;", "defaultModule", "[Ljava/lang/Class;", "Lcom/heytap/nearx/cloudconfig/api/ExceptionHandler;", "Lcom/heytap/nearx/cloudconfig/api/StatisticHandler;", "statisticRatio", "I", "Lcom/heytap/nearx/cloudconfig/api/ConfigParser;", "dataProviderFactory", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider$Factory;", "entityConverterFactory", "Lcom/heytap/nearx/cloudconfig/api/EntityConverter$Factory;", "entityAdaptFactories", "apkBuildInfo", "Lcom/heytap/nearx/cloudconfig/device/ApkBuildInfo;", "httpClient", "Lcom/oplus/aiunit/vision/p6a;", "Lcom/oplus/aiunit/vision/eea;", "Z", "Lcom/heytap/nearx/cloudconfig/retry/IRetryPolicy;", "switch", "mProcessName", "isGatewayUpdate", "<init>", "()V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes6.dex */
    public static final class Builder {
        private AreaHost areaHost;
        private String[] assetConfigs;
        private Class<?>[] defaultModule;
        private boolean enableRandomTimeRequest;
        private List<EntityAdapter.Factory> entityAdaptFactories;
        private ExceptionHandler exceptionHandler;
        private boolean fireUntilFetched;
        private boolean isGatewayUpdate;
        private j0c.a logHooker;
        private IRetryPolicy mIRetryPolicy;
        private StatisticHandler statisticHandler;

        /* renamed from: switch  reason: not valid java name */
        private boolean f0switch;
        private int version;
        private Env apiEnv = Env.RELEASE;
        private LogLevel logLevel = LogLevel.LEVEL_ERROR;
        private AreaCode areaCode = AreaCode.CN;
        private String productId = "";
        private String configDir = "";
        private List<IHardcodeSources> localConfigs = new CopyOnWriteArrayList();
        private int statisticRatio = 100;
        private ConfigParser configParser = ConfigParser.Companion.getDEFAULT();
        private EntityProvider.Factory<?> dataProviderFactory = EntityProvider.Companion.getDEFALUT();
        private EntityConverter.Factory entityConverterFactory = EntityConverterImpl.Companion.getDEFAULT();
        private ApkBuildInfo apkBuildInfo = new ApkBuildInfo(null, null, null, 0, null, 31, null);
        private p6a httpClient = p6a.a.f8356a;
        private eea networkCallback = eea.a.f3647a;
        private String mProcessName = "";

        public Builder() {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.add(EntitiesAdapterImpl.Companion.getFACTORY());
            this.entityAdaptFactories = copyOnWriteArrayList;
        }

        private final MatchConditions buildCustomParams(ApkBuildInfo apkBuildInfo, Context context) {
            int i;
            boolean z;
            String processName;
            DeviceInfo deviceInfo = new DeviceInfo(context);
            int versionCode = deviceInfo.getVersionCode();
            int i2 = this.version;
            if (i2 > 0) {
                i = i2;
            } else {
                i = versionCode;
            }
            if (this.mProcessName.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                processName = this.mProcessName;
            } else {
                processName = ProcessProperties.INSTANCE.getProcessName(context);
                if (processName == null) {
                    processName = "";
                }
            }
            String packageName = deviceInfo.getPackageName();
            String romVersion = deviceInfo.getRomVersion();
            String region = apkBuildInfo.getRegion();
            if (region != null) {
                String obj = StringsKt.trim((CharSequence) region).toString();
                if (obj != null) {
                    String upperCase = obj.toUpperCase();
                    Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
                    return new MatchConditions(processName, upperCase, packageName, i, apkBuildInfo.getBuildNo(), apkBuildInfo.getChannelId(), null, 0, romVersion, null, apkBuildInfo.getAdg() % 10000, 0, MapsKt.toMutableMap(apkBuildInfo.getCustomParams()), 2752, null);
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }

        public static /* synthetic */ Builder defaultConfigs$default(Builder builder, ConfigParser configParser, Class[] clsArr, int i, Object obj) {
            if ((i & 1) != 0) {
                configParser = null;
            }
            return builder.defaultConfigs(configParser, clsArr);
        }

        private final void mergeInstance(CloudConfigCtrl cloudConfigCtrl) {
            Class<?>[] clsArr;
            boolean z;
            if (this.apiEnv.ordinal() != cloudConfigCtrl.apiEnv.ordinal()) {
                cloudConfigCtrl.error("you have set different apiEnv with same cloudInstance[" + this.productId + "], current env is " + cloudConfigCtrl.apiEnv);
            }
            if (!Intrinsics.areEqual(this.httpClient, (p6a) cloudConfigCtrl.getComponent(p6a.class))) {
                cloudConfigCtrl.error("you have reset httpClient with cloudInstance[" + this.productId + ']');
            }
            ExceptionHandler exceptionHandler = this.exceptionHandler;
            if (exceptionHandler != null && (!Intrinsics.areEqual(exceptionHandler, (ExceptionHandler) cloudConfigCtrl.getComponent(ExceptionHandler.class)))) {
                cloudConfigCtrl.error("you have reset ExceptionHandler with cloudInstance[" + this.productId + ']');
            }
            StatisticHandler statisticHandler = this.statisticHandler;
            if (statisticHandler != null && (!Intrinsics.areEqual(statisticHandler, (StatisticHandler) cloudConfigCtrl.getComponent(StatisticHandler.class)))) {
                cloudConfigCtrl.error("you have reset StatisticHandler with cloudInstance[" + this.productId + ']');
            }
            IRetryPolicy iRetryPolicy = this.mIRetryPolicy;
            if (iRetryPolicy != null && (!Intrinsics.areEqual(iRetryPolicy, (IRetryPolicy) cloudConfigCtrl.getComponent(IRetryPolicy.class)))) {
                cloudConfigCtrl.error("you have reset IRetryPolicy with cloudInstance[" + this.productId + ']');
            }
            eea eea = this.networkCallback;
            if (eea != null && (!Intrinsics.areEqual(eea, (eea) cloudConfigCtrl.getComponent(eea.class)))) {
                cloudConfigCtrl.error("you have reset INetworkCallback with cloudInstance[" + this.productId + ']');
            }
            if (!Intrinsics.areEqual(this.dataProviderFactory, cloudConfigCtrl.entityConverterFactory)) {
                cloudConfigCtrl.error("you have set different dataProviderFactory with same cloudInstance[" + this.productId + "]..");
            }
            if (!Intrinsics.areEqual(this.entityConverterFactory, cloudConfigCtrl.entityConverterFactory)) {
                cloudConfigCtrl.error("you have set different entityConverterFactory with same cloudInstance[" + this.productId + "]..");
            }
            if (!Intrinsics.areEqual(this.entityAdaptFactories, cloudConfigCtrl.adapterFactories)) {
                cloudConfigCtrl.error("you have set different entityAdaptFactories with same cloudInstance[" + this.productId + "]..");
            }
            if (this.logHooker != null) {
                j0c logger = cloudConfigCtrl.getLogger();
                j0c.a aVar = this.logHooker;
                if (aVar == null) {
                    Intrinsics.throwNpe();
                }
                logger.getClass();
                Intrinsics.checkParameterIsNotNull(aVar, "logHook");
                logger.f5708a = aVar;
            }
            if ((!Intrinsics.areEqual(this.configParser, ConfigParser.Companion.getDEFAULT())) && (clsArr = this.defaultModule) != null) {
                if (clsArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    cloudConfigCtrl.registerConfigParser(this.configParser, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                }
            }
            cloudConfigCtrl.appendDefaultConfigs(this.defaultModule);
            cloudConfigCtrl.getLogger().f("CloudConfig", "use cached cloudConfig Instance...", null, new Object[0]);
        }

        public static /* synthetic */ Builder statisticHandler$default(Builder builder, StatisticHandler statisticHandler, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 100;
            }
            return builder.statisticHandler(statisticHandler, i);
        }

        public final Builder addAdapterFactory(EntityAdapter.Factory factory) {
            Intrinsics.checkParameterIsNotNull(factory, "factory");
            this.entityAdaptFactories.add(factory);
            return this;
        }

        public final Builder apiEnv(Env env) {
            Intrinsics.checkParameterIsNotNull(env, "env");
            this.apiEnv = env;
            if (env.isDebug()) {
                logLevel(LogLevel.LEVEL_VERBOSE);
            }
            return this;
        }

        public final Builder areaCode(AreaCode areaCode) {
            Intrinsics.checkParameterIsNotNull(areaCode, "areaCode");
            this.areaCode = areaCode;
            return this;
        }

        public final Builder areaHost(AreaHost areaHost) {
            Intrinsics.checkParameterIsNotNull(areaHost, AreaHostServiceKt.AREA_HOST);
            this.areaHost = areaHost;
            return this;
        }

        /* JADX WARNING: Removed duplicated region for block: B:73:0x018e A[Catch: all -> 0x01c6, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0014, B:8:0x0028, B:10:0x0032, B:11:0x0035, B:13:0x003d, B:15:0x0047, B:16:0x004a, B:18:0x0052, B:19:0x0055, B:22:0x0069, B:24:0x006d, B:26:0x0075, B:27:0x0081, B:28:0x0087, B:29:0x0089, B:31:0x008d, B:33:0x0099, B:34:0x00a6, B:35:0x00af, B:37:0x00d2, B:38:0x00d9, B:42:0x00e9, B:44:0x00f9, B:47:0x0100, B:48:0x0105, B:51:0x0139, B:52:0x0147, B:54:0x014e, B:55:0x0153, B:57:0x0160, B:58:0x0163, B:61:0x016d, B:62:0x0172, B:64:0x0180, B:73:0x018e, B:75:0x0192, B:76:0x019d, B:77:0x01a4, B:78:0x01a5, B:81:0x01ba, B:82:0x01c5), top: B:85:0x0005 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final synchronized com.heytap.nearx.cloudconfig.CloudConfigCtrl build(android.content.Context r28) {
            /*
            // Method dump skipped, instructions count: 457
            */
            throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.CloudConfigCtrl.Builder.build(android.content.Context):com.heytap.nearx.cloudconfig.CloudConfigCtrl");
        }

        public final Builder configDir(String str) {
            Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_DIR);
            this.configDir = str;
            return this;
        }

        public final Builder configUpdateUrl(String str) {
            Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_URL);
            this.areaHost = new FixedAreaCodeHost(str);
            return this;
        }

        public final Builder convertFactory(EntityConverter.Factory factory) {
            Intrinsics.checkParameterIsNotNull(factory, "factory");
            this.entityConverterFactory = factory;
            return this;
        }

        public final Builder defaultConfigs(Class<?>... clsArr) {
            Intrinsics.checkParameterIsNotNull(clsArr, "clazz");
            this.defaultModule = clsArr;
            return this;
        }

        public final Builder enableRandomTimeRequest(boolean z) {
            this.enableRandomTimeRequest = z;
            return this;
        }

        public final Builder entityProviderFactory(EntityProvider.Factory<?> factory) {
            Intrinsics.checkParameterIsNotNull(factory, "factory");
            this.dataProviderFactory = factory;
            return this;
        }

        public final Builder exceptionHandler(ExceptionHandler exceptionHandler) {
            Intrinsics.checkParameterIsNotNull(exceptionHandler, "exceptionHandler");
            this.exceptionHandler = exceptionHandler;
            return this;
        }

        public final Builder executorService(ExecutorService executorService) {
            Intrinsics.checkParameterIsNotNull(executorService, "executorService");
            Scheduler.Companion.ioExecutor$com_heytap_nearx_cloudconfig(executorService);
            return this;
        }

        public final Builder fireUntilFetched() {
            this.fireUntilFetched = true;
            return this;
        }

        public final Builder hardcodeConfigs(IHardcodeSources... iHardcodeSourcesArr) {
            Intrinsics.checkParameterIsNotNull(iHardcodeSourcesArr, "configs");
            CollectionsKt.addAll(this.localConfigs, iHardcodeSourcesArr);
            return this;
        }

        public final Builder localAssetConfigs(String... strArr) {
            Intrinsics.checkParameterIsNotNull(strArr, "localConfigs");
            this.assetConfigs = strArr;
            return this;
        }

        public final Builder logHook(j0c.a aVar) {
            Intrinsics.checkParameterIsNotNull(aVar, "hook");
            this.logHooker = aVar;
            return this;
        }

        public final Builder logLevel(LogLevel logLevel) {
            Intrinsics.checkParameterIsNotNull(logLevel, "logLevel");
            this.logLevel = logLevel;
            return this;
        }

        public final Builder networkCallback(eea eea) {
            Intrinsics.checkParameterIsNotNull(eea, "networkCallback");
            this.networkCallback = eea;
            return this;
        }

        public final Builder productId(String str) {
            Intrinsics.checkParameterIsNotNull(str, "productId");
            this.productId = str;
            return this;
        }

        public final Builder setBuildInfo(ApkBuildInfo apkBuildInfo) {
            Intrinsics.checkParameterIsNotNull(apkBuildInfo, "params");
            this.apkBuildInfo = apkBuildInfo;
            return this;
        }

        public final Builder setGatewayUpdate() {
            this.isGatewayUpdate = true;
            return this;
        }

        public final Builder setHttpClient(p6a p6a) {
            Intrinsics.checkParameterIsNotNull(p6a, "client");
            this.httpClient = p6a;
            return this;
        }

        public final Builder setIntervalTime(int i) {
            Companion companion = CloudConfigCtrl.Companion;
            companion.setMIN_REQUEST_INTERVAL_GATEWAY(i * 1000);
            LogUtils logUtils = LogUtils.INSTANCE;
            LogUtils.d$default(logUtils, "CloudConfigCtrl", "MIN_REQUEST_INTERVAL_GATEWAY is " + (companion.getMIN_REQUEST_INTERVAL_GATEWAY() / 1000) + " seconds", null, new Object[0], 4, null);
            return this;
        }

        public final Builder setNetWorkChangeUpdate() {
            this.f0switch = true;
            return this;
        }

        public final Builder setProcessName(String str) {
            Intrinsics.checkParameterIsNotNull(str, "processName");
            this.mProcessName = str;
            return this;
        }

        public final Builder setRetryPolicy(IRetryPolicy iRetryPolicy) {
            Intrinsics.checkParameterIsNotNull(iRetryPolicy, "mIRetryPolicy");
            this.mIRetryPolicy = iRetryPolicy;
            return this;
        }

        public final Builder setVersion(int i) {
            this.version = i;
            return this;
        }

        @JvmOverloads
        public final Builder statisticHandler(StatisticHandler statisticHandler) {
            return statisticHandler$default(this, statisticHandler, 0, 2, null);
        }

        public final Builder defaultConfigs(ConfigParser configParser, Class<?>... clsArr) {
            Intrinsics.checkParameterIsNotNull(clsArr, "clazz");
            this.defaultModule = clsArr;
            if (configParser != null) {
                this.configParser = configParser;
            }
            return this;
        }

        @JvmOverloads
        public final Builder statisticHandler(StatisticHandler statisticHandler, int i) {
            Intrinsics.checkParameterIsNotNull(statisticHandler, "statisticHandler");
            this.statisticHandler = statisticHandler;
            this.statisticRatio = Math.min(Math.max(1, i), 100);
            return this;
        }
    }

    /* compiled from: CloudConfigCtrl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R-\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f8@X\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$Companion;", "", "()V", "CLOUD_HANDLER_WHAT_TAG", "", "MIN_REQUEST_INTERVAL_GATEWAY", "getMIN_REQUEST_INTERVAL_GATEWAY", "()I", "setMIN_REQUEST_INTERVAL_GATEWAY", "(I)V", "MIN_UPDATE_INTERVAL", "ccMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/nearx/cloudconfig/device/BuildKey;", "Ljava/lang/ref/WeakReference;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "getCcMap$com_heytap_nearx_cloudconfig", "()Ljava/util/concurrent/ConcurrentHashMap;", "ccMap$delegate", "Lkotlin/Lazy;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final ConcurrentHashMap<BuildKey, WeakReference<CloudConfigCtrl>> getCcMap$com_heytap_nearx_cloudconfig() {
            return (ConcurrentHashMap) CloudConfigCtrl.ccMap$delegate.getValue();
        }

        public final int getMIN_REQUEST_INTERVAL_GATEWAY() {
            return CloudConfigCtrl.MIN_REQUEST_INTERVAL_GATEWAY;
        }

        public final void setMIN_REQUEST_INTERVAL_GATEWAY(int i) {
            CloudConfigCtrl.MIN_REQUEST_INTERVAL_GATEWAY = i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: CloudConfigCtrl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl$DispatchCallBack;", "Landroid/os/Handler$Callback;", "configCtrl", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;)V", "handleMessage", "", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class DispatchCallBack implements Handler.Callback {
        private final CloudConfigCtrl configCtrl;

        public DispatchCallBack(CloudConfigCtrl cloudConfigCtrl) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "configCtrl");
            this.configCtrl = cloudConfigCtrl;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            Intrinsics.checkParameterIsNotNull(message, NotificationCompat.CATEGORY_MESSAGE);
            if (message.what == 1) {
                Object obj = message.obj;
                CloudConfigCtrl cloudConfigCtrl = this.configCtrl;
                if (obj != null) {
                    cloudConfigCtrl.dataCheckUpdate((List) obj);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                }
            }
            return true;
        }
    }

    private CloudConfigCtrl(Context context, Env env, j0c j0c, int i, EntityProvider.Factory<?> factory, EntityConverter.Factory factory2, List<EntityAdapter.Factory> list, List<IHardcodeSources> list2, List<Class<?>> list3, String str, String str2, MatchConditions matchConditions, boolean z, boolean z2, String str3, boolean z3, boolean z4) {
        this.context = context;
        this.apiEnv = env;
        this.logger = j0c;
        this.providerFactory = factory;
        this.entityConverterFactory = factory2;
        this.adapterFactories = list;
        this.localConfigs = list2;
        this.defaultConfigs = list3;
        this.productId = str;
        this.matchConditions = matchConditions;
        this.fireUntilFetched = z;
        this.networkChangeUpdateSwitch = z2;
        this.isGatewayUpdate = z3;
        this.enableRandomTimeRequest = z4;
        this.converterFactories = CollectionsKt.listOf(EntityConverterImpl.Companion.getCoreEntityFactory());
        this.proxyManager = new ProxyManager(this);
        this.runtimeComponents = new NearXServiceManager();
        this.configsCache = new ConcurrentHashMap<>();
        DirConfig dirConfig = new DirConfig(context, env, str, str2, matchConditions.toString(), j0c, z2, str3);
        this.dirConfig = dirConfig;
        this.dataSourceManager = DataSourceManager.Companion.create$com_heytap_nearx_cloudconfig(this, str, i, dirConfig, matchConditions);
        this.isInitialized = new AtomicBoolean(false);
        this.discreteDelayThread = new HandlerThread("discreteDelay-" + System.currentTimeMillis());
        this.intervalParamsKey = eq.a(str, "-intervalParameter");
        this.lastCheckUpdateTimeKey = eq.a(str, "-lastCheckUpdateTime");
        this.discreteTimeManager = new DiscreteTimeManager(this);
        this.isTaskRunning = new AtomicBoolean(false);
    }

    /* access modifiers changed from: private */
    public final void appendDefaultConfigs(Class<?>[] clsArr) {
        boolean z;
        boolean z2 = true;
        if (clsArr != null) {
            if (clsArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                z2 = false;
            }
        }
        if (!z2) {
            DataSourceManager dataSourceManager = this.dataSourceManager;
            ArrayList arrayList = new ArrayList(clsArr.length);
            for (Class<?> cls : clsArr) {
                arrayList.add(innerConfigInfo(cls).getFirst());
            }
            dataSourceManager.onConfigBuild$com_heytap_nearx_cloudconfig(arrayList);
            if (!this.isGatewayUpdate || this.dirConfig.productVersion$com_heytap_nearx_cloudconfig() == 0) {
                innerForceUpdate$default(this, false, null, 2, null);
            } else {
                j0c.b(this.logger, "InitCheckUpdate", "本地存在配置并且已有网关，初始化不进行请求更新", null, 12);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void cloudInit() {
        SPUtils.INSTANCE.init(this.context, this.matchConditions.getProcessName());
        this.discreteTimeManager.initProductTimeParams(this.enableRandomTimeRequest, this.intervalParamsKey, this.lastCheckUpdateTimeKey);
        AreaHost areaHost = (AreaHost) getComponent(AreaHost.class);
        if (areaHost != null) {
            areaHost.onAttach(this);
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        NetStateChangeReceiver netStateChangeReceiver = new NetStateChangeReceiver(this, this.dirConfig);
        this.mNetStateChangeReceiver = netStateChangeReceiver;
        this.context.registerReceiver(netStateChangeReceiver, intentFilter, Const.PERMISSION_CHANGE_NETWORK_STATE, null, 2);
        TrackExceptionState.Companion.registerExceptionCollector(this.context, "2.4.2.5");
        IRetryPolicy iRetryPolicy = (IRetryPolicy) getComponent(IRetryPolicy.class);
        if (iRetryPolicy != null) {
            iRetryPolicy.attach(this, this.context, this.matchConditions.toMap());
        }
        List<Class<?>> list = this.defaultConfigs;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Class<?> cls : list) {
            arrayList.add(innerConfigInfo(cls).getFirst());
        }
        this.dataSourceManager.validateLocalConfigs$com_heytap_nearx_cloudconfig(this.context, this.localConfigs, arrayList, new Function2<List<? extends ConfigData>, Function0<? extends Unit>, Unit>(this) { // from class: com.heytap.nearx.cloudconfig.CloudConfigCtrl$cloudInit$1
            final /* synthetic */ CloudConfigCtrl this$0;

            {
                this.this$0 = r1;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ConfigData> list2, Function0<? extends Unit> function0) {
                invoke((List<ConfigData>) list2, (Function0<Unit>) function0);
                return Unit.INSTANCE;
            }

            public final void invoke(List<ConfigData> list2, Function0<Unit> function0) {
                Intrinsics.checkParameterIsNotNull(list2, "<anonymous parameter 0>");
                Intrinsics.checkParameterIsNotNull(function0, "stateListener");
                if (!this.this$0.getFireUntilFetched()) {
                    CloudConfigCtrl.access$isInitialized$p(this.this$0).set(true);
                }
                function0.invoke();
                if (!this.this$0.isNetworkAvailable()) {
                    CloudConfigCtrl.access$isInitialized$p(this.this$0).compareAndSet(false, true);
                    CloudConfigCtrl.access$getDataSourceManager$p(this.this$0).callOnCheckFailed$com_heytap_nearx_cloudconfig();
                } else if (!this.this$0.isGatewayUpdate() || CloudConfigCtrl.access$getDirConfig$p(this.this$0).productVersion$com_heytap_nearx_cloudconfig() == 0) {
                    j0c.b(this.this$0.getLogger(), "InitCheckUpdate", "初始化进行请求更新", null, 12);
                    boolean innerForceUpdate$default = CloudConfigCtrl.innerForceUpdate$default(this.this$0, false, null, 2, null);
                    CloudConfigCtrl.access$isInitialized$p(this.this$0).compareAndSet(false, true);
                    CloudConfigCtrl cloudConfigCtrl = this.this$0;
                    StringBuilder sb = new StringBuilder("on ConfigInstance initialized , net checkUpdating ");
                    sb.append(innerForceUpdate$default ? "success" : "failed");
                    sb.append(", and fireUntilFetched[");
                    sb.append(this.this$0.getFireUntilFetched());
                    sb.append("]\n");
                    CloudConfigCtrl.print$default(cloudConfigCtrl, sb.toString(), null, 1, null);
                    if (!innerForceUpdate$default) {
                        CloudConfigCtrl.access$getDataSourceManager$p(this.this$0).callOnCheckFailed$com_heytap_nearx_cloudconfig();
                    }
                } else {
                    j0c.b(this.this$0.getLogger(), "InitCheckUpdate", "本地存在配置并且已有网关，初始化不进行请求更新", null, 12);
                }
            }
        });
    }

    public static /* synthetic */ Object create$default(CloudConfigCtrl cloudConfigCtrl, Class cls, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return cloudConfigCtrl.create(cls, str, i);
    }

    /* access modifiers changed from: private */
    public final boolean dataCheckUpdate(List<String> list) {
        boolean checkUpdate = this.dataSourceManager.checkUpdate(this.context, list);
        if (checkUpdate) {
            this.lastCheckUpdateTime = System.currentTimeMillis();
        }
        return checkUpdate;
    }

    private final void error(Object obj, String str) {
        this.logger.k(String.valueOf(str), String.valueOf(obj), null, new Object[0]);
    }

    public static /* synthetic */ void error$default(CloudConfigCtrl cloudConfigCtrl, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "CloudConfig";
        }
        cloudConfigCtrl.error(obj, str);
    }

    /* access modifiers changed from: private */
    public final void init() {
        if (UtilsKt.isMainThread()) {
            Scheduler.Companion.executeIO(new Runnable(this) { // from class: com.heytap.nearx.cloudconfig.CloudConfigCtrl$init$1
                final /* synthetic */ CloudConfigCtrl this$0;

                {
                    this.this$0 = r1;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    LogUtils.d$default(LogUtils.INSTANCE, "CloudConfigCtrl", " running Main Thread", null, new Object[0], 4, null);
                    CloudConfigCtrl.access$cloudInit(this.this$0);
                }
            });
            return;
        }
        LogUtils.d$default(LogUtils.INSTANCE, "CloudConfigCtrl", "running IO Thread", null, new Object[0], 4, null);
        cloudInit();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.heytap.nearx.cloudconfig.CloudConfigCtrl */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean innerForceUpdate$default(CloudConfigCtrl cloudConfigCtrl, boolean z, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = new CopyOnWriteArrayList();
        }
        return cloudConfigCtrl.innerForceUpdate(z, list);
    }

    private final boolean isMinCheckUpdateInterval(boolean z) {
        if (System.currentTimeMillis() - this.lastCheckUpdateTime > ((long) MIN_UPDATE_INTERVAL) || z) {
            return true;
        }
        error("you has already requested in last 120 seconds from CheckUpdate", q15.a(new StringBuilder("Update("), this.productId, ')'));
        return false;
    }

    private final boolean isMinGatewayRequestInterval() {
        if (System.currentTimeMillis() - this.lastCheckUpdateTime > ((long) MIN_REQUEST_INTERVAL_GATEWAY)) {
            return true;
        }
        error("you has already requested in last " + (MIN_REQUEST_INTERVAL_GATEWAY / 1000) + " seconds [Gateway version checker] form Gateway", q15.a(new StringBuilder("Update("), this.productId, ')'));
        return false;
    }

    public static /* synthetic */ EntityProvider newEntityProvider$com_heytap_nearx_cloudconfig$default(CloudConfigCtrl cloudConfigCtrl, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return cloudConfigCtrl.newEntityProvider$com_heytap_nearx_cloudconfig(str, i, z);
    }

    private final EntityAdapter<?, ?> nextEntityAdapter(EntityAdapter.Factory factory, Type type, Annotation[] annotationArr) {
        if (type == null) {
            throw new IllegalArgumentException("returnType == null".toString());
        } else if (annotationArr != null) {
            int indexOf = CollectionsKt.indexOf((List<? extends EntityAdapter.Factory>) this.adapterFactories, factory) + 1;
            int size = this.adapterFactories.size();
            for (int i = indexOf; i < size; i++) {
                EntityAdapter<?, ?> entityAdapter = this.adapterFactories.get(i).get(type, annotationArr, this);
                if (entityAdapter != null) {
                    return entityAdapter;
                }
            }
            StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
            sb.append(type);
            sb.append(".\n");
            if (factory != null) {
                sb.append("  Skipped:");
                for (int i2 = 0; i2 < indexOf; i2++) {
                    sb.append("\n   * ");
                    sb.append(this.adapterFactories.get(i2).getClass().getName());
                }
                sb.append('\n');
            }
            sb.append("  Tried:");
            int size2 = this.adapterFactories.size();
            while (indexOf < size2) {
                sb.append("\n   * ");
                sb.append(this.adapterFactories.get(indexOf).getClass().getName());
                indexOf++;
            }
            throw new IllegalArgumentException(sb.toString());
        } else {
            throw new IllegalArgumentException("annotations == null".toString());
        }
    }

    private final <In, Out> EntityConverter<In, Out> nextEntityConverter(EntityConverter.ConverterFactory converterFactory, Type type, Type type2) {
        List<EntityConverter.ConverterFactory> list = this.converterFactories;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        int indexOf = CollectionsKt.indexOf((List<? extends EntityConverter.ConverterFactory>) list, converterFactory) + 1;
        List<EntityConverter.ConverterFactory> list2 = this.converterFactories;
        if (list2 == null) {
            Intrinsics.throwNpe();
        }
        int size = list2.size();
        for (int i = indexOf; i < size; i++) {
            EntityConverter<In, Out> createConverter = this.converterFactories.get(i).createConverter(this, type, type2);
            if (createConverter != null) {
                return createConverter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate converter from ");
        sb.append(type);
        sb.append(" to ");
        sb.append(type2);
        sb.append(".\n");
        if (converterFactory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(this.converterFactories.get(i2).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.converterFactories.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(this.converterFactories.get(indexOf).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    private final void print(Object obj, String str) {
        j0c.b(this.logger, String.valueOf(str), String.valueOf(obj), null, 12);
    }

    public static /* synthetic */ void print$default(CloudConfigCtrl cloudConfigCtrl, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "CloudConfig";
        }
        cloudConfigCtrl.print(obj, str);
    }

    public static /* synthetic */ void registerConfigParser$default(CloudConfigCtrl cloudConfigCtrl, ConfigParser configParser, Class[] clsArr, int i, Object obj) {
        if ((i & 1) != 0) {
            configParser = null;
        }
        cloudConfigCtrl.registerConfigParser(configParser, clsArr);
    }

    public static /* synthetic */ void registerModuleParser$default(CloudConfigCtrl cloudConfigCtrl, ConfigParser configParser, Class[] clsArr, int i, Object obj) {
        if ((i & 1) != 0) {
            configParser = null;
        }
        cloudConfigCtrl.registerModuleParser(configParser, clsArr);
    }

    public final void appendEntityAdapter(int i, EntityAdapter.Factory factory) {
        Intrinsics.checkParameterIsNotNull(factory, "entityAdapterFactory");
        if (!this.adapterFactories.contains(factory)) {
            if (i >= this.adapterFactories.size()) {
                this.adapterFactories.add(factory);
            } else {
                this.adapterFactories.add(Math.max(0, i), factory);
            }
        }
    }

    public final CloudConfigCtrl appendHardcodeSource(IHardcodeSources iHardcodeSources) {
        Intrinsics.checkParameterIsNotNull(iHardcodeSources, "iSource");
        this.localConfigs.add(iHardcodeSources);
        return this;
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    public boolean checkUpdate() {
        return checkUpdate$com_heytap_nearx_cloudconfig(false);
    }

    public final boolean checkUpdate$com_heytap_nearx_cloudconfig(boolean z) {
        if ((!isNetworkAvailable() || !isMinCheckUpdateInterval(z)) && !this.disableInterval) {
            return false;
        }
        return innerForceUpdate$default(this, z, null, 2, null);
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    public Map<String, String> conditions() {
        return this.dataSourceManager.matchConditionsMap$com_heytap_nearx_cloudconfig();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    public Pair<String, Integer> configCodeVersion(String str) {
        Intrinsics.checkParameterIsNotNull(str, "configCode");
        return TuplesKt.to(sd5.a(new StringBuilder(), this.productId, '_', str), Integer.valueOf(DirConfig.configVersion$com_heytap_nearx_cloudconfig$default(this.dirConfig, str, 0, 2, null)));
    }

    public final IConfigStateListener configStateListener() {
        return this.dataSourceManager.getStateListener$com_heytap_nearx_cloudconfig();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    public <T> T create(Class<T> cls) {
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        return (T) ProxyManager.newProxy$com_heytap_nearx_cloudconfig$default(this.proxyManager, cls, null, 0, 6, null);
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfigCtrl
    public boolean debuggable() {
        return this.apiEnv.isDebug();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    public void destroy() {
        Handler handler = this.mDelayHandler;
        if (handler != null) {
            if (handler != null) {
                handler.removeMessages(1);
            }
            HandlerThread handlerThread = this.discreteDelayThread;
            if (handlerThread != null && handlerThread.isAlive()) {
                HandlerThread handlerThread2 = this.discreteDelayThread;
                if (handlerThread2 != null) {
                    handlerThread2.quit();
                }
                this.discreteDelayThread = null;
                this.mDelayHandler = null;
            }
        }
        this.configsCache.clear();
        this.proxyManager.clear();
        this.dataSourceManager.destroy$com_heytap_nearx_cloudconfig();
        NetStateChangeReceiver netStateChangeReceiver = this.mNetStateChangeReceiver;
        if (netStateChangeReceiver != null) {
            this.context.unregisterReceiver(netStateChangeReceiver);
            this.mNetStateChangeReceiver = null;
        }
    }

    public final void disableIntervalTime(boolean z) {
        this.disableInterval = z;
    }

    public final EntityAdapter<?, ?> entityAdapter(Type type, Annotation[] annotationArr) {
        Intrinsics.checkParameterIsNotNull(type, "returnType");
        Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
        return nextEntityAdapter(null, type, annotationArr);
    }

    public final <In, Out> EntityConverter<In, Out> entityConverter(Type type, Type type2) {
        Intrinsics.checkParameterIsNotNull(type, "inType");
        Intrinsics.checkParameterIsNotNull(type2, "outType");
        return nextEntityConverter(null, type, type2);
    }

    public final QueryBuilder from(String str) {
        Intrinsics.checkParameterIsNotNull(str, "configCode");
        return QueryBuilder.Companion.from$com_heytap_nearx_cloudconfig(this, str);
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfigCtrl
    public <T> T getComponent(Class<T> cls) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        return (T) this.runtimeComponents.getService(cls);
    }

    public final Context getContext() {
        return this.context;
    }

    public final DiscreteTimeManager getDiscreteTimeManager$com_heytap_nearx_cloudconfig() {
        return this.discreteTimeManager;
    }

    public final boolean getEnableRandomTimeRequest() {
        return this.enableRandomTimeRequest;
    }

    public final boolean getFireUntilFetched() {
        return this.fireUntilFetched;
    }

    public final j0c getLogger() {
        return this.logger;
    }

    public final boolean getNetworkChangeUpdateSwitch() {
        return this.networkChangeUpdateSwitch;
    }

    public final Map<String, String> getStatisticMap() {
        return this.matchConditions.toMap();
    }

    @JvmName(name = "innerConfigInfo")
    public final Pair<String, Integer> innerConfigInfo(Class<?> cls) {
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        return this.proxyManager.configInfo(cls);
    }

    @JvmName(name = "innerForceUpdate")
    public final boolean innerForceUpdate(boolean z, List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "keyList");
        if (z || this.disableInterval) {
            dataCheckUpdate(list);
        } else if (!this.discreteTimeManager.enableRandomTimeRequest()) {
            dataCheckUpdate(list);
        } else if (this.discreteTimeManager.isAllowRequestWithLimit()) {
            if (this.mDelayHandler == null) {
                HandlerThread handlerThread = new HandlerThread(vdo.a(new StringBuilder(), this.productId, "-discreteDelay"));
                this.discreteDelayThread = handlerThread;
                handlerThread.start();
                HandlerThread handlerThread2 = this.discreteDelayThread;
                if (handlerThread2 == null) {
                    Intrinsics.throwNpe();
                }
                if (handlerThread2.isAlive()) {
                    HandlerThread handlerThread3 = this.discreteDelayThread;
                    if (handlerThread3 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (handlerThread3.getLooper() != null) {
                        HandlerThread handlerThread4 = this.discreteDelayThread;
                        if (handlerThread4 == null) {
                            Intrinsics.throwNpe();
                        }
                        this.mDelayHandler = new Handler(handlerThread4.getLooper(), new DispatchCallBack(this));
                    }
                }
                return false;
            }
            Handler handler = this.mDelayHandler;
            if (handler == null) {
                Intrinsics.throwNpe();
            }
            Message message = null;
            if (handler.hasMessages(1)) {
                j0c.b(this.logger, "Delay", "正在延迟期间，请稍后重试。", null, 12);
            } else if (this.isTaskRunning.compareAndSet(false, true)) {
                Handler handler2 = this.mDelayHandler;
                if (handler2 != null) {
                    message = handler2.obtainMessage();
                }
                if (message != null) {
                    message.what = 1;
                    message.obj = list;
                    long discreteTime = this.discreteTimeManager.getDiscreteTime();
                    Handler handler3 = this.mDelayHandler;
                    if (handler3 != null) {
                        handler3.sendMessageDelayed(message, discreteTime);
                    }
                }
            } else {
                j0c.b(this.logger, "Delay", "当前有任务尚未完成，请稍后重试。", null, 12);
            }
        }
        return false;
    }

    public final boolean isGatewayUpdate() {
        return this.isGatewayUpdate;
    }

    public final boolean isInitialized$com_heytap_nearx_cloudconfig() {
        return this.isInitialized.get();
    }

    @Deprecated(message = "this api will not support anymore", replaceWith = @ReplaceWith(expression = "this api will not support anymore", imports = {""}))
    public final boolean isModuleInitialized(Class<?> cls) {
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        EntityProvider<?> entityProvider = this.configsCache.get(innerConfigInfo(cls).getFirst());
        if (entityProvider != null) {
            return entityProvider.hasInit();
        }
        return false;
    }

    public final boolean isNetworkAvailable() {
        eea eea = (eea) getComponent(eea.class);
        if (eea == null || !eea.a()) {
            return false;
        }
        return true;
    }

    public final AtomicBoolean isTaskRunning$com_heytap_nearx_cloudconfig() {
        return this.isTaskRunning;
    }

    public final <T> EntityConverter<CoreEntity, T> newEntityConverter$com_heytap_nearx_cloudconfig(Type type, Annotation[] annotationArr) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
        return this.entityConverterFactory.entityConverter(type, annotationArr, this);
    }

    public final EntityProvider<? extends Object> newEntityProvider$com_heytap_nearx_cloudconfig(String str, int i, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, "moduleId");
        if (!z) {
            this.configsCache.containsKey(str);
        }
        ConfigTrace trace = trace(str);
        if (trace.getConfigType() == 0) {
            trace.setConfigType(i);
        }
        if (this.isInitialized.get() && trace.needPreload()) {
            preloadIfConfigUnExists$com_heytap_nearx_cloudconfig(str);
        }
        EntityProvider newEntityProvider = this.providerFactory.newEntityProvider(this.context, trace);
        trace.registerObserver(new Function1<Integer, Unit>(newEntityProvider, trace, this, i, str) { // from class: com.heytap.nearx.cloudconfig.CloudConfigCtrl$newEntityProvider$$inlined$let$lambda$1
            final /* synthetic */ ConfigTrace $configTrace$inlined;
            final /* synthetic */ String $moduleId$inlined;
            final /* synthetic */ EntityProvider $this_apply;
            final /* synthetic */ int $type$inlined;
            final /* synthetic */ CloudConfigCtrl this$0;

            {
                this.$this_apply = r1;
                this.$configTrace$inlined = r2;
                this.this$0 = r3;
                this.$type$inlined = r4;
                this.$moduleId$inlined = r5;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i2) {
                if (ConfigTraceKt.isExist(this.$configTrace$inlined.getState()) || ConfigTraceKt.isSuccess(this.$configTrace$inlined.getState())) {
                    this.$this_apply.onConfigChanged(this.$configTrace$inlined.getConfigId(), this.$configTrace$inlined.getConfigVersion(), this.$configTrace$inlined.getConfigPath());
                }
            }
        });
        this.proxyManager.getFileService$com_heytap_nearx_cloudconfig().watch$com_heytap_nearx_cloudconfig(newEntityProvider);
        this.configsCache.put(str, newEntityProvider);
        return newEntityProvider;
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    public synchronized void notifyConditionDimenChanged(int i) {
        this.dataSourceManager.changeConditions$com_heytap_nearx_cloudconfig(i);
        checkUpdate();
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    public synchronized void notifyProductUpdated(int i) {
        print$default(this, "notify Update :productId " + this.productId + ", new version " + i, null, 1, null);
        if (isNetworkAvailable() && isMinGatewayRequestInterval()) {
            if (i > this.dirConfig.productVersion$com_heytap_nearx_cloudconfig()) {
                innerForceUpdate$default(this, false, null, 2, null);
            }
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfigCtrl
    public void onConfigItemChecked(int i, String str, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        print("onConfigChecked: NetWork configType:" + i + ", configId:" + str + ", version:" + i2, "ConfigState");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder b = s13.b("NewWork excation configType：", i, ",configId:", str, ",version:");
                    b.append(i2);
                    print(b.toString(), "ConfigCheck");
                } else if (!(this.configsCache.get(str) instanceof EntityPluginFileProvider)) {
                    newEntityProvider$com_heytap_nearx_cloudconfig(str, 3, true);
                }
            } else if (!(this.configsCache.get(str) instanceof EntityFileProvider)) {
                newEntityProvider$com_heytap_nearx_cloudconfig(str, 2, true);
            }
        } else if (!(this.configsCache.get(str) instanceof EntityDBProvider)) {
            newEntityProvider$com_heytap_nearx_cloudconfig(str, 1, true);
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.ExceptionHandler
    public void onUnexpectedException(String str, Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkParameterIsNotNull(th, "throwable");
        ExceptionHandler exceptionHandler = (ExceptionHandler) getComponent(ExceptionHandler.class);
        if (exceptionHandler != null) {
            exceptionHandler.onUnexpectedException(str, th);
        }
    }

    public final <H> ParameterHandler<H> parseParamsHandler$com_heytap_nearx_cloudconfig(Method method, int i, Type type, Annotation[] annotationArr, Annotation annotation) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(annotationArr, "annotations");
        Intrinsics.checkParameterIsNotNull(annotation, "annotation");
        return this.proxyManager.parseParamsHandler(method, i, type, annotationArr, annotation);
    }

    public final void preloadIfConfigUnExists$com_heytap_nearx_cloudconfig(String str) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        if (this.isInitialized.get()) {
            this.dataSourceManager.preloadIfConfigUnExists$com_heytap_nearx_cloudconfig(this.context, str, isNetworkAvailable());
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    public Pair<String, Integer> productVersion() {
        return TuplesKt.to(this.productId, Integer.valueOf(this.dirConfig.productVersion$com_heytap_nearx_cloudconfig()));
    }

    @Override // com.heytap.nearx.cloudconfig.api.StatHandler
    public void recordCustomEvent(Context context, String str, String str2, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "categoryId");
        Intrinsics.checkParameterIsNotNull(str2, "eventId");
        Intrinsics.checkParameterIsNotNull(map, "map");
        StatisticHandler statisticHandler = (StatisticHandler) getComponent(StatisticHandler.class);
        if (statisticHandler != null) {
            statisticHandler.recordCustomEvent(context, Const.APP_ID, str, str2, map);
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfigCtrl
    public <T> void regComponent(Class<T> cls, T t) {
        Intrinsics.checkParameterIsNotNull(cls, "clazz");
        this.runtimeComponents.registerService(cls, t);
    }

    public final String regionCode() {
        return this.matchConditions.getRegionCode();
    }

    public final void registerAnnotationParser(AnnotationParser annotationParser) {
        Intrinsics.checkParameterIsNotNull(annotationParser, "annotationParser");
        this.proxyManager.registerAnnotationParser(annotationParser);
    }

    public final void registerConfigParser(ConfigParser configParser, Class<?>... clsArr) {
        Intrinsics.checkParameterIsNotNull(clsArr, "clazz");
        if (configParser != null && (!Intrinsics.areEqual(configParser, ConfigParser.Companion.getDEFAULT()))) {
            this.proxyManager.registerConfigParser(configParser, this.apiEnv, this.logger, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        }
    }

    @Deprecated(message = " use registerConfigParser", replaceWith = @ReplaceWith(expression = " use registerConfigParser", imports = {""}))
    public final void registerModuleParser(ConfigParser configParser, Class<?>... clsArr) {
        Intrinsics.checkParameterIsNotNull(clsArr, "clazz");
        registerConfigParser(configParser, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
    }

    public final void setEnableRandomTimeRequest(boolean z) {
        this.enableRandomTimeRequest = z;
    }

    public final void setGatewayUpdate(boolean z) {
        this.isGatewayUpdate = z;
    }

    public final void setTaskRunning$com_heytap_nearx_cloudconfig(AtomicBoolean atomicBoolean) {
        Intrinsics.checkParameterIsNotNull(atomicBoolean, "<set-?>");
        this.isTaskRunning = atomicBoolean;
    }

    public final ConfigTrace trace(String str) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        ConfigTrace trace = this.dataSourceManager.getStateListener$com_heytap_nearx_cloudconfig().trace(str);
        Intrinsics.checkExpressionValueIsNotNull(trace, "dataSourceManager.stateListener.trace(configId)");
        return trace;
    }

    public final <T> T create(Class<T> cls, String str, int i) {
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        Intrinsics.checkParameterIsNotNull(str, "configId");
        if (str.length() > 0) {
            this.proxyManager.registerConfigInfo(cls, str, i);
        } else {
            j0c.d(this.logger, "Create", "create方法中配置项config_code 参数没有设置，请检查设置...", null, 12);
        }
        return (T) this.proxyManager.newProxy$com_heytap_nearx_cloudconfig(cls, str, i);
    }

    @Override // com.heytap.nearx.cloudconfig.api.ICloudConfig
    @Deprecated(message = " use create(FileService::class.java)", replaceWith = @ReplaceWith(expression = " use create(FileService::class.java), this method will be remove on 2.4.0", imports = {""}))
    public FileServiceImpl fileService() {
        return this.proxyManager.getFileService$com_heytap_nearx_cloudconfig();
    }

    /* access modifiers changed from: private */
    public final void error(String str) {
        this.logger.k("CloudConfig", str, null, new Object[0]);
    }

    public /* synthetic */ CloudConfigCtrl(Context context, Env env, j0c j0c, int i, EntityProvider.Factory factory, EntityConverter.Factory factory2, List list, List list2, List list3, String str, String str2, MatchConditions matchConditions, boolean z, boolean z2, String str3, boolean z3, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, env, j0c, i, factory, factory2, list, list2, list3, str, str2, matchConditions, z, z2, str3, z3, z4);
    }

    public /* synthetic */ CloudConfigCtrl(Context context, Env env, j0c j0c, int i, EntityProvider.Factory factory, EntityConverter.Factory factory2, List list, List list2, List list3, String str, String str2, MatchConditions matchConditions, boolean z, boolean z2, String str3, boolean z3, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, env, j0c, i, factory, factory2, list, list2, list3, str, str2, matchConditions, (i2 & 4096) != 0 ? false : z, (i2 & 8192) != 0 ? false : z2, str3, (32768 & i2) != 0 ? false : z3, (i2 & 65536) != 0 ? false : z4);
    }
}
