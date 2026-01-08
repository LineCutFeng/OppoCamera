package com.oplusos.vfxsdk.doodleengine.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.SoundPool;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.VelocityTracker;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.core.math.MathUtils;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.gmm;
import com.oplus.aiunit.vision.jkb;
import com.oplus.aiunit.vision.km5;
import com.oplus.aiunit.vision.v61;
import com.oplus.aiunit.vision.zr2;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.ipemanager.sdk.ISdkAidlInterface;
import com.oplus.ipemanager.sdk.PencilManager;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.orms.OplusResourceManager;
import com.oplus.orms.info.OrmsSaParam;
import com.oplus.osense.OsenseResClient;
import com.oplus.osense.info.OsenseSaRequest;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.stylus.CrashHandler;
import com.oplusos.vfxsdk.doodleengine.stylus.StylusManager;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.EraserType;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* compiled from: PaintInstance.kt */
@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bB\u0018\u0000 Þ\u00022\u00020\u0001:\bß\u0002à\u0002á\u0002â\u0002B\u0017\b\u0000\u0012\n\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u0001¢\u0006\u0006\bÜ\u0002\u0010Ý\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0002J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u0002J\u0006\u0010\u0011\u001a\u00020\u0004J \u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0002J\u0010\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u0002J\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0002J\u0006\u0010\u001c\u001a\u00020\u0002J\u000e\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0002J \u0010#\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0012H\u0007J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0000¢\u0006\u0004\b)\u0010'J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+J\u000e\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0012J\u001e\u00103\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u0012J\u000e\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0012J\u0018\u00109\u001a\u00020\u00042\b\u00107\u001a\u0004\u0018\u0001062\u0006\u00108\u001a\u00020\u0012J\u000e\u0010:\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0012J\u0006\u0010;\u001a\u00020\u0004J\u001e\u0010?\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u0012J\u0016\u0010B\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020\u001fJ\u0010\u0010E\u001a\u00020\u00042\b\u0010D\u001a\u0004\u0018\u00010CJ\u0006\u0010F\u001a\u00020\u0004J\u0006\u0010G\u001a\u00020\u0004J\u0006\u0010H\u001a\u00020\u0004J\u000e\u0010I\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0002J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\u0012J\u0016\u0010L\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u0012J\u0010\u0010O\u001a\u00020\u00042\b\u0010N\u001a\u0004\u0018\u00010MJ\u0018\u0010T\u001a\u00020\u00042\b\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010S\u001a\u00020RJ\u0018\u0010U\u001a\u00020\u00042\b\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010S\u001a\u00020RJ&\u0010Z\u001a\u00020\u00042\u0006\u0010V\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010Y\u001a\u00020X2\u0006\u0010S\u001a\u00020RJ\b\u0010[\u001a\u0004\u0018\u00010MJ(\u0010_\u001a\u00020^2\b\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010\\\u001a\u00020P2\u0006\u00107\u001a\u00020\u001f2\u0006\u0010]\u001a\u00020RJ\u0018\u0010`\u001a\u00020^2\b\u0010Q\u001a\u0004\u0018\u00010P2\u0006\u0010\\\u001a\u00020PJ\u0006\u0010a\u001a\u00020\u0004J\u000f\u0010d\u001a\u00020\u0004H\u0000¢\u0006\u0004\bb\u0010cJ\u000e\u0010g\u001a\u00020\u00042\u0006\u0010f\u001a\u00020eJ\u0016\u0010h\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020\u001fJ\u001e\u0010l\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u0012J\u000e\u0010m\u001a\u00020\u00042\u0006\u0010f\u001a\u00020eJ\u001e\u0010n\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u0012J\u0016\u0010o\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020\u001fJ\u000e\u0010p\u001a\u00020\u00042\u0006\u0010k\u001a\u00020\u0012J\u000e\u0010q\u001a\u00020\u00042\u0006\u0010k\u001a\u00020\u0012J\u000e\u0010s\u001a\u00020\u00042\u0006\u0010r\u001a\u00020\u0012J\u0006\u0010t\u001a\u00020\u0004J\u0006\u0010u\u001a\u00020\u0004J\b\u0010v\u001a\u0004\u0018\u00010MJ\u0010\u0010y\u001a\u00020\u00042\b\u0010x\u001a\u0004\u0018\u00010wJ\u0010\u0010z\u001a\u00020\u00042\b\u0010x\u001a\u0004\u0018\u00010wJ\u0010\u0010|\u001a\u00020\u00042\b\u0010x\u001a\u0004\u0018\u00010{J\u0010\u0010~\u001a\u00020\u00042\b\u0010x\u001a\u0004\u0018\u00010}J\u0011\u0010\u0001\u001a\u00020\u00042\b\u0010x\u001a\u0004\u0018\u00010J\u0010\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u0002J)\u0010\u0001\u001a\u00020\u00042\b\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020\u0012ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u0012\u0010\u0001\u001a\u00020\u00042\t\u0010x\u001a\u0005\u0018\u00010\u0001J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J/\u0010\u0001\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u0012J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J/\u0010\u0001\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u0012J\u0018\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020\u0012J\u0007\u0010\u0001\u001a\u00020\u0004J\u000f\u0010\u0001\u001a\u00020\u00042\u0006\u0010k\u001a\u00020\u0012J)\u0010\u0001\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u00122\u0007\u0010\u0001\u001a\u00020\u00122\u0007\u0010\u0001\u001a\u00020\u0012J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010\u0001\u001a\u00020\u0004J\u0007\u0010 \u0001\u001a\u00020\u0004J\u0010\u0010¡\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u001fJ\u0007\u0010¢\u0001\u001a\u00020\u0004J\u0007\u0010£\u0001\u001a\u00020\u0004J\u0010\u0010¤\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u001fJ\u0010\u0010¥\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u001fJ\u0019\u0010§\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u001f2\u0007\u0010¦\u0001\u001a\u00020\u001fJ\u0007\u0010¨\u0001\u001a\u00020\u0004J\u0007\u0010©\u0001\u001a\u00020\u0004J\u0007\u0010ª\u0001\u001a\u00020\u0004J\u0007\u0010«\u0001\u001a\u00020\u0004J\u0007\u0010¬\u0001\u001a\u00020\u0004J\u000f\u0010­\u0001\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u001fJ\u0007\u0010®\u0001\u001a\u00020\u0004J\u0007\u0010¯\u0001\u001a\u00020+J\u0010\u0010±\u0001\u001a\u00020\u00042\u0007\u0010°\u0001\u001a\u00020\u0002J\u0010\u0010³\u0001\u001a\u00020\u00042\u0007\u0010²\u0001\u001a\u00020\u0002J\u0019\u0010¶\u0001\u001a\u00020\u00042\u0007\u0010´\u0001\u001a\u00020\u001f2\u0007\u0010µ\u0001\u001a\u00020\u0002J\u0010\u0010¸\u0001\u001a\u00020\u00042\u0007\u0010·\u0001\u001a\u00020\u0002J\u0010\u0010º\u0001\u001a\u00020\u00042\u0007\u0010¹\u0001\u001a\u00020\u0002J\u0007\u0010»\u0001\u001a\u00020\u0004J\u000f\u0010¼\u0001\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0002J\u0007\u0010½\u0001\u001a\u00020\u0004J\u0010\u0010¿\u0001\u001a\u00020\u00042\u0007\u0010¾\u0001\u001a\u00020\u001fJ\u0007\u0010À\u0001\u001a\u00020\u0004J\u0007\u0010Á\u0001\u001a\u00020\u0004J\u0015\u0010Ä\u0001\u001a\u00020\u00022\n\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u0001H\u0002J#\u0010Ç\u0001\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$2\u0007\u0010Å\u0001\u001a\u00020\u001f2\u0007\u0010Æ\u0001\u001a\u00020\u001fH\u0002J#\u0010É\u0001\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020$2\u0007\u0010È\u0001\u001a\u00020\u001f2\u0007\u0010Æ\u0001\u001a\u00020\u001fH\u0002J\f\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u0001H\u0003J\u0012\u0010Í\u0001\u001a\u00020\u00042\u0007\u0010Ì\u0001\u001a\u00020\u001fH\u0002J\u0011\u0010Î\u0001\u001a\u00020\u00042\u0006\u0010f\u001a\u00020eH\u0002R\u0019\u0010Ï\u0001\u001a\u00020R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010Ñ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0017\u0010Ô\u0001\u001a\u00020+8\u0002X\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0019\u0010Ö\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001a\u0010Ù\u0001\u001a\u00030Ø\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0019\u0010Û\u0001\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u001b\u0010Ý\u0001\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u001b\u0010ß\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001b\u0010á\u0001\u001a\u0004\u0018\u000108\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001e\u0010ä\u0001\u001a\t\u0012\u0004\u0012\u00020w0ã\u00018\u0002X\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001c\u0010æ\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0019\u0010è\u0001\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bè\u0001\u0010Ü\u0001R\u0019\u0010é\u0001\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bé\u0001\u0010Ü\u0001R\u0017\u0010ê\u0001\u001a\u00020e8\u0002X\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u0019\u0010ì\u0001\u001a\u00020R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bì\u0001\u0010Ð\u0001R\u001c\u0010î\u0001\u001a\u0005\u0018\u00010í\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001b\u0010ð\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u001c\u0010ó\u0001\u001a\u0005\u0018\u00010ò\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R\u001b\u0010õ\u0001\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ñ\u0001R\u001c\u0010÷\u0001\u001a\u0005\u0018\u00010ö\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010Â\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u001c\u0010ü\u0001\u001a\u0005\u0018\u00010û\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u0019\u0010þ\u0001\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u0019\u0010\u0002\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ÿ\u0001R\u001b\u0010\u0002\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001b\u0010\u0002\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001b\u0010\u0002\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ÿ\u0001R\u0019\u0010\u0002\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ÿ\u0001R\u001b\u0010\u0002\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001b\u0010\u0002\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ð\u0001R\u0019\u0010\u0002\u001a\u00020R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ð\u0001R\u0019\u0010\u0002\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ü\u0001R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010×\u0001R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Ü\u0001R\u0019\u0010\u0002\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ÿ\u0001R\u0019\u0010\u0002\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ÿ\u0001R\u0019\u0010\u0002\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010×\u0001R\u0019\u0010\u0002\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010×\u0001R\u0019\u0010\u0002\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010×\u0001R\u0019\u0010\u0002\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010×\u0001R\u0019\u0010\u0002\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010×\u0001R\u0019\u0010\u0002\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010ÿ\u0001R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010 \u0002\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0002\u0010Ü\u0001R\u001a\u0010¢\u0002\u001a\u00030¡\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010£\u0002R\u0019\u0010¤\u0002\u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010ÿ\u0001R\u0019\u0010¥\u0002\u001a\u00020R8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010Ð\u0001R\u0019\u0010¦\u0002\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010Ü\u0001R\u0019\u0010§\u0002\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0002\u0010Ü\u0001R\u0019\u0010¨\u0002\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010Ü\u0001R\u0014\u0010«\u0002\u001a\u00020\u00028F¢\u0006\b\u001a\u0006\b©\u0002\u0010ª\u0002R\u0014\u0010­\u0002\u001a\u00020\u00028F¢\u0006\b\u001a\u0006\b¬\u0002\u0010ª\u0002R\u0014\u0010®\u0002\u001a\u00020\u00028F¢\u0006\b\u001a\u0006\b®\u0002\u0010ª\u0002R\u0014\u0010¯\u0002\u001a\u00020\u00028F¢\u0006\b\u001a\u0006\b¯\u0002\u0010ª\u0002R\u0014\u0010²\u0002\u001a\u00020\u001f8F¢\u0006\b\u001a\u0006\b°\u0002\u0010±\u0002R\u0014\u0010´\u0002\u001a\u00020\u001f8F¢\u0006\b\u001a\u0006\b³\u0002\u0010±\u0002R\u0014\u0010¶\u0002\u001a\u00020\u001f8F¢\u0006\b\u001a\u0006\bµ\u0002\u0010±\u0002R\u0014\u0010¸\u0002\u001a\u00020\u001f8F¢\u0006\b\u001a\u0006\b·\u0002\u0010±\u0002R*\u0010½\u0002\u001a\u00020\u00122\u0007\u0010Æ\u0001\u001a\u00020\u00128F@FX\u000e¢\u0006\u0010\u001a\u0006\b¹\u0002\u0010º\u0002\"\u0006\b»\u0002\u0010¼\u0002R\u0014\u0010¿\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\b¾\u0002\u0010º\u0002R\u0014\u0010Á\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\bÀ\u0002\u0010º\u0002R\u0014\u0010Ã\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\bÂ\u0002\u0010º\u0002R\u0014\u0010Æ\u0002\u001a\u00020^8F¢\u0006\b\u001a\u0006\bÄ\u0002\u0010Å\u0002R\u0014\u0010È\u0002\u001a\u00020^8F¢\u0006\b\u001a\u0006\bÇ\u0002\u0010Å\u0002R\u0014\u0010Ë\u0002\u001a\u00020R8F¢\u0006\b\u001a\u0006\bÉ\u0002\u0010Ê\u0002R\u0014\u0010Í\u0002\u001a\u00020\u001f8F¢\u0006\b\u001a\u0006\bÌ\u0002\u0010±\u0002R\u0014\u0010Ï\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\bÎ\u0002\u0010º\u0002R\u0014\u0010Ñ\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\bÐ\u0002\u0010º\u0002R\u0014\u0010Ó\u0002\u001a\u00020\u001f8F¢\u0006\b\u001a\u0006\bÒ\u0002\u0010±\u0002R\u0014\u0010Õ\u0002\u001a\u00020\u001f8F¢\u0006\b\u001a\u0006\bÔ\u0002\u0010±\u0002R\u0014\u0010×\u0002\u001a\u00020\u001f8F¢\u0006\b\u001a\u0006\bÖ\u0002\u0010±\u0002R\u0014\u0010Ù\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\bØ\u0002\u0010º\u0002R\u0014\u0010Û\u0002\u001a\u00020\u00128F¢\u0006\b\u001a\u0006\bÚ\u0002\u0010º\u0002\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006ã\u0002"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance;", "", "", "supportP3", "", "initRenderThread", "trackOverlay", "releaseGlobalRef", "destroySurface", "Landroid/view/Surface;", "surface", "destroySurfaceWithSurface", "destroyRenderThread", "exit", "wait", "surfaceCreated", "surfaceChanged", "enableOverlay", "", "step", "extendCanvas", "needSync", "rolling", "terminateTouchPattern", "rollStart", "rollEnd", "stylus", "setStylus", "getOnlyStylus", "fingerZoom", "setFingerZoom", "", "status", "appOffsetMs", "sfOffsetMs", "requestVrrVsyncOffset", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "touchEventSound$paint_release", "(Landroid/view/MotionEvent;)V", "touchEventSound", "touchEvent$paint_release", "touchEvent", "Lcom/oplusos/vfxsdk/doodleengine/Paint;", MasterWatermarkJsonReader.ElementChild.PAINT, "setPaint", "paintSize", "setPaintSize", "paintRed", "paintGreen", "paintBlue", "setPaintColor", "paintAlpha", "setPaintAlpha", "Lcom/oplusos/vfxsdk/doodleengine/Paint$EraserType;", "type", "eraserSize", "setEraser", "setEraserRadius", "setSelector", "selectorRed", "selectorGreen", "selectorBlue", "setSelectorColor", "width", "height", "setCaptureSize", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$LassoOperation;", OpMergeEffect.EFFECT_NAME, "setSelectorOperation", IndexProtocol.METHOD_CLEAR, "undo", "redo", "soundSwitch", "dy", "dx", "moveBy", "Landroid/graphics/Bitmap;", "bitmap", "setBackground", "", "imagePath", "", MeicamBackgroundStoryboard.JSON_TYPE_NAME, "savePreview", "saveDrawings", "screenShootWidth", "screenShootHeight", "Landroid/graphics/Rect;", "initRect", "saveRelativeCanvasInfo", "getRelativeCanvasBitmap", "dataPath", "maxFileSize", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$FileCode;", "save", "load", "reset", "invalidate$paint_release", "()V", "invalidate", "", "values", "initCanvas", "setPaintViewSize", "x", "y", "scale", "initContent", "updateDisplayRect", "updateContent", "setImageSize", "setMinScale", "setMaxScale", "size", "drawSizePoint", "refreshScreen", "readCanvasData", "getCanvasBitmap", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$d;", "listener", "addListener", "removeListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$f;", "setScrollListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$e;", "setSaveListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$g;", "setZoomListener", "theme", "setDarkTheme", "Lkotlin/UInt;", "windowSize", StoryBoardUtils.VALUE_RADIUS, "setSmoothFilterInfo-qim9Vi0", "(IF)V", "setSmoothFilterInfo", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$b;", "setLifeCycleListener", "onLoaded", "onAddedNode", "onUndid", "onRedone", "onMenuChanged", "onAdsorption", "onScrollScale", "onScrollStart", "onScrollEnd", "onScrollRestricted", "onLeaped", "code", "onCanvasExtended", "onZoomStart", "onZooming", "bgScale", "canvasScale", "onZoomEnd", "onSelectorCopied", "onSelectorCut", "onSelectorDeleted", "onSelectorPaste", "onSelectorSaved", "onSaved", "onDataTruncation", "onPreviewSaved", "onCreateBackGroundError", "pages", "onDrawingsSaved", "onImageGenerate", "onGenerateRelativeImage", "onGeometryStrokeChecked", "onUncheckGeometryStroke", "onTouchDownOutOfCanvas", "onShapeRegulared", "onSurfaceRendered", "getCurrentPaint", "isEnable", "setUnlimitedScale", "enableVectorDraw", "setVectorDraw", "page", "enableBDE", "setDrawablePages", "enable", "showCanvasBounds", "hasWindowFocus", "windowFocusChanged", "enableVibration", "enableShapeRegular", "releasePencilManager", "cost", "trackColorPickerUseTime", "startFunctionVibration", "upLoadDataInRealTime", "Landroid/content/Context;", "context", "checkActionIsSupport", "finger", "value", "getTouchEvent", "pos", "getTouchHistoryEvent", "Landroid/os/IBinder;", "getVrrService", TrackHelper.KEY_ACTION_NAME, "startORMS", "setImageViewTrans", "mNativeHandle", "J", "Lcom/oplusos/vfxsdk/doodleengine/stylus/StylusManager;", "mStyleManager", "Lcom/oplusos/vfxsdk/doodleengine/stylus/StylusManager;", "mPaint", "Lcom/oplusos/vfxsdk/doodleengine/Paint;", "mEraserSize", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance$Operation;", "mCurrentStatus", "Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance$Operation;", "mTouching", "Z", "mScrollListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$f;", "mSaveListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$e;", "mZoomListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$g;", "", "mPaintViewListener", "Ljava/util/List;", "mLifeCycleListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$b;", "mIsStylus", "mOnlyStylus", "mPoints", "[F", "mPreviousTime", "Lcom/oplus/orms/OplusResourceManager;", "mOrmsManager", "Lcom/oplus/orms/OplusResourceManager;", "mOrmHandle", "Ljava/lang/Long;", "Lcom/oplus/osense/OsenseResClient;", "mOsenseClient", "Lcom/oplus/osense/OsenseResClient;", "mOsenseHandle", "Lcom/oplus/aiunit/vision/jkb;", "mLatencyReduceUtils", "Lcom/oplus/aiunit/vision/jkb;", "mContext", "Landroid/content/Context;", "Landroid/content/res/AssetManager;", "mAssetManager", "Landroid/content/res/AssetManager;", "mCaptureWidth", "I", "mCaptureHeight", "mCaptureBitmap", "Landroid/graphics/Bitmap;", "mCanvasBitmap", "mRelativeCanvasBitmap", "mRelativeCanvasWidth", "mRelativeCanvasHeight", "mPreviewImagePath", "Ljava/lang/String;", "mDrawingsPath", "mPreviewBackground", "mDrawingBackground", "mInitialized", "Lcom/oplus/aiunit/vision/gmm;", "mTrackEngine", "Lcom/oplus/aiunit/vision/gmm;", "mRefreshRate", "Lcom/oplus/aiunit/vision/km5;", "mDisplayUtils", "Lcom/oplus/aiunit/vision/km5;", "mTouchPointerDown", "mImageWidth", "mImageHeight", "mTx", "mTy", "mCurScale", "mMinScale", "mMaxScale", "mPointIdx", "Ljava/util/Timer;", "mShapeRegularTimer", "Ljava/util/Timer;", "mVibrationTypeChanged", "Lcom/oplusos/vfxsdk/doodleengine/stylus/StylusManager$VibrationType;", "mVibrationType", "Lcom/oplusos/vfxsdk/doodleengine/stylus/StylusManager$VibrationType;", "mCanvasType", "mStartTime", "mEnableShapeRegular", "mUploadDataRealTime", "mDarkTheme", "getUndoStatus", "()Z", "undoStatus", "getRedoStatus", "redoStatus", "isChanged", "isStrokeEmpty", "getPaintHeight", "()I", "paintHeight", "getMaxPaintHeight", "maxPaintHeight", "getCanvaHeight", "canvaHeight", "getDiaplayHeight", "diaplayHeight", "getTopBlank", "()F", "setTopBlank", "(F)V", "topBlank", "getContentOffsetX", "contentOffsetX", "getContentOffsetY", "contentOffsetY", "getContentScale", "contentScale", "getLoadedStatus", "()Lcom/oplusos/vfxsdk/doodleengine/PaintView$FileCode;", "loadedStatus", "getSavedStatus", "savedStatus", "getPaintFileSize", "()J", "paintFileSize", "getMenuType", "menuType", "getMenuPositionX", "menuPositionX", "getMenuPositionY", "menuPositionY", "getMenuRotateValue", "menuRotateValue", "getMenuWidthValue", "menuWidthValue", "getMenuHeightValue", "menuHeightValue", "getRotateIconPositionX", "rotateIconPositionX", "getRotateIconPositionY", "rotateIconPositionY", "<init>", "(Landroid/content/Context;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "Operation", "SelectionStatus", "ShapeType", "paint_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPaintInstance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaintInstance.kt\ncom/oplusos/vfxsdk/doodleengine/util/PaintInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1382:1\n1#2:1383\n*E\n"})
/* loaded from: classes4.dex */
public final class PaintInstance {
    private static final String ACTION_TURN_TO_STYLUS_SETTINGS;
    public static final a Companion = new a();
    private static final int POINT_COUNT;
    private static final String TAG;
    private static final String VERSION;
    private AssetManager mAssetManager;
    private Bitmap mCanvasBitmap;
    private int mCanvasType;
    private Bitmap mCaptureBitmap;
    private int mCaptureHeight;
    private int mCaptureWidth;
    private Context mContext;
    private boolean mDarkTheme;
    private km5 mDisplayUtils;
    private long mDrawingBackground;
    private String mDrawingsPath;
    private float mEraserSize;
    private int mImageHeight;
    private int mImageWidth;
    private boolean mInitialized;
    private boolean mIsStylus;
    private jkb mLatencyReduceUtils;
    private PaintView.b mLifeCycleListener;
    private long mNativeHandle;
    private boolean mOnlyStylus;
    private OplusResourceManager mOrmsManager;
    private OsenseResClient mOsenseClient;
    private int mPointIdx;
    private long mPreviewBackground;
    private String mPreviewImagePath;
    private long mPreviousTime;
    private float mRefreshRate;
    private Bitmap mRelativeCanvasBitmap;
    private int mRelativeCanvasHeight;
    private int mRelativeCanvasWidth;
    private PaintView.e mSaveListener;
    private PaintView.f mScrollListener;
    private Timer mShapeRegularTimer;
    private long mStartTime;
    private StylusManager mStyleManager;
    private boolean mTouchPointerDown;
    private boolean mTouching;
    private gmm mTrackEngine;
    private float mTx;
    private float mTy;
    private boolean mUploadDataRealTime;
    private boolean mVibrationTypeChanged;
    private PaintView.g mZoomListener;
    private final Paint mPaint = new Paint(Paint.Type.PENCIL, Paint.Stroke.TYPE3.ordinal(), 0.0f, 0.0f, 0.0f, 1.0f);
    private Operation mCurrentStatus = Operation.PENCIL;
    private final List<PaintView.d> mPaintViewListener = new ArrayList();
    private final float[] mPoints = new float[120];
    private Long mOrmHandle = 0L;
    private Long mOsenseHandle = 0L;
    private float mCurScale = 1.0f;
    private float mMinScale = 1.0f;
    private float mMaxScale = 6.0f;
    private StylusManager.VibrationType mVibrationType = StylusManager.VibrationType.NONE;
    private boolean mEnableShapeRegular = true;

