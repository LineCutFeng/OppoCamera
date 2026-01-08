package com.oplusos.vfxsdk.doodleengine.stylus;

import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.coui.appcompat.baseview.util.FoldSettingsHelper;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.oed;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.ynb;
import com.oplus.aiunit.vision.zr2;
import com.oplus.ipemanager.sdk.ISdkAidlInterface;
import com.oplus.ipemanager.sdk.IpeFeature;
import com.oplus.ipemanager.sdk.PencilManager;
import com.oplus.ipemanager.sdk.Vibration;
import com.oplus.touchnode.OplusTouchNodeManager;
import com.oplusos.vfxsdk.doodleengine.stylus.StylusManager;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: StylusManager.kt */
/* loaded from: classes4.dex */
public final class StylusManager extends Thread {
    public static int D;
    public static boolean E;
    public static boolean F;
    public static boolean G;
    public static boolean H;
    public static boolean O;
    public static int P;
    public static final a Q = new a();
    public boolean A;
    public float B;
    public StylusManager$registerVolumeChangeListener$1 C;

    /* renamed from: a  reason: collision with root package name */
    public Context f16255a;
    public Context b;
    public boolean c;
    public boolean d;
    public SoundPool e;
    public VelocityTracker f;
    public final int[] g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final AudioManager l;
    public final AudioFocusRequest m;
    public final float n;
    public float o;
    public final float[] p;
    public boolean q;
    public int r;
    public boolean s;
    public VibrationType t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public Handler z;

    /* compiled from: StylusManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/stylus/StylusManager$EventType;", "", "(Ljava/lang/String;I)V", "SetSwitch", "SetPencil", "TouchEvent", "SetVibrationType", "VibrationControl", "ResumeVibration", "FunctionVibration", "Exit", "paint_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum EventType {
        SetSwitch,
        SetPencil,
        TouchEvent,
        SetVibrationType,
        VibrationControl,
        ResumeVibration,
        FunctionVibration,
        Exit
    }

    /* compiled from: StylusManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/stylus/StylusManager$VibrationType;", "", "(Ljava/lang/String;I)V", "PENCIL", "ERASE", "BALL", "PEN", "NONE", "paint_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum VibrationType {
        PENCIL,
        ERASE,
        BALL,
        PEN,
        NONE
    }

    /* compiled from: StylusManager.kt */
    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f16256a;
        public final boolean b;
        public final float c;

