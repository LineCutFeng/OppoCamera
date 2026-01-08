package com.oplusos.vfxsdk.doodleengine.toolkit;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.OplusWindowManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.ak8;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.am2;
import com.oplus.aiunit.vision.awl;
import com.oplus.aiunit.vision.b85;
import com.oplus.aiunit.vision.bjm;
import com.oplus.aiunit.vision.c85;
import com.oplus.aiunit.vision.cg8;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.ct;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.djm;
import com.oplus.aiunit.vision.dm2;
import com.oplus.aiunit.vision.e85;
import com.oplus.aiunit.vision.eha;
import com.oplus.aiunit.vision.f3i;
import com.oplus.aiunit.vision.f85;
import com.oplus.aiunit.vision.fha;
import com.oplus.aiunit.vision.g85;
import com.oplus.aiunit.vision.gha;
import com.oplus.aiunit.vision.h27;
import com.oplus.aiunit.vision.hjm;
import com.oplus.aiunit.vision.ijm;
import com.oplus.aiunit.vision.jm2;
import com.oplus.aiunit.vision.km5;
import com.oplus.aiunit.vision.l75;
import com.oplus.aiunit.vision.ml4;
import com.oplus.aiunit.vision.tt3;
import com.oplus.aiunit.vision.us4;
import com.oplus.aiunit.vision.vk2;
import com.oplus.aiunit.vision.vs4;
import com.oplus.aiunit.vision.ws4;
import com.oplus.aiunit.vision.y5i;
import com.oplus.aiunit.vision.yve;
import com.oplus.aiunit.vision.z11;
import com.oplus.aiunit.vision.zmn;
import com.oplus.aiunit.vision.zr2;
import com.oplus.app.OplusScreenShotOptions;
import com.oplus.app.OplusScreenShotResult;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplusos.vfxsdk.doodleengine.Paint;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.R$anim;
import com.oplusos.vfxsdk.doodleengine.R$dimen;
import com.oplusos.vfxsdk.doodleengine.R$id;
import com.oplusos.vfxsdk.doodleengine.R$layout;
import com.oplusos.vfxsdk.doodleengine.R$string;
import com.oplusos.vfxsdk.doodleengine.R$style;
import com.oplusos.vfxsdk.doodleengine.R$styleable;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedImageView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitCheckedTextView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorExtractorView;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorPicker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitConstraintLayout;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitEraserMenu;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitExtractorShadow;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitGeometryMenu;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitStrokeSeeker;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.EraserType;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.PaletteButton;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.StableColorPageAdapter;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AILassoView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.AbsPenView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.BallPenView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.EraserView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.GeometryView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.LassoView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.MarkView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.PenView;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.PenViewAdapter;
import com.oplusos.vfxsdk.doodleengine.toolkit.penviews.PencilView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: Toolkit.kt */
@Metadata(d1 = {"\u0000\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0006¤\u0001±\u0002´\u0002\b\u0007\u0018\u0000 Ê\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u000bË\u0002\u001cÌ\u0002Í\u0002Î\u0002Ï\u0002B.\b\u0007\u0012\b\u0010Æ\u0002\u001a\u00030Å\u0002\u0012\f\b\u0002\u0010 \u0001\u001a\u0005\u0018\u00010\u0001\u0012\t\b\u0002\u0010Ç\u0002\u001a\u00020\u0006¢\u0006\u0006\bÈ\u0002\u0010É\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\tJ\b\u0010\u0014\u001a\u00020\u0004H\u0007J\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0006J0\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0014J\u0012\u0010 \u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020!J\u0006\u0010#\u001a\u00020!J\u0016\u0010&\u001a\u00020\t2\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020!J\u0016\u0010'\u001a\u00020\u00042\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020!J\u000e\u0010(\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020!J\u0006\u0010)\u001a\u00020\tJ\b\u0010*\u001a\u00020\u0004H\u0007J\b\u0010+\u001a\u00020\u0004H\u0014J\b\u0010,\u001a\u00020\u0004H\u0014J\u000f\u0010/\u001a\u00020\u0004H\u0000¢\u0006\u0004\b-\u0010.J\u000f\u00101\u001a\u00020\u0004H\u0000¢\u0006\u0004\b0\u0010.J\b\u00102\u001a\u00020\u0004H\u0016J\u000e\u00104\u001a\u00020\u00042\u0006\u00103\u001a\u00020\tJ\u0006\u00105\u001a\u00020\tJ\u001a\u00108\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u001e2\b\b\u0002\u00107\u001a\u00020\tH\u0016J\u0010\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0006H\u0016J\u0010\u0010:\u001a\u00020\u00042\u0006\u00109\u001a\u00020;H\u0016J\u0017\u0010>\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0006H\u0000¢\u0006\u0004\b<\u0010=J\u0006\u0010?\u001a\u00020\u0006J\b\u0010@\u001a\u00020\u0004H\u0016J\u0012\u0010C\u001a\u00020\u00042\b\u0010B\u001a\u0004\u0018\u00010AH\u0016J\b\u0010D\u001a\u00020\u0004H\u0016J\b\u0010E\u001a\u00020\u0004H\u0016J\u0010\u0010H\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH\u0016J\b\u0010I\u001a\u00020\u0004H\u0016J\u0010\u0010K\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020JH\u0016J\b\u0010L\u001a\u00020\u0004H\u0016J\b\u0010M\u001a\u00020\tH\u0016J\n\u0010N\u001a\u0004\u0018\u00010\u001eH\u0016J\n\u0010P\u001a\u0004\u0018\u00010OH\u0016J\u0012\u0010S\u001a\u00020\u00042\b\u0010R\u001a\u0004\u0018\u00010QH\u0016J\u0012\u0010U\u001a\u00020\u00042\b\u0010G\u001a\u0004\u0018\u00010TH\u0016J \u0010X\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u0006H\u0016J\u001c\u0010[\u001a\u00020\u00042\u0014\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010YJ\u000e\u0010]\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020\tJ\u0006\u0010^\u001a\u00020\u0004J\u0010\u0010`\u001a\u00020_2\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010a\u001a\u00020\u0004H\u0002J\b\u0010b\u001a\u00020\u0004H\u0002J\b\u0010c\u001a\u00020\u0004H\u0002J\b\u0010d\u001a\u00020\u0004H\u0003J\b\u0010e\u001a\u00020\u0004H\u0002J\u0010\u0010g\u001a\u00020\u00042\u0006\u0010f\u001a\u00020\u0006H\u0002J\b\u0010h\u001a\u00020\u0004H\u0002J\u0018\u0010l\u001a\u00020\u00042\u0006\u0010j\u001a\u00020i2\u0006\u0010k\u001a\u00020\tH\u0002J\b\u0010m\u001a\u00020\u0004H\u0002J\b\u0010n\u001a\u00020\u0004H\u0002J\b\u0010o\u001a\u00020\u0004H\u0002J\b\u0010p\u001a\u00020\u0004H\u0002J\b\u0010q\u001a\u00020\u0004H\u0002J\b\u0010r\u001a\u00020\tH\u0002J\u0010\u0010t\u001a\u00020\u00042\u0006\u00106\u001a\u00020sH\u0002J\b\u0010u\u001a\u00020\u0004H\u0002J\b\u0010v\u001a\u00020\u0004H\u0002J\b\u0010w\u001a\u00020\u0004H\u0002J\b\u0010x\u001a\u00020\u0004H\u0002J\b\u0010y\u001a\u00020\u0004H\u0002J\b\u0010z\u001a\u00020\u0004H\u0002J\b\u0010{\u001a\u00020\u0004H\u0002J\u0012\u0010}\u001a\u00020\u00042\b\u0010|\u001a\u0004\u0018\u00010sH\u0002J\b\u0010~\u001a\u00020\u0004H\u0002J\u0010\u0010\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020sH\u0002J\u0012\u0010\u0001\u001a\u00020\t2\u0007\u0010\u0001\u001a\u00020sH\u0002J\u0012\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020sH\u0002J\u0012\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020sH\u0002J\u0012\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020sH\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\u0012\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u001eH\u0002J\u0012\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020\u001eH\u0002J\u0014\u0010\u0001\u001a\u00020\u00042\t\u0010\u0001\u001a\u0004\u0018\u00010_H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\t\u0010\u0001\u001a\u00020\u0004H\u0003J\t\u0010\u0001\u001a\u00020\u0004H\u0002J\u0011\u0010\u0001\u001a\u00020_2\u0006\u0010\r\u001a\u00020\u0006H\u0002J*\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020_2\u0006\u00109\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u0006H\u0002J\u0012\u0010\u0001\u001a\u00020\u00042\u0007\u0010\u0001\u001a\u00020_H\u0002R\u001f\u0010 \u0001\u001a\u0005\u0018\u00010\u00018\u0006¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¥\u0001\u001a\u00030¤\u00018\u0002X\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0019\u0010§\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0019\u0010©\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¨\u0001R\u0019\u0010ª\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¨\u0001R\u0019\u0010«\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¨\u0001R\u0019\u0010¬\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010¨\u0001R\u0019\u0010­\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b­\u0001\u0010¨\u0001R\u0019\u0010®\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¨\u0001R\u0019\u0010¯\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010¨\u0001R\u0019\u0010°\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¨\u0001R\u0019\u0010±\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b±\u0001\u0010¨\u0001R\u0019\u0010²\u0001\u001a\u00020_8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010¨\u0001R\u0019\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\bB\u0010³\u0001R\u0019\u0010´\u0001\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0019\u0010¸\u0001\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010µ\u0001R\u0019\u0010¹\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u0019\u0010»\u0001\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0019\u0010½\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0001\u0010º\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010·\u0001R\u001b\u0010Â\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010·\u0001R\u001c\u0010Ä\u0001\u001a\u0005\u0018\u00010Ã\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010Æ\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010º\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R\u0019\u0010É\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010º\u0001R\u0019\u0010Ê\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010º\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001b\u0010Ð\u0001\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R,\u0010Ó\u0001\u001a\u0015\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040Ò\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0019\u0010Õ\u0001\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010µ\u0001R\u001c\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ü\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u001c\u0010ß\u0001\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bß\u0001\u0010Û\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010à\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bã\u0001\u0010Û\u0001R\u0017\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0010\u0010º\u0001R\u0019\u0010ä\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bä\u0001\u0010º\u0001R\u0019\u0010å\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bå\u0001\u0010º\u0001R\u0019\u0010æ\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010º\u0001R\u0018\u0010è\u0001\u001a\u00030ç\u00018\u0002X\u0004¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001b\u0010ê\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bê\u0001\u0010·\u0001R\u001c\u0010ì\u0001\u001a\u0005\u0018\u00010ë\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u001c\u0010ï\u0001\u001a\u0005\u0018\u00010î\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u001c\u0010ò\u0001\u001a\u0005\u0018\u00010ñ\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001c\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0019\u0010÷\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010º\u0001R\u0019\u0010ø\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bø\u0001\u0010º\u0001R\u0019\u0010ù\u0001\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bù\u0001\u0010º\u0001R\u001a\u0010û\u0001\u001a\u00030ú\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\"\u0010ÿ\u0001\u001a\r þ\u0001*\u0005\u0018\u00010ý\u00010ý\u00018\u0002X\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0002R\u0017\u0010\u0002\u001a\u00020!8\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010¼\u0001R\u0017\u0010\u0002\u001a\u00020!8\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010¼\u0001R\u001a\u0010\u0002\u001a\u00030\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u0019\u0010\u0002\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010µ\u0001R\u0019\u0010\u0002\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010µ\u0001R\u0019\u0010\u0002\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010µ\u0001R\u0019\u0010\u0002\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010¼\u0001R\u0018\u0010\u0002\u001a\u00030\u00028\u0002X\u0004¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R\u001c\u0010\u0002\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010Û\u0001R!\u0010\u0002\u001a\u00030\u00028BX\u0002¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002R\u001c\u0010\u0002\u001a\u0005\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010\u0002R#\u0010\u0002\u001a\u0005\u0018\u00010\u00028BX\u0002¢\u0006\u0010\n\u0006\b\u0002\u0010\u0002\u001a\u0006\b\u0002\u0010\u0002R\u001b\u0010\u0002\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0002\u0010·\u0001R\u001b\u0010 \u0002\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b \u0002\u0010·\u0001R\u0019\u0010¡\u0002\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010º\u0001R\u0019\u0010¢\u0002\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010º\u0001R\u001c\u0010£\u0002\u001a\u0005\u0018\u00010Ù\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b£\u0002\u0010Û\u0001R\u001c\u0010¥\u0002\u001a\u0005\u0018\u00010¤\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001c\u0010¨\u0002\u001a\u0005\u0018\u00010§\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010©\u0002R\u0019\u0010ª\u0002\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bª\u0002\u0010º\u0001R\u001e\u0010¬\u0002\u001a\t\u0012\u0004\u0012\u00020\u001e0«\u00028\u0002X\u0004¢\u0006\b\n\u0006\b¬\u0002\u0010­\u0002R\u0019\u0010®\u0002\u001a\u00020\u001e8\u0002@\u0002X.¢\u0006\b\n\u0006\b®\u0002\u0010·\u0001R\u0019\u0010¯\u0002\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0002\u0010µ\u0001R\u0019\u0010°\u0002\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b°\u0002\u0010º\u0001R\u0018\u0010²\u0002\u001a\u00030±\u00028\u0002X\u0004¢\u0006\b\n\u0006\b²\u0002\u0010³\u0002R\u0018\u0010µ\u0002\u001a\u00030´\u00028\u0002X\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010¶\u0002R\u0019\u0010·\u0002\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b·\u0002\u0010º\u0001R\u0019\u0010¸\u0002\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0002\u0010º\u0001R\u001c\u0010º\u0002\u001a\u0005\u0018\u00010¹\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bº\u0002\u0010»\u0002R\u001c\u0010½\u0002\u001a\u0005\u0018\u00010¼\u00028\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b½\u0002\u0010¾\u0002R\u0019\u0010¿\u0002\u001a\u00020J8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010À\u0002R\u001b\u0010Á\u0002\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÁ\u0002\u0010Â\u0002R\u001b\u0010Ã\u0002\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÃ\u0002\u0010Ä\u0002¨\u0006Ð\u0002"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/eha$a;", "", "checkMenuStatus", "", "zone", "setToolkitZone", "", "mark", "setGlobalMarkMode", "Lcom/oplusos/vfxsdk/doodleengine/Paint$Type;", "type", "getPaintColor", "status", "enableColorExtraction", "enableUseFingerMenuItem", "enableToolkitAutoFoldMenuItem", "enableStylusMenuItem", "showColorExtractorView", "reLayoutToolkit", "curOri", "setToolkitOrientation", "changed", "l", "t", "r", "b", "onLayout", "Landroid/view/View;", "v", "onClick", "", "setMenuRotation", "getCheckedPenViewPos", "rx", "ry", "handleLongClick", "handleClick", "onToolkitFold", "getExtraMenuEnable", "penListUpdate", "onAttachedToWindow", "onDetachedFromWindow", "onResume$paint_release", "()V", "onResume", "onPause$paint_release", "onPause", "onStylusConnectionChange", "enable", "setUndoRedoEnable", "isUndoRedoEnable", "penView", "isFinished", "addPenView", "color", "setBackground", "Landroid/graphics/Color;", "setExtractorColor$paint_release", "(I)V", "setExtractorColor", "getCurrentPaintColor", "popupWindowDismiss", "Lcom/oplusos/vfxsdk/doodleengine/PaintView;", "paintView", "setPaintView", "refreshUimode", "removeListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$f;", "listener", "setToolkitListener", "removeToolkitListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$d;", "setPenViewChangedListener", "hasLoadedData", "getUserFinger", "getExtraMenu", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$b;", "showListener", "setExtraPopupShowListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$e;", "setPenViewScrollListener", "rule", "ruleColor", "setAllPaintsColorWithRule", "Lkotlin/Function1;", "block", "setToast", "isDark", "setDarkTheme", "onToolkitThemeChanged", "Lcom/oplusos/vfxsdk/doodleengine/Paint;", "getPaint", "resetStrokeSeekerDialog", "resetEraserMenuDialog", "resetGeometryMenuDialog", "initColorExtractorView", "colorExtractorShowAnimation", "cost", "trackColorPickerUseTime", "resetColorPicker", "", "key", "value", "writeKeyState", "getUseFingerStatus", "getToolkitAutoFoldStatus", "resetExtraMenuDialog", "reAddPenView", "initData", "getSystemFeedbackStatus", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/AbsPenView;", "updateCurrentPenStatus", "inflateUndoRedo", "inflatePalette", "inflatePenViews", "inflateExtraMenu", "createExtraMenu", "refreshPaletteBtn", "refreshCheckedPenView", "child", "preparePenView", "setUndoRedoContainerVisibility", "getPenViewPos", "clicked", "handlePenViewLongClick", "handlePenViewClick", "anchor", "showStrokeAlphaWindow", "showEraserWindow", "updateEraserWindow", "showColorPickerWindow", "showExtraMenuWindow", MasterWatermarkJsonReader.ElementChild.PAINT, "setPaintInfoForPaintView", "triggerStylusDoubleClick", "toggleWithLastPenView", "toggleWithEraserView", "registerStylusConnectState", "unregisterStylusConnectState", "bluetoothUpdate", "registerBluetoothReceiver", "unregisterBluetoothReceiver", "bluetoothConnected", "bluetoothDisconnected", "registerDialogsBroadcast", "unregisterDialogsBroadcast", "registerStylusBroadcast", "unregisterStylusBroadcast", "verifyNecessaryPenViews", "savePaints", "getPaints", "getPaintWithType", "setPenColorWithRule", "reversePaintColor", "Landroid/util/AttributeSet;", "attrs", "Landroid/util/AttributeSet;", "getAttrs", "()Landroid/util/AttributeSet;", "com/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$m", "paintViewListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$m;", "pencilPaint", "Lcom/oplusos/vfxsdk/doodleengine/Paint;", "penPaint", "ballPenPaint", "markPaint", "geometryPaint", "lassoPaint", "aiLassoPaint", "eraserPaint", "currentPaint", "lastPaint", "lastDrawPaint", "Lcom/oplusos/vfxsdk/doodleengine/PaintView;", "penDir", "I", "bg", "Landroid/view/View;", "bgColor", "movable", "Z", "foldFactor", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "undoRedoEnable", "Landroid/view/ViewGroup;", "undoRedoContainer", "Landroid/view/ViewGroup;", "undo", "redo", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/PaletteButton;", "paletteBtn", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/PaletteButton;", "foreGroundRunning", "toolkitListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$f;", "isGlobalMarkMode", "isDarkMode", "penViewContainer", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/EraserView;", "eraserView", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/EraserView;", "checkedPenView", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/AbsPenView;", "Lkotlin/Function2;", "onCheckedChangeListener", "Lkotlin/jvm/functions/Function2;", "mZone", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitStrokeSeeker;", "strokeSeeker", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitStrokeSeeker;", "Lcom/oplus/aiunit/vision/l75;", "strokeSeekerDialog", "Lcom/oplus/aiunit/vision/l75;", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitEraserMenu;", "eraserMenu", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitEraserMenu;", "eraserMenuDialog", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitGeometryMenu;", "geometryMenu", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitGeometryMenu;", "geometryMenuDialog", "isUseFingerMenuItemVisible", "isToolkitAutoFoldMenuItemVisible", "isStylusMenuItemVisible", "Landroidx/constraintlayout/widget/ConstraintSet;", "constrainSet", "Landroidx/constraintlayout/widget/ConstraintSet;", "colorExtractorLayout", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorExtractorView;", "colorExtractorView", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorExtractorView;", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitExtractorShadow;", "colorExtractorShadow", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitExtractorShadow;", "Landroid/view/WindowManager;", "windowManager", "Landroid/view/WindowManager;", "Landroid/view/WindowManager$LayoutParams;", "layoutParams", "Landroid/view/WindowManager$LayoutParams;", "isColorExtractorViewShow", "isColorExtractorInit", "canRemoveColorExtractorView", "", "mDurationShow", "J", "Landroid/view/animation/Interpolator;", "kotlin.jvm.PlatformType", "mInterpolator", "Landroid/view/animation/Interpolator;", "extractorViewSize", "contentViewSize", "Lcom/oplus/aiunit/vision/km5;", "displayUtils", "Lcom/oplus/aiunit/vision/km5;", "navigationBarHeight", "screenWith", "screenHeight", "refreshRate", "Landroid/view/View$OnKeyListener;", "keyListener", "Landroid/view/View$OnKeyListener;", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorPicker;", "colorPicker", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/internal/DeToolkitColorPicker;", "colorPickerDialog", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "bottomAlertDialogBuilder$delegate", "Lkotlin/Lazy;", "getBottomAlertDialogBuilder", "()Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "bottomAlertDialogBuilder", "Landroidx/appcompat/app/AlertDialog;", "paintClearDialog", "Landroidx/appcompat/app/AlertDialog;", "Lcom/oplus/aiunit/vision/c85;", "lassoMenuHelper$delegate", "getLassoMenuHelper", "()Lcom/oplus/aiunit/vision/c85;", "lassoMenuHelper", "extraMenu", "extraLayout", "useFinger", "soundSwitch", "extraMenuDialog", "Landroid/widget/TextView;", "soundText", "Landroid/widget/TextView;", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "soundSwitchState", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "toolkitAutoFold", "Ljava/util/LinkedList;", "penViewList", "Ljava/util/LinkedList;", "inflateView", "lastOri", "inited", "com/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$dialogsReceiver$1", "dialogsReceiver", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$dialogsReceiver$1;", "com/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$stylusReceiver$1", "stylusReceiver", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$stylusReceiver$1;", "detached", "extraMenuEnable", "Lcom/oplus/aiunit/vision/eha$b;", "stylusConnectionRegister", "Lcom/oplus/aiunit/vision/eha$b;", "Landroid/media/AudioDeviceCallback;", "mAudioDeviceCallback", "Landroid/media/AudioDeviceCallback;", "penViewChangedListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$d;", "mExtraPopupShowListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$b;", "mPenViewScrollListener", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$e;", "Landroid/content/Context;", "context", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "c", "d", "e", "f", "paint_release"}, k = 1, mv = {1, 8, 0})
@SuppressLint({"UseSwitchCompatOrMaterialCode", "InflateParams", "WrongConstant"})
@SourceDebugExtension({"SMAP\nToolkit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toolkit.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2684:1\n1855#2,2:2685\n*S KotlinDebug\n*F\n+ 1 Toolkit.kt\ncom/oplusos/vfxsdk/doodleengine/toolkit/Toolkit\n*L\n1247#1:2685,2\n*E\n"})
/* loaded from: classes4.dex */
public final class Toolkit extends LinearLayout implements View.OnClickListener, eha.a {
    public static final a Companion = new a();
    private static final String SP_AI_LASSO;
    public static final String SP_ALLOW_USE_FINGER;
    private static final String SP_BALLPEN;
    public static final String SP_CURRENT_PAINT;
    private static final String SP_ERASER;
    private static final String SP_GEOMETRY;
    private static final String SP_LASSO;
    private static final String SP_LAST_DRAW_PAINT;
    private static final String SP_LAST_PAINT;
    private static final String SP_MARK;
    public static final String SP_PAINT_TOOLS;
    private static final String SP_PEN;
    private static final String SP_PENCIL;
    private static final String SP_THEME_MODE;
    private static final String SP_TOOLKIT_AUTO_FOLD;
    public static final String TAG;
    private static WaveformEffect mEffect;
    private static LinearmotorVibrator mLinearmotorVibrator;
    private static Vibrator mVibrator;
    private Paint aiLassoPaint;
    private final AttributeSet attrs;
    private Paint ballPenPaint;
    private View bg;
    private int bgColor;
    private final Lazy bottomAlertDialogBuilder$delegate;
    private boolean canRemoveColorExtractorView;
    private AbsPenView checkedPenView;
    private View colorExtractorLayout;
    private DeToolkitExtractorShadow colorExtractorShadow;
    private DeToolkitColorExtractorView colorExtractorView;
    private DeToolkitColorPicker colorPicker;
    private l75 colorPickerDialog;
    private final ConstraintSet constrainSet;
    private final float contentViewSize;
    private Paint currentPaint;
    private boolean detached;
    private final Toolkit$dialogsReceiver$1 dialogsReceiver;
    private km5 displayUtils;
    private boolean enableColorExtraction;
    private DeToolkitEraserMenu eraserMenu;
    private l75 eraserMenuDialog;
    private Paint eraserPaint;
    private EraserView eraserView;
    private View extraLayout;
    private View extraMenu;
    private l75 extraMenuDialog;
    private boolean extraMenuEnable;
    private final float extractorViewSize;
    private float foldFactor;
    private boolean foreGroundRunning;
    private DeToolkitGeometryMenu geometryMenu;
    private l75 geometryMenuDialog;
    private Paint geometryPaint;
    private View inflateView;
    private boolean inited;
    private boolean isColorExtractorInit;
    private boolean isColorExtractorViewShow;
    private boolean isDarkMode;
    private boolean isGlobalMarkMode;
    private boolean isStylusMenuItemVisible;
    private boolean isToolkitAutoFoldMenuItemVisible;
    private boolean isUseFingerMenuItemVisible;
    private final View.OnKeyListener keyListener;
    private final Lazy lassoMenuHelper$delegate;
    private Paint lassoPaint;
    private Paint lastDrawPaint;
    private int lastOri;
    private Paint lastPaint;
    private WindowManager.LayoutParams layoutParams;
    private AudioDeviceCallback mAudioDeviceCallback;
    private long mDurationShow;
    private b mExtraPopupShowListener;
    private final Interpolator mInterpolator;
    private e mPenViewScrollListener;
    private int mZone;
    private Paint markPaint;
    private boolean movable;
    private int navigationBarHeight;
    private Function2<? super AbsPenView, ? super Boolean, Unit> onCheckedChangeListener;
    private AlertDialog paintClearDialog;
    private PaintView paintView;
    private final m paintViewListener;
    private PaletteButton paletteBtn;
    private int penDir;
    private Paint penPaint;
    private d penViewChangedListener;
    private RecyclerView penViewContainer;
    private final LinkedList<View> penViewList;
    private Paint pencilPaint;
    private View redo;
    private float refreshRate;
    private int screenHeight;
    private int screenWith;
    private boolean soundSwitch;
    private COUISwitch soundSwitchState;
    private TextView soundText;
    private DeToolkitStrokeSeeker strokeSeeker;
    private l75 strokeSeekerDialog;
    private eha.b stylusConnectionRegister;
    private final Toolkit$stylusReceiver$1 stylusReceiver;
    private boolean toolkitAutoFold;
    private f toolkitListener;
    private View undo;
    private ViewGroup undoRedoContainer;
    private boolean undoRedoEnable;
    private boolean useFinger;
    private WindowManager windowManager;

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class a {

        /* compiled from: Toolkit.kt */
        /* renamed from: com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit$a$a */
        /* loaded from: classes4.dex */
        public /* synthetic */ class C1069a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f16259a;

            static {
                int[] iArr = new int[Paint.Type.values().length];
                try {
                    iArr[Paint.Type.PENCIL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Paint.Type.MARK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Paint.Type.BALLPEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Paint.Type.PEN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Paint.Type.GEOMETRY.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Paint.Type.LASSO.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Paint.Type.AILASSO.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Paint.Type.ERASER.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                f16259a = iArr;
            }
        }

        public static final Paint a(a aVar, SharedPreferences sharedPreferences, String str) {
            aVar.getClass();
            Paint paint = new Paint();
            paint.setType(sharedPreferences.getInt(str.concat("type"), 0));
            paint.setGeometryType(sharedPreferences.getInt(str.concat(Paint.M_GEOMETRY_TYPE), 0));
            paint.setEraserType(sharedPreferences.getInt(str.concat(Paint.M_ERASER_TYPE), 0));
            paint.setSize(sharedPreferences.getFloat(str.concat("size"), 0.0f));
            paint.setRed(sharedPreferences.getFloat(str.concat(Paint.M_RED), 0.0f));
            paint.setGreen(sharedPreferences.getFloat(str.concat(Paint.M_GREEN), 0.0f));
            paint.setBlue(sharedPreferences.getFloat(str.concat(Paint.M_BLUE), 0.0f));
            paint.setAlpha(sharedPreferences.getFloat(str.concat("alpha"), 1.0f));
            return paint;
        }

        public static boolean b() {
            return Intrinsics.areEqual(Build.MODEL, "OPD2102");
        }

        public static boolean c(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (eha.c(context)) {
                Log.i(Toolkit.TAG, "found ipemanager package");
                if (b()) {
                    Log.i(Toolkit.TAG, "this is Reeves");
                    return true;
                } else if (eha.b(context)) {
                    Log.i(Toolkit.TAG, "stylus is connected");
                    if (eha.a(context)) {
                        return true;
                    }
                    Log.i(Toolkit.TAG, "Stylus is not supported on current screen");
                    return false;
                }
            } else {
                Log.i(Toolkit.TAG, "don't find ipemanager package");
            }
            return false;
        }

        public static void d(SharedPreferences.Editor editor, String str, Paint paint) {
            Intrinsics.checkNotNullParameter(editor, "editor");
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(paint, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
            editor.putInt(str.concat("type"), paint.getMType().ordinal());
            editor.putInt(str.concat(Paint.M_GEOMETRY_TYPE), paint.getMGeometryType().ordinal());
            editor.putInt(str.concat(Paint.M_ERASER_TYPE), paint.getMEraserType().ordinal());
            editor.putFloat(str.concat("size"), paint.getMSize());
            editor.putFloat(str.concat(Paint.M_RED), paint.getMRed());
            editor.putFloat(str.concat(Paint.M_GREEN), paint.getMGreen());
            editor.putFloat(str.concat(Paint.M_BLUE), paint.getMBlue());
            editor.putFloat(str.concat("alpha"), paint.getMAlpha());
            editor.apply();
        }

        public static void e(Context context, ArrayList arrayList, Paint.Type type) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(arrayList, "paints");
            Intrinsics.checkNotNullParameter(type, "defaultType");
            Log.d(Toolkit.TAG, "setDefaultPaintAttrs: defaultType: " + type);
            SharedPreferences sharedPreferences = context.getSharedPreferences(Toolkit.SP_PAINT_TOOLS, 0);
            int i = sharedPreferences.getInt(Toolkit.SP_CURRENT_PAINT, -1);
            if (i != -1) {
                Log.i(Toolkit.TAG, "sp_current_paint is not empty, don't need save it again[" + i + ']');
                return;
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Paint paint = (Paint) it.next();
                Paint.Type mType = paint.getMType();
                Intrinsics.checkNotNullParameter(mType, "type");
                switch (C1069a.f16259a[mType.ordinal()]) {
                    case 2:
                        str = Toolkit.SP_MARK;
                        break;
                    case 3:
                        str = Toolkit.SP_BALLPEN;
                        break;
                    case 4:
                        str = Toolkit.SP_PEN;
                        break;
                    case 5:
                        str = Toolkit.SP_GEOMETRY;
                        break;
                    case 6:
                        str = Toolkit.SP_LASSO;
                        break;
                    case 7:
                        str = Toolkit.SP_AI_LASSO;
                        break;
                    case 8:
                        str = Toolkit.SP_ERASER;
                        break;
                    default:
                        str = Toolkit.SP_PENCIL;
                        break;
                }
                Intrinsics.checkNotNullExpressionValue(edit, "editor");
                Intrinsics.checkNotNullExpressionValue(paint, MasterWatermarkJsonReader.ElementChild.PAINT);
                d(edit, str, paint);
            }
            edit.putInt(Toolkit.SP_CURRENT_PAINT, type.ordinal());
            Paint.Type type2 = Paint.Type.ERASER;
            if (type == type2) {
                Log.d(Toolkit.TAG, "defaultType can not equal to lastType,chang last type to BALLPEN");
                type = Paint.Type.BALLPEN;
                type2 = type;
            }
            edit.putInt(Toolkit.SP_LAST_PAINT, type2.ordinal());
            edit.putInt(Toolkit.SP_LAST_DRAW_PAINT, type.ordinal());
            edit.apply();
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public interface b {
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class c implements View.OnTouchListener {

        /* renamed from: a */
        public final Toolkit f16260a;
        public final Interpolator b;
        public final DeToolkitColorExtractorView c;
        public final DeToolkitExtractorShadow d;
        public final WindowManager e;
        public Bitmap f;
        public final int g;
        public final int h;
        public int j;
        public int k;
        public int l;
        public int m;
        public int n;
        public int o;
        public long s;
        public final long i = 150;
        public final OplusScreenShotOptions p = new OplusScreenShotOptions();
        public final OplusWindowManager q = new OplusWindowManager();
        public OplusScreenShotResult r = new OplusScreenShotResult();
        public final a t = new a(this);

        /* compiled from: Toolkit.kt */
        /* loaded from: classes4.dex */
        public static final class a implements Animation.AnimationListener {

            /* renamed from: a */
            public final /* synthetic */ c f16261a;

            public a(c cVar) {
                this.f16261a = cVar;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                c cVar = this.f16261a;
                WindowManager windowManager = cVar.e;
                if (windowManager != null) {
                    windowManager.removeView(cVar.f16260a.colorExtractorLayout);
                }
                cVar.f16260a.isColorExtractorViewShow = false;
                DeToolkitColorExtractorView deToolkitColorExtractorView = cVar.c;
                if (deToolkitColorExtractorView != null) {
                    deToolkitColorExtractorView.postDelayed(new dm2(cVar, 7), 100);
                }
                Log.d(Toolkit.TAG, "colorExtractorView status: removed because animationEnd");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        }

        public c(Toolkit toolkit, Interpolator interpolator) {
            Intrinsics.checkNotNullParameter(toolkit, "toolkit");
            Intrinsics.checkNotNullParameter(interpolator, "interpolator");
            this.f16260a = toolkit;
            this.b = interpolator;
            this.c = toolkit.colorExtractorView;
            this.d = toolkit.colorExtractorShadow;
            this.e = toolkit.windowManager;
            int i = (int) toolkit.extractorViewSize;
            this.g = i;
            this.h = (i - ((int) toolkit.contentViewSize)) / 2;
            this.l = toolkit.screenHeight;
            this.m = toolkit.screenWith;
        }

        /* JADX WARNING: Removed duplicated region for block: B:24:0x009a  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x00a3  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00ba  */
        @androidx.annotation.RequiresApi(31)
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(android.view.MotionEvent r6) {
            /*
                r5 = this;
                int r0 = r6.getAction()
                r1 = 0
                if (r0 != 0) goto L_0x0059
                r0 = 2
                int[] r0 = new int[r0]
                com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit r2 = r5.f16260a
                android.view.View r2 = com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.access$getColorExtractorLayout$p(r2)
                if (r2 == 0) goto L_0x0015
                r2.getLocationOnScreen(r0)
            L_0x0015:
                r2 = 0
                r2 = r0[r2]
                r5.k = r2
                r2 = 1
                r0 = r0[r2]
                r5.j = r0
                com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit r0 = r5.f16260a
                android.view.View r0 = com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.access$getColorExtractorLayout$p(r0)
                if (r0 == 0) goto L_0x0030
                int r0 = r0.getMeasuredHeight()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L_0x0031
            L_0x0030:
                r0 = r1
            L_0x0031:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r0 = r0.intValue()
                r5.l = r0
                com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit r0 = r5.f16260a
                android.view.View r0 = com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.access$getColorExtractorLayout$p(r0)
                if (r0 == 0) goto L_0x004b
                int r0 = r0.getMeasuredWidth()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto L_0x004c
            L_0x004b:
                r0 = r1
            L_0x004c:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r0 = r0.intValue()
                r5.m = r0
                com.oplus.app.OplusScreenShotOptions r0 = r5.p
                r0.mFullDisplay = r2
            L_0x0059:
                float r0 = r6.getRawX()
                int r0 = (int) r0
                float r6 = r6.getRawY()
                int r6 = (int) r6
                android.graphics.Rect r2 = new android.graphics.Rect
                int r3 = r0 + -3
                int r4 = r6 + -3
                int r0 = r0 + 4
                int r6 = r6 + 4
                r2.<init>(r3, r4, r0, r6)
                com.oplus.app.OplusScreenShotOptions r6 = r5.p
                r6.mSourceCrop = r2
                android.view.OplusWindowManager r6 = r5.q
                com.oplus.app.OplusScreenShotOptions r0 = r5.p
                com.oplus.app.OplusScreenShotResult r6 = r6.getScreenshot(r0)
                if (r6 == 0) goto L_0x0093
                r5.r = r6
                android.hardware.HardwareBuffer r6 = r6.mHardwareBuffer
                if (r6 == 0) goto L_0x0093
                com.oplus.app.OplusScreenShotResult r6 = r5.r
                android.hardware.HardwareBuffer r6 = r6.mHardwareBuffer
                android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SRGB
                android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
                android.graphics.Bitmap r6 = android.graphics.Bitmap.wrapHardwareBuffer(r6, r0)
                goto L_0x0094
            L_0x0093:
                r6 = r1
            L_0x0094:
                com.oplus.app.OplusScreenShotResult r0 = r5.r
                android.hardware.HardwareBuffer r0 = r0.mHardwareBuffer
                if (r0 == 0) goto L_0x00a1
                com.oplus.app.OplusScreenShotResult r0 = r5.r
                android.hardware.HardwareBuffer r0 = r0.mHardwareBuffer
                r0.close()
            L_0x00a1:
                if (r6 == 0) goto L_0x00ba
                android.graphics.Bitmap r0 = r6.asShared()
                r5.f = r0
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r5 != 0) goto L_0x00c3
                android.hardware.HardwareBuffer r5 = r6.getHardwareBuffer()
                r5.close()
                r6.recycle()
                goto L_0x00c3
            L_0x00ba:
                java.lang.String r6 = "PAINT:Toolkit"
                java.lang.String r0 = "get screen shot failed"
                android.util.Log.d(r6, r0)
                r5.f = r1
            L_0x00c3:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.c.a(android.view.MotionEvent):void");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0050, code lost:
            if (r3 != 3) goto L_0x0102;
         */
        @Override // android.view.View.OnTouchListener
        @androidx.annotation.RequiresApi(31)
        @android.annotation.SuppressLint({"ClickableViewAccessibility"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onTouch(android.view.View r10, android.view.MotionEvent r11) {
            /*
            // Method dump skipped, instructions count: 259
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.c.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public interface d {
        void a(float f, AbsPenView absPenView, AbsPenView absPenView2, boolean z);

        void b(boolean z);

        boolean c();
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public interface e {
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public interface f {
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16263a;

        static {
            int[] iArr = new int[Paint.Type.values().length];
            try {
                iArr[Paint.Type.PENCIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Paint.Type.MARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Paint.Type.BALLPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Paint.Type.PEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Paint.Type.GEOMETRY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Paint.Type.LASSO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Paint.Type.AILASSO.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Paint.Type.ERASER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f16263a = iArr;
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class h extends Lambda implements Function0<COUIAlertDialogBuilder> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context, Toolkit toolkit) {
            super(0);
            this.$context = context;
            this.this$0 = toolkit;
        }

        public static final void invoke$lambda$2$lambda$0(Toolkit toolkit, DialogInterface dialogInterface, int i) {
            Intrinsics.checkNotNullParameter(toolkit, "this$0");
            PaintView paintView = toolkit.paintView;
            if (paintView != null) {
                paintView.clear();
            }
            DeToolkitEraserMenu deToolkitEraserMenu = toolkit.eraserMenu;
            if (deToolkitEraserMenu != null) {
                deToolkitEraserMenu.h = false;
            }
            dialogInterface.dismiss();
        }

        public static final void invoke$lambda$2$lambda$1(Toolkit toolkit, DialogInterface dialogInterface, int i) {
            boolean z;
            Intrinsics.checkNotNullParameter(toolkit, "this$0");
            if (Intrinsics.areEqual(toolkit.currentPaint, toolkit.eraserPaint)) {
                DeToolkitEraserMenu deToolkitEraserMenu = toolkit.eraserMenu;
                boolean z2 = false;
                if (deToolkitEraserMenu != null) {
                    if (deToolkitEraserMenu.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    deToolkitEraserMenu.h = false;
                    if (z) {
                        z2 = true;
                    }
                }
                if (z2) {
                    AbsPenView absPenView = toolkit.checkedPenView;
                    Intrinsics.checkNotNull(absPenView);
                    toolkit.showEraserWindow(absPenView);
                }
            }
            dialogInterface.dismiss();
        }

        @Override // kotlin.jvm.functions.Function0
        public final COUIAlertDialogBuilder invoke() {
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.$context, R$style.COUIAlertDialog_Bottom);
            Toolkit toolkit = this.this$0;
            cOUIAlertDialogBuilder.mo84setTitle(R$string.de_toolkit_is_erase_all_strokes);
            if (toolkit.isGlobalMarkMode) {
                cOUIAlertDialogBuilder.setWindowType(2038);
            }
            cOUIAlertDialogBuilder.setNeutralButton(R$string.de_toolkit_erase, (DialogInterface.OnClickListener) new ak8(toolkit, 3));
            cOUIAlertDialogBuilder.setBlurBackgroundDrawable(true);
            cOUIAlertDialogBuilder.setNegativeButton(R$string.de_toolkit_cancel, (DialogInterface.OnClickListener) new yve(toolkit, 1));
            return cOUIAlertDialogBuilder;
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class j extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.currentPaint.setMAlpha(((float) Color.alpha(i)) / 255.0f);
            this.this$0.currentPaint.setMRed(((float) Color.red(i)) / 255.0f);
            this.this$0.currentPaint.setMGreen(((float) Color.green(i)) / 255.0f);
            this.this$0.currentPaint.setMBlue(((float) Color.blue(i)) / 255.0f);
            this.this$0.refreshCheckedPenView();
            Toolkit toolkit = this.this$0;
            toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class k extends Lambda implements Function0<c85> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Toolkit toolkit, Context context) {
            super(0);
            this.this$0 = toolkit;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final c85 invoke() {
            if (this.this$0.paintView != null) {
                Context context = this.$context;
                PaintView paintView = this.this$0.paintView;
                Intrinsics.checkNotNull(paintView);
                return new c85(context, paintView);
            }
            Log.e(Toolkit.TAG, "create lasso menu error: paint view is null.");
            return null;
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class l extends Lambda implements Function2<AbsPenView, Boolean, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Toolkit toolkit) {
            super(2);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(AbsPenView absPenView, Boolean bool) {
            invoke(absPenView, bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(AbsPenView absPenView, boolean z) {
            PaletteButton paletteButton;
            Intrinsics.checkNotNullParameter(absPenView, "penView");
            if (z) {
                this.this$0.updateCurrentPenStatus(absPenView);
                if (this.this$0.currentPaint.getMType().compareTo(Paint.Type.LASSO) < 0) {
                    PaletteButton paletteButton2 = this.this$0.paletteBtn;
                    if (paletteButton2 != null) {
                        paletteButton2.setBrushType(PaletteButton.BrushType.PAINT);
                    }
                } else if (Intrinsics.areEqual(this.this$0.currentPaint, this.this$0.eraserPaint)) {
                    PaletteButton paletteButton3 = this.this$0.paletteBtn;
                    if (paletteButton3 != null) {
                        paletteButton3.setBrushType(PaletteButton.BrushType.ERASER);
                    }
                } else if (Intrinsics.areEqual(this.this$0.currentPaint, this.this$0.lassoPaint)) {
                    PaletteButton paletteButton4 = this.this$0.paletteBtn;
                    if (paletteButton4 != null) {
                        paletteButton4.setBrushType(PaletteButton.BrushType.LASSO);
                    }
                } else if (Intrinsics.areEqual(this.this$0.currentPaint, this.this$0.aiLassoPaint) && (paletteButton = this.this$0.paletteBtn) != null) {
                    paletteButton.setBrushType(PaletteButton.BrushType.LASSO);
                }
                Log.d(Toolkit.TAG, "changed checked pen view: " + absPenView);
                if (absPenView.getPaint$paint_release() != null) {
                    PaintView paintView = this.this$0.paintView;
                    if (paintView != null) {
                        paintView.setPreviewStatus(false);
                    }
                    Toolkit toolkit = this.this$0;
                    Paint paint$paint_release = absPenView.getPaint$paint_release();
                    Intrinsics.checkNotNull(paint$paint_release);
                    toolkit.setPaintInfoForPaintView(paint$paint_release);
                    Paint paint$paint_release2 = absPenView.getPaint$paint_release();
                    Intrinsics.checkNotNull(paint$paint_release2);
                    int b = ijm.b(paint$paint_release2);
                    DeToolkitColorPicker deToolkitColorPicker = this.this$0.colorPicker;
                    if (deToolkitColorPicker != null) {
                        deToolkitColorPicker.d(Integer.valueOf(b));
                    }
                    this.this$0.refreshPaletteBtn();
                    return;
                }
                PaintView paintView2 = this.this$0.paintView;
                if (paintView2 != null) {
                    paintView2.setPreviewStatus(true);
                }
            }
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class o extends AudioDeviceCallback {

        /* renamed from: a */
        public final /* synthetic */ Toolkit f16268a;

        public o(Toolkit toolkit) {
            this.f16268a = toolkit;
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            super.onAudioDevicesAdded(audioDeviceInfoArr);
            if (audioDeviceInfoArr != null) {
                Toolkit toolkit = this.f16268a;
                if (toolkit.foreGroundRunning) {
                    Iterator it = ArrayIteratorKt.iterator(audioDeviceInfoArr);
                    while (it.hasNext()) {
                        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) it.next();
                        if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 26) {
                            toolkit.bluetoothConnected();
                        }
                    }
                }
            }
        }

        @Override // android.media.AudioDeviceCallback
        public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioDeviceInfo audioDeviceInfo;
            super.onAudioDevicesRemoved(audioDeviceInfoArr);
            Toolkit toolkit = this.f16268a;
            if (toolkit.foreGroundRunning) {
                toolkit.bluetoothUpdate();
            }
            StringBuilder sb = new StringBuilder("onAudioDevicesRemoved: ");
            if (audioDeviceInfoArr != null) {
                audioDeviceInfo = audioDeviceInfoArr[0];
            } else {
                audioDeviceInfo = null;
            }
            Intrinsics.checkNotNull(audioDeviceInfo);
            sb.append(audioDeviceInfo.getType());
            Log.e(Toolkit.TAG, sb.toString());
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class p extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.currentPaint.setMAlpha(((float) Color.alpha(i)) / 255.0f);
            this.this$0.currentPaint.setMRed(((float) Color.red(i)) / 255.0f);
            this.this$0.currentPaint.setMGreen(((float) Color.green(i)) / 255.0f);
            this.this$0.currentPaint.setMBlue(((float) Color.blue(i)) / 255.0f);
            this.this$0.refreshCheckedPenView();
            PaletteButton paletteButton = this.this$0.paletteBtn;
            if (paletteButton != null) {
                paletteButton.d(Integer.valueOf(i));
            }
            Toolkit toolkit = this.this$0;
            toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class q extends Lambda implements Function1<Paint.Stroke, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Paint.Stroke stroke) {
            invoke(stroke);
            return Unit.INSTANCE;
        }

        public final void invoke(Paint.Stroke stroke) {
            Intrinsics.checkNotNullParameter(stroke, "it");
            if (!(this.this$0.currentPaint.getMType() == Paint.Type.LASSO || this.this$0.currentPaint.getMType() == Paint.Type.AILASSO)) {
                this.this$0.currentPaint.setMSize(this.this$0.currentPaint.calculatePaintSizeByStroke(stroke));
            }
            Toolkit toolkit = this.this$0;
            toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
            Log.d(Toolkit.TAG, "stroke changed from eraser picker: " + this.this$0.currentPaint);
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class r extends Lambda implements Function1<EraserType, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EraserType eraserType) {
            invoke(eraserType);
            return Unit.INSTANCE;
        }

        public final void invoke(EraserType eraserType) {
            Paint.EraserType eraserType2;
            Intrinsics.checkNotNullParameter(eraserType, "it");
            if (eraserType == EraserType.ClearEraser) {
                Toolkit toolkit = this.this$0;
                toolkit.paintClearDialog = toolkit.getBottomAlertDialogBuilder().show();
                l75 l75 = this.this$0.eraserMenuDialog;
                if (l75 != null) {
                    l75.dismiss();
                    return;
                }
                return;
            }
            Log.d(Toolkit.TAG, "currentPaint size: " + this.this$0.currentPaint.getMSize());
            Paint paint = this.this$0.currentPaint;
            if (eraserType == EraserType.PointEraser) {
                eraserType2 = Paint.EraserType.POINT;
            } else {
                eraserType2 = Paint.EraserType.LINE;
            }
            paint.setMEraserType(eraserType2);
            Toolkit toolkit2 = this.this$0;
            toolkit2.setPaintInfoForPaintView(toolkit2.currentPaint);
            this.this$0.updateEraserWindow();
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class s extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            Paint paint = this.this$0.currentPaint;
            Paint.GeometryType.Companion.getClass();
            paint.setMGeometryType(Paint.GeometryType.values()[i]);
            Toolkit toolkit = this.this$0;
            toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
            Log.d(Toolkit.TAG, "geometry type: " + i);
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class t extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            if (i == 0) {
                PaintView paintView = this.this$0.paintView;
                if (paintView != null) {
                    paintView.drawSizePoint(((float) i) / 100.0f);
                }
            } else if (i > 100) {
                PaintView paintView2 = this.this$0.paintView;
                if (paintView2 != null) {
                    paintView2.drawSizePoint(((float) i) / 100.0f);
                }
                this.this$0.currentPaint.setMSize(((float) (i - 100)) / 100.0f);
            } else {
                this.this$0.currentPaint.setMSize(((float) i) / 100.0f);
            }
            Toolkit toolkit = this.this$0;
            toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
            Log.d(Toolkit.TAG, "geometry size: " + this.this$0.currentPaint.getMSize());
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class u extends Lambda implements Function1<Paint.Stroke, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Paint.Stroke stroke) {
            invoke(stroke);
            return Unit.INSTANCE;
        }

        public final void invoke(Paint.Stroke stroke) {
            Intrinsics.checkNotNullParameter(stroke, "it");
            if (!(this.this$0.currentPaint.getMType() == Paint.Type.LASSO || this.this$0.currentPaint.getMType() == Paint.Type.AILASSO)) {
                this.this$0.currentPaint.setMSize(this.this$0.currentPaint.calculatePaintSizeByStroke(stroke));
            }
            Toolkit toolkit = this.this$0;
            toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
            Log.d(Toolkit.TAG, "stroke changed from alpha&stroke picker: " + this.this$0.currentPaint);
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class v extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.currentPaint.setMAlpha(((float) i) / 100.0f);
            Log.d(Toolkit.TAG, "alpha changed from alpha&stroke picker: " + this.this$0.currentPaint);
            DeToolkitColorPicker deToolkitColorPicker = this.this$0.colorPicker;
            if (deToolkitColorPicker != null) {
                deToolkitColorPicker.d(Integer.valueOf(ijm.b(this.this$0.currentPaint)));
            }
            Toolkit toolkit = this.this$0;
            toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Toolkit(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void addPenView$default(Toolkit toolkit, View view, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        toolkit.addPenView(view, z);
    }

    public final void bluetoothConnected() {
        al2.a(new StringBuilder("bluetooth connected, soundSwitch: "), this.soundSwitch, TAG);
        this.soundSwitch = false;
        COUISwitch cOUISwitch = this.soundSwitchState;
        if (cOUISwitch != null) {
            cOUISwitch.setChecked(false);
        }
        PaintView paintView = this.paintView;
        if (paintView != null) {
            paintView.soundSwitch(this.soundSwitch);
        }
        COUISwitch cOUISwitch2 = this.soundSwitchState;
        if (cOUISwitch2 != null) {
            cOUISwitch2.setEnabled(false);
        }
        TextView textView = this.soundText;
        if (textView != null) {
            textView.setEnabled(false);
        }
    }

    private final void bluetoothDisconnected() {
        al2.a(new StringBuilder("bluetooth disconnected, soundSwitch: "), this.soundSwitch, TAG);
        COUISwitch cOUISwitch = this.soundSwitchState;
        if (cOUISwitch != null) {
            cOUISwitch.setEnabled(true);
        }
        TextView textView = this.soundText;
        if (textView != null) {
            textView.setEnabled(true);
        }
        boolean z = getContext().getSharedPreferences(SP_PAINT_TOOLS, 0).getBoolean("allow_play_sound", false);
        this.soundSwitch = z;
        COUISwitch cOUISwitch2 = this.soundSwitchState;
        if (cOUISwitch2 != null) {
            cOUISwitch2.setChecked(z);
        }
        PaintView paintView = this.paintView;
        if (paintView != null) {
            paintView.soundSwitch(this.soundSwitch);
        }
    }

    public final void bluetoothUpdate() {
        Object systemService = getContext().getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(3);
        Intrinsics.checkNotNullExpressionValue(devices, "devices");
        boolean z = false;
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 8) {
                Log.d(TAG, "Connected bluetooth type: " + audioDeviceInfo.getType());
                z = true;
                break;
            }
        }
        if (z) {
            bluetoothConnected();
        } else {
            bluetoothDisconnected();
        }
    }

    private final void colorExtractorShowAnimation() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(this.mDurationShow);
        alphaAnimation.setInterpolator(this.mInterpolator);
        alphaAnimation.setAnimationListener(new i(this));
        DeToolkitColorExtractorView deToolkitColorExtractorView = this.colorExtractorView;
        if (deToolkitColorExtractorView != null) {
            deToolkitColorExtractorView.startAnimation(alphaAnimation);
        }
        this.isColorExtractorViewShow = true;
    }

    private final void createExtraMenu() {
        View view;
        View view2 = null;
        if (this.movable) {
            this.extraLayout = LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_extramenu_m_h, (ViewGroup) null);
        } else {
            int i2 = this.lastOri;
            if (i2 == 0) {
                this.extraLayout = LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_extramenu_h, (ViewGroup) null);
            } else if (i2 == 1) {
                this.extraLayout = LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_extramenu_v, (ViewGroup) null);
            }
        }
        View view3 = this.extraLayout;
        if (view3 != null) {
            view2 = view3.findViewById(R$id.extra_menu);
        }
        this.extraMenu = view2;
        if (view2 != null) {
            view2.setContentDescription(getContext().getString(R$string.de_toolkit_setting));
        }
        if (!this.movable && (view = this.extraMenu) != null) {
            view.setOnClickListener(this);
        }
        View view4 = this.extraMenu;
        if (view4 != null) {
            view4.setVisibility(0);
        }
    }

    public final COUIAlertDialogBuilder getBottomAlertDialogBuilder() {
        return (COUIAlertDialogBuilder) this.bottomAlertDialogBuilder$delegate.getValue();
    }

    public final c85 getLassoMenuHelper() {
        return (c85) this.lassoMenuHelper$delegate.getValue();
    }

    private final Paint getPaint(Paint.Type type) {
        switch (g.f16263a[type.ordinal()]) {
            case 1:
                return this.pencilPaint;
            case 2:
                return this.markPaint;
            case 3:
                return this.ballPenPaint;
            case 4:
                return this.penPaint;
            case 5:
                return this.geometryPaint;
            case 6:
                return this.lassoPaint;
            case 7:
                return this.aiLassoPaint;
            case 8:
                return this.eraserPaint;
            default:
                return this.pencilPaint;
        }
    }

    private final Paint getPaintWithType(int i2) {
        if (i2 == Paint.Type.PENCIL.ordinal()) {
            return this.pencilPaint;
        }
        if (i2 == Paint.Type.MARK.ordinal()) {
            return this.markPaint;
        }
        if (i2 == Paint.Type.PEN.ordinal()) {
            return this.penPaint;
        }
        if (i2 == Paint.Type.BALLPEN.ordinal()) {
            return this.ballPenPaint;
        }
        if (i2 == Paint.Type.GEOMETRY.ordinal()) {
            return this.geometryPaint;
        }
        if (i2 == Paint.Type.LASSO.ordinal()) {
            return this.lassoPaint;
        }
        if (i2 == Paint.Type.AILASSO.ordinal()) {
            return this.aiLassoPaint;
        }
        if (i2 == Paint.Type.ERASER.ordinal()) {
            return this.eraserPaint;
        }
        return this.pencilPaint;
    }

    private final void getPaints() {
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(SP_PAINT_TOOLS, 0);
        a aVar = Companion;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sp");
        Paint a2 = a.a(aVar, sharedPreferences, SP_PENCIL);
        if (a2.getMType() == Paint.Type.PENCIL) {
            this.pencilPaint.setValue(a2);
        }
        Paint a3 = a.a(aVar, sharedPreferences, SP_MARK);
        if (a3.getMType() == Paint.Type.MARK) {
            this.markPaint.setValue(a3);
        }
        Paint a4 = a.a(aVar, sharedPreferences, SP_BALLPEN);
        if (a4.getMType() == Paint.Type.BALLPEN) {
            this.ballPenPaint.setValue(a4);
        }
        Paint a5 = a.a(aVar, sharedPreferences, SP_PEN);
        if (a5.getMType() == Paint.Type.PEN) {
            this.penPaint.setValue(a5);
        }
        Paint a6 = a.a(aVar, sharedPreferences, SP_GEOMETRY);
        if (a6.getMType() == Paint.Type.GEOMETRY) {
            this.geometryPaint.setValue(a6);
        }
        Paint a7 = a.a(aVar, sharedPreferences, SP_AI_LASSO);
        if (a7.getMType() == Paint.Type.AILASSO) {
            this.aiLassoPaint.setValue(a7);
        }
        Paint a8 = a.a(aVar, sharedPreferences, SP_LASSO);
        if (a8.getMType() == Paint.Type.LASSO) {
            this.lassoPaint.setValue(a8);
        }
        Paint a9 = a.a(aVar, sharedPreferences, SP_ERASER);
        if (a9.getMType() == Paint.Type.ERASER) {
            this.eraserPaint.setValue(a9);
        }
        this.currentPaint = getPaintWithType(sharedPreferences.getInt(SP_CURRENT_PAINT, 0));
        this.lastPaint = getPaintWithType(sharedPreferences.getInt(SP_LAST_PAINT, 0));
        this.lastDrawPaint = getPaintWithType(sharedPreferences.getInt(SP_LAST_DRAW_PAINT, 0));
        if (this.currentPaint.getMType() != this.lastDrawPaint.getMType()) {
            this.lastPaint = this.currentPaint;
            this.currentPaint = this.lastDrawPaint;
        }
    }

    private final float getPenViewPos(AbsPenView absPenView) {
        View view = this.inflateView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view = null;
        }
        View findViewById = view.findViewById(R$id.content_view);
        Intrinsics.checkNotNullExpressionValue(findViewById, "inflateView.findViewById(R.id.content_view)");
        View view3 = this.inflateView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
        } else {
            view2 = view3;
        }
        View findViewById2 = view2.findViewById(R$id.pens_container);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "inflateView.findViewById(R.id.pens_container)");
        return (float) (((absPenView.getRight() + absPenView.getLeft()) / 2) + findViewById2.getLeft() + findViewById.getLeft());
    }