    /* compiled from: PaintInstance.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance$Operation;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "PENCIL", "MARK", "BALLPEN", "PEN", "CRAYON", "BRUSH", "GEOMETRY", "PointErase", "LineErase", "PixelErase", "Selection", "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public enum Operation {
        PENCIL,
        MARK,
        BALLPEN,
        PEN,
        CRAYON,
        BRUSH,
        GEOMETRY,
        PointErase,
        LineErase,
        PixelErase,
        Selection;
        
        public static final a Companion = new a();

        /* compiled from: PaintInstance.kt */
        /* loaded from: classes4.dex */
        public static final class a {
        }
    }

    /* compiled from: PaintInstance.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance$SelectionStatus;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "Invalid", "Selected", "Cut", "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public enum SelectionStatus {
        Invalid,
        Selected,
        Cut;
        
        public static final a Companion = new a();

        /* compiled from: PaintInstance.kt */
        /* loaded from: classes4.dex */
        public static final class a {
        }
    }

    /* compiled from: PaintInstance.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance$ShapeType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "NONE_SHAPE", "LINE_SHAPE", "CURVE_SHAPE", "CIRCLE_SHAPE", "TRIANGLE_SHAPE", "RECTANGLE_SHAPE", "HEART_SHAPE", "PENTAGON_SHAPE", "STAR_SHAPE", "CLOUD_SHAPE", "SHAPE_NUMBER", "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public enum ShapeType {
        NONE_SHAPE,
        LINE_SHAPE,
        CURVE_SHAPE,
        CIRCLE_SHAPE,
        TRIANGLE_SHAPE,
        RECTANGLE_SHAPE,
        HEART_SHAPE,
        PENTAGON_SHAPE,
        STAR_SHAPE,
        CLOUD_SHAPE,
        SHAPE_NUMBER;
        
        public static final a Companion = new a();

        /* compiled from: PaintInstance.kt */
        /* loaded from: classes4.dex */
        public static final class a {
        }
    }

    /* compiled from: PaintInstance.kt */
    /* loaded from: classes4.dex */
    public static final class a {
    }

    /* compiled from: PaintInstance.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16296a;

        static {
            int[] iArr = new int[Paint.Type.values().length];
            try {
                iArr[Paint.Type.PENCIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Paint.Type.BALLPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Paint.Type.PEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16296a = iArr;
        }
    }

    /* compiled from: PaintInstance.kt */
    /* loaded from: classes4.dex */
    public static final class c extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ PaintInstance f16297a;

        public c(PaintInstance paintInstance) {
            this.f16297a = paintInstance;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            int i = NativePaint.f16295a;
            NativePaint.shapeRegular(this.f16297a.mNativeHandle);
        }
    }

    public PaintInstance(Context context) {
        Log.d(TAG, "PaintInstance constructor: VERSION_5.0.18");
        this.mContext = context;
        if (checkActionIsSupport(context)) {
            Intrinsics.checkNotNull(context);
            StylusManager stylusManager = new StylusManager(context);
            this.mStyleManager = stylusManager;
            stylusManager.start();
        }
        this.mTrackEngine = new gmm();
        Context context2 = this.mContext;
        this.mDisplayUtils = new km5(context2);
        this.mLatencyReduceUtils = new jkb(context2);
    }

    private final boolean checkActionIsSupport(Context context) {
        if (context == null) {
            Log.e(Toolkit.TAG, "checkActionIsSupport input param error!");
            return false;
        }
        try {
            if (new Intent(ACTION_TURN_TO_STYLUS_SETTINGS).resolveActivity(context.getApplicationContext().getPackageManager()) != null) {
                return true;
            }
            return false;
        } catch (Exception e) {
            df1.a(e, new StringBuilder("checkActionIsSupport failed: "), Toolkit.TAG);
            return false;
        }
    }

    private final int getTouchEvent(MotionEvent motionEvent, int i, int i2) {
        int i3;
        if (i2 >= 120) {
            return i2;
        }
        int i4 = i2 + 1;
        this.mPoints[i2] = motionEvent.getX(i);
        int i5 = i4 + 1;
        this.mPoints[i4] = motionEvent.getY(i);
        if (this.mIsStylus) {
            int i6 = i5 + 1;
            this.mPoints[i5] = motionEvent.getPressure(i);
            int i7 = i6 + 1;
            this.mPoints[i6] = motionEvent.getAxisValue(25, i);
            i3 = i7 + 1;
            this.mPoints[i7] = 10.0f;
        } else {
            float[] fArr = this.mPoints;
            int i8 = i5 + 1;
            fArr[i5] = 1.0f;
            int i9 = i8 + 1;
            fArr[i8] = 0.0f;
            i3 = i9 + 1;
            fArr[i9] = 10.0f;
        }
        int i10 = i3 + 1;
        this.mPoints[i3] = (float) (motionEvent.getEventTime() - this.mPreviousTime);
        return i10;
    }

    private final int getTouchHistoryEvent(MotionEvent motionEvent, int i, int i2) {
        int i3;
        if (i2 >= 120) {
            return i2;
        }
        int i4 = i2 + 1;
        this.mPoints[i2] = motionEvent.getHistoricalX(i);
        int i5 = i4 + 1;
        this.mPoints[i4] = motionEvent.getHistoricalY(i);
        if (this.mIsStylus) {
            int i6 = i5 + 1;
            this.mPoints[i5] = motionEvent.getHistoricalPressure(i);
            int i7 = i6 + 1;
            this.mPoints[i6] = motionEvent.getHistoricalAxisValue(25, i);
            i3 = i7 + 1;
            this.mPoints[i7] = motionEvent.getHistoricalOrientation(i);
        } else {
            float[] fArr = this.mPoints;
            int i8 = i5 + 1;
            fArr[i5] = 1.0f;
            int i9 = i8 + 1;
            fArr[i8] = 0.0f;
            i3 = i9 + 1;
            fArr[i9] = 10.0f;
        }
        int i10 = i3 + 1;
        this.mPoints[i3] = (float) (motionEvent.getHistoricalEventTime(i) - this.mPreviousTime);
        return i10;
    }

    @SuppressLint({"PrivateApi"})
    private final IBinder getVrrService() {
        IBinder iBinder;
        NoSuchMethodException e;
        ClassNotFoundException e2;
        IllegalAccessException e3;
        InvocationTargetException e4;
        try {
            iBinder = (IBinder) Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "oplus_vrr_service");
            if (iBinder != null) {
                try {
                    Log.i(TAG, "reflect ServiceManager method success.");
                } catch (ClassNotFoundException e5) {
                    e2 = e5;
                    e2.printStackTrace();
                    Log.w(TAG, "reflect ServiceManager method error: " + e2);
                    return iBinder;
                } catch (IllegalAccessException e6) {
                    e3 = e6;
                    e3.printStackTrace();
                    Log.w(TAG, "reflect ServiceManager method error: " + e3);
                    return iBinder;
                } catch (NoSuchMethodException e7) {
                    e = e7;
                    e.printStackTrace();
                    Log.w(TAG, "reflect ServiceManager method error: " + e);
                    return iBinder;
                } catch (InvocationTargetException e8) {
                    e4 = e8;
                    e4.printStackTrace();
                    Log.w(TAG, "reflect ServiceManager method error: " + e4);
                    return iBinder;
                }
            }
        } catch (ClassNotFoundException e9) {
            iBinder = null;
            e2 = e9;
        } catch (IllegalAccessException e10) {
            iBinder = null;
            e3 = e10;
        } catch (NoSuchMethodException e11) {
            iBinder = null;
            e = e11;
        } catch (InvocationTargetException e12) {
            iBinder = null;
            e4 = e12;
        }
        return iBinder;
    }

    public static /* synthetic */ void initRenderThread$default(PaintInstance paintInstance, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        paintInstance.initRenderThread(z);
    }

    public static /* synthetic */ void rollStart$default(PaintInstance paintInstance, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        paintInstance.rollStart(z);
    }

    public static /* synthetic */ void rolling$default(PaintInstance paintInstance, float f, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        paintInstance.rolling(f, z, z2);
    }

    private final void setImageViewTrans(float[] fArr) {
        this.mCurScale = fArr[0];
        this.mTx = fArr[2];
        this.mTy = fArr[5];
    }

    private final void startORMS(int i) {
        Long l;
        if (i == 0) {
            try {
                try {
                    if (this.mOsenseClient == null) {
                        this.mOsenseClient = OsenseResClient.get(PaintInstance.class);
                    }
                    OsenseResClient osenseResClient = this.mOsenseClient;
                    if (osenseResClient != null) {
                        osenseResClient.osenseSetSceneAction(new OsenseSaRequest("", "OSENSE_ACTION_STYLUS_OPERATE", 10000));
                    }
                    Log.i(TAG, "OSense SetSceneAction OSENSE_ACTION_STYLUS_OPERATE");
                } catch (Exception unused) {
                    Log.e(TAG, "ORMS Exception");
                } catch (NoClassDefFoundError unused2) {
                    Log.e(TAG, "ORMS NoClassDefFoundError Exception");
                }
            } catch (Exception unused3) {
                Log.e(TAG, "Osense Exception");
            } catch (NoClassDefFoundError unused4) {
                OplusResourceManager instance = OplusResourceManager.getInstance(PaintInstance.class);
                this.mOrmsManager = instance;
                if (instance != null) {
                    l = Long.valueOf(instance.ormsSetSceneAction(new OrmsSaParam("", "ORMS_ACTION_STYLUS_OPERATE", 10000)));
                } else {
                    l = null;
                }
                this.mOrmHandle = l;
                Log.i(TAG, "Orms SetSceneAction ORMS_ACTION_STYLUS_OPERATE");
            }
        } else if (1 == i || 3 == i) {
            OsenseResClient osenseResClient2 = this.mOsenseClient;
            if (osenseResClient2 != null) {
                if (osenseResClient2 != null) {
                    Long l2 = this.mOsenseHandle;
                    Intrinsics.checkNotNull(l2);
                    osenseResClient2.osenseClrSceneAction(l2.longValue());
                }
                Log.i(TAG, "OSense clsSceneAction OSENSE_ACTION_STYLUS_OPERATE");
                return;
            }
            OplusResourceManager oplusResourceManager = this.mOrmsManager;
            if (oplusResourceManager != null && oplusResourceManager != null) {
                Long l3 = this.mOrmHandle;
                Intrinsics.checkNotNull(l3);
                oplusResourceManager.ormsClrSceneAction(l3.longValue());
            }
        }
    }

    public static /* synthetic */ void surfaceChanged$default(PaintInstance paintInstance, Surface surface, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paintInstance.surfaceChanged(surface, z);
    }

    public static /* synthetic */ void surfaceCreated$default(PaintInstance paintInstance, Surface surface, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        paintInstance.surfaceCreated(surface, z);
    }

    public final void addListener(PaintView.d dVar) {
        if (dVar != null) {
            synchronized (this) {
                this.mPaintViewListener.add(dVar);
            }
        }
    }

    public final void clear() {
        if (!this.mTouching) {
            int i = NativePaint.f16295a;
            NativePaint.clear(this.mNativeHandle);
            gmm gmm = this.mTrackEngine;
            if (gmm != null) {
                gmm.a(EraserType.ClearEraser);
            }
        }
        Log.d(TAG, "Clear");
    }

    public final void destroyRenderThread() {
        int i = NativePaint.f16295a;
        NativePaint.destroyRenderThread(this.mNativeHandle);
    }

    public final void destroySurface() {
        int i = NativePaint.f16295a;
        NativePaint.surfaceDestroyed(this.mNativeHandle);
    }

    public final void destroySurfaceWithSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        int i = NativePaint.f16295a;
        NativePaint.surfaceDestroyedWithSurface(this.mNativeHandle, surface);
    }

    public final void drawSizePoint(float f) {
        int i = NativePaint.f16295a;
        NativePaint.drawSizePoint(this.mNativeHandle, f);
    }

    public final void enableOverlay() {
        int i = NativePaint.f16295a;
        NativePaint.enableOverlay(this.mNativeHandle);
    }

    public final void enableShapeRegular(boolean z) {
        this.mEnableShapeRegular = z;
    }

    public final void enableVibration() {
        Context context = this.mContext;
        if (context != null && this.mStyleManager != null) {
            Intrinsics.checkNotNullParameter(context, "ctx");
            Log.d("PAINT:StylusManager", "enableVibration");
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "ctx.applicationContext");
            if (!StylusManager.E) {
                try {
                    PencilManager pencilManager = PencilManager.h;
                    StylusManager.a aVar = StylusManager.Q;
                    pencilManager.getClass();
                    if (applicationContext != null) {
                        Log.d("PencilManager", "init");
                        pencilManager.d = applicationContext;
                        pencilManager.f15930a = aVar;
                        Intent intent = new Intent("com.oplus.ipemanager.ACTION.PENCIL_SDK");
                        intent.setPackage("com.oplus.ipemanager");
                        applicationContext.bindService(intent, pencilManager.f, 1);
                    }
                } catch (SecurityException e) {
                    Log.e("PAINT:StylusManager", "init pencilManager failed:" + e.getMessage());
                }
                String c2 = AppFeatureProviderUtils.c(applicationContext.getContentResolver(), "com.oplus.ipemanager.support_devices");
                Log.d("PAINT:StylusManager", "initPencilManager: result = ".concat(c2));
                if (c2.equals("OPPO Pen")) {
                    StylusManager.F = true;
                    Log.d("PAINT:StylusManager", "support feedback vibration on fold device");
                }
            }
            new CrashHandler(CrashHandler.TaskType.VIBRATION);
        }
    }

    public final void exit() {
        v61.c(new StringBuilder("destroy instance mNativeHandle: "), this.mNativeHandle, TAG);
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null) {
            VelocityTracker velocityTracker = stylusManager.f;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
            VelocityTracker velocityTracker2 = stylusManager.f;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            stylusManager.f = null;
            stylusManager.a();
            Message message = new Message();
            message.what = StylusManager.EventType.Exit.ordinal();
            Handler handler = stylusManager.z;
            if (handler != null) {
                handler.sendMessage(message);
            }
            stylusManager.f16255a = null;
            stylusManager.b = null;
            Log.d("PAINT:StylusManager", "stylusManager destroyed");
        }
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            Context context = gmm.e;
            if (context == null) {
                Log.e("PAINT:TrackEngine", "mContext is null");
            } else {
                Intrinsics.checkNotNull(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("DoodleEngineDCS", 0);
                gmm.c = sharedPreferences;
                if (sharedPreferences == null) {
                    Log.e("PAINT:TrackEngine", "SharedPreferences is null");
                } else {
                    Intrinsics.checkNotNull(sharedPreferences);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    gmm.d = edit;
                    if (edit == null) {
                        Log.e("PAINT:TrackEngine", "SharedPreferences or editor is null");
                    } else {
                        try {
                            gmm.b();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        int i = NativePaint.f16295a;
        NativePaint.exit(this.mNativeHandle);
        this.mNativeHandle = 0;
        this.mContext = null;
        this.mAssetManager = null;
    }

    public final void extendCanvas(float f) {
        int i = NativePaint.f16295a;
        NativePaint.extendCanvas(this.mNativeHandle, f);
    }

    public final int getCanvaHeight() {
        int i = NativePaint.f16295a;
        return NativePaint.getCanvasHeight(this.mNativeHandle);
    }

    public final Bitmap getCanvasBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(this.mImageWidth, this.mImageHeight, Bitmap.Config.ARGB_8888);
        this.mCanvasBitmap = createBitmap;
        int i = NativePaint.f16295a;
        long j = this.mNativeHandle;
        Intrinsics.checkNotNull(createBitmap);
        NativePaint.getCanvasBitmap(j, createBitmap);
        if (this.mCanvasBitmap == null) {
            Log.e(TAG, "mCanvasBitmap is Empty");
        }
        return this.mCanvasBitmap;
    }

    public final float getContentOffsetX() {
        int i = NativePaint.f16295a;
        return NativePaint.getContentOffsetX(this.mNativeHandle);
    }

    public final float getContentOffsetY() {
        int i = NativePaint.f16295a;
        return NativePaint.getContentOffsetY(this.mNativeHandle);
    }

    public final float getContentScale() {
        int i = NativePaint.f16295a;
        return NativePaint.getContentScale(this.mNativeHandle);
    }

    public final Paint getCurrentPaint() {
        Paint paint = new Paint();
        paint.setValue(this.mPaint);
        return paint;
    }

    public final int getDiaplayHeight() {
        int i = NativePaint.f16295a;
        return NativePaint.getDisplayHeight(this.mNativeHandle);
    }

    public final PaintView.FileCode getLoadedStatus() {
        PaintView.FileCode.a aVar = PaintView.FileCode.Companion;
        int i = NativePaint.f16295a;
        int loadedStatus = NativePaint.getLoadedStatus(this.mNativeHandle);
        aVar.getClass();
        return PaintView.FileCode.a.a(loadedStatus);
    }

    public final int getMaxPaintHeight() {
        int i = NativePaint.f16295a;
        return NativePaint.getMaxPaintHeight(this.mNativeHandle);
    }

    public final int getMenuHeightValue() {
        int i = NativePaint.f16295a;
        return (int) NativePaint.menuHeightValue(this.mNativeHandle);
    }

    public final float getMenuPositionX() {
        int i = NativePaint.f16295a;
        return NativePaint.menuPositionX(this.mNativeHandle);
    }

    public final float getMenuPositionY() {
        int i = NativePaint.f16295a;
        return NativePaint.menuPositionY(this.mNativeHandle);
    }

    public final int getMenuRotateValue() {
        int i = NativePaint.f16295a;
        return (int) NativePaint.menuRotateValue(this.mNativeHandle);
    }

    public final int getMenuType() {
        int i = NativePaint.f16295a;
        return NativePaint.menuType(this.mNativeHandle);
    }

    public final int getMenuWidthValue() {
        int i = NativePaint.f16295a;
        return (int) NativePaint.menuWidthValue(this.mNativeHandle);
    }

    public final boolean getOnlyStylus() {
        return this.mOnlyStylus;
    }

    public final long getPaintFileSize() {
        int i = NativePaint.f16295a;
        return NativePaint.getPaintFileSize(this.mNativeHandle);
    }

    public final int getPaintHeight() {
        int i = NativePaint.f16295a;
        return NativePaint.getPaintHeight(this.mNativeHandle);
    }

    public final boolean getRedoStatus() {
        int i = NativePaint.f16295a;
        return NativePaint.getRedoStatus(this.mNativeHandle);
    }

    public final Bitmap getRelativeCanvasBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(this.mRelativeCanvasWidth, this.mRelativeCanvasHeight, Bitmap.Config.ARGB_8888);
        this.mRelativeCanvasBitmap = createBitmap;
        int i = NativePaint.f16295a;
        long j = this.mNativeHandle;
        Intrinsics.checkNotNull(createBitmap);
        NativePaint.getRelativeCanvasBitmap(j, createBitmap);
        if (this.mRelativeCanvasBitmap == null) {
            Log.e(TAG, "mRelativeCanvasBitmap is Empty");
        }
        return this.mRelativeCanvasBitmap;
    }

    public final float getRotateIconPositionX() {
        int i = NativePaint.f16295a;
        return NativePaint.rotateIconPositionX(this.mNativeHandle);
    }

    public final float getRotateIconPositionY() {
        int i = NativePaint.f16295a;
        return NativePaint.rotateIconPositionY(this.mNativeHandle);
    }

    public final PaintView.FileCode getSavedStatus() {
        PaintView.FileCode.a aVar = PaintView.FileCode.Companion;
        int i = NativePaint.f16295a;
        int savedStatus = NativePaint.getSavedStatus(this.mNativeHandle);
        aVar.getClass();
        return PaintView.FileCode.a.a(savedStatus);
    }

    public final float getTopBlank() {
        int i = NativePaint.f16295a;
        return NativePaint.getTopBlank(this.mNativeHandle);
    }

    public final boolean getUndoStatus() {
        int i = NativePaint.f16295a;
        return NativePaint.getUndoStatus(this.mNativeHandle);
    }

    public final void initCanvas(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "values");
        setImageViewTrans(fArr);
        int i = NativePaint.f16295a;
        NativePaint.setMinScaleFactor(this.mNativeHandle, this.mMinScale);
        NativePaint.setMaxScaleFactor(this.mNativeHandle, this.mMaxScale);
        NativePaint.setCanvasRect(this.mNativeHandle, this.mImageWidth, this.mImageHeight);
        NativePaint.initImageViewTrans(this.mNativeHandle, this.mTx, this.mTy, this.mCurScale);
    }

    public final void initContent(float f, float f2, float f3) {
        int i = NativePaint.f16295a;
        NativePaint.initContentTrans(this.mNativeHandle, f, f2, f3);
    }

    public final void initRenderThread(boolean z) {
        Context context = this.mContext;
        if (context == null) {
            Log.e(TAG, "initRenderThread, context is null, do nothing");
            return;
        }
        Intrinsics.checkNotNull(context);
        AssetManager assets = context.getAssets();
        this.mAssetManager = assets;
        if (assets == null) {
            Log.e(TAG, "initRenderThread, AssetsManager is null, do nothing");
            return;
        }
        km5 km5 = this.mDisplayUtils;
        Intrinsics.checkNotNull(km5);
        km5.a();
        Context context2 = this.mContext;
        Intrinsics.checkNotNull(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        Context context3 = this.mContext;
        Intrinsics.checkNotNull(context3);
        float f2 = context3.getResources().getDisplayMetrics().xdpi;
        Context context4 = this.mContext;
        Intrinsics.checkNotNull(context4);
        float f3 = context4.getResources().getDisplayMetrics().ydpi;
        int i = NativePaint.f16295a;
        long j = this.mNativeHandle;
        AssetManager assetManager = this.mAssetManager;
        Intrinsics.checkNotNull(assetManager);
        Context context5 = this.mContext;
        Intrinsics.checkNotNull(context5);
        String absolutePath = context5.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "mContext!!.filesDir.absolutePath");
        km5 km52 = this.mDisplayUtils;
        Intrinsics.checkNotNull(km52);
        int i2 = km52.d;
        km5 km53 = this.mDisplayUtils;
        Intrinsics.checkNotNull(km53);
        int i3 = km53.e;
        km5 km54 = this.mDisplayUtils;
        Intrinsics.checkNotNull(km54);
        long initRenderThread = NativePaint.initRenderThread(j, this, assetManager, absolutePath, i2, i3, f, f2, f3, km54.f, this.mImageWidth, this.mImageHeight, this.mCanvasType, z);
        this.mNativeHandle = initRenderThread;
        NativePaint.setDarkTheme(initRenderThread, this.mDarkTheme);
        if (this.mNativeHandle != 0) {
            this.mInitialized = true;
            gmm gmm = this.mTrackEngine;
            if (gmm != null) {
                gmm.j = System.currentTimeMillis();
            }
            gmm gmm2 = this.mTrackEngine;
            if (gmm2 != null) {
                Context context6 = this.mContext;
                Intrinsics.checkNotNull(context6);
                Context applicationContext = context6.getApplicationContext();
                if (gmm2.e == null) {
                    gmm2.e = applicationContext;
                }
            }
            gmm gmm3 = this.mTrackEngine;
            if (gmm3 != null) {
                gmm3.f = this.mNativeHandle;
            }
        }
        NativePaint.setOnlyStylusDrawing(this.mNativeHandle, this.mOnlyStylus);
        StringBuilder sb = new StringBuilder("initRenderThread, instance: ");
        sb.append(hashCode());
        sb.append(", native: ");
        v61.c(sb, this.mNativeHandle, TAG);
    }

    public final void invalidate$paint_release() {
        int i = NativePaint.f16295a;
        NativePaint.invalidate(this.mNativeHandle);
    }

    public final boolean isChanged() {
        int i = NativePaint.f16295a;
        return NativePaint.isChanged(this.mNativeHandle);
    }

    public final boolean isStrokeEmpty() {
        int i = NativePaint.f16295a;
        return NativePaint.isStrokeEmpty(this.mNativeHandle);
    }

    public final PaintView.FileCode load(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "dataPath");
        Log.d(TAG, "load, Request Load, imagePath: " + str + ", dataPath: " + str2);
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            gmm.k = System.currentTimeMillis();
        }
        PaintView.FileCode.a aVar = PaintView.FileCode.Companion;
        int i = NativePaint.f16295a;
        int load = NativePaint.load(this.mNativeHandle, str, str2);
        aVar.getClass();
        return PaintView.FileCode.a.a(load);
    }

    public final void moveBy(float f, float f2) {
        if (!this.mTouching) {
            int i = NativePaint.f16295a;
            NativePaint.moveBy(this.mNativeHandle, f, f2);
            return;
        }
        Log.e(TAG, "error moveby, is touching or not intialized");
    }

    public final void onAddedNode() {
        Log.d(TAG, "onAddedNode, mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).l();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onAdsorption() {
        Log.d(TAG, "onAdsorption, mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).f();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onCanvasExtended(int i, float f) {
        Log.d(TAG, "onCanvasExtended, mPaintViewListener.size(): " + this.mPaintViewListener.size() + ", code: " + PaintView.CanvasExtendType.values()[i] + ", + dy: " + f);
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.mPaintViewListener.get(i2).j(PaintView.CanvasExtendType.values()[i]);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onCreateBackGroundError(int i) {
        zr2.c("onCreateBackGroundError, code: ", i, TAG);
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.mPaintViewListener.get(i2).p();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onDataTruncation() {
        Log.d(TAG, "onDataTruncation");
    }

    public final void onDrawingsSaved(int i, int i2) {
        Log.d(TAG, "onDrawingsSaved, code: " + i + ", page count: " + i2);
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(this.mDrawingsPath + '_' + i3 + ".png");
        }
    }

    public final void onGenerateRelativeImage() {
        Log.d(TAG, "onGenerateRelativeImage");
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).e();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onGeometryStrokeChecked() {
        StylusManager stylusManager;
        Log.d(TAG, "onGeometryStrokeChecked");
        Operation operation = this.mCurrentStatus;
        if (operation == Operation.PENCIL) {
            StylusManager stylusManager2 = this.mStyleManager;
            if (stylusManager2 != null) {
                stylusManager2.k(0.0f, false);
            }
            StylusManager stylusManager3 = this.mStyleManager;
            if (stylusManager3 != null) {
                stylusManager3.h(true);
            }
        } else if ((operation == Operation.BALLPEN || operation == Operation.PEN) && (stylusManager = this.mStyleManager) != null) {
            stylusManager.h(true);
        }
    }

    public final void onImageGenerate() {
        Log.d(TAG, "onImageGenerate");
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).m();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onLeaped(float f, float f2, float f3, float f4, float f5) {
        Log.d(TAG, "onLeaped, mScrollListener == null");
    }

    public final void onLoaded() {
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            gmm.l = System.currentTimeMillis();
        }
        Log.d(TAG, "onLoaded, mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).a();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onMenuChanged() {
        Log.d(TAG, "onMenuChanged, mPaintViewListener.size(): " + this.mPaintViewListener.size() + ", menu type: " + PaintView.MenuType.values()[getMenuType()]);
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).i(PaintView.MenuType.values()[getMenuType()]);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onPreviewSaved(int i) {
        zr2.c("onPreviewSaved, code: ", i, TAG);
    }

    public final void onRedone() {
        Log.d(TAG, "onRedone, mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).b();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onSaved() {
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            gmm.n = System.currentTimeMillis();
        }
        Log.d(TAG, "onSaved");
    }

    public final void onScrollEnd() {
        Log.d(TAG, "onScrollEnd, mScrollListener == null");
    }

    public final void onScrollRestricted() {
        Log.d(TAG, "onScrollRestricted, mScrollListener == null");
    }

    public final void onScrollStart() {
        Log.d(TAG, "onScrollStart, mScrollListener == null");
    }

    public final void onSelectorCopied() {
        Log.d(TAG, "onSelectorCopied,  mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).h(PaintView.LassoOperation.Copy, 0);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onSelectorCut() {
        Log.d(TAG, "onSelectorCut,  mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).h(PaintView.LassoOperation.Cut, 0);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onSelectorDeleted() {
        Log.d(TAG, "onSelectorDeleted,  mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).h(PaintView.LassoOperation.Delete, 0);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onSelectorPaste() {
        Log.d(TAG, "onSelectorPaste,  mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).h(PaintView.LassoOperation.Paste, 0);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0036, code lost:
        if (r1.getHeight() != r12.mCaptureHeight) goto L_0x0038;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x018d  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onSelectorSaved(int r13) {
        /*
        // Method dump skipped, instructions count: 472
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.util.PaintInstance.onSelectorSaved(int):void");
    }

    public final void onShapeRegulared(int i) {
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            ShapeType.Companion.getClass();
            ShapeType shapeType = ShapeType.values()[RangesKt.coerceAtMost(ShapeType.SHAPE_NUMBER.ordinal(), RangesKt.coerceAtLeast(i, 0))];
            Intrinsics.checkNotNullParameter(shapeType, "type");
            switch (gmm.a.d[shapeType.ordinal()]) {
                case 1:
                    gmm.H++;
                    break;
                case 2:
                    gmm.I++;
                    break;
                case 3:
                    gmm.J++;
                    break;
                case 4:
                    gmm.K++;
                    break;
                case 5:
                    gmm.L++;
                    break;
                case 6:
                    gmm.M++;
                    break;
                case 7:
                    gmm.N++;
                    break;
            }
            Log.d("PAINT:TrackEngine", "trackShapeInfo-type: " + shapeType);
        }
    }

    public final void onSurfaceRendered() {
        Log.d(TAG, "onSurfaceRendered");
    }

    public final void onTouchDownOutOfCanvas() {
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null && stylusManager.d) {
            stylusManager.j = true;
        }
    }

    public final void onUncheckGeometryStroke() {
        StylusManager stylusManager;
        Log.d(TAG, "onUncheckGeometryStroke");
        Operation operation = this.mCurrentStatus;
        if (operation == Operation.PENCIL) {
            StylusManager stylusManager2 = this.mStyleManager;
            if (stylusManager2 != null) {
                stylusManager2.k(this.mPaint.getMSize(), true);
            }
            StylusManager stylusManager3 = this.mStyleManager;
            if (stylusManager3 != null) {
                SoundPool soundPool = null;
                if (stylusManager3.h > 0) {
                    SoundPool soundPool2 = stylusManager3.e;
                    if (soundPool2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                        soundPool2 = null;
                    }
                    soundPool2.setVolume(stylusManager3.h, 0.0f, 0.0f);
                }
                SoundPool soundPool3 = stylusManager3.e;
                if (soundPool3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                } else {
                    soundPool = soundPool3;
                }
                soundPool.resume(stylusManager3.h);
                stylusManager3.i = true;
            }
            StylusManager stylusManager4 = this.mStyleManager;
            if (stylusManager4 != null) {
                stylusManager4.h(false);
            }
        } else if ((operation == Operation.BALLPEN || operation == Operation.PEN) && (stylusManager = this.mStyleManager) != null) {
            stylusManager.h(false);
        }
    }

    public final void onUndid() {
        Log.d(TAG, "onUndid, mPaintViewListener.size(): " + this.mPaintViewListener.size());
        synchronized (this) {
            int size = this.mPaintViewListener.size();
            for (int i = 0; i < size; i++) {
                this.mPaintViewListener.get(i).g();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void onZoomEnd() {
        PaintView.g gVar = this.mZoomListener;
        if (gVar != null) {
            Intrinsics.checkNotNull(gVar);
            gVar.c();
            Log.d(TAG, "onZoomEnd");
            return;
        }
        Log.d(TAG, "onZoomEnd, mZoomListener == null");
    }

    public final void onZoomStart() {
        PaintView.g gVar = this.mZoomListener;
        if (gVar != null) {
            Intrinsics.checkNotNull(gVar);
            gVar.o();
            Log.d(TAG, "onZoomStart");
            return;
        }
        Log.d(TAG, "onZoomStart, mZoomListener == null");
    }

    public final void onZooming(float f) {
        PaintView.g gVar = this.mZoomListener;
        if (gVar != null) {
            Intrinsics.checkNotNull(gVar);
            gVar.d(0.0f, 0.0f, 1.0f, (int) (f * ((float) 100)));
            Log.d(TAG, "onZooming");
            return;
        }
        Log.d(TAG, "onZooming, mZoomListener == null");
    }

    public final void readCanvasData() {
        int i = NativePaint.f16295a;
        NativePaint.readCanvasData(this.mNativeHandle, this.mImageWidth, this.mImageHeight);
    }

    public final void redo() {
        if (!this.mTouching) {
            int i = NativePaint.f16295a;
            NativePaint.redo(this.mNativeHandle);
        }
        Log.d(TAG, "Redo");
    }

    public final void refreshScreen() {
        int i = NativePaint.f16295a;
        NativePaint.refreshScreen(this.mNativeHandle);
    }

    public final void releaseGlobalRef() {
        int i = NativePaint.f16295a;
        NativePaint.releaseBackGroundGlobalRef(this.mNativeHandle);
    }

    public final void releasePencilManager() {
        if (this.mStyleManager == null) {
            return;
        }
        if (StylusManager.E) {
            PencilManager pencilManager = PencilManager.h;
            pencilManager.getClass();
            Log.d("PencilManager", "release ");
            if (pencilManager.d != null) {
                ISdkAidlInterface iSdkAidlInterface = pencilManager.b;
                if (iSdkAidlInterface != null) {
                    try {
                        iSdkAidlInterface.unsetISdkAidlCallback(pencilManager.g);
                        pencilManager.b.asBinder().unlinkToDeath(pencilManager.c, 0);
                    } catch (RemoteException e) {
                        Log.e("PencilManager", "release, error = " + e);
                    }
                }
                if (pencilManager.e) {
                    pencilManager.d.unbindService(pencilManager.f);
                    pencilManager.e = false;
                    pencilManager.b = null;
                }
                PencilManager.d dVar = pencilManager.f15930a;
                if (dVar != null) {
                    dVar.onReleased();
                }
                pencilManager.d = null;
            }
            Log.d("PAINT:StylusManager", "releasePencilManager Success");
            return;
        }
        Log.e("PAINT:StylusManager", "releasePencilManager() can not reach before init");
    }

    public final void removeListener(PaintView.d dVar) {
        synchronized (this) {
            TypeIntrinsics.asMutableCollection(this.mPaintViewListener).remove(dVar);
        }
    }

    @RequiresApi(29)
    public final void requestVrrVsyncOffset(int i, float f, float f2) {
        String str;
        IBinder vrrService = getVrrService();
        if (vrrService != null) {
            Parcel obtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(obtain, "obtain()");
            Parcel obtain2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(obtain2, "obtain()");
            obtain.writeInterfaceToken("com.oplus.vrr.IOPlusRefreshRate");
            obtain.writeInt(i);
            obtain.writeFloat(f);
            obtain.writeFloat(f2);
            Context context = this.mContext;
            if (context != null) {
                str = context.getOpPackageName();
            } else {
                str = null;
            }
            obtain.writeString(str);
            try {
                vrrService.transact(9, obtain, obtain2, 1);
                Log.w(TAG, "transact oplus_vrr_service service success.");
            } catch (RemoteException e) {
                e.printStackTrace();
                Log.w(TAG, "transact oplus_vrr_service service error: " + e);
            }
        } else {
            Log.w(TAG, "can not get oplus_vrr_service service!");
        }
    }

    public final void reset() {
        if (!this.mTouching) {
            int i = NativePaint.f16295a;
            NativePaint.reset(this.mNativeHandle);
        }
        Log.d(TAG, "reset");
    }

    public final void rollEnd() {
        int i = NativePaint.f16295a;
        NativePaint.rollEnd(this.mNativeHandle);
    }

    public final void rollStart(boolean z) {
        int i = NativePaint.f16295a;
        NativePaint.rollStart(this.mNativeHandle, z);
    }

    public final void rolling(float f, boolean z, boolean z2) {
        int i = NativePaint.f16295a;
        NativePaint.rolling(this.mNativeHandle, f, z, z2);
    }

    public final PaintView.FileCode save(String str, String str2, int i, long j) {
        String str3;
        Intrinsics.checkNotNullParameter(str2, "dataPath");
        StringBuilder sb = new StringBuilder("Request Save, imagePath: ");
        if (str != null) {
            str3 = str.substring(StringsKt__StringsKt.lastIndexOf$default(str, File.separatorChar, 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(str3, "this as java.lang.String).substring(startIndex)");
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append(", dataPath: ");
        String substring = str2.substring(StringsKt__StringsKt.lastIndexOf$default(str2, File.separatorChar, 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
        sb.append(substring);
        sb.append("type: ");
        sb.append(i);
        Log.d(TAG, sb.toString());
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            gmm.m = System.currentTimeMillis();
        }
        PaintView.FileCode.a aVar = PaintView.FileCode.Companion;
        int i2 = NativePaint.f16295a;
        int save = NativePaint.save(this.mNativeHandle, str, str2, i, j);
        aVar.getClass();
        PaintView.FileCode a2 = PaintView.FileCode.a.a(save);
        if (a2 == PaintView.FileCode.InvalidInstance) {
            onSaved();
        }
        return a2;
    }

    public final void saveDrawings(String str, long j) {
        Log.d(TAG, "saveDrawings");
        this.mDrawingsPath = str;
        int i = NativePaint.f16295a;
        long j2 = this.mNativeHandle;
        Intrinsics.checkNotNull(str);
        NativePaint.saveDrawings(j2, str, j);
    }

    public final void savePreview(String str, long j) {
        Log.d(TAG, "savePreview");
        this.mPreviewImagePath = str;
        this.mPreviewBackground = j;
        int i = NativePaint.f16295a;
        long j2 = this.mNativeHandle;
        Intrinsics.checkNotNull(str);
        NativePaint.savePreview(j2, str, j);
    }

    public final void saveRelativeCanvasInfo(int i, int i2, Rect rect, long j) {
        Intrinsics.checkNotNullParameter(rect, "initRect");
        Log.d(TAG, "saveRelativeCanvasBitmap " + i + ", " + i2);
        this.mRelativeCanvasWidth = i;
        this.mRelativeCanvasHeight = i2;
        int i3 = NativePaint.f16295a;
        NativePaint.saveRelativeCanvasInfo(this.mNativeHandle, i, i2, rect.left, rect.bottom, rect.right, rect.top, j);
    }

    public final void setBackground(Bitmap bitmap) {
        int i = NativePaint.f16295a;
        long j = this.mNativeHandle;
        Intrinsics.checkNotNull(bitmap);
        NativePaint.setBackground(j, bitmap);
    }

    public final void setCaptureSize(int i, int i2) {
        Log.d(TAG, "Capture Size, width: " + i + ", height: " + i2);
        this.mCaptureWidth = i;
        this.mCaptureHeight = i2;
    }

    public final void setDarkTheme(boolean z) {
        this.mDarkTheme = z;
        Log.d(TAG, "set dark theme: " + z);
        long j = this.mNativeHandle;
        if (j != 0) {
            int i = NativePaint.f16295a;
            NativePaint.setDarkTheme(j, this.mDarkTheme);
        }
    }

    public final void setDrawablePages(int i, boolean z) {
        if (i < 2 || i > 75) {
            int i2 = NativePaint.f16295a;
            NativePaint.setDrawablePages(this.mNativeHandle, 8, z);
            return;
        }
        int i3 = NativePaint.f16295a;
        NativePaint.setDrawablePages(this.mNativeHandle, i, z);
    }

    public final void setEraser(Paint.EraserType eraserType, float f) {
        float coerceAtMost = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f, 0.0f));
        this.mCurrentStatus = Operation.PointErase;
        this.mEraserSize = coerceAtMost;
        int i = NativePaint.f16295a;
        long j = this.mNativeHandle;
        Intrinsics.checkNotNull(eraserType);
        NativePaint.setEraser(j, eraserType.ordinal(), this.mEraserSize);
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null) {
            stylusManager.k(0.0f, false);
        }
        StylusManager.VibrationType vibrationType = StylusManager.VibrationType.ERASE;
        this.mVibrationType = vibrationType;
        if (this.mTouching) {
            this.mVibrationTypeChanged = true;
        } else {
            StylusManager stylusManager2 = this.mStyleManager;
            if (stylusManager2 != null) {
                stylusManager2.l(vibrationType);
            }
        }
        if (eraserType == Paint.EraserType.POINT) {
            gmm gmm = this.mTrackEngine;
            if (gmm != null) {
                gmm.a(EraserType.PointEraser);
            }
        } else {
            gmm gmm2 = this.mTrackEngine;
            if (gmm2 != null) {
                gmm2.a(EraserType.LineEraser);
            }
        }
        Log.d(TAG, "setEraser, type: " + eraserType + ", mEraserSize: " + this.mEraserSize);
    }

    public final void setEraserRadius(float f) {
        int ordinal = this.mCurrentStatus.ordinal();
        if (ordinal <= Operation.PixelErase.ordinal() && ordinal >= Operation.PointErase.ordinal()) {
            float coerceAtMost = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f, 0.0f));
            this.mEraserSize = coerceAtMost;
            int i = NativePaint.f16295a;
            NativePaint.setSize(this.mNativeHandle, coerceAtMost);
        }
        StringBuilder a2 = be8.a("setEraserRadius, index: ", ordinal, ", mEraserSize: ");
        a2.append(this.mEraserSize);
        Log.d(TAG, a2.toString());
    }

    public final void setFingerZoom(boolean z) {
        int i = NativePaint.f16295a;
        NativePaint.setFingerZoomEnabled(this.mNativeHandle, z);
    }

    public final void setImageSize(int i, int i2) {
        this.mImageWidth = i;
        this.mImageHeight = i2;
        Log.d(TAG, "setImageSize: (" + i + FileHighlighter.PARAMS_DIVIDER + i2 + ')');
    }

    public final void setMaxScale(float f) {
        boolean z;
        Log.d(TAG, "set scale: " + f + ", mMaxScale = " + this.mMaxScale);
        if (this.mMaxScale == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.mMaxScale = f;
            int i = NativePaint.f16295a;
            NativePaint.setMaxScaleFactor(this.mNativeHandle, f);
        }
    }

    public final void setMinScale(float f) {
        boolean z;
        Log.d(TAG, "set scale: " + f + ", mMinScale = " + this.mMinScale);
        if (this.mMinScale == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.mMinScale = f;
            int i = NativePaint.f16295a;
            NativePaint.setMinScaleFactor(this.mNativeHandle, f);
        }
    }

    public final void setPaint(Paint paint) {
        StylusManager.VibrationType vibrationType;
        Intrinsics.checkNotNullParameter(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
        Operation.a aVar = Operation.Companion;
        int ordinal = paint.getMType().ordinal();
        aVar.getClass();
        boolean z = false;
        this.mCurrentStatus = Operation.values()[RangesKt.coerceAtMost(Operation.Selection.ordinal(), RangesKt.coerceAtLeast(ordinal, 0))];
        this.mPaint.setValue(paint);
        int i = NativePaint.f16295a;
        NativePaint.setPaintType(this.mNativeHandle, this.mPaint.getMType().ordinal(), this.mPaint.getMSize(), this.mPaint.getMRed(), this.mPaint.getMGreen(), this.mPaint.getMBlue(), this.mPaint.getMAlpha(), this.mPaint.getMGeometryType().ordinal());
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            Paint.Type mType = this.mPaint.getMType();
            Intrinsics.checkNotNullParameter(mType, "type");
            int i2 = gmm.a.f4659a[mType.ordinal()];
            if (i2 == 1) {
                gmm.o++;
            } else if (i2 == 2) {
                gmm.p++;
            } else if (i2 == 3) {
                gmm.q++;
            } else if (i2 == 4) {
                gmm.r++;
            }
        }
        Log.d(TAG, "setPaint info, type: " + this.mPaint.getMType() + ", size: " + this.mPaint.getMSize() + ", red: " + this.mPaint.getMRed() + ", green: " + this.mPaint.getMGreen() + ", blue: " + this.mPaint.getMBlue() + ", alpha: " + this.mPaint.getMAlpha());
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null) {
            if (this.mPaint.getMType() == Paint.Type.PENCIL) {
                z = true;
            }
            stylusManager.k(this.mPaint.getMSize(), z);
        }
        int i3 = b.f16296a[this.mPaint.getMType().ordinal()];
        if (i3 == 1) {
            vibrationType = StylusManager.VibrationType.PENCIL;
        } else if (i3 == 2) {
            vibrationType = StylusManager.VibrationType.BALL;
        } else if (i3 != 3) {
            vibrationType = StylusManager.VibrationType.NONE;
        } else {
            vibrationType = StylusManager.VibrationType.PEN;
        }
        this.mVibrationType = vibrationType;
        if (this.mTouching) {
            this.mVibrationTypeChanged = true;
            Log.d(TAG, "setPaint during touch action");
            return;
        }
        StylusManager stylusManager2 = this.mStyleManager;
        if (stylusManager2 != null) {
            stylusManager2.l(vibrationType);
        }
    }

    public final void setPaintAlpha(float f) {
        float coerceAtMost = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f, 0.0f));
        int ordinal = this.mCurrentStatus.ordinal();
        if (ordinal <= Operation.GEOMETRY.ordinal()) {
            this.mPaint.setMAlpha(coerceAtMost);
            int i = NativePaint.f16295a;
            NativePaint.setAlpha(this.mNativeHandle, coerceAtMost);
        }
        Log.d(TAG, "setPaintAlpha, alpha: " + coerceAtMost + ", index: " + ordinal);
    }

    public final void setPaintColor(float f, float f2, float f3) {
        float coerceAtMost = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f, 0.0f));
        float coerceAtMost2 = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f2, 0.0f));
        float coerceAtMost3 = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f3, 0.0f));
        int ordinal = this.mCurrentStatus.ordinal();
        if (ordinal <= Operation.GEOMETRY.ordinal()) {
            this.mPaint.setMRed(coerceAtMost);
            this.mPaint.setMGreen(coerceAtMost2);
            this.mPaint.setMBlue(coerceAtMost3);
            int i = NativePaint.f16295a;
            NativePaint.setColor(this.mNativeHandle, coerceAtMost, coerceAtMost2, coerceAtMost3);
        }
        StringBuilder a2 = d0f.a("setPaintColor, red: ", coerceAtMost, ", green: ", coerceAtMost2, ", blue: ");
        a2.append(coerceAtMost3);
        a2.append(", index: ");
        a2.append(ordinal);
        Log.d(TAG, a2.toString());
    }

    public final void setPaintSize(float f) {
        boolean z;
        float coerceAtMost = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f, 0.0f));
        int ordinal = this.mCurrentStatus.ordinal();
        if (ordinal <= Operation.GEOMETRY.ordinal()) {
            this.mPaint.setMSize(coerceAtMost);
            int i = NativePaint.f16295a;
            NativePaint.setSize(this.mNativeHandle, coerceAtMost);
        }
        Log.d(TAG, "setPaintSize, size: " + coerceAtMost + ", status: " + ordinal);
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null) {
            if (this.mPaint.getMType() == Paint.Type.PENCIL) {
                z = true;
            } else {
                z = false;
            }
            stylusManager.k(this.mPaint.getMSize(), z);
        }
    }

    public final void setPaintViewSize(int i, int i2) {
        v61.c(new StringBuilder("setPaintViewSize, "), this.mNativeHandle, TAG);
        int i3 = NativePaint.f16295a;
        NativePaint.setPaintViewSize(this.mNativeHandle, i, i2);
    }

    public final void setSelector() {
        this.mCurrentStatus = Operation.Selection;
        int i = NativePaint.f16295a;
        NativePaint.setSelector(this.mNativeHandle);
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null) {
            stylusManager.k(0.0f, false);
        }
        StylusManager.VibrationType vibrationType = StylusManager.VibrationType.NONE;
        this.mVibrationType = vibrationType;
        if (this.mTouching) {
            this.mVibrationTypeChanged = true;
        } else {
            StylusManager stylusManager2 = this.mStyleManager;
            if (stylusManager2 != null) {
                stylusManager2.l(vibrationType);
            }
        }
        Log.d(TAG, "setSelector, Use selector");
    }

    public final void setSelectorColor(float f, float f2, float f3) {
        float coerceAtMost = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f, 0.0f));
        float coerceAtMost2 = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f2, 0.0f));
        float coerceAtMost3 = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(f3, 0.0f));
        int ordinal = this.mCurrentStatus.ordinal();
        if (ordinal == Operation.Selection.ordinal()) {
            this.mPaint.setMRed(coerceAtMost);
            this.mPaint.setMGreen(coerceAtMost2);
            this.mPaint.setMBlue(coerceAtMost3);
            int i = NativePaint.f16295a;
            NativePaint.setColor(this.mNativeHandle, coerceAtMost, coerceAtMost2, coerceAtMost3);
        }
        StringBuilder a2 = d0f.a("setSelectorColor, red: ", coerceAtMost, ", green: ", coerceAtMost2, ", blue: ");
        a2.append(coerceAtMost3);
        a2.append(", index: ");
        a2.append(ordinal);
        Log.d(TAG, a2.toString());
    }

    public final void setSelectorOperation(PaintView.LassoOperation lassoOperation) {
        if (this.mCurrentStatus.ordinal() == Operation.Selection.ordinal()) {
            if (lassoOperation == PaintView.LassoOperation.Save) {
                if (this.mCaptureWidth <= 0 || this.mCaptureHeight <= 0) {
                    Log.e(TAG, "Fail to get the display size");
                    return;
                }
                StringBuilder sb = new StringBuilder("start to capture, captureSize: width: ");
                sb.append(this.mCaptureWidth);
                sb.append(", height: ");
                ci5.a(sb, this.mCaptureHeight, TAG);
                int i = NativePaint.f16295a;
                NativePaint.setCaptureSize(this.mNativeHandle, this.mCaptureWidth, this.mCaptureHeight);
            }
            int i2 = NativePaint.f16295a;
            long j = this.mNativeHandle;
            Intrinsics.checkNotNull(lassoOperation);
            NativePaint.setSelectorOperation(j, lassoOperation.ordinal());
            gmm gmm = this.mTrackEngine;
            if (gmm != null) {
                int i3 = gmm.a.b[lassoOperation.ordinal()];
                if (i3 == 1) {
                    gmm.s++;
                } else if (i3 == 2) {
                    gmm.t++;
                } else if (i3 == 3) {
                    gmm.u++;
                } else if (i3 == 4) {
                    gmm.v++;
                } else if (i3 == 5) {
                    gmm.w++;
                }
            }
            synchronized (this) {
                int size = this.mPaintViewListener.size();
                for (int i4 = 0; i4 < size; i4++) {
                    this.mPaintViewListener.get(i4).n(lassoOperation);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        Log.d(TAG, "setSelectorOperation, op: " + lassoOperation + ", mCurrentStatus: " + this.mCurrentStatus);
    }

    /* renamed from: setSmoothFilterInfo-qim9Vi0 */
    public final void m89setSmoothFilterInfoqim9Vi0(int i, float f) {
        long j = this.mNativeHandle;
        if (j == 0) {
            Log.e(TAG, "setSmoothFilterInfo failed, native-pointer is null!");
            return;
        }
        int i2 = NativePaint.f16295a;
        NativePaint.setSmoothFilterInfo(j, i, f);
    }

    public final void setStylus(boolean z) {
        this.mOnlyStylus = z;
        int i = NativePaint.f16295a;
        NativePaint.setOnlyStylusDrawing(this.mNativeHandle, z);
        al2.a(new StringBuilder("mOnlyStylus: "), this.mOnlyStylus, TAG);
    }

    public final void setTopBlank(float f) {
        int i = NativePaint.f16295a;
        NativePaint.setTopBlank(this.mNativeHandle, f);
    }

    public final void setUnlimitedScale(boolean z) {
        int i = NativePaint.f16295a;
        NativePaint.setUnlimitedScale(this.mNativeHandle, z);
    }

    public final void setVectorDraw(boolean z) {
        this.mCanvasType = z ? 1 : 0;
    }

    public final void setZoomListener(PaintView.g gVar) {
        this.mZoomListener = gVar;
    }

    public final void showCanvasBounds(boolean z) {
        int i = NativePaint.f16295a;
        NativePaint.showCanvasBounds(this.mNativeHandle, z);
    }

    public final void soundSwitch(boolean z) {
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null) {
            Message message = new Message();
            message.what = StylusManager.EventType.SetSwitch.ordinal();
            message.arg1 = z ? 1 : 0;
            Handler handler = stylusManager.z;
            if (handler != null) {
                handler.sendMessage(message);
            }
            if (stylusManager.z == null) {
                synchronized (stylusManager) {
                    stylusManager.c = z;
                    stylusManager.y = true;
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (!z) {
                stylusManager.i = false;
            }
            StringBuilder a2 = ddo.a("soundSwitchEvent: ", z, ", mHandler: ");
            a2.append(stylusManager.z);
            Log.i("PAINT:StylusManager", a2.toString());
        }
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            gmm.D = z;
            al2.a(new StringBuilder("soundSwitch: "), gmm.D, "PAINT:TrackEngine");
        }
    }

    public final void startFunctionVibration() {
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null && StylusManager.G) {
            Message message = new Message();
            message.what = StylusManager.EventType.FunctionVibration.ordinal();
            Handler handler = stylusManager.z;
            if (handler != null) {
                handler.sendMessage(message);
            }
            Log.d("PAINT:StylusManager", "startFunctionVibration");
        }
    }

    public final void surfaceChanged(Surface surface, boolean z) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (z) {
            int i = NativePaint.f16295a;
            NativePaint.surfaceChanged(this.mNativeHandle, surface);
            return;
        }
        int i2 = NativePaint.f16295a;
        NativePaint.surfaceChangedNoWait(this.mNativeHandle, surface);
    }

    public final void surfaceCreated(Surface surface, boolean z) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (z) {
            int i = NativePaint.f16295a;
            NativePaint.surfaceCreated(this.mNativeHandle, surface);
        } else {
            int i2 = NativePaint.f16295a;
            NativePaint.surfaceCreatedNoWait(this.mNativeHandle, surface);
        }
        if (this.mInitialized) {
            this.mInitialized = false;
            Log.d(TAG, "surfaceCreated, mPaintViewListener count: " + this.mPaintViewListener.size());
            synchronized (this) {
                int size = this.mPaintViewListener.size();
                for (int i3 = 0; i3 < size; i3++) {
                    this.mPaintViewListener.get(i3).k();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x01a9  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01f9  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x029d  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void touchEvent$paint_release(android.view.MotionEvent r28) {
        /*
        // Method dump skipped, instructions count: 952
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.util.PaintInstance.touchEvent$paint_release(android.view.MotionEvent):void");
    }

    public final void touchEventSound$paint_release(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            boolean z = false;
            if (motionEvent.getAction() != 2 && motionEvent.getToolType(0) == 2) {
                if (StylusManager.e() && stylusManager.f() && !stylusManager.w) {
                    Message message = new Message();
                    message.what = StylusManager.EventType.VibrationControl.ordinal();
                    message.obj = motionEvent;
                    Handler handler = stylusManager.z;
                    if (handler != null) {
                        handler.sendMessage(message);
                    }
                } else if (!StylusManager.e()) {
                    StringBuilder sb = new StringBuilder("vibration not enable, case: support:");
                    sb.append(StylusManager.F);
                    sb.append("  switch:");
                    sb.append(StylusManager.H);
                    sb.append("  connect state:");
                    ci5.a(sb, StylusManager.D, "PAINT:StylusManager");
                } else if (!stylusManager.f()) {
                    StringBuilder sb2 = new StringBuilder("not need vibration, case: need:");
                    sb2.append(stylusManager.v);
                    sb2.append("  initType:");
                    al2.a(sb2, stylusManager.k, "PAINT:StylusManager");
                } else {
                    al2.a(new StringBuilder("pause state:"), stylusManager.w, "PAINT:StylusManager");
                }
            }
            if ((stylusManager.c && stylusManager.d && motionEvent.getToolType(0) == 2) || stylusManager.i) {
                if (motionEvent.getAction() == 0 && (velocityTracker = stylusManager.f) != null) {
                    velocityTracker.clear();
                }
                VelocityTracker velocityTracker2 = stylusManager.f;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
                VelocityTracker velocityTracker3 = stylusManager.f;
                if (velocityTracker3 != null) {
                    velocityTracker3.computeCurrentVelocity(10);
                }
                VelocityTracker velocityTracker4 = stylusManager.f;
                Intrinsics.checkNotNull(velocityTracker4);
                float xVelocity = velocityTracker4.getXVelocity();
                VelocityTracker velocityTracker5 = stylusManager.f;
                Intrinsics.checkNotNull(velocityTracker5);
                float yVelocity = velocityTracker5.getYVelocity();
                float clamp = (((MathUtils.clamp((float) Math.pow((double) ((yVelocity * yVelocity) + (xVelocity * xVelocity)), 0.5d), 0.0f, 50.0f) - 0.0f) / 50.0f) * 1.0f) + 0.0f;
                int action = motionEvent.getAction();
                if (action == 0) {
                    stylusManager.c();
                } else if (action != 2) {
                    stylusManager.g();
                    stylusManager.i = false;
                    stylusManager.j = false;
                }
                int action2 = motionEvent.getAction();
                motionEvent.getPointerCount();
                motionEvent.getRawX();
                motionEvent.getRawY();
                if (motionEvent.getToolType(0) == 2) {
                    z = true;
                }
                StylusManager.b bVar = new StylusManager.b(action2, z, clamp);
                Message message2 = new Message();
                message2.what = StylusManager.EventType.TouchEvent.ordinal();
                message2.obj = bVar;
                Handler handler2 = stylusManager.z;
                if (handler2 != null) {
                    handler2.sendMessage(message2);
                }
            }
        }
    }

    public final void trackColorPickerUseTime(int i) {
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            gmm.O += i;
        }
    }

    public final void trackOverlay() {
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            gmm.x++;
        }
    }

    public final void undo() {
        if (!this.mTouching) {
            int i = NativePaint.f16295a;
            NativePaint.undo(this.mNativeHandle);
        }
        Log.d(TAG, "Undo");
    }

    public final void upLoadDataInRealTime() {
        gmm gmm = this.mTrackEngine;
        if (gmm != null) {
            gmm.Q = true;
            Log.d("PAINT:TrackEngine", "set upload data in realTime");
        }
    }

    public final void updateContent(float f, float f2, float f3) {
        if (!this.mTouching) {
            int i = NativePaint.f16295a;
            NativePaint.setContentTrans(this.mNativeHandle, f, f2, f3);
            return;
        }
        Log.e(TAG, "Cannot updateContent while touching");
    }

    public final void updateDisplayRect(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "values");
        setImageViewTrans(fArr);
        int i = NativePaint.f16295a;
        NativePaint.setImageViewTrans(this.mNativeHandle, this.mTx, this.mTy, this.mCurScale);
    }

    public final void windowFocusChanged(boolean z) {
        StylusManager stylusManager = this.mStyleManager;
        if (stylusManager != null) {
            Log.d("PAINT:StylusManager", "windowFocusChange: " + z);
            if (z) {
                stylusManager.j();
                stylusManager.b();
                if (StylusManager.F) {
                    Message message = new Message();
                    message.what = StylusManager.EventType.SetVibrationType.ordinal();
                    message.obj = stylusManager.t;
                    Handler handler = stylusManager.z;
                    if (handler != null) {
                        handler.sendMessage(message);
                    }
                    stylusManager.k = true;
                    return;
                }
                return;
            }
            stylusManager.a();
        }
    }

    public final void onZooming(float f, float f2, float f3, float f4) {
        PaintView.g gVar = this.mZoomListener;
        if (gVar != null) {
            Intrinsics.checkNotNull(gVar);
            gVar.d(f, f2, f3, (int) (f4 * ((float) 100)));
            return;
        }
        Log.d(TAG, "onZooming,mZoomListener == null");
    }

    public final void setLifeCycleListener(PaintView.b bVar) {
    }

    public final void setSaveListener(PaintView.e eVar) {
    }

    public final void setScrollListener(PaintView.f fVar) {
    }

    public final void onScrollScale(float f, float f2, float f3, float f4, float f5) {
    }
}