        public b(int i, boolean z, float f) {
            this.f16256a = i;
            this.b = z;
            this.c = f;
        }
    }

    /* compiled from: StylusManager.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f16257a;

        static {
            int[] iArr = new int[VibrationType.values().length];
            try {
                iArr[VibrationType.PENCIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VibrationType.ERASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VibrationType.PEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VibrationType.BALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f16257a = iArr;
        }
    }

    /* compiled from: StylusManager.kt */
    /* loaded from: classes4.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ StylusManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(StylusManager stylusManager) {
            super(0);
            this.this$0 = stylusManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            StylusManager stylusManager = this.this$0;
            if (!stylusManager.d || !stylusManager.c) {
                stylusManager.a();
                this.this$0.p();
            } else {
                stylusManager.j();
                this.this$0.d();
            }
            this.this$0.m();
            this.this$0.b();
        }
    }

    public StylusManager(Context context) {
        Context context2;
        int i;
        this.f16255a = context;
        Integer num = null;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        this.b = context2;
        this.c = true;
        this.g = new int[12];
        this.h = -1;
        this.n = 16.0f;
        this.p = new float[17];
        oed oed = new oed(this, 1);
        Intrinsics.checkNotNull(context2);
        Object systemService = context2.getApplicationContext().getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.l = audioManager;
        num = audioManager != null ? Integer.valueOf(audioManager.getStreamMaxVolume(3)) : num;
        Intrinsics.checkNotNull(num);
        this.n = (float) num.intValue();
        this.f = VelocityTracker.obtain();
        Context context3 = this.b;
        Intrinsics.checkNotNull(context3);
        Intrinsics.checkNotNullParameter(context3, "context");
        if (Settings.Global.getInt(context3.getContentResolver(), FoldSettingsHelper.SYSTEM_FOLDING_MODE_KEY, -1) == 0) {
            i = 1;
        } else {
            i = 0;
        }
        zr2.c("CurrentFoldingMode: ", i, Toolkit.TAG);
        P = i;
        this.m = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(oed).build();
        j();
    }

    public static boolean e() {
        if (!F || !H || D != 2) {
            return false;
        }
        return true;
    }

    public final void a() {
        AudioManager audioManager;
        al2.a(new StringBuilder("abandonFocus:  mFocus:"), this.q, "PAINT:StylusManager");
        if (this.q) {
            this.q = false;
            AudioFocusRequest audioFocusRequest = this.m;
            if (!(audioFocusRequest == null || (audioManager = this.l) == null)) {
                Intrinsics.checkNotNull(audioFocusRequest);
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
            this.o = 0.0f;
        }
    }

    public final void b() {
        Integer num;
        float f;
        SoundPool soundPool = null;
        AudioManager audioManager = this.l;
        if (audioManager != null) {
            num = Integer.valueOf(audioManager.getStreamVolume(3));
        } else {
            num = null;
        }
        Intrinsics.checkNotNull(num);
        int intValue = (int) ((((float) num.intValue()) / this.n) * 16.0f);
        if (intValue > 16) {
            intValue = 16;
        }
        if (intValue < 0) {
            intValue = 0;
        }
        if (intValue <= 8) {
            f = 1.0f;
        } else if (intValue == 9) {
            f = 0.85f;
        } else if (intValue == 10) {
            f = 0.7f;
        } else if (intValue == 11) {
            f = 0.567f;
        } else if (intValue == 12) {
            f = 0.45f;
        } else if (intValue == 13) {
            f = 0.356f;
        } else if (intValue == 14) {
            f = 0.277f;
        } else if (intValue == 15 || intValue == 16) {
            f = 0.28f;
        } else {
            f = 0.15f;
        }
        this.B = f;
        Log.i("PAINT:StylusManager", "mCurrentSystemVolume: " + this.B);
        if (this.h > 0) {
            SoundPool soundPool2 = this.e;
            if (soundPool2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
            } else {
                soundPool = soundPool2;
            }
            soundPool.setVolume(this.h, 0.0f, 0.0f);
        }
    }

    public final void c() {
        Log.d("PAINT:StylusManager", "checkSoundAndPencilEventStatus mSetPencilEventDirty: " + this.x + ", mSoundSwitchEventDirty: " + this.y);
        d dVar = new d(this);
        if (this.x) {
            dVar.invoke();
            this.x = false;
        }
        if (this.y) {
            dVar.invoke();
            this.y = false;
        }
    }

    public final void d() {
        StringBuilder sb = new StringBuilder("initSoundSource: ");
        sb.append(this.h);
        sb.append(", ");
        sb.append(this.i);
        sb.append(", ");
        al2.a(sb, this.s, "PAINT:StylusManager");
        if (this.s) {
            if (this.h == -1) {
                SoundPool soundPool = this.e;
                if (soundPool == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                    soundPool = null;
                }
                this.h = soundPool.play(this.g[0], 0.0f, 0.0f, 1, -1, 1.0f);
            }
            if (!this.i) {
                g();
            }
        }
    }

    public final boolean f() {
        if (this.v) {
            return true;
        }
        if (this.k || !F) {
            return false;
        }
        Message message = new Message();
        message.what = EventType.SetVibrationType.ordinal();
        message.obj = this.t;
        Handler handler = this.z;
        if (handler != null) {
            handler.sendMessage(message);
        }
        this.k = true;
        return false;
    }

    public final void g() {
        if (this.h >= 0) {
            SoundPool soundPool = this.e;
            if (soundPool == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                soundPool = null;
            }
            soundPool.pause(this.h);
            Log.d("PAINT:StylusManager", "pause play Sound");
            return;
        }
        ynb.a(new StringBuilder("mStreamId: "), this.h, "PAINT:StylusManager");
    }

    public final void h(boolean z) {
        this.w = z;
        if (!z && f() && e()) {
            Log.d("PAINT:StylusManager", "Resume Vibration");
            Message message = new Message();
            message.what = EventType.ResumeVibration.ordinal();
            Handler handler = this.z;
            if (handler != null) {
                handler.sendMessage(message);
            }
        }
    }

    public final void i() {
        Context context;
        if (this.C == null) {
            this.C = new StylusManager$registerVolumeChangeListener$1(this);
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        if (!(this.C == null || (context = this.b) == null)) {
            if (Build.VERSION.SDK_INT > 33) {
                Intrinsics.checkNotNull(context);
                StylusManager$registerVolumeChangeListener$1 stylusManager$registerVolumeChangeListener$1 = this.C;
                Intrinsics.checkNotNull(stylusManager$registerVolumeChangeListener$1);
                context.registerReceiver(stylusManager$registerVolumeChangeListener$1, intentFilter, 4);
            } else {
                Intrinsics.checkNotNull(context);
                StylusManager$registerVolumeChangeListener$1 stylusManager$registerVolumeChangeListener$12 = this.C;
                Intrinsics.checkNotNull(stylusManager$registerVolumeChangeListener$12);
                context.registerReceiver(stylusManager$registerVolumeChangeListener$12, intentFilter);
            }
            this.A = true;
        }
        Log.d("PAINT:StylusManager", "registerVolumeChangeListener");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0049, code lost:
        if (r5.d != false) goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j() {
        /*
            r5 = this;
            boolean r0 = r5.c
            if (r0 == 0) goto L_0x004e
            boolean r0 = r5.d
            if (r0 == 0) goto L_0x004e
            boolean r0 = r5.q
            r1 = 0
            if (r0 == 0) goto L_0x0014
            float r0 = r5.o
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x0014
            goto L_0x004e
        L_0x0014:
            r0 = 1
            r5.q = r0
            android.media.AudioManager r2 = r5.l
            if (r2 == 0) goto L_0x0029
            android.media.AudioFocusRequest r3 = r5.m
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r2 = r2.requestAudioFocus(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x002a
        L_0x0029:
            r2 = 0
        L_0x002a:
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r4 = "PAINT:StylusManager"
            if (r2 != 0) goto L_0x0031
            goto L_0x003e
        L_0x0031:
            int r2 = r2.intValue()
            if (r0 != r2) goto L_0x003e
            java.lang.String r0 = "audio request granted"
            android.util.Log.d(r4, r0)
        L_0x003c:
            r1 = r3
            goto L_0x004c
        L_0x003e:
            java.lang.String r0 = "audio request failed"
            android.util.Log.d(r4, r0)
            boolean r0 = r5.c
            if (r0 == 0) goto L_0x004c
            boolean r0 = r5.d
            if (r0 == 0) goto L_0x004c
            goto L_0x003c
        L_0x004c:
            r5.o = r1
        L_0x004e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.j():void");
    }

    public final void k(float f, boolean z) {
        int i;
        Message message = new Message();
        message.what = EventType.SetPencil.ordinal();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        message.arg1 = i;
        message.obj = Float.valueOf(f);
        Handler handler = this.z;
        if (handler != null) {
            handler.sendMessage(message);
        }
        if (this.z == null) {
            synchronized (this) {
                this.d = z;
                this.x = true;
                Unit unit = Unit.INSTANCE;
            }
        }
        Log.i("PAINT:StylusManager", "setPencilEvent: " + z + ' ' + f);
    }

    public final void l(VibrationType vibrationType) {
        boolean z;
        Intrinsics.checkNotNullParameter(vibrationType, "type");
        Log.d("PAINT:StylusManager", "setVibrationType: " + vibrationType);
        this.t = vibrationType;
        if (vibrationType != VibrationType.NONE) {
            z = true;
        } else {
            z = false;
        }
        this.v = z;
        if (F) {
            Message message = new Message();
            message.what = EventType.SetVibrationType.ordinal();
            message.obj = vibrationType;
            Handler handler = this.z;
            if (handler != null) {
                handler.sendMessage(message);
            }
            this.k = true;
            return;
        }
        Log.e("PAINT:StylusManager", "vibration is init failed");
        this.k = false;
    }

    public final void m() {
        Context context;
        synchronized (this) {
            if (!this.c || !this.d) {
                if (!(this.C == null || !this.A || (context = this.b) == null)) {
                    Intrinsics.checkNotNull(context);
                    StylusManager$registerVolumeChangeListener$1 stylusManager$registerVolumeChangeListener$1 = this.C;
                    Intrinsics.checkNotNull(stylusManager$registerVolumeChangeListener$1);
                    context.unregisterReceiver(stylusManager$registerVolumeChangeListener$1);
                    this.A = false;
                }
                Log.d("PAINT:StylusManager", "unregisterVolumeChangeListener");
            } else {
                i();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void o() {
        if (!this.u) {
            Log.d("PAINT:StylusManager", "startVibration");
            OplusTouchNodeManager.getInstance().writeNodeFileByDevice(P, 38, "3");
            this.u = true;
            return;
        }
        Log.d("PAINT:StylusManager", "vibration is already start");
    }

    public final void p() {
        if (this.h > 0) {
            SoundPool soundPool = this.e;
            if (soundPool == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                soundPool = null;
            }
            soundPool.stop(this.h);
            this.h = -1;
            Log.d("PAINT:StylusManager", "stop play Sound");
        }
    }

    public final void q() {
        if (this.u) {
            Log.d("PAINT:StylusManager", "stopVibration");
            OplusTouchNodeManager.getInstance().writeNodeFileByDevice(P, 38, "2");
            this.u = false;
            return;
        }
        Log.d("PAINT:StylusManager", "vibration is never start");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String[] strArr;
        Float f;
        Looper.prepare();
        SoundPool build = new SoundPool.Builder().setMaxStreams(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).build();
        Intrinsics.checkNotNullExpressionValue(build, "Builder()\n            .s…Set)\n            .build()");
        this.e = build;
        String str = Build.MODEL;
        if (Intrinsics.areEqual(str, "PHN110") || Intrinsics.areEqual(str, "CPH2499") || Intrinsics.areEqual(str, "CPH2551")) {
            Log.d("PAINT:StylusManager", "use low sound file");
            strArr = new String[]{"low.ogg"};
        } else {
            Log.d("PAINT:StylusManager", "use height sound file");
            strArr = new String[]{"high.ogg"};
        }
        int i = 0;
        try {
            SoundPool soundPool = this.e;
            if (soundPool == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                soundPool = null;
            }
            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener(strArr) { // from class: com.oplus.aiunit.vision.lgl
                public final /* synthetic */ String[] b;

                {
                    this.b = r2;
                }

                @Override // android.media.SoundPool.OnLoadCompleteListener
                public final void onLoadComplete(SoundPool soundPool2, int i2, int i3) {
                    StylusManager stylusManager = StylusManager.this;
                    Intrinsics.checkNotNullParameter(stylusManager, "this$0");
                    String[] strArr2 = this.b;
                    Intrinsics.checkNotNullParameter(strArr2, "$sources");
                    stylusManager.r++;
                    ci5.a(new StringBuilder("Load Completed: "), stylusManager.r, "PAINT:StylusManager");
                    if (stylusManager.r == strArr2.length) {
                        stylusManager.s = true;
                        if (stylusManager.d && stylusManager.c) {
                            stylusManager.d();
                        }
                    }
                }
            });
            if (this.b != null) {
                int length = strArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    String str2 = strArr[i2];
                    Context context = this.b;
                    Intrinsics.checkNotNull(context);
                    AssetFileDescriptor openFd = context.getAssets().openFd("audio" + File.separatorChar + str2);
                    Intrinsics.checkNotNullExpressionValue(openFd, "mContext!!.assets.openFd…paratorChar}${fileName}\")");
                    int[] iArr = this.g;
                    SoundPool soundPool2 = this.e;
                    if (soundPool2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                        soundPool2 = null;
                    }
                    iArr[i2] = soundPool2.load(openFd, 1);
                }
            }
        } catch (FileNotFoundException unused) {
            Log.e("PAINT:StylusManager", "load sound file failed");
        } catch (IOException unused2) {
            Log.e("PAINT:StylusManager", "IOException");
        }
        while (true) {
            float[] fArr = this.p;
            if (i < 17) {
                AudioManager audioManager = this.l;
                if (audioManager != null) {
                    f = Float.valueOf(audioManager.getStreamVolumeDb(3, i, 2));
                } else {
                    f = null;
                }
                if (f != null) {
                    f = Float.valueOf((float) Math.pow((double) 10.0f, (double) Float.valueOf(f.floatValue() / 20.0f).floatValue()));
                }
                Intrinsics.checkNotNull(f);
                fArr[i] = f.floatValue();
                i++;
            } else {
                float f2 = fArr[6];
                b();
                Looper myLooper = Looper.myLooper();
                Intrinsics.checkNotNull(myLooper);
                this.z = new Handler(myLooper, new Handler.Callback() { // from class: com.oplus.aiunit.vision.kgl
                    @Override // android.os.Handler.Callback
                    public final boolean handleMessage(Message message) {
                        String str3;
                        int i3;
                        StylusManager stylusManager = StylusManager.this;
                        Intrinsics.checkNotNullParameter(stylusManager, "this$0");
                        Intrinsics.checkNotNullParameter(message, "it");
                        int i4 = message.what;
                        boolean z = true;
                        if (i4 == StylusManager.EventType.SetSwitch.ordinal()) {
                            if (message.arg1 != 1) {
                                z = false;
                            }
                            stylusManager.c = z;
                            if (!z || !stylusManager.d) {
                                stylusManager.a();
                                stylusManager.p();
                            } else {
                                stylusManager.j();
                                stylusManager.d();
                            }
                            stylusManager.m();
                            stylusManager.b();
                            al2.a(new StringBuilder("soundSwitch mAllowPlay: "), stylusManager.c, "PAINT:StylusManager");
                        } else if (i4 == StylusManager.EventType.SetPencil.ordinal()) {
                            if (message.arg1 != 1) {
                                z = false;
                            }
                            stylusManager.d = z;
                            if (!z || !stylusManager.c) {
                                stylusManager.a();
                                stylusManager.p();
                            } else {
                                stylusManager.j();
                                stylusManager.d();
                            }
                            stylusManager.m();
                            stylusManager.b();
                            StringBuilder sb = new StringBuilder("setPencil mIsPencilPlay: ");
                            sb.append(stylusManager.d);
                            sb.append(", mAllowPlay: ");
                            al2.a(sb, stylusManager.c, "PAINT:StylusManager");
                        } else {
                            SoundPool soundPool3 = null;
                            SoundPool soundPool4 = null;
                            SoundPool soundPool5 = null;
                            ContentResolver contentResolver = null;
                            if (i4 == StylusManager.EventType.TouchEvent.ordinal()) {
                                Object obj = message.obj;
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.TouchData");
                                StylusManager.b bVar = (StylusManager.b) obj;
                                if ((stylusManager.c && stylusManager.d && bVar.b) || stylusManager.i) {
                                    int i5 = bVar.f16256a;
                                    if (i5 == 0) {
                                        stylusManager.c();
                                        if (stylusManager.h > 0) {
                                            SoundPool soundPool6 = stylusManager.e;
                                            if (soundPool6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                                                soundPool6 = null;
                                            }
                                            soundPool6.setVolume(stylusManager.h, 0.0f, 0.0f);
                                        }
                                        SoundPool soundPool7 = stylusManager.e;
                                        if (soundPool7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                                        } else {
                                            soundPool5 = soundPool7;
                                        }
                                        soundPool5.resume(stylusManager.h);
                                        stylusManager.i = true;
                                        Log.i("PAINT:StylusManager", "sound play start");
                                    } else if (i5 != 2) {
                                        stylusManager.g();
                                        stylusManager.i = false;
                                        stylusManager.j = false;
                                    } else if (stylusManager.i && !stylusManager.j) {
                                        float f3 = stylusManager.B * stylusManager.o * bVar.c;
                                        SoundPool soundPool8 = stylusManager.e;
                                        if (soundPool8 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                                        } else {
                                            soundPool4 = soundPool8;
                                        }
                                        soundPool4.setVolume(stylusManager.h, f3, f3);
                                    }
                                }
                            } else if (i4 == StylusManager.EventType.SetVibrationType.ordinal()) {
                                Object obj2 = message.obj;
                                if (obj2 != null) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.VibrationType");
                                    StylusManager.VibrationType vibrationType = (StylusManager.VibrationType) obj2;
                                    if (!StylusManager.F) {
                                        stylusManager.getClass();
                                        Log.d("PAINT:StylusManager", "not support feedBack vibration");
                                    } else {
                                        Context context2 = stylusManager.b;
                                        if (context2 != null) {
                                            Intrinsics.checkNotNull(context2);
                                            Intrinsics.checkNotNullParameter(context2, "context");
                                            if (Settings.Global.getInt(context2.getContentResolver(), FoldSettingsHelper.SYSTEM_FOLDING_MODE_KEY, -1) == 0) {
                                                i3 = 1;
                                            } else {
                                                i3 = 0;
                                            }
                                            zr2.c("CurrentFoldingMode: ", i3, Toolkit.TAG);
                                            StylusManager.P = i3;
                                        }
                                        int i6 = StylusManager.c.f16257a[vibrationType.ordinal()];
                                        if (i6 == 1) {
                                            PencilManager.h.b(Vibration.PENCIL);
                                            Log.d("PAINT:StylusManager", "set Vibration Type: PENCIL");
                                        } else if (i6 == 2) {
                                            PencilManager.h.b(Vibration.ERASER);
                                            Log.d("PAINT:StylusManager", "set Vibration Type: ERASER");
                                        } else if (i6 == 3) {
                                            PencilManager.h.b(Vibration.PEN);
                                            Log.d("PAINT:StylusManager", "set Vibration Type: PEN");
                                        } else if (i6 != 4) {
                                            stylusManager.q();
                                            Log.d("PAINT:StylusManager", "set Vibration Type: NONE");
                                        } else {
                                            PencilManager.h.b(Vibration.BALLPEN);
                                            Log.d("PAINT:StylusManager", "set Vibration Type: BALL PEN");
                                        }
                                    }
                                }
                            } else if (i4 == StylusManager.EventType.VibrationControl.ordinal()) {
                                Object obj3 = message.obj;
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type android.view.MotionEvent");
                                stylusManager.getClass();
                                int action = ((MotionEvent) obj3).getAction();
                                if (action == 0) {
                                    stylusManager.o();
                                } else if (action == 1) {
                                    stylusManager.q();
                                } else if (action != 2) {
                                    stylusManager.q();
                                } else if (!stylusManager.u) {
                                    stylusManager.o();
                                }
                            } else if (i4 == StylusManager.EventType.ResumeVibration.ordinal()) {
                                stylusManager.o();
                            } else if (i4 == StylusManager.EventType.FunctionVibration.ordinal()) {
                                Context context3 = stylusManager.f16255a;
                                if (context3 != null) {
                                    contentResolver = context3.getContentResolver();
                                }
                                if (Settings.Global.getInt(contentResolver, "ipe_function_feedback_state", 0) != 1) {
                                    z = false;
                                }
                                StylusManager.O = z;
                                if (z) {
                                    PencilManager pencilManager = PencilManager.h;
                                    Vibration vibration = Vibration.FUNCTION_VIBRATION;
                                    if (vibration == null) {
                                        pencilManager.getClass();
                                        Log.e("PencilManager", "startVibration error, type is null!");
                                    } else if (pencilManager.b == null) {
                                        Log.e("PencilManager", "mInterface is null!");
                                    } else {
                                        Log.d("PencilManager", "startVibration " + vibration);
                                        try {
                                            if (PencilManager.c.f15933a[vibration.ordinal()] == 5) {
                                                pencilManager.b.startVibration(vibration.ordinal());
                                            }
                                        } catch (RemoteException e) {
                                            Log.e("PencilManager", "startVibration, error = " + e);
                                        }
                                    }
                                }
                                if (StylusManager.O) {
                                    str3 = "success";
                                } else {
                                    str3 = "failed";
                                }
                                Log.d("PAINT:StylusManager", "vibration once: ".concat(str3));
                            } else {
                                stylusManager.p();
                                SoundPool soundPool9 = stylusManager.e;
                                if (soundPool9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mSoundPool");
                                } else {
                                    soundPool3 = soundPool9;
                                }
                                soundPool3.release();
                                Log.d("PAINT:StylusManager", "SoundPool release");
                                Looper myLooper2 = Looper.myLooper();
                                Intrinsics.checkNotNull(myLooper2);
                                myLooper2.quitSafely();
                                return true;
                            }
                        }
                        return false;
                    }
                });
                Looper.loop();
                return;
            }
        }
    }

    /* compiled from: StylusManager.kt */
    /* loaded from: classes4.dex */
    public static final class a implements PencilManager.d {
        @Override // com.oplus.ipemanager.sdk.PencilManager.d
        public final void onConnectionChanged(int i) {
            boolean z = false;
            if (i == 0) {
                StylusManager.D = 0;
            } else if (i != 2) {
                StylusManager.D = 0;
                Log.e("PAINT:StylusManager", "Parameter error");
            } else {
                StylusManager.D = 2;
                PencilManager pencilManager = PencilManager.h;
                pencilManager.getClass();
                Log.d("PencilManager", "getVibrationSwitchState");
                ISdkAidlInterface iSdkAidlInterface = pencilManager.b;
                if (iSdkAidlInterface != null) {
                    try {
                        z = iSdkAidlInterface.getVibrationSwitchState();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                StylusManager.H = z;
                if (pencilManager.a().contains(IpeFeature.FEEDBACK_VIBRATION)) {
                    StylusManager.F = true;
                    Log.d("PAINT:StylusManager", "this device support feedback vibration");
                }
                if (pencilManager.a().contains(IpeFeature.FUNCTION_VIBRATION)) {
                    StylusManager.G = true;
                    Log.d("PAINT:StylusManager", "this device support function vibration");
                }
            }
            StringBuilder sb = new StringBuilder("Connection state change to:");
            u61.b(sb, StylusManager.D, ", ", i, " SwitchState: ");
            sb.append(StylusManager.H);
            sb.append("  functionSwitch: ");
            sb.append(StylusManager.O);
            sb.append("mIsSupportFeedBackVibration: ");
            sb.append(StylusManager.F);
            sb.append("mIsSupportFunctionVibration: ");
            al2.a(sb, StylusManager.G, "PAINT:StylusManager");
        }

        @Override // com.oplus.ipemanager.sdk.PencilManager.d
        public final void onFunctionFeedbackStateChange(boolean z) {
            StylusManager.O = z;
            Log.d("PAINT:StylusManager", "Is Function Vibration Switch Open: " + z);
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x003c  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x005b  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0077  */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.oplus.ipemanager.sdk.PencilManager.d
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onInitSuccess() {
            /*
                r5 = this;
                r5 = 1
                com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.E = r5
                com.oplus.ipemanager.sdk.PencilManager r0 = com.oplus.ipemanager.sdk.PencilManager.h
                r0.getClass()
                java.lang.String r1 = "PencilManager"
                java.lang.String r2 = "getVibrationSwitchState"
                android.util.Log.d(r1, r2)
                com.oplus.ipemanager.sdk.ISdkAidlInterface r1 = r0.b
                r2 = 0
                if (r1 != 0) goto L_0x0015
                goto L_0x001e
            L_0x0015:
                boolean r1 = r1.getVibrationSwitchState()     // Catch: RemoteException -> 0x001a
                goto L_0x001f
            L_0x001a:
                r1 = move-exception
                r1.printStackTrace()
            L_0x001e:
                r1 = r2
            L_0x001f:
                com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.H = r1
                com.oplus.ipemanager.sdk.ISdkAidlInterface r0 = r0.b
                if (r0 != 0) goto L_0x0026
                goto L_0x002f
            L_0x0026:
                int r0 = r0.getPencilConnectState()     // Catch: RemoteException -> 0x002b
                goto L_0x0030
            L_0x002b:
                r0 = move-exception
                r0.printStackTrace()
            L_0x002f:
                r0 = r2
            L_0x0030:
                com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.D = r0
                com.oplus.ipemanager.sdk.PencilManager r0 = com.oplus.ipemanager.sdk.PencilManager.h
                java.util.List r0 = r0.a()
                java.lang.String r1 = "PAINT:StylusManager"
                if (r0 == 0) goto L_0x005b
                com.oplus.ipemanager.sdk.IpeFeature r3 = com.oplus.ipemanager.sdk.IpeFeature.FEEDBACK_VIBRATION
                boolean r3 = r0.contains(r3)
                if (r3 == 0) goto L_0x004b
                com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.F = r5
                java.lang.String r3 = "this device support feedback vibration"
                android.util.Log.d(r1, r3)
            L_0x004b:
                com.oplus.ipemanager.sdk.IpeFeature r3 = com.oplus.ipemanager.sdk.IpeFeature.FUNCTION_VIBRATION
                boolean r0 = r0.contains(r3)
                if (r0 == 0) goto L_0x0060
                com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.G = r5
                java.lang.String r0 = "this device support function vibration"
                android.util.Log.d(r1, r0)
                goto L_0x0060
            L_0x005b:
                java.lang.String r0 = "supportFeatures is null"
                android.util.Log.e(r1, r0)
            L_0x0060:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r3 = "pencil Manager init success SwitchState: "
                r0.<init>(r3)
                boolean r3 = com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.H
                r0.append(r3)
                java.lang.String r3 = "  ConnectState:"
                r0.append(r3)
                int r3 = com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.D
                r4 = 2
                if (r3 != r4) goto L_0x0077
                goto L_0x0078
            L_0x0077:
                r5 = r2
            L_0x0078:
                r0.append(r5)
                java.lang.String r5 = "  SUPPORT FEEDBACK_VIBRATION: "
                r0.append(r5)
                boolean r5 = com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.F
                r0.append(r5)
                java.lang.String r5 = "  SUPPORT FUNCTION_VIBRATION: "
                r0.append(r5)
                boolean r5 = com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.G
                com.oplus.aiunit.vision.al2.a(r0, r5, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplusos.vfxsdk.doodleengine.stylus.StylusManager.a.onInitSuccess():void");
        }

        @Override // com.oplus.ipemanager.sdk.PencilManager.d
        public final void onReleased() {
            StylusManager.E = false;
            Log.d("PAINT:StylusManager", "onReleased");
        }

        @Override // com.oplus.ipemanager.sdk.PencilManager.d
        public final void onVibrationSwitchStateChange(boolean z) {
            StylusManager.H = z;
            Log.d("PAINT:StylusManager", "Is Vibration Switch Open: " + z);
        }

        @Override // com.oplus.ipemanager.sdk.PencilManager.d
        public final void a() {
        }
    }
}