    public final boolean getSystemFeedbackStatus() {
        int i2 = Settings.System.getInt(getContext().getContentResolver(), "haptic_feedback_enabled", 0);
        int i3 = Settings.System.getInt(getContext().getContentResolver(), "touch_stepless_vibration_intensity", 2000);
        Log.d(TAG, "DEFAULT_TOUCH_VIBRATION_STRENGTH: " + i3 + ", status: " + i2);
        LinearmotorVibrator linearmotorVibrator = mLinearmotorVibrator;
        if (linearmotorVibrator != null) {
            linearmotorVibrator.setVibratorStrength(i3);
        }
        if (i2 != 0) {
            return true;
        }
        return false;
    }

    private final void getToolkitAutoFoldStatus() {
        this.toolkitAutoFold = getContext().getSharedPreferences(SP_PAINT_TOOLS, 0).getBoolean(SP_TOOLKIT_AUTO_FOLD, false);
    }

    private final void getUseFingerStatus() {
        boolean z = false;
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(SP_PAINT_TOOLS, 0);
        this.soundSwitch = sharedPreferences.getBoolean("allow_play_sound", false);
        if (this.extraMenuEnable) {
            Companion.getClass();
            if (a.b()) {
                z = sharedPreferences.getBoolean(SP_ALLOW_USE_FINGER, true);
            } else {
                z = sharedPreferences.getBoolean(SP_ALLOW_USE_FINGER, false);
            }
        }
        this.useFinger = z;
    }

