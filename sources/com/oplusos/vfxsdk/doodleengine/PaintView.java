package com.oplusos.vfxsdk.doodleengine;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Trace;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.a21;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.eha;
import com.oplus.aiunit.vision.jjm;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.StoryBoardUtils;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import com.oplus.tblplayer.misc.MediaInfo;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.util.PaintInstance;
import com.oplusos.vfxsdk.doodleengine.view.PaintSurfaceView;
import com.oplusos.vfxsdk.doodleengine.view.PaintTextureView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: PaintView.kt */
@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0014\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b4\b\u0016\u0018\u0000 \u00022\u00020\u00012\u00020\u0002:\u0016\u0002\u0002\u0002\u0002 \u0002¡\u0002¢\u0002£\u0002¤\u0002¥\u0002¦\u0002B(\u0012\b\u0010\u0002\u001a\u00030Ù\u0001\u0012\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001\u0012\u0007\u0010\u0002\u001a\u00020\u0012¢\u0006\u0006\b\u0002\u0010\u0002B\u001f\b\u0016\u0012\b\u0010\u0002\u001a\u00030Ù\u0001\u0012\b\u0010¤\u0001\u001a\u00030£\u0001¢\u0006\u0006\b\u0002\u0010\u0002B\u0015\b\u0016\u0012\b\u0010\u0002\u001a\u00030Ù\u0001¢\u0006\u0006\b\u0002\u0010\u0002B'\b\u0016\u0012\b\u0010\u0002\u001a\u00030Ù\u0001\u0012\u0007\u0010\u0002\u001a\u00020\u0014\u0012\u0007\u0010\u0002\u001a\u00020\u0012¢\u0006\u0006\b\u0002\u0010\u0002J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\r\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0011\u001a\u00020\u0005J\u001c\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0016J \u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\"\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\u0012\u0010\"\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010'\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0016J\b\u0010(\u001a\u00020\u0005H\u0016J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0012H\u0016J \u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020%H\u0016J\u0012\u00100\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.H\u0016J\b\u00101\u001a\u00020\u0005H\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\b\u00103\u001a\u00020\u0005H\u0016J\u001a\u00107\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u000204H\u0016J\u0010\u00109\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0014H\u0016J\b\u0010:\u001a\u00020\u0005H\u0016J\u0010\u0010;\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0014H\u0016J\u0012\u0010<\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u000104H\u0016J\u001a\u0010<\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010>\u001a\u00020=H\u0016J\u0012\u0010?\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u000104H\u0016J\u001a\u0010?\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010>\u001a\u00020=H\u0016J(\u0010D\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u00122\u0006\u0010C\u001a\u00020B2\u0006\u0010>\u001a\u00020=H\u0016J\n\u0010F\u001a\u0004\u0018\u00010EH\u0016J$\u0010H\u001a\u0004\u0018\u00010G2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u0002042\u0006\u0010$\u001a\u00020\u0012H\u0016J,\u0010H\u001a\u0004\u0018\u00010G2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u0002042\u0006\u0010$\u001a\u00020\u00122\u0006\u0010I\u001a\u00020=H\u0016J\u001c\u0010J\u001a\u0004\u0018\u00010G2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u000204H\u0016J\b\u0010K\u001a\u00020\u0005H\u0016J\u0010\u0010N\u001a\u00020\u00142\u0006\u0010M\u001a\u00020LH\u0017J\u000e\u0010P\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0014J\u0012\u0010Q\u001a\u00020\u00142\b\u0010M\u001a\u0004\u0018\u00010LH\u0016J\u0010\u0010S\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u0014H\u0016J\u0006\u0010T\u001a\u00020\u0005J\u0006\u0010U\u001a\u00020\u0005J\u0018\u0010X\u001a\u00020\u00052\u0006\u0010V\u001a\u00020%2\u0006\u0010W\u001a\u00020%H\u0016J\u0018\u0010Z\u001a\u00020\u00052\u0006\u0010W\u001a\u00020%2\u0006\u0010Y\u001a\u00020\u0014H\u0016J \u0010Z\u001a\u00020\u00052\u0006\u0010W\u001a\u00020%2\u0006\u0010Y\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u0014H\u0016J\b\u0010\\\u001a\u00020\u0005H\u0017J\u0010\u0010\\\u001a\u00020\u00052\u0006\u0010]\u001a\u00020\u0014H\u0016J\b\u0010^\u001a\u00020\u0005H\u0016J\b\u0010_\u001a\u00020\u0005H\u0016J\b\u0010`\u001a\u00020\u0005H\u0016J\b\u0010a\u001a\u00020\u0005H\u0016J\u0012\u0010d\u001a\u00020\u00052\b\u0010c\u001a\u0004\u0018\u00010bH\u0016J \u0010h\u001a\u00020\u00052\u0006\u0010e\u001a\u00020%2\u0006\u0010f\u001a\u00020%2\u0006\u0010g\u001a\u00020%H\u0016J\u0010\u0010Y\u001a\u00020\u00052\u0006\u0010W\u001a\u00020%H\u0016J\u0010\u0010i\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0014H\u0016J\u0012\u0010k\u001a\u00020\u00052\b\u0010j\u001a\u0004\u0018\u00010EH\u0016J\b\u0010l\u001a\u00020\u0014H\u0016J\b\u0010m\u001a\u00020\u0005H\u0016J\n\u0010n\u001a\u0004\u0018\u00010EH\u0016J\u0012\u0010o\u001a\u00020\u00052\b\u0010c\u001a\u0004\u0018\u00010bH\u0016J \u0010p\u001a\u00020\u00052\u0006\u0010e\u001a\u00020%2\u0006\u0010f\u001a\u00020%2\u0006\u0010g\u001a\u00020%H\u0016J\u0010\u0010r\u001a\u00020\u00052\u0006\u0010q\u001a\u00020%H\u0016J\u0010\u0010s\u001a\u00020\u00052\u0006\u0010g\u001a\u00020%H\u0016J\u0010\u0010t\u001a\u00020\u00052\u0006\u0010g\u001a\u00020%H\u0016J\u0010\u0010v\u001a\u00020\u00052\u0006\u0010u\u001a\u00020\u0014H\u0016J\u0010\u0010w\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0016J\b\u0010x\u001a\u00020 H\u0016J\u0010\u0010z\u001a\u00020\u00052\u0006\u0010y\u001a\u00020\u0014H\u0016J\u0012\u0010}\u001a\u00020\u00052\b\u0010|\u001a\u0004\u0018\u00010{H\u0016J\u0012\u0010~\u001a\u00020\u00052\b\u0010|\u001a\u0004\u0018\u00010{H\u0016J\u0013\u0010\u0001\u001a\u00020\u00052\b\u0010|\u001a\u0004\u0018\u00010H\u0016J\t\u0010\u0001\u001a\u00020\u0005H\u0016J\u0014\u0010\u0001\u001a\u00020\u00052\t\u0010|\u001a\u0005\u0018\u00010\u0001H\u0016J\t\u0010\u0001\u001a\u00020\u0005H\u0016J\u0012\u0010\u0001\u001a\u00020\u00052\u0007\u0010|\u001a\u00030\u0001H\u0016J\t\u0010\u0001\u001a\u00020\u0005H\u0016J\u0014\u0010\u0001\u001a\u00020\u00052\t\u0010|\u001a\u0005\u0018\u00010\u0001H\u0016J\t\u0010\u0001\u001a\u00020\u0005H\u0016J\u0012\u0010\u0001\u001a\u00020\u00052\u0007\u0010\u0001\u001a\u00020\u0014H\u0016J\t\u0010\u0001\u001a\u00020\u0014H\u0016J\u0012\u0010\u0001\u001a\u00020\u00052\u0007\u0010\u0001\u001a\u00020\u0014H\u0016J\u0007\u0010\u0001\u001a\u00020\u0005J\u0011\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020%H\u0016J\u0012\u0010\u0001\u001a\u00020\u00052\u0007\u0010\u0001\u001a\u00020\u0014H\u0016J+\u0010\u0001\u001a\u00020\u00052\b\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0001\u001a\u00020%H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u0007\u0010\u0001\u001a\u00020\u0005J\u0010\u0010\u0001\u001a\u00020\u00052\u0007\u0010\u0001\u001a\u00020\u0012J\u000f\u0010\u0001\u001a\u00020\u00052\u0006\u0010u\u001a\u00020\u0014J\t\u0010\u0001\u001a\u00020\u0005H\u0016J\t\u0010\u0001\u001a\u00020\u0005H\u0002J\t\u0010 \u0001\u001a\u00020\u0005H\u0003J\t\u0010¡\u0001\u001a\u00020\u0014H\u0002J\t\u0010¢\u0001\u001a\u00020\u0014H\u0003J\u0015\u0010¥\u0001\u001a\u00020\u00052\n\u0010¤\u0001\u001a\u0005\u0018\u00010£\u0001H\u0002J\u0011\u0010¦\u0001\u001a\u00020\u00142\u0006\u0010M\u001a\u00020LH\u0002J\t\u0010§\u0001\u001a\u00020\u0005H\u0002J\t\u0010¨\u0001\u001a\u00020\u0005H\u0002J\t\u0010©\u0001\u001a\u00020\u0005H\u0002J\t\u0010ª\u0001\u001a\u00020\u0014H\u0002R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010­\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010±\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0019\u0010³\u0001\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010µ\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010²\u0001R\u0019\u0010¶\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010²\u0001R\u001a\u0010¸\u0001\u001a\u00030·\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010º\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0001\u0010²\u0001R\u001b\u0010»\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u001b\u0010½\u0001\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¼\u0001R\u0019\u0010¾\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010²\u0001R\u0019\u0010¿\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010²\u0001R\u0019\u0010À\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010²\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001b\u0010Ã\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R)\u0010Ç\u0001\u001a\u0014\u0012\u0004\u0012\u00020B0Å\u0001j\t\u0012\u0004\u0012\u00020B`Æ\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0017\u0010É\u0001\u001a\u00020%8\u0002X\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bË\u0001\u0010²\u0001R\u0019\u0010Ì\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010²\u0001R\u0019\u0010Í\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010²\u0001R\u0019\u0010Î\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010²\u0001R\u0019\u0010Ï\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010²\u0001R\u0019\u0010Ð\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010²\u0001R\u0019\u0010Ñ\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010²\u0001R\u0019\u0010Ò\u0001\u001a\u00020\u00148\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010²\u0001R!\u0010Ø\u0001\u001a\u00030Ó\u00018BX\u0002¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ü\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0017\u0010á\u0001\u001a\u00020%8VX\u0004¢\u0006\b\u001a\u0006\bß\u0001\u0010à\u0001R\u0017\u0010ã\u0001\u001a\u00020%8VX\u0004¢\u0006\b\u001a\u0006\bâ\u0001\u0010à\u0001R\u0017\u0010å\u0001\u001a\u00020%8VX\u0004¢\u0006\b\u001a\u0006\bä\u0001\u0010à\u0001R\u0017\u0010è\u0001\u001a\u00020G8VX\u0004¢\u0006\b\u001a\u0006\bæ\u0001\u0010ç\u0001R\u0017\u0010ê\u0001\u001a\u00020G8VX\u0004¢\u0006\b\u001a\u0006\bé\u0001\u0010ç\u0001R\u0017\u0010í\u0001\u001a\u00020=8VX\u0004¢\u0006\b\u001a\u0006\bë\u0001\u0010ì\u0001R\u0017\u0010ð\u0001\u001a\u00020\u00148VX\u0004¢\u0006\b\u001a\u0006\bî\u0001\u0010ï\u0001R\u0017\u0010ò\u0001\u001a\u00020\u00148VX\u0004¢\u0006\b\u001a\u0006\bñ\u0001\u0010ï\u0001R\u0018\u0010ö\u0001\u001a\u00030ó\u00018VX\u0004¢\u0006\b\u001a\u0006\bô\u0001\u0010õ\u0001R\u0017\u0010ø\u0001\u001a\u00020%8VX\u0004¢\u0006\b\u001a\u0006\b÷\u0001\u0010à\u0001R\u0017\u0010ú\u0001\u001a\u00020%8VX\u0004¢\u0006\b\u001a\u0006\bù\u0001\u0010à\u0001R\u0017\u0010ý\u0001\u001a\u00020\u00128VX\u0004¢\u0006\b\u001a\u0006\bû\u0001\u0010ü\u0001R\u0017\u0010ÿ\u0001\u001a\u00020\u00128VX\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010ü\u0001R\u0017\u0010\u0002\u001a\u00020\u00128VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010ü\u0001R\u0017\u0010\u0002\u001a\u00020%8VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010à\u0001R\u0017\u0010\u0002\u001a\u00020%8VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010à\u0001R\u0017\u0010\u0002\u001a\u00020\u00148VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010ï\u0001R\u0017\u0010\u0002\u001a\u00020\u00148VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010ï\u0001R\u0017\u0010\u0002\u001a\u00020\u00128VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010ü\u0001R\u0017\u0010\u0002\u001a\u00020\u00128VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010ü\u0001R\u0017\u0010\u0002\u001a\u00020\u00128VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010ü\u0001R\u0017\u0010\u0002\u001a\u00020\u00128VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010ü\u0001R\u0017\u0010\u0002\u001a\u00020%8VX\u0004¢\u0006\b\u001a\u0006\b\u0002\u0010à\u0001\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006§\u0002"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/PaintView;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/eha$a;", "Lcom/oplus/aiunit/vision/jjm;", "popupWindow", "", "setToolkitPopupWindow$paint_release", "(Lcom/oplus/aiunit/vision/jjm;)V", "setToolkitPopupWindow", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit;", "toolkit", "setToolkit$paint_release", "(Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit;)V", "setToolkit", "getToolkit$paint_release", "()Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit;", "getToolkit", "enableVibration", "", "page", "", "enableVectorDraw", "onCreate", "enableBDE", "width", "height", "supportP3", "onStart", "onResume", "onPause", "onStop", "onDestroy", "Lcom/oplusos/vfxsdk/doodleengine/Paint;", MasterWatermarkJsonReader.ElementChild.PAINT, "setPaint", "Lcom/oplusos/vfxsdk/doodleengine/Paint$EraserType;", "type", "", "size", "setEraser", "setSelector", "color", "setSelectorColor", Paint.M_RED, Paint.M_BLUE, Paint.M_GREEN, "Lcom/oplusos/vfxsdk/doodleengine/PaintView$LassoOperation;", OpMergeEffect.EFFECT_NAME, "setLassoOperation", "undo", "redo", IndexProtocol.METHOD_CLEAR, "", "imagePath", "dataPath", "enableEmergencySave", "status", "enableShapeRegular", "disableEmergencySave", "soundSwitch", "savePreview", "", MeicamBackgroundStoryboard.JSON_TYPE_NAME, "saveDrawings", "screenShootWidth", "screenShootHeight", "Landroid/graphics/Rect;", "initRect", "saveRelativeCanvasInfo", "Landroid/graphics/Bitmap;", "getRelativeCanvasBitmap", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$FileCode;", "save", "maxFileSize", "load", "reset", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "enabled", "enableFingerTouchEvent", "onHoverEvent", "hasWindowFocus", "onWindowFocusChanged", "disableBackGestureArea", "upLoadDataInRealTime", "dx", "dy", "moveBy", "extendCanvas", "rolling", "needSync", "rollStart", "terminalTouchPattern", "rollEnd", "zoomStart", "zooming", "zoomEnd", "", "values", "updateCanvas", "x", "y", "scale", "updateContent", "setPreviewStatus", "bitmap", "setBackground", "getPreviewStatus", "readCanvasData", "getCanvasBitmap", "initCanvas", "initContent", FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "setTextureViewRotate", "setMinScale", "setMaxScale", "isEnable", "setUnlimitedScale", "drawSizePoint", "getCurrentPaint", "enable", "showCanvasBounds", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$d;", "listener", "addListener", "removeListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$f;", "setScrollListener", "removeScrollListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$e;", "setSaveListener", "removeSaveListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$b;", "setLifeCycleListener", "removeLifeCycleListener", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$g;", "setZoomListener", "removeZoomListener", "stylus", "setStylus", "getOnlyStylus", "fingerZoom", "setFingerZoom", "startFunctionVibration", "setTopBlank", "theme", "setDarkTheme", "Lkotlin/UInt;", "windowSize", StoryBoardUtils.VALUE_RADIUS, "setSmoothFilterInfo-qim9Vi0", "(IF)V", "setSmoothFilterInfo", "enterColorExtractorMode", "cost", "trackColorPickerUseTime", "enableSaveData", "onStylusConnectionChange", "initSoundStatus", "getSysProp", "getSoundStatusFromSystemFeature", "getSoundSysProp", "Landroid/util/AttributeSet;", "attrs", "setAttrsValues", "updateGestureExclusionArea", "onGlobalLayout", "registerStylusConnectState", "unregisterStylusConnectState", "getUseFingerStatus", "Lcom/oplusos/vfxsdk/doodleengine/view/PaintSurfaceView;", "mSurfaceView", "Lcom/oplusos/vfxsdk/doodleengine/view/PaintSurfaceView;", "Lcom/oplusos/vfxsdk/doodleengine/view/PaintTextureView;", "mTextureView", "Lcom/oplusos/vfxsdk/doodleengine/view/PaintTextureView;", "mEnableOverlay", "Z", "mViewType", "I", "mIsFloatWindow", "mPreviewStatus", "Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance;", "mPaintInstance", "Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance;", "mEmergency", "mImagePath", "Ljava/lang/String;", "mDataPath", "mScrolling", "mZooming", "mIsScreenShot", "mToolkitPopupWindow", "Lcom/oplus/aiunit/vision/jjm;", "mToolkit", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mExclusionRects", "Ljava/util/ArrayList;", "mGestureShieldOffset", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "mInvalid", "mEnableGestureArea", "mIsHovering", "mEnableVectorDraw", "mEnableColorExtractor", "mIsEnableSaveData", "mFingerTouchEventEnabled", "mIsDarkTheme", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$c;", "mGlobalLayoutListener$delegate", "Lkotlin/Lazy;", "getMGlobalLayoutListener", "()Lcom/oplusos/vfxsdk/doodleengine/PaintView$c;", "mGlobalLayoutListener", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "Lcom/oplus/aiunit/vision/eha$b;", "stylusConnectionRegister", "Lcom/oplus/aiunit/vision/eha$b;", "getContentOffsetX", "()F", "contentOffsetX", "getContentOffsetY", "contentOffsetY", "getContentScale", "contentScale", "getLoadedStatus", "()Lcom/oplusos/vfxsdk/doodleengine/PaintView$FileCode;", "loadedStatus", "getSavedStatus", "savedStatus", "getPaintFileSize", "()J", "paintFileSize", "getUndoStatus", "()Z", "undoStatus", "getRedoStatus", "redoStatus", "Lcom/oplusos/vfxsdk/doodleengine/PaintView$MenuType;", "getMenuType", "()Lcom/oplusos/vfxsdk/doodleengine/PaintView$MenuType;", "menuType", "getMenuPositionX", "menuPositionX", "getMenuPositionY", "menuPositionY", "getMenuWidthValue", "()I", "menuWidthValue", "getMenuHeightValue", "menuHeightValue", "getMenuRotateValue", "menuRotateValue", "getRotateIconPositionX", "rotateIconPositionX", "getRotateIconPositionY", "rotateIconPositionY", "isChanged", "isStrokeEmpty", "getPaintHeight", "paintHeight", "getMaxPaintHeight", "maxPaintHeight", "getCanvasHeight", "canvasHeight", "getDisplayHeight", "displayHeight", "getTopBlank", "topBlank", "context", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "enableOverlay", "viewType", "(Landroid/content/Context;ZI)V", "Companion", "CanvasExtendType", com.baidu.mapauto.auth.net.a.b, "FileCode", "LassoOperation", "b", "MenuType", "c", "d", "e", "f", "g", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public class PaintView extends FrameLayout implements eha.a {
    public static final a Companion = new a();
    private static final String TAG;
    private Context mContext;
    private String mDataPath;
    private boolean mEmergency;
    private boolean mEnableColorExtractor;
    private boolean mEnableGestureArea;
    private boolean mEnableOverlay;
    private boolean mEnableVectorDraw;
    private final ArrayList<Rect> mExclusionRects;
    private boolean mFingerTouchEventEnabled;
    private final float mGestureShieldOffset;
    private final Lazy mGlobalLayoutListener$delegate;
    private String mImagePath;
    private boolean mInvalid;
    private boolean mIsDarkTheme;
    private boolean mIsEnableSaveData;
    private boolean mIsFloatWindow;
    private boolean mIsHovering;
    private boolean mIsScreenShot;
    private PaintInstance mPaintInstance;
    private boolean mPreviewStatus;
    private boolean mScrolling;
    private PaintSurfaceView mSurfaceView;
    private PaintTextureView mTextureView;
    private Toolkit mToolkit;
    private jjm mToolkitPopupWindow;
    private int mViewType;
    private boolean mZooming;
    private eha.b stylusConnectionRegister;

    /* compiled from: PaintView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/PaintView$CanvasExtendType;", "", "(Ljava/lang/String;I)V", "PaintChanged", "RollingChanged", "Exteneded", "paint_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum CanvasExtendType {
        PaintChanged,
        RollingChanged,
        Exteneded
    }

    /* compiled from: PaintView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/PaintView$FileCode;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, IndexProtocol.ERROR_MSG_SUCCESS, "InvalidInstance", "Empty", "InvalidImagePath", "InvalidDataPath", "ImageWriteFailed", "DataWriteFailed", "LowMemory", "NoChange", "InvalidFile", "DataDecodeFailed", "ImageDecodeFailed", "IncompatibleVersion", "BlockFormatError", "ForceQuit", "Busy", MediaInfo.RENDERER_TYPE_UNKNOWN, "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public enum FileCode {
        Success,
        InvalidInstance,
        Empty,
        InvalidImagePath,
        InvalidDataPath,
        ImageWriteFailed,
        DataWriteFailed,
        LowMemory,
        NoChange,
        InvalidFile,
        DataDecodeFailed,
        ImageDecodeFailed,
        IncompatibleVersion,
        BlockFormatError,
        ForceQuit,
        Busy,
        Unknown;
        
        public static final a Companion = new a();

        /* compiled from: PaintView.kt */
        /* loaded from: classes4.dex */
        public static final class a {
            public static FileCode a(int i) {
                return FileCode.values()[RangesKt.coerceAtMost(FileCode.Unknown.ordinal(), RangesKt.coerceAtLeast(i, 0))];
            }
        }
    }

    /* compiled from: PaintView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/PaintView$LassoOperation;", "", "(Ljava/lang/String;I)V", "Delete", "Copy", "Cut", "Paste", "Save", "paint_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum LassoOperation {
        Delete,
        Copy,
        Cut,
        Paste,
        Save
    }

    /* compiled from: PaintView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/PaintView$MenuType;", "", "(Ljava/lang/String;I)V", "Cancel", "Paste", "Delete_Copy_Cut", "Scale_Value", "Rotate_Value", "Null", "paint_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum MenuType {
        Cancel,
        Paste,
        Delete_Copy_Cut,
        Scale_Value,
        Rotate_Value,
        Null
    }

    /* compiled from: PaintView.kt */
    /* loaded from: classes4.dex */
    public static final class a {
    }

    /* compiled from: PaintView.kt */
    /* loaded from: classes4.dex */
    public interface b {
    }

    /* compiled from: PaintView.kt */
    /* loaded from: classes4.dex */
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final WeakReference<PaintView> f16252a;

        public c(PaintView paintView) {
            Intrinsics.checkNotNullParameter(paintView, "view");
            this.f16252a = new WeakReference<>(paintView);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            PaintView paintView = this.f16252a.get();
            if (paintView != null) {
                paintView.onGlobalLayout();
            }
        }
    }

    /* compiled from: PaintView.kt */
    /* loaded from: classes4.dex */
    public interface d {
        void a();

        void b();

        void e();

        void f();

        void g();

        void h(LassoOperation lassoOperation, int i);

        void i(MenuType menuType);

        void j(CanvasExtendType canvasExtendType);

        void k();

        void l();

        void m();

        void n(LassoOperation lassoOperation);

        void p();
    }

    /* compiled from: PaintView.kt */
    /* loaded from: classes4.dex */
    public interface e {
    }

    /* compiled from: PaintView.kt */
    /* loaded from: classes4.dex */
    public interface f {
    }

    /* compiled from: PaintView.kt */
    /* loaded from: classes4.dex */
    public interface g {
        void c();

        void d(float f, float f2, float f3, int i);

        void o();
    }

    /* compiled from: PaintView.kt */
    /* loaded from: classes4.dex */
    public static final class h extends Lambda implements Function0<c> {
        final /* synthetic */ PaintView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(PaintView paintView) {
            super(0);
            this.this$0 = paintView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final c invoke() {
            return new c(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PaintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mViewType = 1;
        this.mExclusionRects = new ArrayList<>();
        this.mEnableGestureArea = true;
        this.mEnableVectorDraw = true;
        this.mEnableColorExtractor = true;
        this.mIsEnableSaveData = true;
        this.mFingerTouchEventEnabled = true;
        this.mGlobalLayoutListener$delegate = LazyKt.lazy(new h(this));
        setAttrsValues(attributeSet);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.mContext = context;
        this.mPaintInstance = new PaintInstance(context);
        Context context2 = this.mContext;
        Intrinsics.checkNotNull(context2);
        this.mGestureShieldOffset = context2.getResources().getDimension(R$dimen.de_toolkit_window_gesture_shield);
        int i2 = this.mViewType;
        if (i2 == 0) {
            if (!this.mIsFloatWindow || !this.mEnableOverlay) {
                Context context3 = this.mContext;
                Intrinsics.checkNotNull(context3);
                PaintSurfaceView paintSurfaceView = new PaintSurfaceView(context3);
                this.mSurfaceView = paintSurfaceView;
                paintSurfaceView.d(true);
                PaintSurfaceView paintSurfaceView2 = this.mSurfaceView;
                if (paintSurfaceView2 != null) {
                    paintSurfaceView2.setPaintInstance(this.mPaintInstance);
                }
                addView(this.mSurfaceView, layoutParams);
                if (this.mEnableOverlay) {
                    PaintSurfaceView paintSurfaceView3 = this.mSurfaceView;
                    if (paintSurfaceView3 != null) {
                        paintSurfaceView3.setTransparent(true);
                    }
                    Context context4 = this.mContext;
                    Intrinsics.checkNotNull(context4);
                    PaintTextureView paintTextureView = new PaintTextureView(context4);
                    this.mTextureView = paintTextureView;
                    paintTextureView.setPaintInstance(this.mPaintInstance);
                    addView(this.mTextureView, layoutParams);
                    PaintTextureView paintTextureView2 = this.mTextureView;
                    if (paintTextureView2 != null) {
                        paintTextureView2.setOpaque(false);
                    }
                } else {
                    PaintSurfaceView paintSurfaceView4 = this.mSurfaceView;
                    if (paintSurfaceView4 != null) {
                        paintSurfaceView4.setBackgroundColor(-1);
                    }
                    PaintSurfaceView paintSurfaceView5 = this.mSurfaceView;
                    if (paintSurfaceView5 != null) {
                        paintSurfaceView5.setZOrderOnTop(true);
                    }
                }
            } else {
                Context context5 = this.mContext;
                Intrinsics.checkNotNull(context5);
                PaintTextureView paintTextureView3 = new PaintTextureView(context5);
                this.mTextureView = paintTextureView3;
                paintTextureView3.setPaintInstance(this.mPaintInstance);
                PaintTextureView paintTextureView4 = this.mTextureView;
                if (paintTextureView4 != null) {
                    paintTextureView4.d(true);
                }
                addView(this.mTextureView, layoutParams);
                PaintTextureView paintTextureView5 = this.mTextureView;
                if (paintTextureView5 != null) {
                    paintTextureView5.setOpaque(false);
                }
            }
        } else if (i2 == 1) {
            Context context6 = this.mContext;
            Intrinsics.checkNotNull(context6);
            PaintTextureView paintTextureView6 = new PaintTextureView(context6);
            this.mTextureView = paintTextureView6;
            paintTextureView6.setPaintInstance(this.mPaintInstance);
            addView(this.mTextureView, layoutParams);
            PaintTextureView paintTextureView7 = this.mTextureView;
            Intrinsics.checkNotNull(paintTextureView7);
            paintTextureView7.d(true);
            PaintTextureView paintTextureView8 = this.mTextureView;
            if (paintTextureView8 != null) {
                paintTextureView8.setOpaque(false);
            }
        }
        setFocusable(false);
        getViewTreeObserver().addOnGlobalLayoutListener(getMGlobalLayoutListener());
        initSoundStatus();
        getSysProp();
        StringBuilder sb = new StringBuilder("PaintView constructor, ");
        sb.append(hashCode());
        sb.append(", mViewType: ");
        ci5.a(sb, this.mViewType, TAG);
        registerStylusConnectState();
    }

    private final c getMGlobalLayoutListener() {
        return (c) this.mGlobalLayoutListener$delegate.getValue();
    }

    private final boolean getSoundStatusFromSystemFeature() {
        PackageManager packageManager;
        Context context = this.mContext;
        if (context == null || (packageManager = context.getPackageManager()) == null) {
            return false;
        }
        return packageManager.hasSystemFeature("paint.pencil.sound.default.status");
    }

    @SuppressLint({"PrivateApi"})
    private final boolean getSoundSysProp() {
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            Object invoke = cls.getMethod("get", String.class).invoke(cls, "paint.pencil.sound.default.status");
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.String");
            String str = (String) invoke;
            Log.d(TAG, "paint.pencil.sound.default.status = " + str);
            return Intrinsics.areEqual(str, "1");
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return false;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return false;
        }
    }

    @SuppressLint({"PrivateApi"})
    private final void getSysProp() {
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            Method method = cls.getMethod("get", String.class);
            Object invoke = method.invoke(cls, "paint.colorextractor.disable");
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type kotlin.String");
            String str = (String) invoke;
            Object invoke2 = method.invoke(cls, "paint.zoominclear.disable");
            Intrinsics.checkNotNull(invoke2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) invoke2;
            Log.d(TAG, "colorextractor.disable = " + str + "  zoominclear.disable = " + str2);
            if (Intrinsics.areEqual(str, "1") || Intrinsics.areEqual(str2, "1")) {
                this.mEnableColorExtractor = false;
                this.mEnableVectorDraw = false;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private final boolean getUseFingerStatus() {
        SharedPreferences sharedPreferences;
        Context context = this.mContext;
        if (context != null) {
            sharedPreferences = context.getSharedPreferences(Toolkit.SP_PAINT_TOOLS, 0);
        } else {
            sharedPreferences = null;
        }
        if (sharedPreferences == null) {
            return false;
        }
        Toolkit.Companion.getClass();
        if (Toolkit.a.b()) {
            return sharedPreferences.getBoolean(Toolkit.SP_ALLOW_USE_FINGER, true);
        }
        return sharedPreferences.getBoolean(Toolkit.SP_ALLOW_USE_FINGER, false);
    }

    private final void initSoundStatus() {
        SharedPreferences sharedPreferences;
        Context context = this.mContext;
        boolean z = false;
        if (context != null) {
            sharedPreferences = context.getSharedPreferences(Toolkit.SP_PAINT_TOOLS, 0);
        } else {
            sharedPreferences = null;
        }
        if (sharedPreferences != null) {
            if (sharedPreferences.contains("allow_play_sound")) {
                z = sharedPreferences.getBoolean("allow_play_sound", false);
            } else {
                Context context2 = this.mContext;
                if (context2 != null) {
                    Intrinsics.checkNotNull(context2);
                    if (context2 != null) {
                        if (TextUtils.isEmpty("com.oplus.ipemanager.action.pencil_setting_from_notes")) {
                            Log.e(Toolkit.TAG, "checkActionIsSupport input param error!");
                        } else {
                            try {
                                if (new Intent("com.oplus.ipemanager.action.pencil_setting_from_notes").resolveActivity(context2.getApplicationContext().getPackageManager()) != null) {
                                    z = true;
                                }
                            } catch (Exception e2) {
                                df1.a(e2, new StringBuilder("checkActionIsSupport failed: "), Toolkit.TAG);
                            }
                        }
                    }
                    Log.i(TAG, "support Stylus " + z);
                }
                sharedPreferences.edit().putBoolean("allow_play_sound", z).apply();
            }
        }
        soundSwitch(z);
    }

    public static /* synthetic */ void onCreate$default(PaintView paintView, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = 8;
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            paintView.onCreate(i, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCreate");
    }

    public final void onGlobalLayout() {
        Log.d(TAG, "onGlobalLayout, " + hashCode() + ", width: " + getWidth() + ", height: " + getHeight() + ", top: " + getTop() + ", bottom: " + getBottom() + ", left: " + getLeft() + ", right: " + getRight());
        this.mPaintInstance.setPaintViewSize(getWidth(), getHeight());
    }

    private final void registerStylusConnectState() {
        Toolkit.Companion.getClass();
        if (!Toolkit.a.b() && this.stylusConnectionRegister == null) {
            this.stylusConnectionRegister = new eha.b(this);
            Log.d(TAG, " registerStylusConnectState");
            ContentResolver contentResolver = getContext().getContentResolver();
            if (contentResolver != null) {
                Uri uriFor = Settings.Global.getUriFor("ipe_pencil_connect_state");
                eha.b bVar = this.stylusConnectionRegister;
                Intrinsics.checkNotNull(bVar);
                contentResolver.registerContentObserver(uriFor, false, bVar);
            }
        }
    }

    private final void setAttrsValues(AttributeSet attributeSet) {
        if (attributeSet == null) {
            Log.d(TAG, "Don't set custom attribute");
            return;
        }
        int attributeCount = attributeSet.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i);
            if (attributeNameResource == R$attr.enableOverlay) {
                this.mEnableOverlay = attributeSet.getAttributeBooleanValue(i, false);
            } else if (attributeNameResource == R$attr.viewType) {
                this.mViewType = attributeSet.getAttributeIntValue(i, 1);
            } else if (attributeNameResource == R$attr.isFloatWindow) {
                this.mIsFloatWindow = attributeSet.getAttributeBooleanValue(i, false);
            }
        }
        StringBuilder sb = new StringBuilder("config: viewType: ");
        sb.append(this.mViewType);
        sb.append(", enableOverlay: ");
        sb.append(this.mEnableOverlay);
        sb.append(", isFloatWindow: ");
        al2.a(sb, this.mIsFloatWindow, TAG);
    }

    private final void unregisterStylusConnectState() {
        eha.b bVar = this.stylusConnectionRegister;
        if (bVar != null) {
            Log.d(TAG, " unregisterStylusConnectState");
            ContentResolver contentResolver = getContext().getContentResolver();
            if (contentResolver != null) {
                contentResolver.unregisterContentObserver(bVar);
            }
            this.stylusConnectionRegister = null;
        }
    }

    private final boolean updateGestureExclusionArea(MotionEvent motionEvent) {
        if (this.mEnableGestureArea) {
            return false;
        }
        if (motionEvent.getActionMasked() == 7 || motionEvent.getActionMasked() == 9) {
            this.mIsHovering = true;
            float y = motionEvent.getY(0);
            this.mExclusionRects.clear();
            this.mExclusionRects.add(new Rect(getLeft(), (int) (y - this.mGestureShieldOffset), getRight(), (int) (y + this.mGestureShieldOffset)));
            setSystemGestureExclusionRects(this.mExclusionRects);
        } else if (motionEvent.getActionMasked() == 10) {
            this.mIsHovering = false;
            postDelayed(new a21(this, 11), 50);
        }
        return true;
    }

    public static final void updateGestureExclusionArea$lambda$1(PaintView paintView) {
        Intrinsics.checkNotNullParameter(paintView, "this$0");
        if (!paintView.mIsHovering) {
            paintView.mExclusionRects.clear();
            paintView.mExclusionRects.add(new Rect(paintView.getLeft(), 0, paintView.getRight(), 0));
            paintView.setSystemGestureExclusionRects(paintView.mExclusionRects);
            Log.d(TAG, "cancelGestureExclusionArea");
        }
    }

    public void addListener(d dVar) {
        this.mPaintInstance.addListener(dVar);
    }

    public void clear() {
        this.mPaintInstance.clear();
    }

    public final void disableBackGestureArea() {
        this.mEnableGestureArea = false;
    }

    public void disableEmergencySave() {
        this.mEmergency = false;
        this.mImagePath = null;
        this.mDataPath = null;
    }

    public void drawSizePoint(float f2) {
        this.mPaintInstance.drawSizePoint(f2);
    }

    public void enableEmergencySave(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "dataPath");
        this.mEmergency = true;
        this.mImagePath = str;
        this.mDataPath = str2;
    }

    public final void enableFingerTouchEvent(boolean z) {
        this.mFingerTouchEventEnabled = z;
    }

    public final void enableSaveData(boolean z) {
        this.mIsEnableSaveData = z;
        Log.d(TAG, "enableSaveData: " + z);
    }

    public void enableShapeRegular(boolean z) {
        Log.d(TAG, "enableShapeRegular: " + z);
        this.mPaintInstance.enableShapeRegular(z);
    }

    public final void enableVibration() {
        this.mPaintInstance.enableVibration();
    }

    public final void enterColorExtractorMode() {
        String str;
        Context context = this.mContext;
        if (context == null) {
            Log.e(TAG, "Context is null, cannot enter color extractor mode");
        } else if (!Settings.canDrawOverlays(context)) {
            Intent intent = new Intent();
            intent.setAction("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            StringBuilder sb = new StringBuilder("package:");
            Context context2 = this.mContext;
            if (context2 != null) {
                str = context2.getPackageName();
            } else {
                str = null;
            }
            sb.append(str);
            intent.setData(Uri.parse(sb.toString()));
            Context context3 = this.mContext;
            if (context3 != null) {
                context3.startActivity(intent);
            }
        } else {
            Toolkit toolkit = this.mToolkit;
            if (toolkit != null) {
                toolkit.showColorExtractorView();
            }
            Toolkit toolkit2 = this.mToolkit;
            if (toolkit2 != null) {
                toolkit2.popupWindowDismiss();
            }
        }
    }

    public void extendCanvas(float f2) {
        if (f2 < 0.0f) {
            Log.d(TAG, "extendCanvas dy < 0");
            return;
        }
        Log.d(TAG, "extendCanvas dy: " + f2);
        this.mPaintInstance.extendCanvas(f2);
    }

    public Bitmap getCanvasBitmap() {
        return this.mPaintInstance.getCanvasBitmap();
    }

    public int getCanvasHeight() {
        return this.mPaintInstance.getCanvaHeight();
    }

    public float getContentOffsetX() {
        return this.mPaintInstance.getContentOffsetX();
    }

    public float getContentOffsetY() {
        return this.mPaintInstance.getContentOffsetY();
    }

    public float getContentScale() {
        return this.mPaintInstance.getContentScale();
    }

    public Paint getCurrentPaint() {
        return this.mPaintInstance.getCurrentPaint();
    }

    public int getDisplayHeight() {
        return this.mPaintInstance.getDiaplayHeight();
    }

    public FileCode getLoadedStatus() {
        return this.mPaintInstance.getLoadedStatus();
    }

    public int getMaxPaintHeight() {
        return this.mPaintInstance.getMaxPaintHeight();
    }

    public int getMenuHeightValue() {
        return this.mPaintInstance.getMenuHeightValue();
    }

    public float getMenuPositionX() {
        return this.mPaintInstance.getMenuPositionX();
    }

    public float getMenuPositionY() {
        return this.mPaintInstance.getMenuPositionY();
    }

    public int getMenuRotateValue() {
        return this.mPaintInstance.getMenuRotateValue();
    }

    public MenuType getMenuType() {
        return MenuType.values()[this.mPaintInstance.getMenuType()];
    }

    public int getMenuWidthValue() {
        return this.mPaintInstance.getMenuWidthValue();
    }

    public boolean getOnlyStylus() {
        return this.mPaintInstance.getOnlyStylus();
    }

    public long getPaintFileSize() {
        return this.mPaintInstance.getPaintFileSize();
    }

    public int getPaintHeight() {
        return this.mPaintInstance.getPaintHeight();
    }

    public boolean getPreviewStatus() {
        return this.mPreviewStatus;
    }

    public boolean getRedoStatus() {
        return this.mPaintInstance.getRedoStatus();
    }

    public Bitmap getRelativeCanvasBitmap() {
        return this.mPaintInstance.getRelativeCanvasBitmap();
    }

    public float getRotateIconPositionX() {
        return this.mPaintInstance.getRotateIconPositionX();
    }

    public float getRotateIconPositionY() {
        return this.mPaintInstance.getRotateIconPositionY();
    }

    public FileCode getSavedStatus() {
        return this.mPaintInstance.getSavedStatus();
    }

    public final Toolkit getToolkit$paint_release() {
        return this.mToolkit;
    }

    public float getTopBlank() {
        return this.mPaintInstance.getTopBlank();
    }

    public boolean getUndoStatus() {
        return this.mPaintInstance.getUndoStatus();
    }

    public void initCanvas(float[] fArr) {
        PaintInstance paintInstance = this.mPaintInstance;
        Intrinsics.checkNotNull(fArr);
        paintInstance.initCanvas(fArr);
    }

    public void initContent(float f2, float f3, float f4) {
        this.mPaintInstance.initContent(f2, f3, f4);
    }

    public boolean isChanged() {
        return this.mPaintInstance.isChanged();
    }

    public boolean isStrokeEmpty() {
        return this.mPaintInstance.isStrokeEmpty();
    }

    public FileCode load(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "dataPath");
        Log.d(TAG, "Load imagePath: " + str + ", dataPath: " + str2);
        return this.mPaintInstance.load(str, str2);
    }

    public void moveBy(float f2, float f3) {
        boolean z;
        StringBuilder a2 = d0f.a("PaintView moveBy， dx: ", f2, ", dy: ", f3, ", displayHeight: ");
        a2.append(getDisplayHeight());
        a2.append(", canvasHeight: ");
        a2.append(getCanvasHeight());
        Log.d(TAG, a2.toString());
        if (((float) getDisplayHeight()) - f3 > ((float) getCanvasHeight())) {
            Log.e(TAG, "error cannot move by");
        }
        boolean z2 = true;
        if (f2 == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (f3 != 0.0f) {
                z2 = false;
            }
            if (z2) {
                Log.d(TAG, "no need to move");
                return;
            }
        }
        this.mPaintInstance.moveBy(f2, f3);
    }

    public void onCreate(int i, boolean z) {
        onCreate(i, z, false);
    }

    public void onDestroy() {
        Log.d(TAG, "Life Cycle, PaintView onDestroy, " + hashCode());
        if (this.mEmergency && this.mDataPath != null && this.mIsEnableSaveData) {
            Log.d(TAG, "trigger emergency save");
            PaintInstance paintInstance = this.mPaintInstance;
            String str = this.mImagePath;
            String str2 = this.mDataPath;
            Intrinsics.checkNotNull(str2);
            paintInstance.save(str, str2, 1, Long.MAX_VALUE);
        }
        Toolkit toolkit = this.mToolkit;
        if (toolkit != null) {
            toolkit.setPaintView(null);
        }
        this.mPaintInstance.releaseGlobalRef();
        this.mPaintInstance.destroyRenderThread();
        this.mPaintInstance.exit();
        getViewTreeObserver().removeOnGlobalLayoutListener(getMGlobalLayoutListener());
        unregisterStylusConnectState();
        this.mContext = null;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNull(motionEvent);
        return updateGestureExclusionArea(motionEvent);
    }

    public void onPause() {
        this.mInvalid = true;
        Toolkit toolkit = this.mToolkit;
        if (toolkit != null) {
            toolkit.onPause$paint_release();
        }
        Log.d(TAG, "Life Cycle, PaintView onPause");
    }

    public void onResume() {
        Log.d(TAG, "Life Cycle, PaintView onResume");
        if (this.mViewType == 1 && this.mInvalid) {
            this.mPaintInstance.invalidate$paint_release();
        }
        Toolkit toolkit = this.mToolkit;
        if (toolkit != null) {
            toolkit.onResume$paint_release();
        }
    }

    public void onStart() {
        PaintTextureView paintTextureView;
        ci5.a(new StringBuilder("Life Cycle, PaintView onStart, mViewType: "), this.mViewType, TAG);
        int i = this.mViewType;
        if (i == 0) {
            PaintSurfaceView paintSurfaceView = this.mSurfaceView;
            if (paintSurfaceView != null) {
                paintSurfaceView.a();
            }
        } else if (i == 1 && (paintTextureView = this.mTextureView) != null) {
            paintTextureView.a();
        }
        this.mInvalid = false;
        if (this.mToolkit == null) {
            this.mToolkit = null;
            Toolkit.a aVar = Toolkit.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            aVar.getClass();
            if (Toolkit.a.c(context)) {
                setStylus(!getUseFingerStatus());
                return;
            }
            setStylus(false);
            soundSwitch(false);
        }
    }

    public void onStop() {
        Log.d(TAG, "Life Cycle, PaintView onStop");
        Toolkit toolkit = this.mToolkit;
        if (toolkit != null) {
            toolkit.popupWindowDismiss();
        }
        PaintSurfaceView paintSurfaceView = this.mSurfaceView;
        if (paintSurfaceView != null) {
            paintSurfaceView.c();
        }
        PaintTextureView paintTextureView = this.mTextureView;
        if (paintTextureView != null) {
            paintTextureView.c();
        }
    }

    @Override // com.oplus.aiunit.vision.eha.a
    public void onStylusConnectionChange() {
        Toolkit toolkit = this.mToolkit;
        if (toolkit != null) {
            toolkit.penListUpdate();
            return;
        }
        Toolkit.a aVar = Toolkit.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        aVar.getClass();
        if (Toolkit.a.c(context)) {
            setStylus(!getUseFingerStatus());
            return;
        }
        setStylus(false);
        soundSwitch(false);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent.getToolType(0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.mPreviewStatus || (!this.mFingerTouchEventEnabled && z)) {
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            requestUnbufferedDispatch(motionEvent);
        }
        if (this.mIsFloatWindow && !this.mFingerTouchEventEnabled && this.mScrolling) {
            rollEnd();
        }
        this.mPaintInstance.touchEvent$paint_release(motionEvent);
        this.mPaintInstance.touchEventSound$paint_release(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.mPaintInstance.windowFocusChanged(z);
    }

    public void readCanvasData() {
        this.mPaintInstance.readCanvasData();
    }

    public void redo() {
        this.mPaintInstance.redo();
    }

    public void removeLifeCycleListener() {
        this.mPaintInstance.setLifeCycleListener(null);
    }

    public void removeListener(d dVar) {
        this.mPaintInstance.removeListener(dVar);
    }

    public void removeSaveListener() {
        this.mPaintInstance.setSaveListener(null);
    }

    public void removeScrollListener() {
        this.mPaintInstance.setScrollListener(null);
    }

    public void removeZoomListener() {
        this.mPaintInstance.setZoomListener(null);
    }

    public void reset() {
        this.mPaintInstance.reset();
    }

    public void rollEnd() {
        Log.d(TAG, "PaintView rollEnd");
        if (this.mScrolling) {
            this.mPaintInstance.rollEnd();
            if (this.mViewType == 0 && this.mEnableOverlay && !this.mIsFloatWindow) {
                PaintSurfaceView paintSurfaceView = this.mSurfaceView;
                if (paintSurfaceView != null) {
                    paintSurfaceView.a();
                }
                PaintTextureView paintTextureView = this.mTextureView;
                if (paintTextureView != null) {
                    paintTextureView.b();
                }
            }
            this.mScrolling = false;
        }
    }

    @RequiresApi(29)
    public void rollStart() {
        rollStart(false);
    }

    public void rolling(float f2, boolean z) {
        PaintTextureView paintTextureView;
        Log.d(TAG, "PaintView rolling, dy:" + f2 + ", extendCanvas: " + z + ", dispalyHeight: " + getDisplayHeight() + ", canvasHeight: " + getCanvasHeight());
        if (!this.mScrolling) {
            Log.e(TAG, "error cannot rolling, not start");
            return;
        }
        if (((float) getDisplayHeight()) + f2 > ((float) getCanvasHeight())) {
            Log.e(TAG, "error cannot rolling, need extend");
        }
        PaintInstance.rolling$default(this.mPaintInstance, f2, z, false, 4, null);
        if (this.mEnableOverlay && (paintTextureView = this.mTextureView) != null) {
            Trace.beginSection("TextureView.overlaySync");
            paintTextureView.setOpaque(true);
            paintTextureView.setOpaque(false);
            Trace.endSection();
        }
    }

    public FileCode save(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str2, "dataPath");
        if (this.mIsEnableSaveData) {
            return this.mPaintInstance.save(str, str2, i, Long.MAX_VALUE);
        }
        Log.d(TAG, "data is loading busy,can not save at now");
        return FileCode.Busy;
    }

    public void saveDrawings(String str) {
        this.mPaintInstance.saveDrawings(str, 0);
    }

    public void savePreview(String str) {
        this.mPaintInstance.savePreview(str, 4294967295L);
    }

    public void saveRelativeCanvasInfo(int i, int i2, Rect rect, long j) {
        Intrinsics.checkNotNullParameter(rect, "initRect");
        this.mPaintInstance.saveRelativeCanvasInfo(i, i2, rect, j);
    }

    public void setBackground(Bitmap bitmap) {
        this.mPaintInstance.setBackground(bitmap);
    }

    public void setDarkTheme(boolean z) {
        this.mIsDarkTheme = z;
        this.mPaintInstance.setDarkTheme(z);
        Toolkit toolkit = this.mToolkit;
        if (toolkit != null) {
            toolkit.setDarkTheme(z);
        }
    }

    public void setEraser(Paint.EraserType eraserType, float f2) {
        this.mPaintInstance.setEraser(eraserType, f2);
    }

    public void setFingerZoom(boolean z) {
        this.mPaintInstance.setFingerZoom(z);
    }

    public void setLassoOperation(LassoOperation lassoOperation) {
        if (lassoOperation == LassoOperation.Save) {
            this.mPaintInstance.setCaptureSize(getMeasuredWidth(), getMeasuredHeight());
        }
        this.mPaintInstance.setSelectorOperation(lassoOperation);
    }

    public void setLifeCycleListener(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        this.mPaintInstance.setLifeCycleListener(bVar);
    }

    public void setMaxScale(float f2) {
        this.mPaintInstance.setMaxScale(f2);
    }

    public void setMinScale(float f2) {
        this.mPaintInstance.setMinScale(f2);
    }

    public void setPaint(Paint paint) {
        PaintInstance paintInstance = this.mPaintInstance;
        Intrinsics.checkNotNull(paint);
        paintInstance.setPaint(paint);
    }

    public void setPreviewStatus(boolean z) {
        Log.d(TAG, "Preview Status: old: " + this.mPreviewStatus + ", new: " + z);
        this.mPreviewStatus = z;
        if (this.mEnableOverlay) {
            if (z) {
                this.mViewType = 1;
                PaintTextureView paintTextureView = this.mTextureView;
                if (paintTextureView != null) {
                    paintTextureView.d(true);
                }
                PaintTextureView paintTextureView2 = this.mTextureView;
                if (paintTextureView2 != null) {
                    paintTextureView2.a();
                }
                PaintSurfaceView paintSurfaceView = this.mSurfaceView;
                if (paintSurfaceView != null) {
                    paintSurfaceView.b();
                }
                PaintSurfaceView paintSurfaceView2 = this.mSurfaceView;
                if (paintSurfaceView2 != null) {
                    paintSurfaceView2.d(false);
                }
            } else {
                this.mViewType = 0;
                if (!this.mIsFloatWindow) {
                    PaintTextureView paintTextureView3 = this.mTextureView;
                    if (paintTextureView3 != null) {
                        paintTextureView3.b();
                    }
                    PaintTextureView paintTextureView4 = this.mTextureView;
                    if (paintTextureView4 != null) {
                        paintTextureView4.d(false);
                    }
                }
                PaintSurfaceView paintSurfaceView3 = this.mSurfaceView;
                if (paintSurfaceView3 != null) {
                    paintSurfaceView3.d(true);
                }
                PaintSurfaceView paintSurfaceView4 = this.mSurfaceView;
                if (paintSurfaceView4 != null) {
                    paintSurfaceView4.a();
                }
            }
            PaintTextureView paintTextureView5 = this.mTextureView;
            if (paintTextureView5 != null) {
                paintTextureView5.invalidate();
            }
            PaintSurfaceView paintSurfaceView5 = this.mSurfaceView;
            if (paintSurfaceView5 != null) {
                paintSurfaceView5.invalidate();
            }
        }
    }

    public void setSaveListener(e eVar) {
        this.mPaintInstance.setSaveListener(eVar);
    }

    public void setScrollListener(f fVar) {
        this.mPaintInstance.setScrollListener(fVar);
    }

    public void setSelector() {
        this.mPaintInstance.setSelector();
    }

    public void setSelectorColor(int i) {
        this.mPaintInstance.setSelectorColor(((float) ((16711680 & i) >> 16)) / 255.0f, ((float) ((65280 & i) >> 8)) / 255.0f, ((float) (i & 255)) / 255.0f);
    }

    /* renamed from: setSmoothFilterInfo-qim9Vi0 */
    public void m88setSmoothFilterInfoqim9Vi0(int i, float f2) {
        this.mPaintInstance.m89setSmoothFilterInfoqim9Vi0(i, f2);
    }

    public void setStylus(boolean z) {
        this.mPaintInstance.setStylus(z);
    }

    public void setTextureViewRotate(float f2) {
        PaintTextureView paintTextureView = this.mTextureView;
        if (paintTextureView != null) {
            paintTextureView.setRotation(f2);
        }
    }

    public final void setToolkit$paint_release(Toolkit toolkit) {
        this.mToolkit = toolkit;
        if (toolkit != null) {
            toolkit.setDarkTheme(this.mIsDarkTheme);
        }
        Toolkit toolkit2 = this.mToolkit;
        if (toolkit2 != null) {
            toolkit2.enableColorExtraction(this.mEnableColorExtractor);
        }
        Toolkit toolkit3 = this.mToolkit;
        if (toolkit3 != null) {
            toolkit3.enableToolkitAutoFoldMenuItem(this.mIsFloatWindow);
        }
        Toolkit toolkit4 = this.mToolkit;
        if (toolkit4 != null) {
            toolkit4.enableStylusMenuItem(!this.mIsFloatWindow);
        }
        Toolkit toolkit5 = this.mToolkit;
        if (toolkit5 != null) {
            toolkit5.setGlobalMarkMode(this.mIsFloatWindow);
        }
        if (toolkit != null) {
            Log.d(TAG, "unregisterStylusConnectState with toolkit attached");
            unregisterStylusConnectState();
            return;
        }
        Log.d(TAG, "registerStylusConnectState with toolkit detached");
        registerStylusConnectState();
    }

    public final void setToolkitPopupWindow$paint_release(jjm jjm) {
        Intrinsics.checkNotNullParameter(jjm, "popupWindow");
    }

    public void setTopBlank(float f2) {
        this.mPaintInstance.setTopBlank(f2);
    }

    public void setUnlimitedScale(boolean z) {
        this.mPaintInstance.setUnlimitedScale(z);
    }

    public void setZoomListener(g gVar) {
        this.mPaintInstance.setZoomListener(gVar);
    }

    public void showCanvasBounds(boolean z) {
        this.mPaintInstance.showCanvasBounds(z);
    }

    public void soundSwitch(boolean z) {
        this.mPaintInstance.soundSwitch(z);
    }

    public final void startFunctionVibration() {
        this.mPaintInstance.startFunctionVibration();
    }

    public final void trackColorPickerUseTime(int i) {
        this.mPaintInstance.trackColorPickerUseTime(i);
    }

    public void undo() {
        this.mPaintInstance.undo();
    }

    public final void upLoadDataInRealTime() {
        this.mPaintInstance.upLoadDataInRealTime();
    }

    public void updateCanvas(float[] fArr) {
        PaintInstance paintInstance = this.mPaintInstance;
        Intrinsics.checkNotNull(fArr);
        paintInstance.updateDisplayRect(fArr);
    }

    public void updateContent(float f2, float f3, float f4) {
        this.mPaintInstance.updateContent(f2, f3, f4);
    }

    public void zoomEnd() {
        if (this.mZooming) {
            this.mZooming = false;
            this.mPaintInstance.refreshScreen();
        }
    }

    public void zoomStart() {
        if (!this.mZooming) {
            this.mZooming = true;
        }
    }

    public void zooming() {
        if (this.mZooming) {
            this.mPaintInstance.refreshScreen();
            if (this.mIsScreenShot) {
                PaintTextureView paintTextureView = this.mTextureView;
                if (paintTextureView != null) {
                    Intrinsics.checkNotNull(paintTextureView);
                    paintTextureView.invalidate();
                    return;
                }
                PaintSurfaceView paintSurfaceView = this.mSurfaceView;
                if (paintSurfaceView != null) {
                    Intrinsics.checkNotNull(paintSurfaceView);
                    paintSurfaceView.invalidate();
                }
            }
        }
    }

    public static /* synthetic */ void onCreate$default(PaintView paintView, int i, int i2, boolean z, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 4) != 0) {
                z = false;
            }
            paintView.onCreate(i, i2, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onCreate");
    }

    public void onCreate(int i, boolean z, boolean z2) {
        Log.d(TAG, "Life Cycle, PaintView onCreate");
        this.mPaintInstance.setVectorDraw(z && this.mEnableVectorDraw);
        PaintInstance.initRenderThread$default(this.mPaintInstance, false, 1, null);
        this.mPaintInstance.setDrawablePages(i, z2);
        if (this.mViewType == 0 && this.mEnableOverlay) {
            Log.d(TAG, "enable overlay");
            this.mPaintInstance.enableOverlay();
        }
    }

    public void rollStart(boolean z) {
        Log.d(TAG, "PaintView rollStart, mViewType: " + this.mViewType + ", width: " + getWidth() + ", height: " + getHeight());
        if (!this.mScrolling) {
            this.mScrolling = true;
            if (this.mViewType == 0 && this.mEnableOverlay && !this.mIsFloatWindow) {
                PaintTextureView paintTextureView = this.mTextureView;
                if (paintTextureView != null) {
                    paintTextureView.a();
                }
                PaintSurfaceView paintSurfaceView = this.mSurfaceView;
                if (paintSurfaceView != null) {
                    paintSurfaceView.b();
                }
            }
            this.mPaintInstance.rollStart(z);
        }
    }

    public void saveDrawings(String str, long j) {
        this.mPaintInstance.saveDrawings(str, j);
    }

    public void savePreview(String str, long j) {
        this.mPaintInstance.savePreview(str, j);
    }

    public void setSelectorColor(float f2, float f3, float f4) {
        this.mPaintInstance.setSelectorColor(f2, f4, f3);
    }

    public FileCode save(String str, String str2, int i, long j) {
        Intrinsics.checkNotNullParameter(str2, "dataPath");
        if (this.mIsEnableSaveData) {
            return this.mPaintInstance.save(str, str2, i, j);
        }
        Log.d(TAG, "data is loading busy,can not save at now");
        return FileCode.Busy;
    }

    public void onCreate(int i, int i2, boolean z) {
        Log.d(TAG, "Life Cycle, PaintView onCreate");
        this.mPaintInstance.setImageSize(i, i2);
        this.mIsScreenShot = true;
        this.mPaintInstance.initRenderThread(z);
        this.mPaintInstance.trackOverlay();
    }

    public void rolling(float f2, boolean z, boolean z2) {
        PaintTextureView paintTextureView;
        Log.d(TAG, "PaintView rolling, dy:" + f2 + ", extendCanvas: " + z + ", dispalyHeight: " + getDisplayHeight() + ", canvasHeight: " + getCanvasHeight() + ", needSync: " + z2);
        if (!this.mScrolling) {
            Log.e(TAG, "error cannot rolling, not start");
            return;
        }
        if (((float) getDisplayHeight()) + f2 > ((float) getCanvasHeight())) {
            Log.e(TAG, "error cannot rolling, need extend");
        }
        this.mPaintInstance.rolling(f2, z, z2);
        if (this.mEnableOverlay && (paintTextureView = this.mTextureView) != null) {
            Trace.beginSection("TextureView.overlaySync");
            paintTextureView.setOpaque(true);
            paintTextureView.setOpaque(false);
            Trace.endSection();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PaintView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PaintView(Context context) {
        this(context, (AttributeSet) null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PaintView(Context context, boolean z, int i) {
        this(context, (AttributeSet) null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mEnableOverlay = z;
        this.mViewType = i;
    }
}