    private final void handlePenViewClick(AbsPenView absPenView) {
        int size = this.penViewList.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.penViewList.get(i2);
            Intrinsics.checkNotNullExpressionValue(view, "penViewList[i]");
            View view2 = view;
            if ((view2 instanceof AbsPenView) && Intrinsics.areEqual(view2, absPenView)) {
                AbsPenView absPenView2 = (AbsPenView) view2;
                if (!absPenView2.c) {
                    l75 l75 = this.geometryMenuDialog;
                    if (l75 != null) {
                        l75.dismiss();
                    }
                    l75 l752 = this.eraserMenuDialog;
                    if (l752 != null) {
                        l752.dismiss();
                    }
                    l75 l753 = this.strokeSeekerDialog;
                    if (l753 != null) {
                        l753.dismiss();
                    }
                    l75 l754 = this.colorPickerDialog;
                    if (l754 != null) {
                        l754.dismiss();
                    }
                    if (this.movable) {
                        this.penViewChangedListener.a(getPenViewPos(absPenView2), absPenView2, this.checkedPenView, this.inited);
                    } else {
                        RecyclerView recyclerView = this.penViewContainer;
                        Intrinsics.checkNotNull(recyclerView);
                        recyclerView.smoothScrollToPosition(i2);
                        AbsPenView absPenView3 = this.checkedPenView;
                        if (absPenView3 != null) {
                            absPenView3.d(false, this.inited);
                        }
                        absPenView2.d(true, this.inited);
                        this.penViewChangedListener.a(getPenViewPos(absPenView2), absPenView2, this.checkedPenView, this.inited);
                    }
                } else if (absPenView instanceof GeometryView) {
                    if (this.geometryMenuDialog == null) {
                        resetGeometryMenuDialog();
                    }
                    DeToolkitGeometryMenu deToolkitGeometryMenu = this.geometryMenu;
                    if (deToolkitGeometryMenu != null) {
                        Paint paint$paint_release = absPenView.getPaint$paint_release();
                        Intrinsics.checkNotNull(paint$paint_release);
                        Intrinsics.checkNotNullParameter(paint$paint_release, MasterWatermarkJsonReader.ElementChild.PAINT);
                        Map<Integer, DeToolkitCheckedImageView> map = deToolkitGeometryMenu.f16283a;
                        for (Map.Entry<Integer, DeToolkitCheckedImageView> entry : map.entrySet()) {
                            DeToolkitCheckedImageView value = entry.getValue();
                            value.setNeedAnimator$paint_release(false);
                            value.setNeedTintColor$paint_release(false);
                        }
                        deToolkitGeometryMenu.a(map.get(Integer.valueOf(paint$paint_release.getMGeometryType().ordinal())));
                        float mSize = paint$paint_release.getMSize();
                        COUISeekBar cOUISeekBar = deToolkitGeometryMenu.c;
                        cOUISeekBar.setProgress(MathKt.roundToInt(mSize * ((float) cOUISeekBar.getMax())));
                        for (Map.Entry<Integer, DeToolkitCheckedImageView> entry2 : map.entrySet()) {
                            DeToolkitCheckedImageView value2 = entry2.getValue();
                            value2.setNeedAnimator$paint_release(true);
                            value2.setNeedTintColor$paint_release(true);
                        }
                    }
                    l75 l755 = this.geometryMenuDialog;
                    if (l755 != null) {
                        int i3 = this.mZone;
                        int i4 = l75.y;
                        l755.d(absPenView, this, i3, false, false, false);
                    }
                } else if (absPenView instanceof EraserView) {
                    if (this.eraserMenuDialog == null) {
                        resetEraserMenuDialog();
                    }
                    showEraserWindow(absPenView2);
                } else {
                    if (this.strokeSeekerDialog == null) {
                        resetStrokeSeekerDialog();
                    }
                    showStrokeAlphaWindow(absPenView2);
                }
            }
        }
        this.inited = true;
    }

    private final boolean handlePenViewLongClick(AbsPenView absPenView) {
        if (!(absPenView instanceof EraserView) || !Intrinsics.areEqual(this.currentPaint, this.eraserPaint)) {
            return false;
        }
        this.paintClearDialog = getBottomAlertDialogBuilder().show();
        return true;
    }

    private final void inflateExtraMenu() {
        a aVar = Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        aVar.getClass();
        if (a.c(context)) {
            Log.d(TAG, "create and show extra menu");
            this.extraMenuEnable = true;
            createExtraMenu();
            getUseFingerStatus();
            PaintView paintView = this.paintView;
            if (paintView != null) {
                paintView.setStylus(true ^ this.useFinger);
            }
            bluetoothUpdate();
            PaintView paintView2 = this.paintView;
            if (paintView2 != null) {
                paintView2.soundSwitch(this.soundSwitch);
                return;
            }
            return;
        }
        Log.d(TAG, "don't need show extra menu");
        this.extraMenuEnable = false;
        PaintView paintView3 = this.paintView;
        if (paintView3 != null) {
            paintView3.soundSwitch(false);
        }
        PaintView paintView4 = this.paintView;
        if (paintView4 != null) {
            paintView4.setStylus(false);
        }
    }

    private final void inflatePalette() {
        View view = this.inflateView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view = null;
        }
        PaletteButton paletteButton = (PaletteButton) view.findViewById(R$id.palette_btn_container);
        this.paletteBtn = paletteButton;
        if (paletteButton != null) {
            paletteButton.setOnPaletteClickListener(new jm2(this, 5));
        }
        PaletteButton paletteButton2 = this.paletteBtn;
        if (paletteButton2 != null) {
            paletteButton2.setOnStableColorSelected(new j(this));
        }
        refreshPaletteBtn();
    }

    public static final void inflatePalette$lambda$21(Toolkit toolkit, View view) {
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        if (toolkit.colorPickerDialog == null) {
            toolkit.resetColorPicker();
        }
        Intrinsics.checkNotNull(view);
        toolkit.showColorPickerWindow(view);
    }

    private final void inflatePenViews() {
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = this.penViewContainer;
        if (recyclerView != null) {
            recyclerView.removeAllViews();
        }
        View view = this.inflateView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view = null;
        }
        this.penViewContainer = (RecyclerView) view.findViewById(R$id.recycler_view);
        if (this.movable) {
            linearLayoutManager = new Toolkit$inflatePenViews$layoutManager$1(getContext());
        } else {
            linearLayoutManager = new LinearLayoutManager(getContext());
        }
        int i2 = this.lastOri;
        if (i2 == 0) {
            linearLayoutManager.setOrientation(0);
        } else if (i2 == 1) {
            RecyclerView recyclerView2 = this.penViewContainer;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutDirection(0);
            }
            linearLayoutManager.setOrientation(1);
        }
        RecyclerView recyclerView3 = this.penViewContainer;
        Intrinsics.checkNotNull(recyclerView3);
        recyclerView3.setItemViewCacheSize(5);
        RecyclerView recyclerView4 = this.penViewContainer;
        Intrinsics.checkNotNull(recyclerView4);
        recyclerView4.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView5 = this.penViewContainer;
        Intrinsics.checkNotNull(recyclerView5);
        recyclerView5.addOnScrollListener(new RecyclerView.OnScrollListener(this) { // from class: com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit$inflatePenViews$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Toolkit f16265a;

            {
                this.f16265a = r1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            @RequiresApi(29)
            public final void onScrollStateChanged(RecyclerView recyclerView6, int i3) {
                Intrinsics.checkNotNullParameter(recyclerView6, "recyclerView");
                this.f16265a.getClass();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView6, int i3, int i4) {
                Intrinsics.checkNotNullParameter(recyclerView6, "recyclerView");
                this.f16265a.getClass();
            }
        });
    }

    private final void inflateUndoRedo() {
        View view = this.inflateView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view = null;
        }
        this.undoRedoContainer = (ViewGroup) view.findViewById(R$id.undo_redo_container);
        View view3 = this.inflateView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view3 = null;
        }
        this.undo = view3.findViewById(R$id.undo);
        View view4 = this.inflateView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
        } else {
            view2 = view4;
        }
        this.redo = view2.findViewById(R$id.redo);
        View view5 = this.undo;
        if (view5 != null) {
            view5.setEnabled(false);
        }
        View view6 = this.redo;
        if (view6 != null) {
            view6.setEnabled(false);
        }
        if (!this.movable) {
            View view7 = this.undo;
            if (view7 != null) {
                view7.setOnClickListener(this);
            }
            View view8 = this.redo;
            if (view8 != null) {
                view8.setOnClickListener(this);
            }
        }
    }

    @RequiresApi(30)
    @SuppressLint({"ClickableViewAccessibility"})
    private final void initColorExtractorView() {
        DeToolkitColorExtractorView deToolkitColorExtractorView;
        this.displayUtils.a();
        km5 km5 = this.displayUtils;
        this.screenWith = km5.d;
        this.screenHeight = km5.e;
        this.refreshRate = km5.f;
        Object systemService = getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.layoutParams = layoutParams;
        layoutParams.type = 2038;
        layoutParams.format = 1;
        layoutParams.width = -1;
        layoutParams.height = -1;
        DeToolkitExtractorShadow deToolkitExtractorShadow = null;
        View inflate = LayoutInflater.from(getContext().getApplicationContext()).inflate(R$layout.de_toolkit_color_extractor, (ViewGroup) null);
        this.colorExtractorLayout = inflate;
        if (inflate != null) {
            deToolkitColorExtractorView = (DeToolkitColorExtractorView) inflate.findViewById(R$id.color_extractor_display);
        } else {
            deToolkitColorExtractorView = null;
        }
        this.colorExtractorView = deToolkitColorExtractorView;
        View view = this.colorExtractorLayout;
        if (view != null) {
            deToolkitExtractorShadow = (DeToolkitExtractorShadow) view.findViewById(R$id.color_extractor_shadow);
        }
        this.colorExtractorShadow = deToolkitExtractorShadow;
        View view2 = this.colorExtractorLayout;
        if (view2 != null) {
            Interpolator interpolator = this.mInterpolator;
            Intrinsics.checkNotNullExpressionValue(interpolator, "mInterpolator");
            view2.setOnTouchListener(new c(this, interpolator));
        }
        View view3 = this.colorExtractorLayout;
        if (view3 != null) {
            view3.setOnKeyListener(this.keyListener);
        }
        ConstraintSet constraintSet = this.constrainSet;
        View view4 = this.colorExtractorLayout;
        Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitConstraintLayout");
        constraintSet.clone((DeToolkitConstraintLayout) view4);
        Log.d(TAG, "initColorExtractorView");
    }

    private final void initData() {
        this.inited = false;
        if (this.movable) {
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.de_movable_toolkit, this);
            Intrinsics.checkNotNullExpressionValue(inflate, "from(context).inflate(R.…de_movable_toolkit, this)");
            this.inflateView = inflate;
            this.penDir = 1;
            this.lastOri = 0;
        } else {
            int i2 = this.lastOri;
            if (i2 == -1) {
                if (getOrientation() == 0) {
                    View inflate2 = LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_horizontal, this);
                    Intrinsics.checkNotNullExpressionValue(inflate2, "from(context).inflate(R.…toolkit_horizontal, this)");
                    this.inflateView = inflate2;
                    this.penDir = 1;
                } else {
                    View inflate3 = LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_vertical, this);
                    Intrinsics.checkNotNullExpressionValue(inflate3, "from(context).inflate(R.…e_toolkit_vertical, this)");
                    this.inflateView = inflate3;
                    this.penDir = 0;
                }
                this.lastOri = getOrientation();
            } else if (i2 == 0) {
                View inflate4 = LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_horizontal, this);
                Intrinsics.checkNotNullExpressionValue(inflate4, "from(context).inflate(R.…toolkit_horizontal, this)");
                this.inflateView = inflate4;
                this.penDir = 1;
            } else {
                View inflate5 = LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_vertical, this);
                Intrinsics.checkNotNullExpressionValue(inflate5, "from(context).inflate(R.…e_toolkit_vertical, this)");
                this.inflateView = inflate5;
                this.penDir = 0;
            }
        }
        View view = this.inflateView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view = null;
        }
        View findViewById = view.findViewById(R$id.bg);
        this.bg = findViewById;
        int i3 = this.bgColor;
        if (!(i3 == -1 || findViewById == null)) {
            findViewById.setBackgroundColor(i3);
        }
        inflateUndoRedo();
        inflatePenViews();
        inflatePalette();
        inflateExtraMenu();
        setUndoRedoContainerVisibility();
    }

    public static final boolean keyListener$lambda$8(Toolkit toolkit, View view, int i2, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        if (i2 == 4 && keyEvent.getAction() == 1) {
            WindowManager windowManager = toolkit.windowManager;
            if (windowManager != null) {
                windowManager.removeView(view);
            }
            toolkit.isColorExtractorViewShow = false;
        }
        return false;
    }

    public static final void onAttachedToWindow$lambda$29(Toolkit toolkit) {
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        toolkit.bluetoothUpdate();
        toolkit.penListUpdate();
        toolkit.registerStylusConnectState();
        toolkit.registerStylusBroadcast();
        toolkit.registerBluetoothReceiver();
        toolkit.verifyNecessaryPenViews();
    }

    public static final void penListUpdate$lambda$28(Toolkit toolkit) {
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        RecyclerView recyclerView = toolkit.penViewContainer;
        Intrinsics.checkNotNull(recyclerView);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter);
        adapter.notifyDataSetChanged();
    }

    private final void preparePenView(AbsPenView absPenView) {
        if (!this.movable && absPenView != null) {
            absPenView.setOnClickListener(this);
        }
        if (absPenView instanceof PencilView) {
            ((PencilView) absPenView).setPaint(this.pencilPaint);
        } else if (absPenView instanceof MarkView) {
            ((MarkView) absPenView).setPaint(this.markPaint);
        } else if (absPenView instanceof BallPenView) {
            ((BallPenView) absPenView).setPaint(this.ballPenPaint);
        } else if (absPenView instanceof PenView) {
            ((PenView) absPenView).setPaint(this.penPaint);
        } else if (absPenView instanceof GeometryView) {
            ((GeometryView) absPenView).setPaint(this.geometryPaint);
        } else if (absPenView instanceof LassoView) {
            ((LassoView) absPenView).setPaint(this.lassoPaint);
        } else if (absPenView instanceof AILassoView) {
            ((AILassoView) absPenView).setPaint(this.aiLassoPaint);
        } else if (absPenView instanceof EraserView) {
            EraserView eraserView = (EraserView) absPenView;
            this.eraserView = eraserView;
            eraserView.setPaint(this.eraserPaint);
            eraserView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.gjm
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return Toolkit.preparePenView$lambda$23(Toolkit.this, view);
                }
            });
        } else if (absPenView != null) {
            absPenView.setPaint(this.pencilPaint);
        }
        if (absPenView != null) {
            absPenView.setOnCheckedChangeListener$paint_release(this.onCheckedChangeListener);
        }
    }

    public static final boolean preparePenView$lambda$23(Toolkit toolkit, View view) {
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        EraserView eraserView = toolkit.eraserView;
        Intrinsics.checkNotNull(eraserView);
        return toolkit.handlePenViewLongClick(eraserView);
    }

    private final void reAddPenView() {
        for (View view : this.penViewList) {
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(view);
            }
            addPenView$default(this, view, false, 2, null);
        }
        PenViewAdapter penViewAdapter = new PenViewAdapter(this.penViewList);
        RecyclerView recyclerView = this.penViewContainer;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setAdapter(penViewAdapter);
    }

    public static final void reLayoutToolkit$lambda$18(Toolkit toolkit) {
        Paint.Type type;
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        if (toolkit.checkedPenView != null) {
            StringBuilder sb = new StringBuilder("checkedPenView need reCheck ");
            AbsPenView absPenView = toolkit.checkedPenView;
            Intrinsics.checkNotNull(absPenView);
            Paint paint$paint_release = absPenView.getPaint$paint_release();
            if (paint$paint_release != null) {
                type = paint$paint_release.getMType();
            } else {
                type = null;
            }
            sb.append(type);
            Log.d(TAG, sb.toString());
            toolkit.inited = true;
            AbsPenView absPenView2 = toolkit.checkedPenView;
            if (absPenView2 != null) {
                absPenView2.setChecked(false);
            }
            AbsPenView absPenView3 = toolkit.checkedPenView;
            Intrinsics.checkNotNull(absPenView3);
            toolkit.handlePenViewClick(absPenView3);
        }
    }

    public final void refreshCheckedPenView() {
        AbsPenView absPenView = this.checkedPenView;
        if (absPenView != null) {
            absPenView.invalidate();
        }
    }

    public final void refreshPaletteBtn() {
        boolean z;
        int b2 = ijm.b(this.currentPaint);
        PaletteButton paletteButton = this.paletteBtn;
        if (paletteButton != null) {
            if (this.checkedPenView != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                DeToolkitCheckedImageView deToolkitCheckedImageView = paletteButton.m;
                if (deToolkitCheckedImageView != null) {
                    deToolkitCheckedImageView.setChecked(false);
                }
                paletteButton.m = null;
                Drawable drawable = paletteButton.l;
                DeToolkitCheckedImageView deToolkitCheckedImageView2 = paletteButton.e;
                deToolkitCheckedImageView2.setForeground(drawable);
                for (Map.Entry entry : paletteButton.k.entrySet()) {
                    int intValue = ((Number) entry.getKey()).intValue();
                    DeToolkitCheckedImageView deToolkitCheckedImageView3 = (DeToolkitCheckedImageView) entry.getValue();
                    if (b2 == intValue) {
                        paletteButton.m = deToolkitCheckedImageView3;
                    }
                }
                if (paletteButton.m == null) {
                    deToolkitCheckedImageView2.setForeground(null);
                    paletteButton.m = deToolkitCheckedImageView2;
                }
                paletteButton.b(b2);
                DeToolkitCheckedImageView deToolkitCheckedImageView4 = paletteButton.m;
                if (deToolkitCheckedImageView4 != null) {
                    deToolkitCheckedImageView4.setChecked(true);
                }
            }
        }
    }

    private final void registerBluetoothReceiver() {
        Object systemService = getContext().getSystemService("audio");
        if (this.mAudioDeviceCallback == null) {
            this.mAudioDeviceCallback = new o(this);
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        ((AudioManager) systemService).registerAudioDeviceCallback(this.mAudioDeviceCallback, null);
    }

    private final void registerDialogsBroadcast() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = null;
            if (Build.VERSION.SDK_INT > 33) {
                Context context = getContext();
                if (context != null) {
                    intent = context.registerReceiver(this.dialogsReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), "android.intent.action.CLOSE_SYSTEM_DIALOGS", null, 4);
                }
            } else {
                Context context2 = getContext();
                if (context2 != null) {
                    intent = context2.registerReceiver(this.dialogsReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), "android.intent.action.CLOSE_SYSTEM_DIALOGS", null);
                }
            }
            obj = Result.m99constructorimpl(intent);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
        if (r10 != null) {
            Log.e(TAG, "registerDialogsBroadcast error: " + r10.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void registerStylusBroadcast() {
        /*
            r11 = this;
            java.lang.String r0 = "PAINT:Toolkit"
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0071
            android.content.Context r1 = r11.getContext()     // Catch: all -> 0x0071
            boolean r1 = com.oplus.aiunit.vision.eha.c(r1)     // Catch: all -> 0x0071
            java.lang.String r2 = "STYLUS_SETTINGS is not supported"
            if (r1 != 0) goto L_0x0014
            android.util.Log.d(r0, r2)     // Catch: all -> 0x0071
            return
        L_0x0014:
            com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit$a r1 = com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.Companion     // Catch: all -> 0x0071
            r1.getClass()     // Catch: all -> 0x0071
            boolean r1 = com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.a.b()     // Catch: all -> 0x0071
            if (r1 != 0) goto L_0x0038
            android.content.Context r1 = r11.getContext()     // Catch: all -> 0x0071
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)     // Catch: all -> 0x0071
            boolean r1 = com.oplus.aiunit.vision.eha.b(r1)     // Catch: all -> 0x0071
            if (r1 == 0) goto L_0x002f
            goto L_0x0038
        L_0x002f:
            int r11 = android.util.Log.d(r0, r2)     // Catch: all -> 0x0071
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: all -> 0x0071
            goto L_0x006c
        L_0x0038:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: all -> 0x0071
            r2 = 33
            java.lang.String r3 = "com.oplus.ipemanager.action.PENCIL_DOUBLE_CLICK"
            r4 = 0
            if (r1 <= r2) goto L_0x0057
            android.content.Context r5 = r11.getContext()     // Catch: all -> 0x0071
            if (r5 == 0) goto L_0x006b
            com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit$stylusReceiver$1 r6 = r11.stylusReceiver     // Catch: all -> 0x0071
            android.content.IntentFilter r7 = new android.content.IntentFilter     // Catch: all -> 0x0071
            r7.<init>(r3)     // Catch: all -> 0x0071
            java.lang.String r8 = "com.oplus.ipemanager.permission.receiver.DOUBLE_CLICK"
            r9 = 0
            r10 = 2
            android.content.Intent r11 = r5.registerReceiver(r6, r7, r8, r9, r10)     // Catch: all -> 0x0071
            goto L_0x006c
        L_0x0057:
            android.content.Context r1 = r11.getContext()     // Catch: all -> 0x0071
            if (r1 == 0) goto L_0x006b
            com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit$stylusReceiver$1 r11 = r11.stylusReceiver     // Catch: all -> 0x0071
            android.content.IntentFilter r2 = new android.content.IntentFilter     // Catch: all -> 0x0071
            r2.<init>(r3)     // Catch: all -> 0x0071
            java.lang.String r3 = "com.oplus.ipemanager.permission.receiver.DOUBLE_CLICK"
            android.content.Intent r11 = r1.registerReceiver(r11, r2, r3, r4)     // Catch: all -> 0x0071
            goto L_0x006c
        L_0x006b:
            r11 = r4
        L_0x006c:
            java.lang.Object r11 = kotlin.Result.m99constructorimpl(r11)     // Catch: all -> 0x0071
            goto L_0x007c
        L_0x0071:
            r11 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)
            java.lang.Object r11 = kotlin.Result.m99constructorimpl(r11)
        L_0x007c:
            java.lang.Throwable r11 = kotlin.Result.m102exceptionOrNullimpl(r11)
            if (r11 == 0) goto L_0x0097
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "registerStylusBroadcast error: "
            r1.<init>(r2)
            java.lang.String r11 = r11.getMessage()
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            android.util.Log.e(r0, r11)
        L_0x0097:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.registerStylusBroadcast():void");
    }

    private final void registerStylusConnectState() {
        Companion.getClass();
        if (!a.b() && this.stylusConnectionRegister == null) {
            this.stylusConnectionRegister = new eha.b(this);
            ContentResolver contentResolver = getContext().getContentResolver();
            Uri uriFor = Settings.Global.getUriFor("ipe_pencil_connect_state");
            eha.b bVar = this.stylusConnectionRegister;
            Intrinsics.checkNotNull(bVar);
            contentResolver.registerContentObserver(uriFor, false, bVar);
        }
    }

    private final void resetColorPicker() {
        DeToolkitColorPicker.E = this.enableColorExtraction;
        if (this.paintView != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            PaintView paintView = this.paintView;
            Intrinsics.checkNotNull(paintView);
            DeToolkitColorPicker deToolkitColorPicker = new DeToolkitColorPicker(context, paintView);
            deToolkitColorPicker.setOnColorSelectedListener(new p(this));
            this.colorPicker = deToolkitColorPicker;
            deToolkitColorPicker.setDarkTheme(this.isDarkMode);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int orientation = getOrientation();
            boolean z = this.movable;
            PaintView paintView2 = this.paintView;
            Intrinsics.checkNotNull(paintView2);
            l75 l75 = new l75(context2, orientation, z, paintView2);
            DeToolkitColorPicker deToolkitColorPicker2 = this.colorPicker;
            Intrinsics.checkNotNull(deToolkitColorPicker2);
            l75.c(deToolkitColorPicker2);
            l75.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.fjm
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    Toolkit.resetColorPicker$lambda$11$lambda$10(Toolkit.this);
                }
            });
            this.colorPickerDialog = l75;
            int i2 = this.lastOri;
            if (i2 != -1) {
                l75.b = i2;
            }
            DeToolkitColorPicker deToolkitColorPicker3 = this.colorPicker;
            if (deToolkitColorPicker3 != null) {
                deToolkitColorPicker3.d(Integer.valueOf(ijm.b(this.currentPaint)));
            }
        }
    }

    public static final void resetColorPicker$lambda$11$lambda$10(Toolkit toolkit) {
        StableColorPageAdapter stableColorPageAdapter;
        PopupWindow popupWindow;
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        DeToolkitColorPicker deToolkitColorPicker = toolkit.colorPicker;
        if (!(deToolkitColorPicker == null || (stableColorPageAdapter = deToolkitColorPicker.v) == null || (popupWindow = stableColorPageAdapter.h) == null)) {
            popupWindow.dismiss();
        }
        PaletteButton paletteButton = toolkit.paletteBtn;
        if (paletteButton != null) {
            paletteButton.d(Integer.valueOf(ijm.b(toolkit.currentPaint)));
        }
        toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
    }

    private final void resetEraserMenuDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DeToolkitEraserMenu deToolkitEraserMenu = new DeToolkitEraserMenu(context, null, 6, 0);
        deToolkitEraserMenu.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        deToolkitEraserMenu.setOnStrokeChangeListener(new q(this));
        deToolkitEraserMenu.setOnEraserChangeListener(new r(this));
        this.eraserMenu = deToolkitEraserMenu;
        if (this.paintView != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int orientation = getOrientation();
            boolean z = this.movable;
            PaintView paintView = this.paintView;
            Intrinsics.checkNotNull(paintView);
            l75 l75 = new l75(context2, orientation, z, paintView);
            DeToolkitEraserMenu deToolkitEraserMenu2 = this.eraserMenu;
            Intrinsics.checkNotNull(deToolkitEraserMenu2);
            l75.c(deToolkitEraserMenu2);
            this.eraserMenuDialog = l75;
        }
    }

    private final void resetExtraMenuDialog() {
        if (this.paintView != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            int orientation = getOrientation();
            boolean z = this.movable;
            PaintView paintView = this.paintView;
            Intrinsics.checkNotNull(paintView);
            l75 l75 = new l75(context, orientation, z, paintView);
            boolean z2 = false;
            View inflate = LayoutInflater.from(getContext()).inflate(R$layout.de_toolkit_menu, (ViewGroup) null, false);
            LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R$id.de_toolkit_menu_sound_switcher_item);
            this.soundText = (TextView) inflate.findViewById(R$id.de_toolkit_menu_sound_label);
            this.soundSwitchState = (COUISwitch) inflate.findViewById(R$id.de_toolkit_menu_sound_switcher_state);
            LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R$id.de_toolkit_menu_use_finger_item);
            if (!this.isUseFingerMenuItemVisible) {
                linearLayout2.setVisibility(8);
            }
            LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R$id.de_toolkit_menu_auto_fold_item);
            COUISwitch cOUISwitch = (COUISwitch) inflate.findViewById(R$id.de_toolkit_menu_auto_fold_state);
            if (!this.isToolkitAutoFoldMenuItemVisible) {
                linearLayout3.setVisibility(8);
            }
            TextView textView = (TextView) inflate.findViewById(R$id.de_toolkit_menu_stylus_setting);
            if (!this.isStylusMenuItemVisible) {
                inflate.findViewById(R$id.de_toolkit_menu_last_divider).setVisibility(8);
                textView.setVisibility(8);
            }
            COUISwitch cOUISwitch2 = (COUISwitch) inflate.findViewById(R$id.de_toolkit_menu_use_finger_state);
            getUseFingerStatus();
            cOUISwitch2.setChecked(this.useFinger);
            PaintView paintView2 = this.paintView;
            if (paintView2 != null) {
                paintView2.setStylus(!this.useFinger);
            }
            bluetoothUpdate();
            linearLayout.setOnClickListener(new vk2(this, 3));
            linearLayout2.setOnClickListener(new f3i(1, cOUISwitch2, this));
            textView.setOnClickListener(new h27(1, l75, inflate));
            if (this.isToolkitAutoFoldMenuItemVisible) {
                getToolkitAutoFoldStatus();
                if (cOUISwitch != null) {
                    cOUISwitch.setChecked(this.toolkitAutoFold);
                }
                this.penViewChangedListener.b(this.toolkitAutoFold);
                linearLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: com.oplus.aiunit.vision.cjm
                    public final /* synthetic */ Toolkit b;

                    {
                        this.b = r2;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Toolkit.resetExtraMenuDialog$lambda$17$lambda$16$lambda$15(COUISwitch.this, this.b, view);
                    }
                });
            }
            if (inflate.getResources().getConfiguration().getLayoutDirection() == 1) {
                z2 = true;
            }
            Log.i(TAG, "is rtlMode: " + z2);
            if (z2) {
                COUISwitch cOUISwitch3 = this.soundSwitchState;
                if (cOUISwitch3 != null) {
                    cOUISwitch3.setLayoutDirection(1);
                }
                cOUISwitch2.setLayoutDirection(1);
                cOUISwitch.setLayoutDirection(1);
            }
            Intrinsics.checkNotNullExpressionValue(inflate, "from(context).inflate(R.…      }\n                }");
            l75.c(inflate);
            this.extraMenuDialog = l75;
        }
    }

    public static final void resetExtraMenuDialog$lambda$17$lambda$16$lambda$12(Toolkit toolkit, View view) {
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        COUISwitch cOUISwitch = toolkit.soundSwitchState;
        Intrinsics.checkNotNull(cOUISwitch);
        if (cOUISwitch.isEnabled()) {
            COUISwitch cOUISwitch2 = toolkit.soundSwitchState;
            Intrinsics.checkNotNull(cOUISwitch2);
            cOUISwitch2.toggle();
            COUISwitch cOUISwitch3 = toolkit.soundSwitchState;
            Intrinsics.checkNotNull(cOUISwitch3);
            boolean isChecked = cOUISwitch3.isChecked();
            toolkit.soundSwitch = isChecked;
            PaintView paintView = toolkit.paintView;
            if (paintView != null) {
                paintView.soundSwitch(isChecked);
            }
            toolkit.writeKeyState("allow_play_sound", toolkit.soundSwitch);
            return;
        }
        PaintView paintView2 = toolkit.paintView;
        Intrinsics.checkNotNull(paintView2);
        Context context = paintView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "paintView!!.context");
        ijm.e(R$string.de_toolkit_bluetooth_devices_disabled, context);
    }

    public static final void resetExtraMenuDialog$lambda$17$lambda$16$lambda$13(COUISwitch cOUISwitch, Toolkit toolkit, View view) {
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        cOUISwitch.toggle();
        boolean isChecked = cOUISwitch.isChecked();
        toolkit.useFinger = isChecked;
        PaintView paintView = toolkit.paintView;
        if (paintView != null) {
            paintView.setStylus(!isChecked);
        }
        toolkit.writeKeyState(SP_ALLOW_USE_FINGER, toolkit.useFinger);
    }

    public static final void resetExtraMenuDialog$lambda$17$lambda$16$lambda$14(l75 l75, View view, View view2) {
        Intrinsics.checkNotNullParameter(l75, "$this_apply");
        l75.dismiss();
        eha.d(view.getContext());
    }

    public static final void resetExtraMenuDialog$lambda$17$lambda$16$lambda$15(COUISwitch cOUISwitch, Toolkit toolkit, View view) {
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        if (cOUISwitch != null) {
            cOUISwitch.toggle();
        }
        Intrinsics.checkNotNull(cOUISwitch);
        boolean isChecked = cOUISwitch.isChecked();
        toolkit.toolkitAutoFold = isChecked;
        toolkit.penViewChangedListener.b(isChecked);
        toolkit.writeKeyState(SP_TOOLKIT_AUTO_FOLD, toolkit.toolkitAutoFold);
    }

    private final void resetGeometryMenuDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DeToolkitGeometryMenu deToolkitGeometryMenu = new DeToolkitGeometryMenu(context, null, 6, 0);
        deToolkitGeometryMenu.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        deToolkitGeometryMenu.setOnGeometryChangeListener(new s(this));
        deToolkitGeometryMenu.setOnSizeChangeListener(new t(this));
        this.geometryMenu = deToolkitGeometryMenu;
        if (this.paintView != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int orientation = getOrientation();
            boolean z = this.movable;
            PaintView paintView = this.paintView;
            Intrinsics.checkNotNull(paintView);
            l75 l75 = new l75(context2, orientation, z, paintView);
            DeToolkitGeometryMenu deToolkitGeometryMenu2 = this.geometryMenu;
            Intrinsics.checkNotNull(deToolkitGeometryMenu2);
            l75.c(deToolkitGeometryMenu2);
            l75.setOnDismissListener(new djm());
            this.geometryMenuDialog = l75;
        }
    }

    private final void resetStrokeSeekerDialog() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DeToolkitStrokeSeeker deToolkitStrokeSeeker = new DeToolkitStrokeSeeker(context, null, 6, 0);
        deToolkitStrokeSeeker.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        deToolkitStrokeSeeker.setOnStrokeChangeListener(new u(this));
        DeToolkitColorPicker deToolkitColorPicker = this.colorPicker;
        if (deToolkitColorPicker != null) {
            deToolkitColorPicker.d(Integer.valueOf(ijm.b(this.currentPaint)));
        }
        deToolkitStrokeSeeker.setOnAlphaChangeListener(new v(this));
        this.strokeSeeker = deToolkitStrokeSeeker;
        if (this.paintView != null) {
            l75 l75 = this.strokeSeekerDialog;
            if (l75 != null) {
                l75.dismiss();
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            int orientation = getOrientation();
            boolean z = this.movable;
            PaintView paintView = this.paintView;
            Intrinsics.checkNotNull(paintView);
            l75 l752 = new l75(context2, orientation, z, paintView);
            DeToolkitStrokeSeeker deToolkitStrokeSeeker2 = this.strokeSeeker;
            Intrinsics.checkNotNull(deToolkitStrokeSeeker2);
            l752.c(deToolkitStrokeSeeker2);
            l752.setOnDismissListener(new bjm());
            this.strokeSeekerDialog = l752;
        }
    }

    private final void reversePaintColor(Paint paint) {
        float[] fArr = new float[3];
        fArr[0] = paint.getMRed();
        fArr[1] = paint.getMGreen();
        fArr[2] = paint.getMBlue();
        ml4.b(fArr);
        fArr[2] = 1.0f - fArr[2];
        ml4.a(fArr);
        paint.setMRed(fArr[0]);
        paint.setMGreen(fArr[1]);
        paint.setMBlue(fArr[2]);
    }

    @SuppressLint({"CommitPrefEdits"})
    private final void savePaints() {
        SharedPreferences.Editor edit = getContext().getSharedPreferences(SP_PAINT_TOOLS, 0).edit();
        a aVar = Companion;
        Intrinsics.checkNotNullExpressionValue(edit, "editor");
        Paint paint = this.pencilPaint;
        aVar.getClass();
        a.d(edit, SP_PENCIL, paint);
        a.d(edit, SP_MARK, this.markPaint);
        a.d(edit, SP_BALLPEN, this.ballPenPaint);
        a.d(edit, SP_PEN, this.penPaint);
        a.d(edit, SP_GEOMETRY, this.geometryPaint);
        a.d(edit, SP_LASSO, this.lassoPaint);
        a.d(edit, SP_ERASER, this.eraserPaint);
        edit.putInt(SP_CURRENT_PAINT, this.currentPaint.getMType().ordinal());
        edit.putInt(SP_LAST_PAINT, this.lastPaint.getMType().ordinal());
        edit.putInt(SP_LAST_DRAW_PAINT, this.lastDrawPaint.getMType().ordinal());
        edit.putBoolean(SP_THEME_MODE, this.isDarkMode);
        edit.apply();
    }

    public final void setPaintInfoForPaintView(Paint paint) {
        if (paint == null) {
            Log.d(TAG, "setPaintInfoForPaintView is null.");
            return;
        }
        Paint.Type mType = paint.getMType();
        int[] iArr = g.f16263a;
        int i2 = iArr[mType.ordinal()];
        if (i2 == 6 || i2 == 7) {
            PaintView paintView = this.paintView;
            if (paintView != null) {
                paintView.setSelector();
            }
        } else if (i2 != 8) {
            int i3 = iArr[paint.getMType().ordinal()];
            if (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5) {
                PaintView paintView2 = this.paintView;
                if (paintView2 != null) {
                    paintView2.setPaint(paint);
                }
            } else {
                Log.e(TAG, "setPaintInfoForPaintView unsupported paint type: " + paint);
            }
        } else if (paint.getMEraserType() == Paint.EraserType.POINT) {
            PaintView paintView3 = this.paintView;
            if (paintView3 != null) {
                paintView3.setEraser(paint.getMEraserType(), paint.getMSize());
            }
        } else {
            PaintView paintView4 = this.paintView;
            if (paintView4 != null) {
                paintView4.setEraser(paint.getMEraserType(), 0.05f);
            }
        }
        savePaints();
    }

    private final void setPenColorWithRule(Paint paint, int i2, int i3, int i4) {
        float f2 = ((float) ((i2 & 16711680) >> 16)) / 255.0f;
        float f3 = ((float) ((i2 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8)) / 255.0f;
        float f4 = ((float) (i2 & 255)) / 255.0f;
        float f5 = ((float) ((16711680 & i4) >> 16)) / 255.0f;
        float f6 = ((float) ((65280 & i4) >> 8)) / 255.0f;
        float f7 = ((float) (i4 & 255)) / 255.0f;
        boolean z = true;
        if (i3 != -1 && ((i3 != 0 || paint.getMRed() <= f5 || paint.getMGreen() <= f6 || paint.getMBlue() <= f7) && (i3 != 1 || paint.getMRed() >= f5 || paint.getMGreen() >= f6 || paint.getMBlue() >= f7))) {
            z = false;
        }
        if (z) {
            paint.setMRed(f2);
            paint.setMGreen(f3);
            paint.setMBlue(f4);
        }
    }

    public static final void setToolkitOrientation$lambda$19(Toolkit toolkit) {
        Paint.Type type;
        Intrinsics.checkNotNullParameter(toolkit, "this$0");
        if (toolkit.checkedPenView != null) {
            StringBuilder sb = new StringBuilder("checkedPenView need reCheck ");
            AbsPenView absPenView = toolkit.checkedPenView;
            Intrinsics.checkNotNull(absPenView);
            Paint paint$paint_release = absPenView.getPaint$paint_release();
            if (paint$paint_release != null) {
                type = paint$paint_release.getMType();
            } else {
                type = null;
            }
            sb.append(type);
            Log.d(TAG, sb.toString());
            toolkit.inited = true;
            AbsPenView absPenView2 = toolkit.checkedPenView;
            if (absPenView2 != null) {
                absPenView2.setChecked(false);
            }
            AbsPenView absPenView3 = toolkit.checkedPenView;
            Intrinsics.checkNotNull(absPenView3);
            toolkit.handlePenViewClick(absPenView3);
        }
    }

    private final void setUndoRedoContainerVisibility() {
        if (this.undoRedoEnable) {
            ViewGroup viewGroup = this.undoRedoContainer;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.undoRedoContainer;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    private final void showColorPickerWindow(View view) {
        l75 l75;
        Paint.Type mType = this.currentPaint.getMType();
        Paint.Type type = Paint.Type.LASSO;
        if (mType == type || this.currentPaint.getMType() == Paint.Type.AILASSO) {
            Log.d(TAG, "showColorPickerWindow: is lasso");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ijm.e(R$string.de_toolkit_lasso_disable_colorpicker, context);
        } else if (this.currentPaint.getMType() == Paint.Type.ERASER) {
            Log.d(TAG, "showColorPickerWindow: is erase");
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            ijm.e(R$string.de_toolkit_eraser_disable_colorpicker, context2);
        } else if (this.currentPaint.getMType().compareTo(type) < 0) {
            Log.d(TAG, "showColorPickerWindow: is paint");
            DeToolkitColorPicker deToolkitColorPicker = this.colorPicker;
            if (deToolkitColorPicker != null) {
                Intrinsics.checkNotNull(deToolkitColorPicker);
                if (deToolkitColorPicker.e()) {
                    resetColorPicker();
                }
            }
            DeToolkitColorPicker deToolkitColorPicker2 = this.colorPicker;
            if (deToolkitColorPicker2 != null) {
                deToolkitColorPicker2.d(Integer.valueOf(ijm.b(this.currentPaint)));
            }
            DeToolkitColorPicker deToolkitColorPicker3 = this.colorPicker;
            if (deToolkitColorPicker3 != null && (l75 = this.colorPickerDialog) != null) {
                int i2 = this.mZone;
                Intrinsics.checkNotNull(deToolkitColorPicker3);
                int i3 = l75.y;
                l75.d(view, this, i2, true, false, false);
            }
        }
    }

    public final void showEraserWindow(AbsPenView absPenView) {
        if (absPenView.a() && absPenView.getPaint$paint_release() != null) {
            DeToolkitEraserMenu deToolkitEraserMenu = this.eraserMenu;
            Intrinsics.checkNotNull(deToolkitEraserMenu);
            deToolkitEraserMenu.setLayoutDirection(TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()));
            DeToolkitEraserMenu deToolkitEraserMenu2 = this.eraserMenu;
            if (deToolkitEraserMenu2 != null) {
                Paint paint$paint_release = absPenView.getPaint$paint_release();
                Intrinsics.checkNotNull(paint$paint_release);
                Intrinsics.checkNotNullParameter(paint$paint_release, MasterWatermarkJsonReader.ElementChild.PAINT);
                Log.d("PAINT:DeToolkitStrokeSeeker", "eraser menu change to");
                Map<Paint.Stroke, DeToolkitCheckedImageView> map = deToolkitEraserMenu2.f16279a;
                for (Map.Entry<Paint.Stroke, DeToolkitCheckedImageView> entry : map.entrySet()) {
                    DeToolkitCheckedImageView value = entry.getValue();
                    value.setNeedAnimator$paint_release(false);
                    value.setNeedTintColor$paint_release(false);
                }
                if (paint$paint_release.getMType() == Paint.Type.ERASER) {
                    int i2 = DeToolkitEraserMenu.a.f16280a[paint$paint_release.getMEraserType().ordinal()];
                    ConstraintLayout constraintLayout = deToolkitEraserMenu2.c;
                    View view = deToolkitEraserMenu2.i;
                    if (i2 == 1) {
                        view.setVisibility(8);
                        constraintLayout.setVisibility(8);
                        deToolkitEraserMenu2.g = deToolkitEraserMenu2.e;
                    } else if (i2 == 2) {
                        view.setVisibility(0);
                        constraintLayout.setVisibility(0);
                        deToolkitEraserMenu2.g = deToolkitEraserMenu2.d;
                        Paint.Companion.getClass();
                        deToolkitEraserMenu2.b(map.get(Paint.strokeResCalculator.a(paint$paint_release)));
                    }
                }
                DeToolkitCheckedTextView deToolkitCheckedTextView = deToolkitEraserMenu2.g;
                if (deToolkitCheckedTextView != null) {
                    deToolkitCheckedTextView.setChecked(true);
                }
                for (Map.Entry<Paint.Stroke, DeToolkitCheckedImageView> entry2 : map.entrySet()) {
                    DeToolkitCheckedImageView value2 = entry2.getValue();
                    value2.setNeedAnimator$paint_release(true);
                    value2.setNeedTintColor$paint_release(true);
                }
            }
            l75 l75 = this.eraserMenuDialog;
            if (l75 != null) {
                int i3 = this.mZone;
                int i4 = l75.y;
                l75.d(absPenView, this, i3, false, false, false);
            }
        }
    }

    private final void showExtraMenuWindow(View view) {
        if (this.extraMenuDialog == null) {
            resetExtraMenuDialog();
        }
        bluetoothUpdate();
        l75 l75 = this.extraMenuDialog;
        if (l75 != null) {
            l75.d(view, this, this.mZone, false, false, true);
        }
    }

    private final void showStrokeAlphaWindow(AbsPenView absPenView) {
        int[] iArr;
        ArrayList<Pair> arrayList;
        if (absPenView.a() && absPenView.getPaint$paint_release() != null) {
            DeToolkitStrokeSeeker deToolkitStrokeSeeker = this.strokeSeeker;
            Intrinsics.checkNotNull(deToolkitStrokeSeeker);
            deToolkitStrokeSeeker.setLayoutDirection(TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()));
            DeToolkitStrokeSeeker deToolkitStrokeSeeker2 = this.strokeSeeker;
            if (deToolkitStrokeSeeker2 != null) {
                Paint paint$paint_release = absPenView.getPaint$paint_release();
                Intrinsics.checkNotNull(paint$paint_release);
                Intrinsics.checkNotNullParameter(paint$paint_release, MasterWatermarkJsonReader.ElementChild.PAINT);
                Map<Paint.Stroke, DeToolkitCheckedImageView> map = deToolkitStrokeSeeker2.f16287a;
                for (Map.Entry<Paint.Stroke, DeToolkitCheckedImageView> entry : map.entrySet()) {
                    DeToolkitCheckedImageView value = entry.getValue();
                    value.setNeedAnimator$paint_release(false);
                    value.setNeedTintColor$paint_release(false);
                }
                deToolkitStrokeSeeker2.e.setVisibility(0);
                SeekBar seekBar = deToolkitStrokeSeeker2.d;
                seekBar.setVisibility(0);
                int paddingStart = deToolkitStrokeSeeker2.getPaddingStart();
                int paddingEnd = deToolkitStrokeSeeker2.getPaddingEnd();
                int i2 = deToolkitStrokeSeeker2.i;
                deToolkitStrokeSeeker2.setPaddingRelative(paddingStart, i2, paddingEnd, i2);
                if (!(paint$paint_release.getMType() == Paint.Type.LASSO && paint$paint_release.getMType() == Paint.Type.AILASSO) && paint$paint_release.getMType().compareTo(Paint.Type.NONE) < 0) {
                    Paint.Companion.getClass();
                    Paint.b bVar = Paint.strokeResCalculator;
                    bVar.getClass();
                    Intrinsics.checkNotNullParameter(paint$paint_release, MasterWatermarkJsonReader.ElementChild.PAINT);
                    int i3 = Paint.b.a.f16251a[paint$paint_release.getMType().ordinal()];
                    if (i3 == 1) {
                        List<Triple<Paint.Stroke, Float, Integer>> list = bVar.f16250a;
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Triple triple = (Triple) it.next();
                            arrayList.add(TuplesKt.to(triple.getFirst(), triple.getThird()));
                        }
                    } else if (i3 == 2) {
                        List<Triple<Paint.Stroke, Float, Integer>> list2 = bVar.b;
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            Triple triple2 = (Triple) it2.next();
                            arrayList.add(TuplesKt.to(triple2.getFirst(), triple2.getThird()));
                        }
                    } else if (i3 == 3) {
                        List<Triple<Paint.Stroke, Float, Integer>> list3 = bVar.c;
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it3 = list3.iterator();
                        while (it3.hasNext()) {
                            Triple triple3 = (Triple) it3.next();
                            arrayList.add(TuplesKt.to(triple3.getFirst(), triple3.getThird()));
                        }
                    } else if (i3 == 4) {
                        List<Triple<Paint.Stroke, Float, Integer>> list4 = bVar.d;
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                        Iterator<T> it4 = list4.iterator();
                        while (it4.hasNext()) {
                            Triple triple4 = (Triple) it4.next();
                            arrayList.add(TuplesKt.to(triple4.getFirst(), triple4.getThird()));
                        }
                    } else if (i3 == 5) {
                        List<Triple<Paint.Stroke, Float, Integer>> list5 = bVar.e;
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                        Iterator<T> it5 = list5.iterator();
                        while (it5.hasNext()) {
                            Triple triple5 = (Triple) it5.next();
                            arrayList.add(TuplesKt.to(triple5.getFirst(), triple5.getThird()));
                        }
                    } else {
                        Log.e("Paint.Toolkit", "findStrokeRes, Unsupported Paint.Type: " + paint$paint_release.getMType());
                        throw new IllegalArgumentException(" Unsupported Paint.Type!");
                    }
                    for (Pair pair : arrayList) {
                        int intValue = ((Number) pair.component2()).intValue();
                        DeToolkitCheckedImageView deToolkitCheckedImageView = map.get((Paint.Stroke) pair.component1());
                        if (deToolkitCheckedImageView != null) {
                            deToolkitCheckedImageView.setImageResource(intValue);
                        }
                    }
                    Paint.Companion.getClass();
                    deToolkitStrokeSeeker2.b(map.get(Paint.strokeResCalculator.a(paint$paint_release)));
                }
                seekBar.setProgress(MathKt.roundToInt(paint$paint_release.getMAlpha() * ((float) seekBar.getMax())));
                int d2 = ijm.d(paint$paint_release);
                deToolkitStrokeSeeker2.c = Integer.valueOf(d2);
                Drawable background = seekBar.getBackground();
                if (background != null && (background instanceof LayerDrawable)) {
                    LayerDrawable layerDrawable = (LayerDrawable) background;
                    Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R$id.de_toolkit_seekbar_bg_secondary_layer);
                    if (findDrawableByLayerId instanceof GradientDrawable) {
                        GradientDrawable gradientDrawable = (GradientDrawable) findDrawableByLayerId;
                        if (layerDrawable.getLayoutDirection() == 1) {
                            iArr = new int[]{d2, (d2 << 8) >>> 8};
                        } else {
                            iArr = new int[]{(d2 << 8) >>> 8, d2};
                        }
                        gradientDrawable.setColors(iArr);
                    }
                }
                for (Map.Entry<Paint.Stroke, DeToolkitCheckedImageView> entry2 : map.entrySet()) {
                    DeToolkitCheckedImageView value2 = entry2.getValue();
                    value2.setNeedAnimator$paint_release(true);
                    value2.setNeedTintColor$paint_release(true);
                }
            }
            if (absPenView.getPaint$paint_release() != null) {
                Paint paint$paint_release2 = absPenView.getPaint$paint_release();
                Intrinsics.checkNotNull(paint$paint_release2);
                if (paint$paint_release2.getMType() == Paint.Type.LASSO) {
                    Paint paint$paint_release3 = absPenView.getPaint$paint_release();
                    Intrinsics.checkNotNull(paint$paint_release3);
                    if (paint$paint_release3.getMType() == Paint.Type.AILASSO) {
                        return;
                    }
                }
                l75 l75 = this.strokeSeekerDialog;
                if (l75 != null) {
                    int i4 = this.mZone;
                    int i5 = l75.y;
                    l75.d(absPenView, this, i4, false, false, false);
                }
            }
        }
    }

    public final void toggleWithEraserView() {
        if (this.currentPaint.getMType() != Paint.Type.ERASER) {
            EraserView eraserView = this.eraserView;
            Intrinsics.checkNotNull(eraserView);
            handlePenViewClick(eraserView);
            return;
        }
        toggleWithLastPenView();
    }

    public final void toggleWithLastPenView() {
        if (Intrinsics.areEqual(this.currentPaint, this.lastPaint)) {
            Log.d(TAG, "current == last");
            return;
        }
        int size = this.penViewList.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.penViewList.get(i2);
            Intrinsics.checkNotNullExpressionValue(view, "penViewList[i]");
            View view2 = view;
            if (view2 instanceof AbsPenView) {
                AbsPenView absPenView = (AbsPenView) view2;
                if (absPenView.getPaint$paint_release() != null) {
                    Paint paint$paint_release = absPenView.getPaint$paint_release();
                    Intrinsics.checkNotNull(paint$paint_release);
                    if (paint$paint_release.getMType() == this.lastPaint.getMType()) {
                        handlePenViewClick(absPenView);
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    public final void trackColorPickerUseTime(int i2) {
        PaintView paintView = this.paintView;
        if (paintView != null) {
            paintView.trackColorPickerUseTime(i2);
        }
    }

    public final void triggerStylusDoubleClick() {
        Context context;
        Context context2 = getContext();
        w wVar = new w(this);
        Intrinsics.checkNotNullParameter(wVar, "block");
        if (context2 instanceof ContextWrapper) {
            context = ((ContextWrapper) context2).getBaseContext();
        } else {
            context = context2;
        }
        if (context instanceof LifecycleOwner) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) context), null, null, new fha(wVar, context, null), 3, null);
        } else if (context != null) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new gha(context, wVar, null), 3, null);
        } else {
            Log.e(TAG, "checkDoubleClickMode error context: " + context2);
        }
    }

    private final void unregisterBluetoothReceiver() {
        if (this.mAudioDeviceCallback != null) {
            Log.d(TAG, "unregister Bluetooth");
            Object systemService = getContext().getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).unregisterAudioDeviceCallback(this.mAudioDeviceCallback);
        }
        this.mAudioDeviceCallback = null;
    }

    private final void unregisterDialogsBroadcast() {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            Context context = getContext();
            if (context != null) {
                context.unregisterReceiver(this.dialogsReceiver);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            Log.e(TAG, "unregisterDialogsBroadcast error: " + r2.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void unregisterStylusBroadcast() {
        /*
            r3 = this;
            java.lang.String r0 = "PAINT:Toolkit"
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0049
            android.content.Context r1 = r3.getContext()     // Catch: all -> 0x0049
            boolean r1 = com.oplus.aiunit.vision.eha.c(r1)     // Catch: all -> 0x0049
            if (r1 != 0) goto L_0x000f
            return
        L_0x000f:
            com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit$a r1 = com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.Companion     // Catch: all -> 0x0049
            r1.getClass()     // Catch: all -> 0x0049
            boolean r1 = com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.a.b()     // Catch: all -> 0x0049
            if (r1 != 0) goto L_0x0035
            android.content.Context r1 = r3.getContext()     // Catch: all -> 0x0049
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: all -> 0x0049
            boolean r1 = com.oplus.aiunit.vision.eha.b(r1)     // Catch: all -> 0x0049
            if (r1 == 0) goto L_0x002a
            goto L_0x0035
        L_0x002a:
            java.lang.String r3 = "STYLUS_SETTINGS is not supported"
            int r3 = android.util.Log.d(r0, r3)     // Catch: all -> 0x0049
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x0049
            goto L_0x0044
        L_0x0035:
            android.content.Context r1 = r3.getContext()     // Catch: all -> 0x0049
            if (r1 == 0) goto L_0x0043
            com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit$stylusReceiver$1 r3 = r3.stylusReceiver     // Catch: all -> 0x0049
            r1.unregisterReceiver(r3)     // Catch: all -> 0x0049
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0049
            goto L_0x0044
        L_0x0043:
            r3 = 0
        L_0x0044:
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x0049
            goto L_0x0054
        L_0x0049:
            r3 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)
        L_0x0054:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r3 == 0) goto L_0x006f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "unregisterStylusBroadcast error: "
            r1.<init>(r2)
            java.lang.String r3 = r3.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            android.util.Log.e(r0, r3)
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.unregisterStylusBroadcast():void");
    }

    private final void unregisterStylusConnectState() {
        if (this.stylusConnectionRegister != null) {
            ContentResolver contentResolver = getContext().getContentResolver();
            eha.b bVar = this.stylusConnectionRegister;
            Intrinsics.checkNotNull(bVar);
            contentResolver.unregisterContentObserver(bVar);
            this.stylusConnectionRegister = null;
        }
    }

    public final void updateCurrentPenStatus(AbsPenView absPenView) {
        Log.d(TAG, "updateCurrentPenStatus: penView:" + absPenView + "  lastPaint:" + this.lastPaint);
        this.checkedPenView = absPenView;
        if (Intrinsics.areEqual(this.currentPaint, absPenView.getPaint$paint_release())) {
            Log.d(TAG, "current Paint is already updated Pen:" + absPenView);
            return;
        }
        this.lastPaint = this.currentPaint;
        Paint paint$paint_release = absPenView.getPaint$paint_release();
        Intrinsics.checkNotNull(paint$paint_release);
        this.currentPaint = paint$paint_release;
        if (paint$paint_release.getMType().compareTo(Paint.Type.LASSO) < 0) {
            this.lastDrawPaint = this.currentPaint;
        }
        savePaints();
        boolean systemFeedbackStatus = getSystemFeedbackStatus();
        LinearmotorVibrator linearmotorVibrator = mLinearmotorVibrator;
        if (linearmotorVibrator == null || !systemFeedbackStatus) {
            Vibrator vibrator = mVibrator;
            if (vibrator != null && systemFeedbackStatus && vibrator != null) {
                vibrator.vibrate(100);
            }
        } else if (linearmotorVibrator != null) {
            linearmotorVibrator.vibrate(mEffect);
        }
    }

    public final void updateEraserWindow() {
        l75 l75 = this.eraserMenuDialog;
        if (l75 != null) {
            AbsPenView absPenView = this.checkedPenView;
            Intrinsics.checkNotNull(absPenView);
            Intrinsics.checkNotNullParameter(absPenView, "anchor");
            Intrinsics.checkNotNullParameter(this, "toolkit");
            l75.b(false, false);
            l75.e(false, absPenView, this);
            l75.update(this, l75.v, l75.w, l75.getWidth(), l75.getHeight());
        }
    }

    private final void verifyNecessaryPenViews() {
        if (this.penViewList.size() - 1 < 1) {
            throw new IllegalArgumentException("PenViewList must not empty.");
        }
    }

    private final void writeKeyState(String str, boolean z) {
        getContext().getSharedPreferences(SP_PAINT_TOOLS, 0).edit().putBoolean(str, z).apply();
    }

    public void addPenView(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "penView");
        if (!this.penViewList.contains(view)) {
            this.penViewList.add(view);
        }
        if (view instanceof AbsPenView) {
            AbsPenView absPenView = (AbsPenView) view;
            int i2 = this.penDir;
            boolean z2 = this.movable;
            if (i2 != -1) {
                absPenView.f = i2;
                float f2 = absPenView.d;
                if (i2 == 0) {
                    absPenView.setTranslationX(f2);
                    absPenView.setTranslationY(0.0f);
                } else if (i2 == 1) {
                    absPenView.setTranslationY(f2);
                    absPenView.setTranslationX(0.0f);
                }
                absPenView.c(z2);
            } else {
                absPenView.getClass();
            }
            preparePenView(absPenView);
            if (z) {
                View view2 = this.extraLayout;
                if (view2 != null) {
                    LinkedList<View> linkedList = this.penViewList;
                    Intrinsics.checkNotNull(view2);
                    linkedList.add(view2);
                }
                RecyclerView recyclerView = this.penViewContainer;
                Intrinsics.checkNotNull(recyclerView);
                recyclerView.setAdapter(new PenViewAdapter(this.penViewList));
            }
            if (absPenView.getPaint$paint_release() != null) {
                Paint paint$paint_release = absPenView.getPaint$paint_release();
                Intrinsics.checkNotNull(paint$paint_release);
                if (paint$paint_release.getMType() == this.currentPaint.getMType() && this.checkedPenView == null) {
                    handlePenViewClick(absPenView);
                    return;
                }
                return;
            }
            return;
        }
        Log.e(TAG, "penView is not a AbsPenView");
    }

    public void checkMenuStatus() {
        PaintView paintView = this.paintView;
        if (paintView != null) {
            View view = this.undo;
            if (view != null) {
                Intrinsics.checkNotNull(paintView);
                view.setEnabled(paintView.getUndoStatus());
            }
            View view2 = this.redo;
            if (view2 != null) {
                PaintView paintView2 = this.paintView;
                Intrinsics.checkNotNull(paintView2);
                view2.setEnabled(paintView2.getRedoStatus());
            }
        }
    }

    public final void enableColorExtraction(boolean z) {
        this.enableColorExtraction = z;
    }

    public final void enableStylusMenuItem(boolean z) {
        this.isStylusMenuItemVisible = z;
    }

    public final void enableToolkitAutoFoldMenuItem(boolean z) {
        this.isToolkitAutoFoldMenuItemVisible = z;
    }

    public final void enableUseFingerMenuItem(boolean z) {
        this.isUseFingerMenuItemVisible = z;
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final float getCheckedPenViewPos() {
        AbsPenView absPenView = this.checkedPenView;
        if (absPenView == null) {
            return 0.0f;
        }
        Intrinsics.checkNotNull(absPenView);
        return getPenViewPos(absPenView);
    }

    public final int getCurrentPaintColor() {
        return ((((MotionEventCompat.ACTION_POINTER_INDEX_MASK + ((int) (this.currentPaint.getMRed() * 255.0f))) << 8) + ((int) (this.currentPaint.getMGreen() * 255.0f))) << 8) + ((int) (this.currentPaint.getMBlue() * 255.0f));
    }

    public View getExtraMenu() {
        return this.extraMenu;
    }

    public final boolean getExtraMenuEnable() {
        return this.extraMenuEnable;
    }

    public final int getPaintColor(Paint.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Paint paint = getPaint(type);
        int mAlpha = ((((((((int) (paint.getMAlpha() * 255.0f)) + 0) << 8) + ((int) (paint.getMRed() * 255.0f))) << 8) + ((int) (paint.getMGreen() * 255.0f))) << 8) + ((int) (paint.getMBlue() * 255.0f));
        StringBuilder sb = new StringBuilder("get paint color:");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%x", Arrays.copyOf(new Object[]{Integer.valueOf(mAlpha)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        sb.append(format);
        Log.d(TAG, sb.toString());
        return mAlpha;
    }

    public RecyclerView getRecyclerView() {
        return this.penViewContainer;
    }

    public boolean getUserFinger() {
        return this.useFinger;
    }

    public final void handleClick(float f2, float f3) {
        View.OnClickListener onClickListener;
        PaletteButton paletteButton = this.paletteBtn;
        Intrinsics.checkNotNull(paletteButton);
        if (f2 > ((float) paletteButton.getLeft())) {
            PaletteButton paletteButton2 = this.paletteBtn;
            Intrinsics.checkNotNull(paletteButton2);
            if (f2 < ((float) paletteButton2.getRight())) {
                PaletteButton paletteButton3 = this.paletteBtn;
                Intrinsics.checkNotNull(paletteButton3);
                if (f3 > ((float) paletteButton3.getTop())) {
                    PaletteButton paletteButton4 = this.paletteBtn;
                    Intrinsics.checkNotNull(paletteButton4);
                    if (f3 < ((float) paletteButton4.getBottom())) {
                        PaletteButton paletteButton5 = this.paletteBtn;
                        Intrinsics.checkNotNull(paletteButton5);
                        PaletteButton paletteButton6 = this.paletteBtn;
                        Intrinsics.checkNotNull(paletteButton6);
                        float left = f2 - ((float) paletteButton6.getLeft());
                        PaletteButton paletteButton7 = this.paletteBtn;
                        Intrinsics.checkNotNull(paletteButton7);
                        float top = f3 - ((float) paletteButton7.getTop());
                        Log.d("PAINT:PaletteButton", "handleClick status: " + paletteButton5.n + "  brushType: " + paletteButton5.o);
                        PaletteButton.BrushType brushType = paletteButton5.o;
                        if (brushType == PaletteButton.BrushType.ERASER) {
                            Context context = paletteButton5.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            ijm.e(R$string.de_toolkit_eraser_disable_colorpicker, context);
                            return;
                        } else if (brushType == PaletteButton.BrushType.LASSO) {
                            Context context2 = paletteButton5.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "context");
                            ijm.e(R$string.de_toolkit_lasso_disable_colorpicker, context2);
                            return;
                        } else {
                            FrameLayout frameLayout = (FrameLayout) paletteButton5.findViewById(R$id.palette);
                            if (paletteButton5.f16289a == 0) {
                                int left2 = frameLayout.getLeft();
                                DeToolkitCheckedImageView deToolkitCheckedImageView = paletteButton5.b;
                                if (left <= ((float) (deToolkitCheckedImageView.getLeft() + left2))) {
                                    return;
                                }
                                if (left >= ((float) (deToolkitCheckedImageView.getRight() + frameLayout.getLeft()))) {
                                    return;
                                }
                                if (top <= ((float) (deToolkitCheckedImageView.getTop() + frameLayout.getTop()))) {
                                    return;
                                }
                                if (top < ((float) (deToolkitCheckedImageView.getBottom() + frameLayout.getTop())) && (onClickListener = paletteButton5.p) != null) {
                                    onClickListener.onClick(deToolkitCheckedImageView);
                                    return;
                                }
                                return;
                            }
                            int left3 = frameLayout.getLeft();
                            LinearLayout linearLayout = paletteButton5.c;
                            int left4 = linearLayout.getLeft() + left3;
                            DeToolkitCheckedImageView deToolkitCheckedImageView2 = paletteButton5.e;
                            if (left > ((float) (deToolkitCheckedImageView2.getLeft() + left4))) {
                                if (left < ((float) (deToolkitCheckedImageView2.getRight() + linearLayout.getLeft() + frameLayout.getLeft()))) {
                                    if (top > ((float) (deToolkitCheckedImageView2.getTop() + linearLayout.getTop() + frameLayout.getTop()))) {
                                        if (top < ((float) (deToolkitCheckedImageView2.getBottom() + linearLayout.getTop() + frameLayout.getTop()))) {
                                            paletteButton5.c(deToolkitCheckedImageView2);
                                            View.OnClickListener onClickListener2 = paletteButton5.p;
                                            if (onClickListener2 != null) {
                                                onClickListener2.onClick(deToolkitCheckedImageView2);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                            int left5 = linearLayout.getLeft() + frameLayout.getLeft();
                            DeToolkitCheckedImageView deToolkitCheckedImageView3 = paletteButton5.f;
                            if (left > ((float) (deToolkitCheckedImageView3.getLeft() + left5))) {
                                if (left < ((float) (deToolkitCheckedImageView3.getRight() + linearLayout.getLeft() + frameLayout.getLeft()))) {
                                    if (top > ((float) (deToolkitCheckedImageView3.getTop() + linearLayout.getTop() + frameLayout.getTop()))) {
                                        if (top < ((float) (deToolkitCheckedImageView3.getBottom() + linearLayout.getTop() + frameLayout.getTop()))) {
                                            paletteButton5.a(deToolkitCheckedImageView3);
                                            return;
                                        }
                                    }
                                }
                            }
                            int left6 = linearLayout.getLeft() + frameLayout.getLeft();
                            DeToolkitCheckedImageView deToolkitCheckedImageView4 = paletteButton5.g;
                            if (left > ((float) (deToolkitCheckedImageView4.getLeft() + left6))) {
                                if (left < ((float) (deToolkitCheckedImageView4.getRight() + linearLayout.getLeft() + frameLayout.getLeft()))) {
                                    if (top > ((float) (deToolkitCheckedImageView4.getTop() + linearLayout.getTop() + frameLayout.getTop()))) {
                                        if (top < ((float) (deToolkitCheckedImageView4.getBottom() + linearLayout.getTop() + frameLayout.getTop()))) {
                                            paletteButton5.a(deToolkitCheckedImageView4);
                                            return;
                                        }
                                    }
                                }
                            }
                            int left7 = frameLayout.getLeft();
                            LinearLayout linearLayout2 = paletteButton5.d;
                            int left8 = linearLayout2.getLeft() + left7;
                            DeToolkitCheckedImageView deToolkitCheckedImageView5 = paletteButton5.h;
                            if (left > ((float) (deToolkitCheckedImageView5.getLeft() + left8))) {
                                if (left < ((float) (deToolkitCheckedImageView5.getRight() + linearLayout2.getLeft() + frameLayout.getLeft()))) {
                                    if (top > ((float) (deToolkitCheckedImageView5.getTop() + linearLayout2.getTop() + frameLayout.getTop()))) {
                                        if (top < ((float) (deToolkitCheckedImageView5.getBottom() + linearLayout2.getTop() + frameLayout.getTop()))) {
                                            paletteButton5.a(deToolkitCheckedImageView5);
                                            return;
                                        }
                                    }
                                }
                            }
                            int left9 = linearLayout2.getLeft() + frameLayout.getLeft();
                            DeToolkitCheckedImageView deToolkitCheckedImageView6 = paletteButton5.i;
                            if (left > ((float) (deToolkitCheckedImageView6.getLeft() + left9))) {
                                if (left < ((float) (deToolkitCheckedImageView6.getRight() + linearLayout2.getLeft() + frameLayout.getLeft()))) {
                                    if (top > ((float) (deToolkitCheckedImageView6.getTop() + linearLayout2.getTop() + frameLayout.getTop()))) {
                                        if (top < ((float) (deToolkitCheckedImageView6.getBottom() + linearLayout2.getTop() + frameLayout.getTop()))) {
                                            paletteButton5.a(deToolkitCheckedImageView6);
                                            return;
                                        }
                                    }
                                }
                            }
                            int left10 = linearLayout2.getLeft() + frameLayout.getLeft();
                            DeToolkitCheckedImageView deToolkitCheckedImageView7 = paletteButton5.j;
                            if (left <= ((float) (deToolkitCheckedImageView7.getLeft() + left10))) {
                                return;
                            }
                            if (left >= ((float) (deToolkitCheckedImageView7.getRight() + linearLayout2.getLeft() + frameLayout.getLeft()))) {
                                return;
                            }
                            if (top <= ((float) (deToolkitCheckedImageView7.getTop() + linearLayout2.getTop() + frameLayout.getTop()))) {
                                return;
                            }
                            if (top < ((float) (deToolkitCheckedImageView7.getBottom() + linearLayout2.getTop() + frameLayout.getTop()))) {
                                paletteButton5.a(deToolkitCheckedImageView7);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
        if (this.undoRedoEnable) {
            ViewGroup viewGroup = this.undoRedoContainer;
            Intrinsics.checkNotNull(viewGroup);
            int left11 = viewGroup.getLeft();
            View view = this.undo;
            Intrinsics.checkNotNull(view);
            if (f2 > ((float) (view.getLeft() + left11))) {
                ViewGroup viewGroup2 = this.undoRedoContainer;
                Intrinsics.checkNotNull(viewGroup2);
                int left12 = viewGroup2.getLeft();
                View view2 = this.undo;
                Intrinsics.checkNotNull(view2);
                if (f2 < ((float) (view2.getRight() + left12))) {
                    ViewGroup viewGroup3 = this.undoRedoContainer;
                    Intrinsics.checkNotNull(viewGroup3);
                    int top2 = viewGroup3.getTop();
                    View view3 = this.undo;
                    Intrinsics.checkNotNull(view3);
                    if (f3 > ((float) (view3.getTop() + top2))) {
                        ViewGroup viewGroup4 = this.undoRedoContainer;
                        Intrinsics.checkNotNull(viewGroup4);
                        int top3 = viewGroup4.getTop();
                        View view4 = this.undo;
                        Intrinsics.checkNotNull(view4);
                        if (f3 < ((float) (view4.getBottom() + top3))) {
                            PaintView paintView = this.paintView;
                            if (paintView != null) {
                                paintView.undo();
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            ViewGroup viewGroup5 = this.undoRedoContainer;
            Intrinsics.checkNotNull(viewGroup5);
            int left13 = viewGroup5.getLeft();
            View view5 = this.redo;
            Intrinsics.checkNotNull(view5);
            if (f2 > ((float) (view5.getLeft() + left13))) {
                ViewGroup viewGroup6 = this.undoRedoContainer;
                Intrinsics.checkNotNull(viewGroup6);
                int left14 = viewGroup6.getLeft();
                View view6 = this.redo;
                Intrinsics.checkNotNull(view6);
                if (f2 < ((float) (view6.getRight() + left14))) {
                    ViewGroup viewGroup7 = this.undoRedoContainer;
                    Intrinsics.checkNotNull(viewGroup7);
                    int top4 = viewGroup7.getTop();
                    View view7 = this.redo;
                    Intrinsics.checkNotNull(view7);
                    if (f3 > ((float) (view7.getTop() + top4))) {
                        ViewGroup viewGroup8 = this.undoRedoContainer;
                        Intrinsics.checkNotNull(viewGroup8);
                        int top5 = viewGroup8.getTop();
                        View view8 = this.redo;
                        Intrinsics.checkNotNull(view8);
                        if (f3 < ((float) (view8.getBottom() + top5))) {
                            PaintView paintView2 = this.paintView;
                            if (paintView2 != null) {
                                paintView2.redo();
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
        View view9 = this.inflateView;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view9 = null;
        }
        View findViewById = view9.findViewById(R$id.pens_container);
        Iterator<View> it = this.penViewList.iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (f2 > ((float) (next.getLeft() + findViewById.getLeft()))) {
                if (f2 >= ((float) (next.getRight() + findViewById.getLeft()))) {
                    continue;
                } else if (f3 <= ((float) (next.getTop() + findViewById.getTop()))) {
                    continue;
                } else if (f3 < ((float) (next.getBottom() + findViewById.getTop()))) {
                    if (next instanceof AbsPenView) {
                        handlePenViewClick((AbsPenView) next);
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(next, "v");
                    showExtraMenuWindow(next);
                    return;
                }
            }
        }
    }

    public final boolean handleLongClick(float f2, float f3) {
        View view = this.inflateView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view = null;
        }
        View findViewById = view.findViewById(R$id.pens_container);
        Iterator<View> it = this.penViewList.iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (f2 > ((float) (next.getLeft() + findViewById.getLeft()))) {
                if (f2 < ((float) (next.getRight() + findViewById.getLeft()))) {
                    if (f3 > ((float) (next.getTop() + findViewById.getTop()))) {
                        if (f3 < ((float) (next.getBottom() + findViewById.getTop())) && (next instanceof AbsPenView)) {
                            return handlePenViewLongClick((AbsPenView) next);
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public void hasLoadedData() {
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(SP_PAINT_TOOLS, 0);
        this.currentPaint = getPaintWithType(sharedPreferences.getInt(SP_CURRENT_PAINT, 0));
        this.lastPaint = getPaintWithType(sharedPreferences.getInt(SP_LAST_PAINT, 0));
    }

    public final boolean isUndoRedoEnable() {
        return this.undoRedoEnable;
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.detached) {
            this.detached = false;
            savePaints();
        }
        post(new awl(this, 7));
        PaintView paintView = this.paintView;
        if (paintView != null) {
            paintView.setToolkit$paint_release(this);
        }
        this.foreGroundRunning = true;
        Log.d(TAG, "toolkit onAttachedToWindow");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer num;
        if (view instanceof AbsPenView) {
            handlePenViewClick((AbsPenView) view);
            return;
        }
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i2 = R$id.undo;
        if (num != null && num.intValue() == i2) {
            PaintView paintView = this.paintView;
            if (paintView != null) {
                paintView.undo();
                return;
            }
            return;
        }
        int i3 = R$id.redo;
        if (num != null && num.intValue() == i3) {
            PaintView paintView2 = this.paintView;
            if (paintView2 != null) {
                paintView2.redo();
                return;
            }
            return;
        }
        int i4 = R$id.extra_menu;
        if (num != null && num.intValue() == i4) {
            showExtraMenuWindow(view);
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        savePaints();
        unregisterStylusConnectState();
        unregisterStylusBroadcast();
        unregisterBluetoothReceiver();
        popupWindowDismiss();
        PaintView paintView = this.paintView;
        if (paintView != null) {
            paintView.setToolkit$paint_release(null);
        }
        this.detached = true;
        unregisterDialogsBroadcast();
        Log.d(TAG, "toolkit onDetachedFromWindow");
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        super.onLayout(z, i2, i3, i4, i5);
        if (this.movable) {
            int a2 = zmn.a(700.0f, this);
            if (getWidth() <= a2 || getHeight() <= a2) {
                PaletteButton paletteButton = this.paletteBtn;
                if (paletteButton != null) {
                    paletteButton.setPaletteButtonStyle(0);
                }
            } else {
                PaletteButton paletteButton2 = this.paletteBtn;
                if (paletteButton2 != null) {
                    paletteButton2.setPaletteButtonStyle(1);
                }
            }
        } else {
            if (getOrientation() == 0) {
                i6 = getWidth();
            } else {
                i6 = getHeight();
            }
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.de_toolkit_breakpoint_x);
            StringBuilder sb = new StringBuilder("onLayout: ");
            sb.append(getWidth());
            sb.append(", ");
            sb.append(getHeight());
            sb.append(", ");
            sb.append(getOrientation());
            sb.append(", ");
            ci5.a(sb, dimensionPixelSize, TAG);
            if (i6 > dimensionPixelSize) {
                PaletteButton paletteButton3 = this.paletteBtn;
                if (paletteButton3 != null) {
                    paletteButton3.setPaletteButtonStyle(1);
                }
            } else {
                PaletteButton paletteButton4 = this.paletteBtn;
                if (paletteButton4 != null) {
                    paletteButton4.setPaletteButtonStyle(0);
                }
            }
            if (i6 < dimensionPixelSize) {
                ViewGroup viewGroup = this.undoRedoContainer;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            } else {
                setUndoRedoContainerVisibility();
            }
        }
        if (this.isColorExtractorViewShow && this.canRemoveColorExtractorView) {
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.removeView(this.colorExtractorLayout);
            }
            DeToolkitColorExtractorView deToolkitColorExtractorView = this.colorExtractorView;
            if (deToolkitColorExtractorView != null) {
                deToolkitColorExtractorView.setSimpleBitmap(null);
            }
            this.isColorExtractorViewShow = false;
            Log.d(TAG, "colorExtractorView status: removed because layout change");
        }
    }

    public final void onPause$paint_release() {
        Log.d(TAG, "Toolkit BackGround Running");
        this.foreGroundRunning = false;
        if (this.isColorExtractorViewShow) {
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.removeView(this.colorExtractorLayout);
            }
            DeToolkitColorExtractorView deToolkitColorExtractorView = this.colorExtractorView;
            if (deToolkitColorExtractorView != null) {
                deToolkitColorExtractorView.setSimpleBitmap(null);
            }
            this.isColorExtractorViewShow = false;
            Log.d(TAG, "colorExtractorView status: removed because onPause");
        }
    }

    public final void onResume$paint_release() {
        Log.d(TAG, "Toolkit foreGround Running");
        this.foreGroundRunning = true;
        bluetoothUpdate();
        registerDialogsBroadcast();
    }

    @Override // com.oplus.aiunit.vision.eha.a
    public void onStylusConnectionChange() {
        penListUpdate();
    }

    public final void onToolkitFold(float f2) {
        View view = this.inflateView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inflateView");
            view = null;
        }
        View findViewById = view.findViewById(R$id.handle_1);
        if (findViewById != null) {
            findViewById.setAlpha(f2);
        }
        PaletteButton paletteButton = this.paletteBtn;
        if (paletteButton != null) {
            paletteButton.setButtonAlpha(f2);
        }
        View view2 = this.undo;
        if (view2 != null) {
            view2.setAlpha(f2);
        }
        View view3 = this.redo;
        if (view3 != null) {
            view3.setAlpha(f2);
        }
        Iterator<View> it = this.penViewList.iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (!Intrinsics.areEqual(next, this.checkedPenView)) {
                next.setAlpha(f2);
            } else {
                next.setAlpha(1.0f);
            }
        }
    }

    public final void onToolkitThemeChanged() {
        reversePaintColor(this.pencilPaint);
        reversePaintColor(this.penPaint);
        reversePaintColor(this.ballPenPaint);
        reversePaintColor(this.markPaint);
        reversePaintColor(this.geometryPaint);
        if (!Intrinsics.areEqual(this.currentPaint, this.pencilPaint) && !Intrinsics.areEqual(this.currentPaint, this.penPaint) && !Intrinsics.areEqual(this.currentPaint, this.ballPenPaint) && !Intrinsics.areEqual(this.currentPaint, this.markPaint) && !Intrinsics.areEqual(this.currentPaint, this.geometryPaint)) {
            reversePaintColor(this.currentPaint);
        }
        refreshPaletteBtn();
        DeToolkitColorPicker deToolkitColorPicker = this.colorPicker;
        if (deToolkitColorPicker != null) {
            deToolkitColorPicker.setDarkTheme(this.isDarkMode);
        }
        setPaintInfoForPaintView(this.currentPaint);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void penListUpdate() {
        a aVar = Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        aVar.getClass();
        boolean c2 = a.c(context);
        StringBuilder a2 = ddo.a("enable: ", c2, ", extraMenuEnable: ");
        a2.append(this.extraMenuEnable);
        Log.i(TAG, a2.toString());
        if (c2 != this.extraMenuEnable) {
            this.extraMenuEnable = c2;
            if (c2) {
                Log.d(TAG, "penListUpdate connected");
                if (this.extraLayout == null) {
                    createExtraMenu();
                }
                View view = this.extraMenu;
                if (view != null) {
                    view.setVisibility(0);
                }
                LinkedList<View> linkedList = this.penViewList;
                View view2 = this.extraLayout;
                Intrinsics.checkNotNull(view2);
                linkedList.add(view2);
                registerStylusBroadcast();
                getUseFingerStatus();
                PaintView paintView = this.paintView;
                if (paintView != null) {
                    paintView.setStylus(!this.useFinger);
                }
                bluetoothUpdate();
                PaintView paintView2 = this.paintView;
                if (paintView2 != null) {
                    paintView2.soundSwitch(this.soundSwitch);
                }
            } else {
                Log.d(TAG, "penListUpdate disconnected");
                l75 l75 = this.extraMenuDialog;
                if (l75 != null) {
                    l75.dismiss();
                }
                PaintView paintView3 = this.paintView;
                if (paintView3 != null) {
                    paintView3.setStylus(false);
                }
                PaintView paintView4 = this.paintView;
                if (paintView4 != null) {
                    paintView4.soundSwitch(false);
                }
                unregisterStylusBroadcast();
                LinkedList<View> linkedList2 = this.penViewList;
                View view3 = this.extraLayout;
                Intrinsics.checkNotNull(view3);
                linkedList2.remove(view3);
            }
            post(new am2(this, 11));
        }
    }

    public void popupWindowDismiss() {
        l75 l75;
        AlertDialog alertDialog;
        StableColorPageAdapter stableColorPageAdapter;
        PopupWindow popupWindow;
        l75 l752;
        l75 l753;
        l75 l754;
        l75 l755;
        c85 lassoMenuHelper = getLassoMenuHelper();
        if (lassoMenuHelper != null) {
            Lazy lazy = lassoMenuHelper.c;
            if (((b85) lazy.getValue()).isShowing()) {
                ((b85) lazy.getValue()).dismiss();
            }
            Lazy lazy2 = lassoMenuHelper.d;
            if (((e85) lazy2.getValue()).isShowing()) {
                ((e85) lazy2.getValue()).dismiss();
            }
            Lazy lazy3 = lassoMenuHelper.e;
            if (((g85) lazy3.getValue()).isShowing()) {
                ((g85) lazy3.getValue()).dismiss();
            }
            Lazy lazy4 = lassoMenuHelper.f;
            if (((f85) lazy4.getValue()).isShowing()) {
                ((f85) lazy4.getValue()).dismiss();
            }
        }
        l75 l756 = this.strokeSeekerDialog;
        if (l756 != null) {
            Intrinsics.checkNotNull(l756);
            if (l756.isShowing() && (l755 = this.strokeSeekerDialog) != null) {
                l755.dismiss();
            }
        }
        l75 l757 = this.eraserMenuDialog;
        if (l757 != null) {
            Intrinsics.checkNotNull(l757);
            if (l757.isShowing() && (l754 = this.eraserMenuDialog) != null) {
                l754.dismiss();
            }
        }
        l75 l758 = this.geometryMenuDialog;
        if (l758 != null) {
            Intrinsics.checkNotNull(l758);
            if (l758.isShowing() && (l753 = this.geometryMenuDialog) != null) {
                l753.dismiss();
            }
        }
        l75 l759 = this.colorPickerDialog;
        if (l759 != null) {
            Intrinsics.checkNotNull(l759);
            if (l759.isShowing() && (l752 = this.colorPickerDialog) != null) {
                l752.dismiss();
            }
        }
        DeToolkitColorPicker deToolkitColorPicker = this.colorPicker;
        if (!(deToolkitColorPicker == null || (stableColorPageAdapter = deToolkitColorPicker.v) == null || (popupWindow = stableColorPageAdapter.h) == null)) {
            popupWindow.dismiss();
        }
        AlertDialog alertDialog2 = this.paintClearDialog;
        if (alertDialog2 != null) {
            Intrinsics.checkNotNull(alertDialog2);
            if (alertDialog2.isShowing() && (alertDialog = this.paintClearDialog) != null) {
                alertDialog.dismiss();
            }
        }
        l75 l7510 = this.extraMenuDialog;
        if (l7510 != null) {
            Intrinsics.checkNotNull(l7510);
            if (l7510.isShowing() && (l75 = this.extraMenuDialog) != null) {
                l75.dismiss();
            }
        }
    }

    public final void reLayoutToolkit() {
        removeAllViews();
        View view = this.extraLayout;
        if (view != null) {
            TypeIntrinsics.asMutableCollection(this.penViewList).remove(view);
        }
        initData();
        View view2 = this.extraLayout;
        if (view2 != null) {
            LinkedList<View> linkedList = this.penViewList;
            Intrinsics.checkNotNull(view2);
            linkedList.add(view2);
        }
        reAddPenView();
        invalidate();
        post(new z11(this, 4));
        resetStrokeSeekerDialog();
        resetColorPicker();
        resetEraserMenuDialog();
        resetGeometryMenuDialog();
        resetExtraMenuDialog();
        checkMenuStatus();
    }

    public void refreshUimode() {
        DeToolkitColorPicker deToolkitColorPicker = this.colorPicker;
        if (deToolkitColorPicker != null) {
            COUIChip cOUIChip = deToolkitColorPicker.i;
            if (cOUIChip != null) {
                cOUIChip.refresh();
            }
            COUIChip cOUIChip2 = deToolkitColorPicker.f;
            if (cOUIChip2 != null) {
                cOUIChip2.refresh();
            }
        }
    }

    public void removeListener() {
        PaintView paintView = this.paintView;
        if (paintView != null) {
            paintView.removeListener(this.paintViewListener);
        }
    }

    public void setAllPaintsColorWithRule(int i2, int i3, int i4) {
        setPenColorWithRule(this.pencilPaint, i2, i3, i4);
        setPenColorWithRule(this.penPaint, i2, i3, i4);
        setPenColorWithRule(this.ballPenPaint, i2, i3, i4);
        setPenColorWithRule(this.markPaint, i2, i3, i4);
        setPenColorWithRule(this.geometryPaint, i2, i3, i4);
        setPenColorWithRule(this.currentPaint, i2, i3, i4);
        refreshPaletteBtn();
        setPaintInfoForPaintView(this.currentPaint);
    }

    public void setBackground(int i2) {
        View view = this.bg;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
        this.bgColor = i2;
    }

    public final void setDarkTheme(boolean z) {
        this.isDarkMode = z;
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(SP_PAINT_TOOLS, 0);
        boolean z2 = sharedPreferences.getBoolean(SP_THEME_MODE, false);
        Log.d(TAG, "setDarkTheme currMode: " + this.isDarkMode + ",  lastMode: " + z2);
        if (this.isDarkMode != z2) {
            onToolkitThemeChanged();
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean(SP_THEME_MODE, this.isDarkMode);
            edit.apply();
        }
    }

    public final void setExtractorColor$paint_release(int i2) {
        this.currentPaint.setMAlpha(((float) Color.alpha(i2)) / 255.0f);
        this.currentPaint.setMRed(((float) Color.red(i2)) / 255.0f);
        this.currentPaint.setMGreen(((float) Color.green(i2)) / 255.0f);
        this.currentPaint.setMBlue(((float) Color.blue(i2)) / 255.0f);
        refreshCheckedPenView();
        PaletteButton paletteButton = this.paletteBtn;
        if (paletteButton != null) {
            paletteButton.d(Integer.valueOf(i2));
        }
        setPaintInfoForPaintView(this.currentPaint);
    }

    public final void setGlobalMarkMode(boolean z) {
        this.isGlobalMarkMode = z;
        Log.e(TAG, "set global mark mode " + z);
    }

    public final void setMenuRotation(float f2) {
        View view = this.undo;
        if (view != null) {
            view.setPivotX(((float) view.getMeasuredWidth()) * 0.5f);
            view.setPivotY(((float) view.getMeasuredHeight()) * 0.5f);
            view.setRotation(f2);
        }
        View view2 = this.redo;
        if (view2 != null) {
            view2.setPivotX(((float) view2.getMeasuredWidth()) * 0.5f);
            view2.setPivotY(((float) view2.getMeasuredHeight()) * 0.5f);
            view2.setRotation(f2);
        }
        View view3 = this.extraMenu;
        if (view3 != null) {
            view3.setPivotX(((float) view3.getMeasuredWidth()) * 0.5f);
            view3.setPivotY(((float) view3.getMeasuredHeight()) * 0.5f);
            view3.setRotation(f2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setPaintView(com.oplusos.vfxsdk.doodleengine.PaintView r5) {
        /*
            r4 = this;
            r4.paintView = r5
            android.view.View r0 = r4.extraMenu
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0015
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getVisibility()
            r3 = 8
            if (r0 != r3) goto L_0x0015
            r0 = r1
            goto L_0x0016
        L_0x0015:
            r0 = r2
        L_0x0016:
            android.view.View r3 = r4.extraMenu
            if (r3 != 0) goto L_0x001c
            r3 = r1
            goto L_0x001d
        L_0x001c:
            r3 = r2
        L_0x001d:
            r0 = r0 | r3
            if (r0 == 0) goto L_0x002b
            if (r5 == 0) goto L_0x0025
            r5.soundSwitch(r2)
        L_0x0025:
            if (r5 == 0) goto L_0x0048
            r5.setStylus(r2)
            goto L_0x0048
        L_0x002b:
            boolean r0 = r4.extraMenuEnable
            if (r0 == 0) goto L_0x0048
            if (r5 == 0) goto L_0x0034
            r4.getUseFingerStatus()
        L_0x0034:
            if (r5 == 0) goto L_0x003c
            boolean r0 = r4.useFinger
            r0 = r0 ^ r1
            r5.setStylus(r0)
        L_0x003c:
            if (r5 == 0) goto L_0x0041
            r4.bluetoothUpdate()
        L_0x0041:
            if (r5 == 0) goto L_0x0048
            boolean r0 = r4.soundSwitch
            r5.soundSwitch(r0)
        L_0x0048:
            if (r5 == 0) goto L_0x004d
            r5.setToolkit$paint_release(r4)
        L_0x004d:
            if (r5 == 0) goto L_0x0054
            com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit$m r4 = r4.paintViewListener
            r5.addListener(r4)
        L_0x0054:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.setPaintView(com.oplusos.vfxsdk.doodleengine.PaintView):void");
    }

    public void setPenViewChangedListener(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "l");
        this.penViewChangedListener = dVar;
        getToolkitAutoFoldStatus();
        if (this.isToolkitAutoFoldMenuItemVisible) {
            this.penViewChangedListener.b(this.toolkitAutoFold);
        }
    }

    public final void setToast(Function1<? super Integer, Unit> function1) {
        ijm.f5527a = function1;
    }

    public void setToolkitListener(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "listener");
    }

    public final void setToolkitOrientation(int i2) {
        if (i2 != this.lastOri) {
            setOrientation(i2);
            Log.d(TAG, "Toolkit setToolkitOrientation, curOri: " + i2);
            this.lastOri = i2;
            removeAllViews();
            initData();
            reAddPenView();
            invalidate();
            post(new tt3(this, 5));
            if (this.strokeSeekerDialog == null) {
                resetStrokeSeekerDialog();
            }
            l75 l75 = this.strokeSeekerDialog;
            if (l75 != null) {
                l75.b = this.lastOri;
            }
            l75 l752 = this.geometryMenuDialog;
            if (l752 != null) {
                l752.b = this.lastOri;
            }
            if (this.colorPickerDialog == null) {
                resetColorPicker();
            }
            l75 l753 = this.colorPickerDialog;
            if (l753 != null) {
                l753.b = this.lastOri;
            }
            l75 l754 = this.extraMenuDialog;
            if (l754 != null) {
                l754.b = this.lastOri;
            }
        }
    }

    public final void setToolkitZone(int i2) {
        this.mZone = i2;
    }

    public final void setUndoRedoEnable(boolean z) {
        this.undoRedoEnable = z;
        setUndoRedoContainerVisibility();
    }

    @RequiresApi(30)
    @SuppressLint({"ClickableViewAccessibility"})
    public final void showColorExtractorView() {
        int i2;
        if (this.isColorExtractorViewShow) {
            Log.e(TAG, "ColorExtractorViewShow is already exist");
            return;
        }
        if (!this.isColorExtractorInit) {
            initColorExtractorView();
            if (this.colorExtractorLayout != null) {
                this.isColorExtractorInit = true;
            }
        } else {
            ConstraintSet constraintSet = this.constrainSet;
            View view = this.colorExtractorLayout;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitConstraintLayout");
            constraintSet.applyTo((DeToolkitConstraintLayout) view);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Intrinsics.checkNotNullParameter(context, "<this>");
        int identifier = context.getApplicationContext().getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            i2 = context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
        } else {
            i2 = 0;
        }
        this.navigationBarHeight = i2;
        DeToolkitColorExtractorView deToolkitColorExtractorView = this.colorExtractorView;
        if (deToolkitColorExtractorView != null) {
            deToolkitColorExtractorView.setDefaultColor(getCurrentPaintColor());
        }
        this.canRemoveColorExtractorView = false;
        WindowManager windowManager = this.windowManager;
        if (windowManager != null) {
            windowManager.addView(this.colorExtractorLayout, this.layoutParams);
        }
        colorExtractorShowAnimation();
        Log.d(TAG, "showColorExtractorView");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Toolkit(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ Toolkit(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    public void setBackground(Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        View view = this.bg;
        if (view != null) {
            view.setBackgroundColor(color.toArgb());
        }
        this.bgColor = color.toArgb();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Toolkit(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.paintViewListener = new m(this);
        Paint.Type type = Paint.Type.PENCIL;
        Paint.Stroke stroke = Paint.Stroke.TYPE3;
        this.pencilPaint = new Paint(type, stroke.ordinal(), 0.0f, 0.0f, 0.0f, 1.0f);
        this.penPaint = new Paint(Paint.Type.PEN, stroke.ordinal(), 0.02745f, 0.03137f, 0.17255f, 1.0f);
        this.ballPenPaint = new Paint(Paint.Type.BALLPEN, stroke.ordinal(), 0.12156863f, 0.5411765f, 0.99215686f, 1.0f);
        this.markPaint = new Paint(Paint.Type.MARK, stroke.ordinal(), 1.0f, 0.78039217f, 0.0f, 0.5f);
        this.geometryPaint = new Paint(Paint.Type.GEOMETRY, stroke.ordinal(), 1.0f, 0.0f, 0.0f, 1.0f, Paint.GeometryType.LINE);
        this.lassoPaint = new Paint(Paint.Type.LASSO);
        this.aiLassoPaint = new Paint(Paint.Type.AILASSO);
        Paint paint = new Paint(Paint.Type.ERASER, Paint.EraserType.POINT, stroke.ordinal());
        this.eraserPaint = paint;
        Paint paint2 = this.pencilPaint;
        this.currentPaint = paint2;
        this.lastPaint = paint;
        this.lastDrawPaint = paint2;
        this.bgColor = -1;
        this.onCheckedChangeListener = new l(this);
        this.enableColorExtraction = true;
        this.isUseFingerMenuItemVisible = true;
        this.isStylusMenuItemVisible = true;
        this.constrainSet = new ConstraintSet();
        this.mDurationShow = 300;
        this.mInterpolator = AnimationUtils.loadInterpolator(context, R$anim.curve_color_item_opacity_inout);
        this.extractorViewSize = context.getResources().getDimension(R$dimen.de_toolkit_color_extractor_view_size);
        this.contentViewSize = context.getResources().getDimension(R$dimen.de_toolkit_color_extractor_shadow_radius);
        this.displayUtils = new km5(context);
        this.refreshRate = 60.0f;
        this.keyListener = new View.OnKeyListener() { // from class: com.oplus.aiunit.vision.ejm
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                return Toolkit.keyListener$lambda$8(Toolkit.this, view, i3, keyEvent);
            }
        };
        this.bottomAlertDialogBuilder$delegate = LazyKt.lazy(new h(context, this));
        this.lassoMenuHelper$delegate = LazyKt.lazy(new k(this, context));
        this.useFinger = true;
        this.penViewList = new LinkedList<>();
        this.lastOri = -1;
        Log.d(TAG, "toolkit init");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Toolkit);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "context.obtainStyledAttr…trs, R.styleable.Toolkit)");
        this.undoRedoEnable = obtainStyledAttributes.getBoolean(R$styleable.Toolkit_undo_redo_enable, false);
        this.movable = obtainStyledAttributes.getBoolean(R$styleable.Toolkit_movable, false);
        this.bgColor = obtainStyledAttributes.getColor(R$styleable.Toolkit_bg_color, -1);
        getPaints();
        initData();
        setUndoRedoContainerVisibility();
        obtainStyledAttributes.recycle();
        try {
            mLinearmotorVibrator = (LinearmotorVibrator) context.getApplicationContext().getSystemService("linearmotor");
        } catch (Exception e2) {
            df1.a(e2, new StringBuilder("init Linear-motorVibrator error "), TAG);
        }
        if (mLinearmotorVibrator == null) {
            Log.e(TAG, "LinearmotorVibrator is null, and get VIBRATOR_SERVICE");
            try {
                mVibrator = (Vibrator) context.getApplicationContext().getSystemService("vibrator");
            } catch (Exception e3) {
                df1.a(e3, new StringBuilder("init vibrator error "), TAG);
            }
            if (mVibrator == null) {
                Log.e(TAG, "Vibrator is null");
            }
        }
        if (mLinearmotorVibrator != null) {
            mEffect = new WaveformEffect.Builder().setEffectType(1).setAsynchronous(true).build();
        }
        this.dialogsReceiver = new Toolkit$dialogsReceiver$1(this);
        this.stylusReceiver = new Toolkit$stylusReceiver$1(this);
        this.penViewChangedListener = new n();
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class m implements PaintView.d {

        /* renamed from: a */
        public final /* synthetic */ Toolkit f16266a;

        /* compiled from: Toolkit.kt */
        /* loaded from: classes4.dex */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f16267a;

            static {
                int[] iArr = new int[PaintView.LassoOperation.values().length];
                try {
                    iArr[PaintView.LassoOperation.Copy.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PaintView.LassoOperation.Cut.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PaintView.LassoOperation.Save.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f16267a = iArr;
            }
        }

        public m(Toolkit toolkit) {
            this.f16266a = toolkit;
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void a() {
            Toolkit toolkit = this.f16266a;
            PaintView paintView = toolkit.paintView;
            if (paintView != null) {
                paintView.post(new ws4(toolkit, 6));
            }
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void b() {
            Toolkit toolkit = this.f16266a;
            PaintView paintView = toolkit.paintView;
            if (paintView != null) {
                paintView.post(new vs4(toolkit, 6));
            }
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void f() {
            Vibrator vibrator;
            boolean systemFeedbackStatus = this.f16266a.getSystemFeedbackStatus();
            if (Toolkit.mLinearmotorVibrator != null && systemFeedbackStatus) {
                LinearmotorVibrator linearmotorVibrator = Toolkit.mLinearmotorVibrator;
                if (linearmotorVibrator != null) {
                    linearmotorVibrator.vibrate(Toolkit.mEffect);
                }
            } else if (Toolkit.mVibrator != null && systemFeedbackStatus && (vibrator = Toolkit.mVibrator) != null) {
                vibrator.vibrate(100);
            }
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void g() {
            Toolkit toolkit = this.f16266a;
            PaintView paintView = toolkit.paintView;
            if (paintView != null) {
                paintView.post(new ct(toolkit, 12));
            }
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void h(PaintView.LassoOperation lassoOperation, int i) {
            Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
            Toolkit toolkit = this.f16266a;
            PaintView paintView = toolkit.paintView;
            if (paintView != null) {
                paintView.post(new hjm(lassoOperation, toolkit, i));
            }
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void i(PaintView.MenuType menuType) {
            PaintView paintView;
            Intrinsics.checkNotNullParameter(menuType, "type");
            Toolkit toolkit = this.f16266a;
            if (toolkit.currentPaint.getMType() != Paint.Type.AILASSO && (paintView = toolkit.paintView) != null) {
                paintView.post(new cg8(2, toolkit, menuType));
            }
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void j(PaintView.CanvasExtendType canvasExtendType) {
            Intrinsics.checkNotNullParameter(canvasExtendType, "code");
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void k() {
            Toolkit toolkit = this.f16266a;
            toolkit.setPaintInfoForPaintView(toolkit.currentPaint);
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void l() {
            Toolkit toolkit = this.f16266a;
            PaintView paintView = toolkit.paintView;
            if (paintView != null) {
                paintView.post(new us4(toolkit, 4));
            }
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void n(PaintView.LassoOperation lassoOperation) {
            Intrinsics.checkNotNullParameter(lassoOperation, OpMergeEffect.EFFECT_NAME);
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void e() {
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void m() {
        }

        @Override // com.oplusos.vfxsdk.doodleengine.PaintView.d
        public final void p() {
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class w extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Toolkit this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(Toolkit toolkit) {
            super(1);
            this.this$0 = toolkit;
        }

        public final void invoke(int i) {
            zr2.c("double click stylus mode: ", i, Toolkit.TAG);
            PaintView paintView = this.this$0.paintView;
            if (paintView != null) {
                paintView.startFunctionVibration();
            }
            if (i == 1) {
                this.this$0.toggleWithEraserView();
            } else if (i == 2) {
                this.this$0.toggleWithLastPenView();
            } else if (i == 3) {
                if (this.this$0.colorPickerDialog != null) {
                    l75 l75 = this.this$0.colorPickerDialog;
                    Intrinsics.checkNotNull(l75);
                    if (l75.isShowing()) {
                        l75 l752 = this.this$0.colorPickerDialog;
                        if (l752 != null) {
                            l752.dismiss();
                            return;
                        }
                        return;
                    }
                }
                l75 l753 = this.this$0.strokeSeekerDialog;
                if (l753 != null) {
                    l753.dismiss();
                }
                PaletteButton paletteButton = this.this$0.paletteBtn;
                if (paletteButton != null) {
                    int i2 = paletteButton.f16289a;
                    if (i2 == 0) {
                        paletteButton.b.performClick();
                    } else if (i2 == 1) {
                        paletteButton.e.performClick();
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void resetGeometryMenuDialog$lambda$7$lambda$6() {
    }

    public static final void resetStrokeSeekerDialog$lambda$2$lambda$1() {
    }

    public void removeToolkitListener() {
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class i implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ Toolkit f16264a;

        public i(Toolkit toolkit) {
            this.f16264a = toolkit;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            Log.d(Toolkit.TAG, "colorExtractorView status: show");
            Toolkit toolkit = this.f16264a;
            DeToolkitColorExtractorView deToolkitColorExtractorView = toolkit.colorExtractorView;
            if (deToolkitColorExtractorView != null) {
                deToolkitColorExtractorView.postDelayed(new y5i(toolkit, 6), 100);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: Toolkit.kt */
    /* loaded from: classes4.dex */
    public static final class n implements d {
        @Override // com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.d
        public final void a(float f, AbsPenView absPenView, AbsPenView absPenView2, boolean z) {
            Intrinsics.checkNotNullParameter(absPenView, "checkedView");
            if (absPenView2 != null) {
                absPenView2.d(false, z);
            }
            absPenView.d(true, z);
        }

        @Override // com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.d
        public final boolean c() {
            return true;
        }

        @Override // com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit.d
        public final void b(boolean z) {
        }
    }

    public void setExtraPopupShowListener(b bVar) {
    }

    public void setPenViewScrollListener(e eVar) {
    }
}
